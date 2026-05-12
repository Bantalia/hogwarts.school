-- Получить всех студентов, возраст которых находится между 10 и 20

SELECT * FROM student WHERE age BETWEEN 10 AND 20;

-- Получить всех студентов, но отобразить только список их имен

SELECT name FROM student;

-- Получить всех студентов, у которых в имени присутствует буква 'О' (или любая другая)

SELECT * FROM student WHERE name LIKE '%О%'; -- Или '%o%' для английской 'o'

-- Получить всех студентов, у которых возраст меньше идентификатора

SELECT * FROM student WHERE age < id;

-- Получить всех студентов упорядоченных по возрасту (по возрастанию)

SELECT * FROM student ORDER BY age ASC;

-- Получить всех студентов упорядоченных по возрасту (по убыванию)

SELECT * FROM student ORDER BY age DESC;
