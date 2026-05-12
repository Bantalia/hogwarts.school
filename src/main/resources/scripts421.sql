--для ограничений Student и Faculty.
CREATE TABLE Faculty
(
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(255) NOT NULL,
    color VARCHAR(100),
    CONSTRAINT unique_name_color UNIQUE (name, color)
);

CREATE TABLE Student
(
    id          SERIAL PRIMARY KEY,
    name        VARCHAR(255) NOT NULL UNIQUE,
    age         INT          NOT NULL DEFAULT 20 CHECK (age >= 16),
    faculty_id  INT REFERENCES Faculty (id),
    has_license BOOLEAN
);
INSERT INTO Faculty (name, color)
VALUES ('Gryffindor', 'Red');
INSERT INTO Faculty (name, color)
VALUES ('Slytherin', 'Green');

-- Затем добавляем студентов, привязывая их к ID факультетов

INSERT INTO Faculty (name, color) VALUES ('Gryffindor', 'Red');
INSERT INTO Faculty (name, color) VALUES ('Slytherin', 'Green');

-- Затем добавляем студентов, привязывая их к ID факультетов

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Harry Potter', 15, 'harry.jpg', 1);

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Draco Malfoy', 16, 'draco.jpg', 2);

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Ronald Bilius', 16, 'draco.jpg', 3);

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Hermione Granger', 15, 'draco.jpg', 4);

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Hermione Granger', 16, 'draco.jpg', 5);

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Neville Longbottom', 16, 'draco.jpg', 6);

INSERT INTO Student (name, age, avatar, faculty_id)
VALUES ('Ginny Weasley)', 14, 'draco.jpg', 7);


--1. Возраст студента не может быть меньше 16 лет

ALTER TABLE Student
    ADD CONSTRAINT chk_student_age CHECK (age >= 16);

-- 2. Имена студентов уникальны и не могут быть NULL

ALTER TABLE Student
    ADD CONSTRAINT uq_student_name UNIQUE (name),
    ADD CONSTRAINT nn_student_name NOT NULL (name);


-- 3. Пара "название факультета" и "цвет факультета" должна быть уникальной

ALTER TABLE Faculty
    ADD CONSTRAINT uq_faculty_name_color UNIQUE (name, color);

-- 4. Если возраст не указан, по умолчанию ставим 20 лет

ALTER TABLE Student
    ALTER COLUMN age SET DEFAULT 20;