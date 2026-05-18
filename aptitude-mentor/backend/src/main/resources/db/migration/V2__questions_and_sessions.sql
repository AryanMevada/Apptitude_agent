CREATE TABLE questions (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(), text TEXT NOT NULL, options JSONB NOT NULL, correct_index INT NOT NULL,
  topic VARCHAR(50) NOT NULL, subtopic VARCHAR(100), difficulty VARCHAR(10) NOT NULL, type VARCHAR(20) NOT NULL, company VARCHAR(50), approximate_year INT,
  explanation TEXT NOT NULL, source VARCHAR(50) DEFAULT 'AI', tags TEXT[], is_verified BOOLEAN DEFAULT FALSE, times_attempted INT DEFAULT 0, times_correct INT DEFAULT 0,
  created_by UUID REFERENCES users(id), created_at TIMESTAMPTZ DEFAULT NOW());
CREATE TABLE user_sessions (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(), user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE, session_type VARCHAR(20) NOT NULL,
  company_filter VARCHAR(50), topic_filter VARCHAR(50), difficulty_filter VARCHAR(10), started_at TIMESTAMPTZ DEFAULT NOW(), completed_at TIMESTAMPTZ,
  total_questions INT DEFAULT 0, correct_count INT DEFAULT 0, score DECIMAL(5,2), time_taken_seconds INT);
CREATE TABLE question_attempts (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(), session_id UUID NOT NULL REFERENCES user_sessions(id) ON DELETE CASCADE,
  user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE, question_id UUID NOT NULL REFERENCES questions(id), selected_index INT,
  is_correct BOOLEAN, time_taken_seconds INT, attempted_at TIMESTAMPTZ DEFAULT NOW());