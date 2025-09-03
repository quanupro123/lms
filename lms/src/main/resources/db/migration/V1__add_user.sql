CREATE TABLE `role`
(
    id           INT AUTO_INCREMENT NOT NULL,
    name         VARCHAR(255) NOT NULL,
    description  VARCHAR(255) NULL,
    created_at   DATETIME     NOT NULL,
    updated_at   DATETIME     NOT NULL,
    CONSTRAINT pk_role PRIMARY KEY (id),
    CONSTRAINT uc_role_name UNIQUE (name)
);

CREATE TABLE `user`
(
    id            INT AUTO_INCREMENT NOT NULL,
    email         VARCHAR(255) NOT NULL,
    hash_password VARCHAR(255) NOT NULL,
    full_name     VARCHAR(255) NOT NULL,
    phone         VARCHAR(15)  NOT NULL,
    status        VARCHAR(255) NULL,
    avatar_url    VARCHAR(255) NULL,
    role_id       INT NOT NULL,
    created_at    DATETIME     NOT NULL,
    updated_at    DATETIME     NOT NULL,
    CONSTRAINT pk_user PRIMARY KEY (id),
    CONSTRAINT uc_user_email UNIQUE (email),
    CONSTRAINT uc_user_phone UNIQUE (phone),
    CONSTRAINT fk_user_on_role FOREIGN KEY (role_id) REFERENCES `role` (id)
);

-- Thêm role
INSERT INTO `role` (name, description, created_at, updated_at)
VALUES
    ("ROLE_ADMIN", "Quản trị hệ thống", NOW(), NOW()),
    ("ROLE_STUDENT", "Học viên", NOW(), NOW()),
    ("ROLE_TEACHER", "Giảng viên", NOW(), NOW());

-- Tạo admin mặc định
INSERT INTO `user` (email, hash_password, full_name, phone, status, avatar_url, role_id, created_at, updated_at)
VALUES
    ("admin@lms.com",
     "$2b$12$L0IJ1oXb4VxHCmThwsiT.O3Ufsj2gs1TY/f2HlXOG5xTmihET01UG", -- bcrypt hash
     "System Admin",
     "0123456789",
     "ACTIVE",
     NULL,
     1, -- ROLE_ADMIN
     NOW(), NOW());