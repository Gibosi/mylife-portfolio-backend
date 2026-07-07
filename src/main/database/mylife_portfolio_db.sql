-- =============================================================
--  MyLife Portfolio — Complete Database Schema
--  Database : mylife_portfolio_db
--  Engine   : MySQL 8+
--  Charset  : utf8mb4
-- =============================================================

CREATE DATABASE IF NOT EXISTS mylife_portfolio_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE mylife_portfolio_db;

-- =============================================================
-- 1. USERS
-- =============================================================
CREATE TABLE IF NOT EXISTS users (
    user_id   BIGINT       NOT NULL AUTO_INCREMENT,
    username  VARCHAR(100) NOT NULL,
    email     VARCHAR(150) NOT NULL,
    password  VARCHAR(255) NOT NULL,

    CONSTRAINT pk_users        PRIMARY KEY (user_id),
    CONSTRAINT uq_users_uname  UNIQUE (username),
    CONSTRAINT uq_users_email  UNIQUE (email)
);

-- =============================================================
-- 2. PROFILES  (one per user — upsert pattern in the app)
-- =============================================================
CREATE TABLE IF NOT EXISTS profiles (
    profile_id    BIGINT        NOT NULL AUTO_INCREMENT,
    user_id       BIGINT,
    full_name     VARCHAR(200),
    gender        VARCHAR(50),
    date_of_birth VARCHAR(20),
    phone_number  VARCHAR(30),
    email         VARCHAR(150),
    address       VARCHAR(300),
    nationality   VARCHAR(100),
    biography     TEXT,
    profile_photo VARCHAR(300),

    CONSTRAINT pk_profiles PRIMARY KEY (profile_id),
    CONSTRAINT fk_profiles_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 3. EDUCATION
-- =============================================================
CREATE TABLE IF NOT EXISTS education (
    education_id  BIGINT       NOT NULL AUTO_INCREMENT,
    user_id       BIGINT       NOT NULL,
    institution   VARCHAR(150) NOT NULL,
    level         VARCHAR(100),
    program       VARCHAR(150),
    start_year    INT,
    end_year      INT,
    grade         VARCHAR(20),

    CONSTRAINT pk_education PRIMARY KEY (education_id),
    CONSTRAINT fk_education_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 4. WORK EXPERIENCE
-- =============================================================
CREATE TABLE IF NOT EXISTS work_experience (
    experience_id      BIGINT       NOT NULL AUTO_INCREMENT,
    user_id            BIGINT       NOT NULL,
    company            VARCHAR(150) NOT NULL,
    job_title          VARCHAR(150) NOT NULL,
    employment_type    VARCHAR(100),
    location           VARCHAR(150),
    start_date         DATE,
    end_date           DATE,
    currently_working  TINYINT(1)   DEFAULT 0,
    responsibilities   TEXT,

    CONSTRAINT pk_work_experience PRIMARY KEY (experience_id),
    CONSTRAINT fk_work_experience_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 5. SKILLS
-- =============================================================
CREATE TABLE IF NOT EXISTS skills (
    skill_id           BIGINT      NOT NULL AUTO_INCREMENT,
    user_id            BIGINT      NOT NULL,
    skill_name         VARCHAR(100) NOT NULL,
    category           VARCHAR(100),
    proficiency        VARCHAR(50),
    years_of_experience INT,

    CONSTRAINT pk_skills PRIMARY KEY (skill_id),
    CONSTRAINT fk_skills_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 6. PROJECTS
-- =============================================================
CREATE TABLE IF NOT EXISTS projects (
    project_id   BIGINT       NOT NULL AUTO_INCREMENT,
    user_id      BIGINT       NOT NULL,
    title        VARCHAR(200) NOT NULL,
    description  TEXT,
    technologies VARCHAR(200),
    project_url  VARCHAR(300),
    github_url   VARCHAR(300),
    start_date   DATE,
    end_date     DATE,
    status       VARCHAR(50),          -- ONGOING | COMPLETED | PAUSED

    CONSTRAINT pk_projects PRIMARY KEY (project_id),
    CONSTRAINT fk_projects_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 7. CERTIFICATES
-- =============================================================
CREATE TABLE IF NOT EXISTS certificates (
    certificate_id       BIGINT       NOT NULL AUTO_INCREMENT,
    user_id              BIGINT       NOT NULL,
    title                VARCHAR(200) NOT NULL,
    issuing_organization VARCHAR(150),
    issue_date           DATE,
    expiry_date          DATE,
    credential_id        VARCHAR(200),
    credential_url       VARCHAR(300),

    CONSTRAINT pk_certificates PRIMARY KEY (certificate_id),
    CONSTRAINT fk_certificates_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 8. TASKS
-- =============================================================
CREATE TABLE IF NOT EXISTS tasks (
    task_id     BIGINT        NOT NULL AUTO_INCREMENT,
    user_id     BIGINT,
    title       VARCHAR(255)  NOT NULL,
    description VARCHAR(1000),
    priority    VARCHAR(50),
    status      ENUM('PENDING','IN_PROGRESS','COMPLETED') DEFAULT 'PENDING',
    due_date    DATE,
    created_at  DATETIME,

    CONSTRAINT pk_tasks PRIMARY KEY (task_id),
    CONSTRAINT fk_tasks_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 9. INCOME
-- =============================================================
CREATE TABLE IF NOT EXISTS income (
    income_id     BIGINT         NOT NULL AUTO_INCREMENT,
    user_id       BIGINT,
    amount        DECIMAL(15, 2) NOT NULL,
    category      VARCHAR(100)   NOT NULL,
    source        VARCHAR(150)   NOT NULL,
    date_received DATE,
    notes         VARCHAR(1000),
    created_at    DATETIME,

    CONSTRAINT pk_income PRIMARY KEY (income_id),
    CONSTRAINT fk_income_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- 10. EXPENSES
-- =============================================================
CREATE TABLE IF NOT EXISTS expenses (
    expense_id     BIGINT         NOT NULL AUTO_INCREMENT,
    user_id        BIGINT         NOT NULL,
    amount         DECIMAL(15, 2) NOT NULL,
    category       VARCHAR(100)   NOT NULL,
    description    VARCHAR(255)   NOT NULL,
    payment_method VARCHAR(100)   NOT NULL,
    expense_date   DATE           NOT NULL,
    notes          VARCHAR(1000),
    created_at     DATETIME,

    CONSTRAINT pk_expenses PRIMARY KEY (expense_id),
    CONSTRAINT fk_expenses_user
        FOREIGN KEY (user_id) REFERENCES users (user_id)
        ON DELETE CASCADE
);

-- =============================================================
-- INDEXES  (speeds up the per-user queries the app runs most)
-- =============================================================
CREATE INDEX idx_profiles_user        ON profiles       (user_id);
CREATE INDEX idx_education_user       ON education      (user_id);
CREATE INDEX idx_work_exp_user        ON work_experience(user_id);
CREATE INDEX idx_skills_user          ON skills         (user_id);
CREATE INDEX idx_projects_user        ON projects       (user_id);
CREATE INDEX idx_projects_user_status ON projects       (user_id, status);
CREATE INDEX idx_certificates_user    ON certificates   (user_id);
CREATE INDEX idx_tasks_user           ON tasks          (user_id);
CREATE INDEX idx_tasks_user_status    ON tasks          (user_id, status);
CREATE INDEX idx_income_user          ON income         (user_id);
CREATE INDEX idx_income_date          ON income         (user_id, date_received);
CREATE INDEX idx_expenses_user        ON expenses       (user_id);
CREATE INDEX idx_expenses_date        ON expenses       (user_id, expense_date);

-- =============================================================
-- SAMPLE / SEED DATA  (optional — remove before production)
-- =============================================================

-- Demo user  (password = "password123"  BCrypt-hashed)
INSERT INTO users (username, email, password) VALUES
('demo', 'demo@example.com',
 '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lsqy');

-- Profile
INSERT INTO profiles (user_id, full_name, gender, date_of_birth, phone_number,
                      email, address, nationality, biography)
VALUES (1, 'Demo User', 'Male', '1995-06-15', '+255712000000',
        'demo@example.com', 'Dar es Salaam, Tanzania', 'Tanzanian',
        'A passionate software developer with experience in Java and Spring Boot.');

-- Education
INSERT INTO education (user_id, institution, level, program, start_year, end_year, grade)
VALUES
(1, 'University of Dar es Salaam', 'Bachelor', 'Computer Science', 2014, 2018, 'Second Class Upper'),
(1, 'Institute of Finance Management', 'Diploma', 'Information Technology', 2012, 2014, 'Distinction');

-- Work Experience
INSERT INTO work_experience (user_id, company, job_title, employment_type, location,
                             start_date, end_date, currently_working, responsibilities)
VALUES
(1, 'TechCorp Tanzania', 'Junior Developer', 'Full-Time', 'Dar es Salaam',
 '2018-07-01', '2021-03-31', 0,
 'Developed REST APIs using Spring Boot. Maintained MySQL databases. Collaborated in Agile sprints.'),
(1, 'FreelanceDev', 'Full-Stack Developer', 'Freelance', 'Remote',
 '2021-04-01', NULL, 1,
 'Build web applications for clients across East Africa using Java, Spring Boot, and React.');

-- Skills
INSERT INTO skills (user_id, skill_name, category, proficiency, years_of_experience)
VALUES
(1, 'Java',         'Backend',  'Advanced',      5),
(1, 'Spring Boot',  'Backend',  'Advanced',      4),
(1, 'MySQL',        'Database', 'Intermediate',  4),
(1, 'React',        'Frontend', 'Intermediate',  2),
(1, 'Docker',       'DevOps',   'Beginner',      1);

-- Projects
INSERT INTO projects (user_id, title, description, technologies, project_url, github_url,
                      start_date, end_date, status)
VALUES
(1, 'MyLife Portfolio API',
 'Personal life management REST API built with Spring Boot.',
 'Java, Spring Boot, MySQL, JWT',
 NULL, 'https://github.com/demo/mylife-portfolio',
 '2026-06-01', NULL, 'ONGOING'),
(1, 'E-Commerce Platform',
 'Full-stack e-commerce site for a local business.',
 'Java, Spring Boot, React, MySQL',
 'https://shop.example.com', 'https://github.com/demo/eshop',
 '2025-01-15', '2025-08-30', 'COMPLETED');

-- Certificates
INSERT INTO certificates (user_id, title, issuing_organization, issue_date, expiry_date,
                          credential_id, credential_url)
VALUES
(1, 'Oracle Certified Associate Java SE 8',
 'Oracle', '2020-03-10', NULL, 'OCA-12345',
 'https://certview.oracle.com/OCA-12345'),
(1, 'AWS Cloud Practitioner',
 'Amazon Web Services', '2023-09-01', '2026-09-01', 'AWS-CP-67890',
 'https://aws.amazon.com/verify/AWS-CP-67890');

-- Tasks
INSERT INTO tasks (user_id, title, description, priority, status, due_date, created_at)
VALUES
(1, 'Write unit tests',      'Cover service layer with JUnit 5',  'HIGH',   'PENDING',      '2026-07-15', NOW()),
(1, 'Add Swagger docs',      'Document all REST endpoints',        'MEDIUM', 'IN_PROGRESS',  '2026-07-10', NOW()),
(1, 'Deploy to Railway',     'Push the Spring Boot app to cloud',  'HIGH',   'PENDING',      '2026-07-20', NOW()),
(1, 'Code review session',   'Review PR from colleague',           'LOW',    'COMPLETED',    '2026-06-28', NOW());

-- Income
INSERT INTO income (user_id, amount, category, source, date_received, notes, created_at)
VALUES
(1, 1500000.00, 'Salary',    'TechCorp Tanzania',  '2026-06-30', 'Monthly salary June 2026', NOW()),
(1,  500000.00, 'Freelance', 'Client A — website', '2026-06-20', 'Payment for landing page', NOW()),
(1,  200000.00, 'Freelance', 'Client B — API fix', '2026-06-10', 'Bug fix contract',         NOW());

-- Expenses
INSERT INTO expenses (user_id, amount, category, description, payment_method,
                      expense_date, notes, created_at)
VALUES
(1,  300000.00, 'Rent',          'Monthly house rent',         'Bank Transfer', '2026-06-01', NULL,                 NOW()),
(1,   80000.00, 'Food',          'Groceries for the month',    'Cash',          '2026-06-05', NULL,                 NOW()),
(1,   50000.00, 'Transport',     'Daladala and ride-hailing',  'Mobile Money',  '2026-06-15', NULL,                 NOW()),
(1,   30000.00, 'Internet',      'Monthly data bundle',        'Mobile Money',  '2026-06-02', 'Vodacom bundle',     NOW()),
(1,   20000.00, 'Entertainment', 'Netflix subscription',       'Card',          '2026-06-03', 'Annual plan promo',  NOW());
