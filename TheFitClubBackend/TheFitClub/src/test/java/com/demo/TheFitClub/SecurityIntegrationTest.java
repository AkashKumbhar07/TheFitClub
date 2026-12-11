package com.demo.TheFitClub;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

	@Autowired
	private MockMvc mvc;

	@Autowired
	private ObjectMapper json;

	// ---- helpers ----

	private ResultActions send(org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder req,
			String token, Object body) throws Exception {
		if (token != null) req = req.header("Authorization", "Bearer " + token);
		if (body != null) req = req.contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body));
		return mvc.perform(req);
	}

	private String unique(String prefix) {
		return prefix + UUID.randomUUID().toString().substring(0, 8);
	}

	private Map<String, Object> registration(String userName, String password) {
		return Map.of("name", "Test", "email", "t@example.com",
				"login", Map.of("userName", userName, "password", password, "role", "admin"));
	}

	/** Registers (user or trainer) and returns the login response JSON. */
	private JsonNode registerAndLogin(String kind, String userName) throws Exception {
		String path = kind.equals("user") ? "/users/addUser" : "/trainer/addTrainer";
		send(post(path), null, registration(userName, "secret123")).andExpect(status().isOk());
		String body = send(post("/login"), null, Map.of("userName", userName, "password", "secret123"))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
		return json.readTree(body);
	}

	private JsonNode adminLogin() throws Exception {
		String body = send(post("/login"), null, Map.of("userName", "admin", "password", "admin-test-pass"))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
		return json.readTree(body);
	}

	private int userPk(JsonNode login) throws Exception {
		String body = send(get("/users/getUser/" + login.get("login_id").asInt()), login.get("token").asText(), null)
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
		return json.readTree(body).get("user_id").asInt();
	}

	private int trainerPk(JsonNode login) throws Exception {
		String body = send(get("/trainer/getTrainer/" + login.get("login_id").asInt()), login.get("token").asText(),
				null).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
		return json.readTree(body).get("trainer_id").asInt();
	}

	private String token(JsonNode login) {
		return login.get("token").asText();
	}

	// ---- authentication ----

	@Test
	void protectedEndpointsRequireAToken() throws Exception {
		send(get("/workout/getExercise"), null, null).andExpect(status().isUnauthorized());
		send(get("/workout/getExercise"), "not-a-jwt", null).andExpect(status().isUnauthorized());
	}

	@Test
	void wrongPasswordIsRejectedAndLoginNoLongerAcceptsGet() throws Exception {
		String u = unique("wp");
		registerAndLogin("user", u);
		send(post("/login"), null, Map.of("userName", u, "password", "wrong")).andExpect(status().isUnauthorized());
		mvc.perform(get("/login/" + u + "/secret123")).andExpect(status().isUnauthorized());
	}

	@Test
	void registrationForcesRoleAndNeverLeaksPasswordHash() throws Exception {
		String u = unique("role");
		JsonNode login = registerAndLogin("user", u); // request asked for role=admin
		assertEquals("user", login.get("role").asText());
		String profile = send(get("/users/getUser/" + login.get("login_id").asInt()), token(login), null)
				.andReturn().getResponse().getContentAsString();
		assertFalse(profile.contains("password"));
		assertFalse(profile.contains("$2"));
	}

	@Test
	void trainerCannotSelfApproveOrRegisterAsAdmin() throws Exception {
		String u = unique("selfapprove");
		Map<String, Object> body = Map.of("name", "Evil", "email", "e@example.com", "isActive", 1,
				"login", Map.of("userName", u, "password", "secret123", "role", "admin"));
		send(post("/trainer/addTrainer"), null, body).andExpect(status().isOk());
		JsonNode admin = adminLogin();
		String list = send(get("/trainer/getTrainers"), token(admin), null).andReturn().getResponse()
				.getContentAsString();
		for (JsonNode t : json.readTree(list)) {
			if (u.equals(t.get("login").get("userName").asText())) {
				assertEquals(0, t.get("isActive").asInt());
				assertEquals("trainer", t.get("login").get("role").asText());
				return;
			}
		}
		throw new AssertionError("registered trainer not found");
	}

	@Test
	void duplicateUsernameIsRejected() throws Exception {
		String u = unique("dup");
		registerAndLogin("user", u);
		send(post("/users/addUser"), null, registration(u, "secret123")).andExpect(status().isConflict());
		send(post("/trainer/addTrainer"), null, registration(u, "secret123")).andExpect(status().isConflict());
	}

	// ---- validation ----

	@Test
	void invalidRegistrationIsRejectedWithFieldErrors() throws Exception {
		send(post("/users/addUser"), null, registration(unique("weak"), "123")).andExpect(status().isBadRequest());
		send(post("/users/addUser"), null,
				Map.of("name", "x", "email", "not-an-email", "login", Map.of("userName", unique("e"), "password", "secret123")))
				.andExpect(status().isBadRequest());
		send(post("/users/addUser"), null, Map.of("name", "x", "email", "x@example.com"))
				.andExpect(status().isBadRequest());
	}

	// ---- role and ownership ----

	@Test
	void adminOnlyEndpointsRejectOtherRoles() throws Exception {
		JsonNode user = registerAndLogin("user", unique("ru"));
		JsonNode trainer = registerAndLogin("trainer", unique("rt"));
		send(get("/users/getUsers"), token(user), null).andExpect(status().isForbidden());
		send(get("/trainer/getTrainers"), token(trainer), null).andExpect(status().isForbidden());
		send(put("/trainer/accept/1"), token(user), null).andExpect(status().isForbidden());
		send(get("/users/getUsers"), token(adminLogin()), null).andExpect(status().isOk());
	}

	@Test
	void usersCanOnlyReachTheirOwnData() throws Exception {
		JsonNode ann = registerAndLogin("user", unique("ann"));
		JsonNode bob = registerAndLogin("user", unique("bob"));
		int annPk = userPk(ann), bobPk = userPk(bob);

		send(get("/diet/getDiet/" + annPk), token(ann), null).andExpect(status().isOk());
		send(get("/diet/getDiet/" + bobPk), token(ann), null).andExpect(status().isForbidden());
		send(get("/workout/getWorkoutById/" + bobPk), token(ann), null).andExpect(status().isForbidden());
		send(get("/users/getUserMeasurements/" + bobPk), token(ann), null).andExpect(status().isForbidden());
		send(get("/users/getUser/" + bob.get("login_id").asInt()), token(ann), null).andExpect(status().isForbidden());
		send(put("/users/updateMeasurement/" + bobPk), token(ann),
				Map.of("chest", 1, "arm", 1, "waist", 1, "thigh", 1, "calf", 1)).andExpect(status().isForbidden());
		send(get("/diet/getDiet/" + bobPk), token(adminLogin()), null).andExpect(status().isOk());
	}

	@Test
	void trainersOnlyManageUsersAssignedToThem() throws Exception {
		JsonNode ann = registerAndLogin("user", unique("ann"));
		JsonNode bob = registerAndLogin("user", unique("bob"));
		JsonNode t1 = registerAndLogin("trainer", unique("t1"));
		JsonNode t2 = registerAndLogin("trainer", unique("t2"));
		int annPk = userPk(ann), bobPk = userPk(bob), t1Pk = trainerPk(t1), t2Pk = trainerPk(t2);
		send(put("/users/updateUser/" + ann.get("login_id").asInt() + "/" + t1Pk), token(ann), null)
				.andExpect(status().isOk());

		Map<String, Object> workout = Map.of("sets", 3, "repetations", 10, "rest", 60, "phase", 1, "user_id", annPk,
				"exercise_name", "Squat");
		send(post("/workout/addWorkout"), token(t2), workout).andExpect(status().isForbidden());
		send(post("/workout/addWorkout"), token(t1), Map.of("user_id", annPk)).andExpect(status().isBadRequest());
		send(post("/workout/addWorkout"), token(t1), Map.of("sets", 3, "repetations", 10, "rest", 60, "phase", 1,
				"user_id", bobPk, "exercise_name", "Squat")).andExpect(status().isForbidden());
		send(post("/workout/addWorkout"), token(t1), workout).andExpect(status().isOk());

		String list = send(get("/workout/getWorkoutById/" + annPk), token(t1), null).andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString();
		int wid = json.readTree(list).get(0).get("workout_id").asInt();
		send(get("/workout/getWorkoutById/" + annPk), token(t2), null).andExpect(status().isForbidden());
		send(delete("/workout/deleteWorkout/" + wid), token(t2), null).andExpect(status().isForbidden());
		send(delete("/workout/deleteWorkout/" + wid), token(t1), null).andExpect(status().isOk());

		send(get("/trainer/getUsersByTrainer/" + t2Pk), token(t1), null).andExpect(status().isForbidden());
		send(get("/trainer/getUsersByTrainer/" + t1Pk), token(t1), null).andExpect(status().isOk());
		send(get("/trainer/getTrainer/" + t2.get("login_id").asInt()), token(t1), null)
				.andExpect(status().isForbidden());
	}

	@Test
	void dietIsAlwaysSavedForThePathUser() throws Exception {
		JsonNode ann = registerAndLogin("user", unique("ann"));
		JsonNode bob = registerAndLogin("user", unique("bob"));
		JsonNode t1 = registerAndLogin("trainer", unique("t1"));
		int annPk = userPk(ann), bobPk = userPk(bob);
		send(put("/users/updateUser/" + ann.get("login_id").asInt() + "/" + trainerPk(t1)), token(ann), null)
				.andExpect(status().isOk());
		Map<String, Object> diet = Map.of("quantity", 100, "nutri_name", "Oats", "calories", 389, "fat", 6, "protein",
				16, "carbohydrates", 66, "phase", 1, "meal", 1, "user_id", bobPk);
		send(post("/diet/addDiet/" + annPk), token(t1), diet).andExpect(status().isOk());
		String annDiet = send(get("/diet/getDiet/" + annPk), token(ann), null).andReturn().getResponse()
				.getContentAsString();
		assertTrue(annDiet.contains("Oats"));
		String bobDiet = send(get("/diet/getDiet/" + bobPk), token(bob), null).andReturn().getResponse()
				.getContentAsString();
		assertFalse(bobDiet.contains("Oats"));
	}

	@Test
	void missingRecordsReturnJson404() throws Exception {
		send(get("/trainer/getTrainer/999999"), token(adminLogin()), null).andExpect(status().isNotFound());
	}
}
