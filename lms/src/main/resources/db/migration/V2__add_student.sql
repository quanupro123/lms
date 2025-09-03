CREATE TABLE `student`
(
    id           INT AUTO_INCREMENT NOT NULL,
    user_id      INT NOT NULL,
    student_code VARCHAR(50) NOT NULL,
    yob          DATE NULL,
    address      VARCHAR(255) NULL,
    created_at   DATETIME NOT NULL,
    updated_at   DATETIME NOT NULL,
    CONSTRAINT pk_student PRIMARY KEY (id),
    CONSTRAINT uc_student_code UNIQUE (student_code),
    CONSTRAINT fk_student_on_user FOREIGN KEY (user_id) REFERENCES `user` (id)
);
