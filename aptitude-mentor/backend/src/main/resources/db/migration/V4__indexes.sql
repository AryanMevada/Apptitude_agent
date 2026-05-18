CREATE INDEX idx_questions_topic ON questions(topic);
CREATE INDEX idx_questions_company ON questions(company);
CREATE INDEX idx_questions_difficulty ON questions(difficulty);
CREATE INDEX idx_questions_type ON questions(type);
CREATE INDEX idx_attempts_user ON question_attempts(user_id);
CREATE INDEX idx_attempts_session ON question_attempts(session_id);
CREATE INDEX idx_sessions_user ON user_sessions(user_id);