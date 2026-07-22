USE smart_interview_preparation_portal;

CREATE TABLE questions (
    question_id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50) NOT NULL,
    question TEXT NOT NULL,
    option1 VARCHAR(255) NOT NULL,
    option2 VARCHAR(255) NOT NULL,
    option3 VARCHAR(255) NOT NULL,
    option4 VARCHAR(255) NOT NULL,
    correct_answer VARCHAR(255) NOT NULL
);


ALTER TABLE questions
ADD COLUMN topic VARCHAR(100) NOT NULL AFTER category;


INSERT INTO questions
(category, topic, question, option1, option2, option3, option4, correct_answer)
VALUES
('Java','OOP','What does OOP stand for?','Object Oriented Programming','Object Organized Program','Only One Program','Open Object Programming','Object Oriented Programming'),

('Java','Variables','Which keyword is used to declare a constant in Java?','const','constant','final','static','final'),

('Java','Data Types','Which data type is used to store decimal values?','int','char','double','boolean','double'),

('Java','Loops','Which loop is guaranteed to execute at least once?','for','while','do-while','foreach','do-while'),

('Java','Inheritance','Which keyword is used for inheritance in Java?','extends','implements','inherits','super','extends');


INSERT INTO questions
(category, topic, question, option1, option2, option3, option4, correct_answer)
VALUES
('SQL','Basics','Which SQL statement is used to retrieve data?','GET','SELECT','FETCH','SHOW','SELECT'),

('SQL','WHERE Clause','Which clause is used to filter records?','ORDER BY','GROUP BY','WHERE','HAVING','WHERE'),

('SQL','Aggregate Functions','Which function returns the total number of rows?','SUM()','COUNT()','AVG()','TOTAL()','COUNT()'),

('SQL','Primary Key','A Primary Key can contain','Duplicate values','NULL values','Unique values only','Only text values','Unique values only'),

('SQL','Joins','Which JOIN returns matching records from both tables?','LEFT JOIN','RIGHT JOIN','INNER JOIN','FULL JOIN','INNER JOIN');


INSERT INTO questions
(category, topic, question, option1, option2, option3, option4, correct_answer)
VALUES
('Aptitude','Percentage','What is 20% of 250?','40','50','60','70','50'),

('Aptitude','Average','Average of 10, 20 and 30 is?','10','20','30','40','20'),

('Aptitude','Time and Work','If A completes a work in 10 days, how much work does A complete in one day?','1/5','1/10','10','5','1/10'),

('Aptitude','Profit and Loss','Cost Price = ₹500, Selling Price = ₹600. Profit is?','₹50','₹100','₹150','₹200','₹100'),

('Aptitude','Ratio','The ratio 4:8 is equal to?','1:2','2:1','4:1','8:4','1:2');
