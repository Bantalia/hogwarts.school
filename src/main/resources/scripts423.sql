--для JOIN-запросов

-- студенты факультет
SELECT s.name, s.age, f.name AS faculty_name
FROM Student s
         INNER JOIN Faculty f ON s.faculty_id = f.id;

--  есть таблица Avatar
SELECT s.name, s.age
FROM Student s
         INNER JOIN Avatar a ON s.id = a.student_id;
