-- Users Table: To store user information
CREATE TABLE gep_users (
    user_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    username VARCHAR(100) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    mobile VARCHAR(10) UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(12) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- Create an index on email & mobile for faster searches
CREATE INDEX idx_user_email ON gep_users(email);
CREATE INDEX idx_user_mobile ON gep_users(mobile);
CREATE INDEX idx_user_username ON gep_users(username);

-- Contests Table: To store contest details
CREATE TABLE gep_contests (
    contest_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    contest_name VARCHAR(255),
    contest_start_date TIMESTAMP WITH TIME ZONE NOT NULL,
    contest_end_date TIMESTAMP NOT NULL,
    contest_duration INT NOT NULL  -- in minutes
);

-- Contests Table: To store user contest start detail
CREATE TABLE gep_user_contests (
    user_id BIGINT NOT NULL,
    contest_id BIGINT NOT NULL,
    started_at TIMESTAMP NOT NULL,
    PRIMARY KEY (user_id, contest_id)
);

-- Questions Table: To store questions for each category
CREATE TABLE gep_questions (
    question_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    image_blob bytea,
    category VARCHAR(100), -- GENERAL_APTITUDE, LOGICAL_REASONING, GENERAL_AWARENESS, ENGLISH, MISC
    question_text TEXT UNIQUE NOT NULL,
    option_a TEXT NOT NULL,
    option_b TEXT NOT NULL,
    option_c TEXT NOT NULL,
    option_d TEXT NOT NULL,
    correct_option CHAR(1) NOT NULL CHECK (correct_option IN ('A', 'B', 'C', 'D'))
);

CREATE INDEX idx_question_category ON gep_questions(category);

-- Contest Questions Table: To associate questions with a weekly contest
CREATE TABLE gep_contest_questions (
    contest_question_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    question_sequence INT NOT NULL,
    contest_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL
);

CREATE INDEX idx_gcq_contest_id ON gep_contest_questions(contest_id);

-- User Submissions Table: To store user responses for a contest
CREATE TABLE gep_solved_questions (
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    contest_id BIGINT,
    selected_option CHAR(1),
    is_correct BOOLEAN,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, question_id)
);

CREATE INDEX idx_gsq_contest_id ON gep_solved_questions(contest_id);

-- Results Table: To store contest results
CREATE TABLE gep_user_submissions (
    submission_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    user_id BIGINT,
    contest_id BIGINT,
    total_correct INT NOT NULL,
    total_incorrect INT NOT NULL,
    score DECIMAL NOT NULL,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_gus_user_id ON gep_user_submissions(user_id);
CREATE INDEX idx_gus_contest_id ON gep_user_submissions(contest_id);
