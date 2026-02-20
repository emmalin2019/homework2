--students h2-AUTO_INCREMENT checked

       CREATE TABLE students (
           id BIGINT PRIMARY KEY AUTO_INCREMENT,
           name VARCHAR(100) NOT NULL,
           email VARCHAR(150),
           class_name  VARCHAR(50)
       );

--teachers
       CREATE TABLE teachers (
           id BIGINT PRIMARY KEY AUTO_INCREMENT,
           name VARCHAR(100) NOT NULL,
           email VARCHAR(150),
           subject VARCHAR(100)
       );

--student_teacher
      CREATE TABLE student_teacher (
          id BIGINT PRIMARY KEY AUTO_INCREMENT,
          student_id BIGINT,
          teacher_id BIGINT,
          FOREIGN KEY (student_id) REFERENCES students(id),
          FOREIGN KEY (teacher_id) REFERENCES teachers(id)
);

