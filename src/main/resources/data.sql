CREATE TABLE m_user (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(50) NOT NULL ,
    height DECIMAL(5,2),
    gender VARCHAR(1),
    birthday DATE,
    activity_level DECIMAL(4,3),
    email VARCHAR(100) NOT NULL UNIQUE ,
    password_hash VARCHAR(255) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE m_food_unit(
    unit_id INT PRIMARY KEY AUTO_INCREMENT,
    unit_name VARCHAR(10) NOT NULL,
    display_order INT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE m_food (
    food_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    food_name VARCHAR(50) NOT NULL ,
    default_unit_id1 INT NOT NULL,
    default_quantity1 DECIMAL(5,2) NOT NULL,
    calories_per_unit1 DECIMAL(5,2) NOT NULL,
    protein_per_unit1 DECIMAL(5,2) NOT NULL,
    fat_per_unit1 DECIMAL(5,2) NOT NULL,
    carb_per_unit1 DECIMAL(5,2) NOT NULL,
    default_unit_id2 INT,
    default_quantity2 DECIMAL(5,2),
    calories_per_unit2 DECIMAL(5,2),
    protein_per_unit2 DECIMAL(5,2),
    fat_per_unit2 DECIMAL(5,2),
    carb_per_unit2 DECIMAL(5,2),
    default_unit_id3 INT,
    default_quantity3 DECIMAL(5,2),
    calories_per_unit3 DECIMAL(5,2),
    protein_per_unit3 DECIMAL(5,2),
    fat_per_unit3 DECIMAL(5,2),
    carb_per_unit3 DECIMAL(5,2),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP NOT NULL,
    FOREIGN KEY (default_unit_id1) REFERENCES m_food_unit(unit_id),
    FOREIGN KEY (default_unit_id2) REFERENCES m_food_unit(unit_id),
    FOREIGN KEY (default_unit_id3) REFERENCES m_food_unit(unit_id)
);



CREATE TABLE t_meal_record (
    meal_record_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    meal_type_id BIGINT NOT NULL,
    meal_date DATE NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP NOT NULL,
    FOREIGN KEY (user_id) REFERENCES m_user(user_id)
);

CREATE TABLE t_meal_item (
    meal_item_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    meal_record_id BIGINT NOT NULL ,
    food_id BIGINT NOT NULL,
    quantity DECIMAL(6,2) NOT NULL ,
    unit VARCHAR(20) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP NOT NULL,
    FOREIGN KEY (meal_record_id) REFERENCES t_meal_record(meal_record_id),
    FOREIGN KEY (food_id) REFERENCES m_food(food_id)
);



INSERT INTO m_user (user_name, height, gender, birthday, activity_level,email,password_hash)
VALUES ('Taro Yamada',163.5, 'M','1995-01-16', 1.2, 'taro@example.com', '12345'),
       ('Touya Minoda', 171.0, 'M', '1995-01-16', 1.35, 'touya@example.com', '12345');

INSERT INTO m_food_unit (unit_name, display_order, created_at, updated_at)
VALUES ('個', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
        ('g', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO m_food (food_name, default_unit_id1, default_quantity1, calories_per_unit1, protein_per_unit1, fat_per_unit1, carb_per_unit1)
VALUES ('おにぎり', 1, 1, 179, 2.7, 0.3, 39),
       ('ゆで卵', 1, 1, 74, 6.9, 5.7, 0.2),
       ('鶏胸肉', 2, 100, 229, 25, 13, 0);

INSERT INTO t_meal_record (user_id, meal_date, meal_type_id)
VALUES (1, '2025-11-09', 1),
       (1, '2025-11-09', 2),
       (1, '2025-11-09', 3);

INSERT INTO t_meal_item (meal_record_id, food_id, quantity, unit)
VALUES (1, 1, 2, 1),
       (2, 2, 1, 1);