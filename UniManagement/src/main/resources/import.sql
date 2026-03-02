-- 1. DEPARTMENTS
MERGE INTO department KEY(id) VALUES (1, 'Computer Science');
MERGE INTO department KEY(id) VALUES (2, 'Mechanical Engineering');
MERGE INTO department KEY(id) VALUES (3, 'Business Administration');
MERGE INTO department KEY(id) VALUES (4, 'Aerospace Engineering');
MERGE INTO department KEY(id) VALUES (5, 'Data Science');

-- 2. STUDENTS (5 PER DEPT)
INSERT INTO student (id, name, department_id) VALUES
(1,'Rahul',1),(2,'Priya',1),(3,'Amit',1),(4,'Sneha',1),(5,'Vikram',1),
(6,'Alex',2),(7,'Blake',2),(8,'Casey',2),(9,'Dakota',2),(10,'Emerson',2),
(11,'Adam',3),(12,'Beth',3),(13,'Caleb',3),(14,'Diana',3),(15,'Eric',3),
(16,'Hank',4),(17,'Ivy',4),(18,'Jack',4),(19,'Kara',4),(20,'Leo',4),
(21,'Oscar',5),(22,'Paul',5),(23,'Quinn',5),(24,'Rose',5),(25,'Sam',5);

-- 3. COURSES (At least one per student, max 4)
-- Dept 1 Students
INSERT INTO course (id, title, student_id) VALUES (1,'Java',1),(2,'Spring',1),(3,'SQL',1),(4,'Python',2),(5,'Algorithms',3),(6,'CSS',4),(7,'HTML',4),(8,'JS',5);
-- Dept 2 Students
INSERT INTO course (id, title, student_id) VALUES (9,'Thermo',6),(10,'Fluids',6),(11,'Statics',7),(12,'Dynamics',8),(13,'Materials',9),(14,'CAD',10),(15,'CAM',10);
-- Dept 3 Students
INSERT INTO course (id, title, student_id) VALUES (16,'Marketing',11),(17,'Finance',12),(18,'HR',13),(19,'Ethics',14),(20,'Strategy',15),(21,'Accounting',15);
-- Dept 4 Students
INSERT INTO course (id, title, student_id) VALUES (22,'Propulsion',16),(23,'Orbitals',17),(24,'Avionics',18),(25,'Structures',19),(26,'Control',20);
-- Dept 5 Students
INSERT INTO course (id, title, student_id) VALUES (27,'ML',21),(28,'Stats',22),(29,'NLP',23),(30,'Big Data',24),(31,'Visualization',25),(32,'Deep Learning',25);