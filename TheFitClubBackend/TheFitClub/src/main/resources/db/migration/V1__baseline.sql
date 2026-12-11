-- Baseline of the schema as created by Hibernate before Flyway was introduced.
SET FOREIGN_KEY_CHECKS = 0;
CREATE TABLE `certificates` (
  `certificate_id` int NOT NULL AUTO_INCREMENT,
  `certificate_img` varbinary(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `trainer_id` int NOT NULL,
  PRIMARY KEY (`certificate_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `diet` (
  `diet_id` int NOT NULL AUTO_INCREMENT,
  `calories` float NOT NULL,
  `carbohydrates` float NOT NULL,
  `fat` float NOT NULL,
  `meal` int NOT NULL,
  `nutri_name` varchar(255) NOT NULL,
  `phase` int NOT NULL,
  `protein` float NOT NULL,
  `quantity` float NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`diet_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `diet_history` (
  `d_date` date NOT NULL,
  `calories` float NOT NULL,
  `carbohydrates` float NOT NULL,
  `diet_id` int NOT NULL,
  `fat` float NOT NULL,
  `meal` int NOT NULL,
  `nutri_name` varchar(255) DEFAULT NULL,
  `phase` int NOT NULL,
  `protein` float NOT NULL,
  `quantity` float NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`d_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `exercises` (
  `exercise_name` varchar(255) NOT NULL,
  `exercise_id` int NOT NULL,
  `level` varchar(255) DEFAULT NULL,
  `muscle_group` varchar(255) DEFAULT NULL,
  `push_pull` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`exercise_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `login` (
  `login_id` int NOT NULL AUTO_INCREMENT,
  `password` varchar(100) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `user_name` varchar(255) NOT NULL,
  PRIMARY KEY (`login_id`),
  UNIQUE KEY `UKmdn86t4w3fej4iei71lv79w6f` (`user_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `measure_history` (
  `mdate` date NOT NULL,
  `arm` varchar(255) DEFAULT NULL,
  `calf` varchar(255) DEFAULT NULL,
  `chest` varchar(255) DEFAULT NULL,
  `mesurement_id` int NOT NULL,
  `thigh` varchar(255) DEFAULT NULL,
  `user_id` int NOT NULL,
  `waist` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`mdate`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `measurements` (
  `mesurement_id` int NOT NULL AUTO_INCREMENT,
  `arm` float NOT NULL,
  `calf` float NOT NULL,
  `chest` float NOT NULL,
  `mdate` date DEFAULT NULL,
  `thigh` float NOT NULL,
  `user_id` int NOT NULL,
  `waist` float NOT NULL,
  PRIMARY KEY (`mesurement_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `nutrition` (
  `nutri_name` varchar(255) NOT NULL,
  `calories` float NOT NULL,
  `carbohydrates` float NOT NULL,
  `fat` float NOT NULL,
  `fiber` float NOT NULL,
  `food_group` varchar(255) DEFAULT NULL,
  `protein` float NOT NULL,
  `quantity` int NOT NULL,
  PRIMARY KEY (`nutri_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `subs_details` (
  `subs_details_id` int NOT NULL AUTO_INCREMENT,
  `detail` varchar(255) DEFAULT NULL,
  `subscription_id` int DEFAULT NULL,
  PRIMARY KEY (`subs_details_id`),
  KEY `FKi1bq4t2dsdaqaf4rtq9mu0ph0` (`subscription_id`),
  CONSTRAINT `FKi1bq4t2dsdaqaf4rtq9mu0ph0` FOREIGN KEY (`subscription_id`) REFERENCES `subscription` (`subscription_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `subscription` (
  `subscription_id` int NOT NULL,
  `price` float NOT NULL,
  `sname` varchar(255) DEFAULT NULL,
  `trainer_id` int DEFAULT NULL,
  PRIMARY KEY (`subscription_id`),
  KEY `FKabhj9pvg9imc7yu4iy43wkbak` (`trainer_id`),
  CONSTRAINT `FKabhj9pvg9imc7yu4iy43wkbak` FOREIGN KEY (`trainer_id`) REFERENCES `trainer` (`trainer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `trainer` (
  `trainer_id` int NOT NULL AUTO_INCREMENT,
  `dob` date DEFAULT NULL,
  `bio` varchar(255) DEFAULT NULL,
  `city` varchar(255) DEFAULT NULL,
  `country` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `experience` int NOT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `is_active` int NOT NULL,
  `name` varchar(255) NOT NULL,
  `phone_no` varchar(255) DEFAULT NULL,
  `profile_pic` varbinary(255) DEFAULT NULL,
  `specialization` varchar(255) DEFAULT NULL,
  `login_id` int DEFAULT NULL,
  PRIMARY KEY (`trainer_id`),
  UNIQUE KEY `UKa37dn42gqysugqthwesvhj3yg` (`login_id`),
  CONSTRAINT `FK5slfuu16do8oxofhcsi1r1gs2` FOREIGN KEY (`login_id`) REFERENCES `login` (`login_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `users` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `dob` date DEFAULT NULL,
  `city` varchar(255) DEFAULT NULL,
  `country` varchar(255) DEFAULT NULL,
  `diet_preference` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `fitness_goal` varchar(255) DEFAULT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `is_active` int NOT NULL,
  `name` varchar(255) NOT NULL,
  `phone_no` varchar(255) DEFAULT NULL,
  `profile_pic` varbinary(255) DEFAULT NULL,
  `weight` float NOT NULL,
  `login_id` int DEFAULT NULL,
  `subscription_id` int DEFAULT NULL,
  `trainer_id` int DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `UKi3xs7wmfu2i3jt079uuetycit` (`login_id`),
  KEY `FK27iqi531euaoq4qege9bfxpl` (`subscription_id`),
  KEY `FK3jku2093wxm46y0u5j75mbrh3` (`trainer_id`),
  CONSTRAINT `FK27iqi531euaoq4qege9bfxpl` FOREIGN KEY (`subscription_id`) REFERENCES `subscription` (`subscription_id`),
  CONSTRAINT `FK3jku2093wxm46y0u5j75mbrh3` FOREIGN KEY (`trainer_id`) REFERENCES `trainer` (`trainer_id`),
  CONSTRAINT `FK7el0sevv2a3r9ysclees6ig9x` FOREIGN KEY (`login_id`) REFERENCES `login` (`login_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `workout` (
  `workout_id` int NOT NULL AUTO_INCREMENT,
  `exercise_name` varchar(255) NOT NULL,
  `phase` int NOT NULL,
  `repetations` int NOT NULL,
  `rest` int NOT NULL,
  `sets` int NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`workout_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE `workout_history` (
  `w_date` date NOT NULL,
  `exercise_name` int NOT NULL,
  `phase` int NOT NULL,
  `repetations` int NOT NULL,
  `rest` int NOT NULL,
  `sets` int NOT NULL,
  `user_id` int NOT NULL,
  `workout_id` int NOT NULL,
  PRIMARY KEY (`w_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
SET FOREIGN_KEY_CHECKS = 1;
