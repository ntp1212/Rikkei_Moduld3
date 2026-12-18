CREATE DATABASE Java_Sec13_Ex1;
USE Java_Sec13_Ex1;
-- DROP Java_Sec13_Ex1;
CREATE TABLE Students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

--get_all_students
DELIMITER //

CREATE PROCEDURE get_all_students()
BEGIN
    SELECT * FROM Students;
END //

DELIMITER ;

DELIMITER //


-- add_student
CREATE PROCEDURE add_student(
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
    INSERT INTO Students(full_name, date_of_birth, email)
    VALUES(in_full_name, in_date_of_birth, in_email);
END //

DELIMITER ;

-- update_student
DELIMITER //

CREATE PROCEDURE update_student(
    IN in_id INT,
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
    UPDATE Students
    SET
        full_name = in_full_name,
        date_of_birth = in_date_of_birth,
        email = in_email
    WHERE student_id = in_id;
END //

DELIMITER ;

--find_student_by_id
DELIMITER //

CREATE PROCEDURE find_student_by_id(
    IN in_id INT
)
BEGIN
    SELECT *
    FROM Students
    WHERE student_id = in_id;
END //

DELIMITER ;

--delete_student
DELIMITER //

CREATE PROCEDURE delete_student(
    IN in_id INT
)
BEGIN
    DELETE FROM Students
    WHERE student_id = in_id;
END //

DELIMITER ;
CALL add_student(
    'Nguyen Van An',
    '2002-05-15',
    'an@gmail.com'
);

CALL add_student(
    'Tran Thi Binh',
    '2003-08-20',
    'binh@gmail.com'
);

CALL add_student(
    'Le Van Cuong',
    '2001-12-10',
    'cuong@gmail.com'
);
CALL add_student('Le Van Cuong', '2001-12-10', 'cuong@gmail.com');

CALL add_student('Pham Thi Dung', '2002-03-25', 'dung@gmail.com');

CALL add_student('Hoang Van Em', '2003-07-12', 'em@gmail.com');

CALL add_student('Do Thi Hoa', '2001-11-30', 'hoa@gmail.com');

CALL add_student('Vu Minh Khang', '2002-09-18', 'khang@gmail.com');

CALL add_student('Bui Thi Lan', '2003-01-05', 'lan@gmail.com');

CALL add_student('Dang Quoc Minh', '2001-06-22', 'minh@gmail.com');

CALL add_student('Ngo Thi Ngoc', '2002-12-08', 'ngoc@gmail.com');
CALL get_all_students();
CALL update_student(
    1,
    'Nguyen Van A',
    '2002-06-15',
    'vana@gmail.com'
);
CALL find_student_by_id(2);
CALL delete_student(3);