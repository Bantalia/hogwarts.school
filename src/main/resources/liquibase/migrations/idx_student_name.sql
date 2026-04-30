--liquibase formatted sql

--changeset user:1

CREATE INDEX idx_student_name ON student (name);