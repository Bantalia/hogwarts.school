--для таблиц Person, Car и связанной таблицы.

CREATE TABLE Person (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        age INT NOT NULL,
                        has_license BOOLEAN
);

CREATE TABLE Car (
                     id SERIAL PRIMARY KEY,
                     brand VARCHAR(255),
                     model VARCHAR(255),
                     cost DECIMAL(10, 2)
);

CREATE TABLE Person_Car (
                            person_id INT REFERENCES Person(id),
                            car_id INT REFERENCES Car(id),
                            PRIMARY KEY (person_id, car_id)
);