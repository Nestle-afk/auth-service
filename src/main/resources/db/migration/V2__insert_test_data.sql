-- Администраторы
INSERT INTO users (username, password, email, first_name, last_name, role) VALUES
                                                                               ('admin', '$2a$10$rL.6QY9W8q9U0w7QzZJ0.eq.7q1q2q3q4q5q6q7q8q9q0q1q2q3q4q5q6q7q8', 'admin@example.com', 'Admin', 'User', 'ADMIN'),
                                                                               ('superadmin', '$2a$10$rL.6QY9W8q9U0w7QzZJ0.eq.7q1q2q3q4q5q6q7q8q9q0q1q2q3q4q5q6q7q8', 'superadmin@example.com', 'Super', 'Admin', 'ADMIN');

-- Обычные пользователи
INSERT INTO users (username, password, email, first_name, last_name, role) VALUES
                                                                               ('user1', '$2a$10$rL.6QY9W8q9U0w7QzZJ0.eq.7q1q2q3q4q5q6q7q8q9q0q1q2q3q4q5q6q7q8', 'user1@example.com', 'John', 'Doe', 'USER'),
                                                                               ('user2', '$2a$10$rL.6QY9W8q9U0w7QzZJ0.eq.7q1q2q3q4q5q6q7q8q9q0q1q2q3q4q5q6q7q8', 'user2@example.com', 'Jane', 'Smith', 'USER'),
                                                                               ('aaa', '$2a$10$rL.6QY9W8q9U0w7QzZJ0.eq.7q1q2q3q4q5q6q7q8q9q0q1q2q3q4q5q6q7q8', 'aaa@example.com', 'AAA', 'Test', 'USER');