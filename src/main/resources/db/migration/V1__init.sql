CREATE TABLE pull_request
(
    id UUID PRIMARY KEY,

    github_pr_id BIGINT,

    repository_name VARCHAR(255),

    event_type VARCHAR(100),

    payload TEXT,

    created_at TIMESTAMP DEFAULT NOW()
);