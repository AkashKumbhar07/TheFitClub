-- Seed data for local development. Idempotent: safe to run on every startup.
-- NOTE: passwords are plaintext until the security phase introduces hashing.
INSERT INTO login (user_name, password, role)
SELECT 'admin', 'admin123', 'admin' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM login WHERE user_name = 'admin');

INSERT IGNORE INTO exercises (exercise_name, exercise_id, muscle_group, level, push_pull) VALUES
 ('Push Up', 1, 'Chest', 'Beginner', 'Push'),
 ('Bench Press', 2, 'Chest', 'Intermediate', 'Push'),
 ('Pull Up', 3, 'Back', 'Intermediate', 'Pull'),
 ('Barbell Row', 4, 'Back', 'Intermediate', 'Pull'),
 ('Squat', 5, 'Legs', 'Beginner', 'Push'),
 ('Deadlift', 6, 'Legs', 'Advanced', 'Pull'),
 ('Shoulder Press', 7, 'Shoulders', 'Intermediate', 'Push'),
 ('Bicep Curl', 8, 'Arms', 'Beginner', 'Pull');

INSERT IGNORE INTO nutrition (nutri_name, food_group, calories, fat, protein, carbohydrates, fiber, quantity) VALUES
 ('Boiled Egg', 'Protein', 78, 5.3, 6.3, 0.6, 0, 1),
 ('Chicken Breast', 'Protein', 165, 3.6, 31, 0, 0, 100),
 ('Cooked Rice', 'Grains', 130, 0.3, 2.7, 28, 0.4, 100),
 ('Banana', 'Fruit', 89, 0.3, 1.1, 23, 2.6, 100),
 ('Oats', 'Grains', 389, 6.9, 16.9, 66, 10.6, 100),
 ('Paneer', 'Dairy', 265, 20.8, 18.3, 1.2, 0, 100);
