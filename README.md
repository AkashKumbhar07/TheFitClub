# TheFitClub - Your Ultimate Fitness Training Platform

TheFitClub is a cutting-edge web application designed to revolutionize your fitness journey. Our platform offers convenient and accessible fitness training services, empowering you to achieve your health and wellness goals from the comfort of your home or any location of your choice. Whether you're looking to get fit, lose weight, build muscle, or simply improve your overall health, TheFitClub has got you covered.

## Table of Contents

- [Features](#features)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Nutrition Tracking](#nutrition-tracking)
- [Progress Monitoring](#progress-monitoring)
- [Personalized Training](#personalized-training)
- [Contributing](#contributing)

---

## Features

TheFitClub boasts a wide range of features to make your fitness journey a breeze:

- **Access Certified Fitness Trainers**: Connect with certified fitness trainers who are dedicated to helping you reach your goals.

- **Nutrition Tracking**: Keep a close eye on your diet with our easy-to-use nutrition tracking feature. Stay on top of your calorie intake and make informed dietary choices.

- **Progress Monitoring**: Track your fitness progress over time. Record and visualize your achievements to stay motivated.

- **Personalized Diets**: Receive personalized diet plans tailored to your specific needs and goals.

- **Custom Workouts**: Access customized workout routines designed by your dedicated fitness trainer.

- **Flexibility**: Workout when and where it's convenient for you. No need for a gym membership or fixed schedules.

---

## Getting Started

TheFitClub is a React frontend (`TheFitClubFrontend`) and a Spring Boot + MySQL backend (`TheFitClubBackend/TheFitClub`).

### Option A: Docker (recommended)

Prerequisite: Docker Desktop.

```bash
cp .env.example .env        # then set DB_PASSWORD, JWT_SECRET, ADMIN_PASSWORD
docker compose up --build
```

- Frontend: http://localhost:3000
- Backend API: http://localhost:8080
- Admin login: `ADMIN_USERNAME` / `ADMIN_PASSWORD` from your `.env` (created on first start)

### Option B: Run locally

Prerequisites: JDK 17, MySQL 8, Node 18+.

```bash
# Backend (reads DB_URL, DB_USERNAME, DB_PASSWORD; defaults to local MySQL as root)
cd TheFitClubBackend/TheFitClub
DB_PASSWORD=your-password JWT_SECRET=$(openssl rand -base64 48) ADMIN_PASSWORD=your-admin-password ./mvnw spring-boot:run

# Frontend
cd TheFitClubFrontend
cp .env.example .env        # REACT_APP_API_URL, defaults to http://localhost:8080
npm install
npm start
```

### Database migrations

The schema is managed by Flyway (`TheFitClubBackend/TheFitClub/src/main/resources/db/migration`). Migrations run automatically on startup, and Hibernate only validates the result. To change the schema, add a new `V<n>__description.sql` file; never edit one that has been released. An existing database created before Flyway is baselined at V1 automatically.

### Tests

```bash
cd TheFitClubBackend/TheFitClub
./mvnw test        # integration tests use an in-memory H2 database, no MySQL needed
```

### Configuration

| Variable | Used by | Default |
| --- | --- | --- |
| `DB_URL` | backend | `jdbc:mysql://localhost:3306/FitClub?...` (database is created if missing) |
| `DB_USERNAME` | backend | `root` |
| `DB_PASSWORD` | backend | empty |
| `JWT_SECRET` | backend | required, 32+ characters |
| `JWT_EXPIRATION_MINUTES` | backend | `480` |
| `ADMIN_USERNAME` / `ADMIN_PASSWORD` | backend | `admin` / unset (admin is created only when a password is set) |
| `CORS_ALLOWED_ORIGINS` | backend | `http://localhost:3000` (comma-separated) |
| `DDL_AUTO` | backend | `validate` (the schema is managed by Flyway) |
| `SQL_INIT_MODE` | backend | `always` (loads `data.sql` seed data; set `never` to skip) |
| `REACT_APP_API_URL` | frontend | `http://localhost:8080` |

---

## Usage

TheFitClub is designed to be user-friendly and intuitive. Here's a brief overview of how to use the platform:

1. **Dashboard**: After logging in, you'll land on your dashboard, where you can access all the features of TheFitClub.

2. **Choose a Trainer**: Browse through our certified fitness trainers and select the one that aligns with your fitness goals.

3. **Nutrition Tracking**: Input your daily meals and snacks into the nutrition tracking tool. The platform will provide insights into your calorie intake and nutritional balance.

4. **Progress Tracking**: Record your workouts and monitor your progress over time. Visualize your achievements to stay motivated and on track.

5. **Personalized Plans**: Communicate with your chosen trainer to receive personalized diet plans and workout routines. Your trainer will work with you to create a plan that suits your unique needs and goals.

---

## Nutrition Tracking

Maintaining a healthy diet is crucial for achieving your fitness goals. TheFitClub's nutrition tracking feature helps you stay accountable by:

- Logging your meals and snacks.
- Calculating calorie intake.
- Providing nutritional insights.
- Suggesting dietary improvements.

---

## Progress Monitoring

Seeing your progress is a great motivator. TheFitClub allows you to:

- Track your workout history.
- Visualize your achievements with charts and graphs.
- Set new fitness goals as you achieve milestones.

---

## Personalized Training

Our certified fitness trainers are here to guide you on your fitness journey. They offer:

- Customized workout plans tailored to your preferences and fitness level.
- Personalized diet plans to support your goals.
- Ongoing support and motivation to keep you on track.

---

## Contributing

We welcome contributions from the open-source community. If you'd like to contribute to TheFitClub's development, please read our [Contribution Guidelines](CONTRIBUTING.md).

---
