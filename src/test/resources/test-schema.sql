-- database m2_final_project
BEGIN TRANSACTION;

-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************
DROP TABLE IF EXISTS slide_stain;
DROP TABLE IF EXISTS slide_order;
DROP TABLE IF EXISTS stain_type;
DROP TABLE IF EXISTS users;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
	user_id SERIAL,
	username varchar(50) NOT NULL UNIQUE,
	password_hash varchar(200) NOT NULL,
	role varchar(50) NOT NULL,
	email_address varchar (100) NOT NULL,
	phone_number VARCHAR(20),
	shipping_address TEXT,
	CONSTRAINT PK_user PRIMARY KEY (user_id)
);

CREATE TABLE stain_type (
    stain_type_id SERIAL PRIMARY KEY,
    name VARCHAR (100) NOT NULL,
    description TEXT,
    cost NUMERIC(6,2) NOT NULL
);

CREATE TABLE slide_order (
    slide_id SERIAL PRIMARY KEY,
    user_id INT NOT NULL,
    notes TEXT,
    date_received TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    scan_status VARCHAR(50) NOT NULL DEFAULT 'RECEIVED',
    date_scanned TIMESTAMP,
    result_url TEXT,
    is_returned BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_slide_user FOREIGN KEY (user_id) REFERENCES users(user_id),
    CONSTRAINT ck_scan_status CHECK (scan_status IN ('RECEIVED', 'SCANNING', 'COMPLETE'))
);

CREATE TABLE slide_stain (
slide_id INT NOT NULL,
stain_type_id INT NOT NULL,
    CONSTRAINT pk_slide_stain PRIMARY KEY (slide_id, stain_type_id),
    CONSTRAINT fk_slide FOREIGN KEY (slide_id) REFERENCES slide_order(slide_id) ON DELETE CASCADE,
    CONSTRAINT fk_stain FOREIGN KEY (stain_type_id) REFERENCES stain_type(stain_type_id) ON DELETE CASCADE
);
