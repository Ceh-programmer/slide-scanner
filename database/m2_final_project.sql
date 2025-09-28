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


-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************

-- Users
-- Password for all users is password
INSERT INTO
    users (user_id, username, password_hash, role, email_address, phone_number, shipping_address)
VALUES
    (1, 'equite', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER', 'arminius@teutoburg', '555-555-1234', '123 Cherusci Way'),
    (2, 'admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN', 'caesar@rubicon', '555-555-5678', '456 Via Sacra'),
    (3, 'Vgoth', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'alaric@moesia.com', '123-456-7890', '789 Danube Delta');

INSERT INTO stain_type (name, description, cost)
VALUES
    ('DAPI', 'nucleus stain 350-465nm', 1.00),
    ('FITC', 'protein stain 498-517nm', 2.00),
    ('TRITC', 'protein stain 557-576nm', 2.00),
    ('Texas Red', 'protein stain 590-617nm', 3.00),
    ('Brightfield', 'visible spectrum', 1.50);

INSERT INTO slide_order (user_id, notes, scan_status, result_url, is_returned)
VALUES
    (1, 'Liver biopsy, 96 hour time point', 'COMPLETE', 'https://www.aadi.fakesite.com/user1', TRUE),
    (1, 'Kidney sample, PAI-1 expression', 'SCANNING', NULL, FALSE),
    (2, 'Bone marrow, 10x and 40x magnification', 'SCANNING', NULL, FALSE),
    (2, 'Atherosclerosis cross sections', 'COMPLETE', 'https://www.aadi.fakesite.com/user13', FALSE);

INSERT INTO slide_stain (slide_id, stain_type_id)
VALUES
    (1,1),
    (1,2),
    (2,3);

COMMIT TRANSACTION;
