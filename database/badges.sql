USE smart_interview_preparation_portal;

CREATE TABLE badges (
    badge_id INT PRIMARY KEY AUTO_INCREMENT,
    badge_name VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL
);


INSERT INTO badges (badge_name, description)
VALUES
('First Quiz', 'Completed the first quiz'),
('Java Master', 'Scored 80% or above in Java Quiz'),
('SQL Expert', 'Scored 80% or above in SQL Quiz'),
('Aptitude Champion', 'Scored 90% or above in Aptitude Quiz');