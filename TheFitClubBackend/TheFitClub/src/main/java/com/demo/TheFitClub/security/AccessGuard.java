package com.demo.TheFitClub.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.demo.TheFitClub.Repository.dietRepository;
import com.demo.TheFitClub.Repository.trainerRepository;
import com.demo.TheFitClub.Repository.userRepository;
import com.demo.TheFitClub.Repository.workoutRepository;

/**
 * Object-level access rules used from @PreAuthorize("@guard.xxx(...)").
 * Admins pass every check; users see only their own data; trainers see their own
 * profile and the users assigned to them.
 */
@Component("guard")
public class AccessGuard {

	private final userRepository users;
	private final trainerRepository trainers;
	private final workoutRepository workouts;
	private final dietRepository diets;

	public AccessGuard(userRepository users, trainerRepository trainers, workoutRepository workouts,
			dietRepository diets) {
		this.users = users;
		this.trainers = trainers;
		this.workouts = workouts;
		this.diets = diets;
	}

	private AuthUser caller() {
		Authentication a = SecurityContextHolder.getContext().getAuthentication();
		return a != null && a.getPrincipal() instanceof AuthUser u ? u : null;
	}

	private boolean isAdmin(AuthUser u) {
		return "admin".equalsIgnoreCase(u.role());
	}

	/** The caller's own login id (used by endpoints that take a login id). */
	public boolean isSelfLogin(int loginId) {
		AuthUser u = caller();
		return u != null && (isAdmin(u) || u.loginId() == loginId);
	}

	/** The caller is the trainer with this trainer primary key. */
	public boolean isSelfTrainer(int trainerId) {
		AuthUser u = caller();
		if (u == null) return false;
		if (isAdmin(u)) return true;
		return trainers.findById(trainerId).map(t -> t.getLogin() != null && t.getLogin().getLogin_id() == u.loginId())
				.orElse(false);
	}

	/** The caller is the user with this users primary key. */
	public boolean isSelfUser(int userId) {
		AuthUser u = caller();
		if (u == null) return false;
		if (isAdmin(u)) return true;
		return users.findById(userId).map(x -> x.getLogin() != null && x.getLogin().getLogin_id() == u.loginId())
				.orElse(false);
	}

	/** The caller is the trainer assigned to this user. */
	public boolean isTrainerOfUser(int userId) {
		AuthUser u = caller();
		if (u == null) return false;
		return users.findById(userId)
				.map(x -> x.getTrainer() != null && x.getTrainer().getLogin() != null
						&& x.getTrainer().getLogin().getLogin_id() == u.loginId())
				.orElse(false);
	}

	/** The user themself, their assigned trainer, or an admin. */
	public boolean canViewUser(int userId) {
		AuthUser u = caller();
		return u != null && (isAdmin(u) || isSelfUser(userId) || isTrainerOfUser(userId));
	}

	public boolean isTrainerOfWorkout(int workoutId) {
		return workouts.findById(workoutId).map(w -> isTrainerOfUser(w.getUser_id())).orElse(false);
	}

	public boolean isTrainerOfDiet(int dietId) {
		return diets.findById(dietId).map(d -> isTrainerOfUser(d.getUser_id())).orElse(false);
	}
}
