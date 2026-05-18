CREATE TABLE mock_tests (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(), user_id UUID NOT NULL REFERENCES users(id), company VARCHAR(50), total_questions INT NOT NULL,
  duration_minutes INT NOT NULL, negative_marking DECIMAL(3,2) DEFAULT 0.25, status VARCHAR(20) DEFAULT 'PENDING', score DECIMAL(6,2),
  max_score DECIMAL(6,2), percentile DECIMAL(5,2), started_at TIMESTAMPTZ, completed_at TIMESTAMPTZ, created_at TIMESTAMPTZ DEFAULT NOW());
CREATE TABLE user_analytics (
  user_id UUID PRIMARY KEY REFERENCES users(id), topic_accuracy JSONB, subtopic_accuracy JSONB, weak_topics TEXT[], avg_time_per_question DECIMAL(6,2),
  total_questions_attempted INT DEFAULT 0, overall_accuracy DECIMAL(5,2), readiness_score DECIMAL(5,2), last_updated TIMESTAMPTZ DEFAULT NOW());
CREATE TABLE leaderboard_entries (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(), user_id UUID NOT NULL REFERENCES users(id), period VARCHAR(20) NOT NULL, score DECIMAL(8,2) NOT NULL,
  rank INT, computed_at TIMESTAMPTZ DEFAULT NOW());
CREATE TABLE pyq_contributions (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(), submitted_by UUID REFERENCES users(id), question_id UUID REFERENCES questions(id), raw_text TEXT NOT NULL,
  company VARCHAR(50), year INT, status VARCHAR(20) DEFAULT 'PENDING', reviewed_by UUID REFERENCES users(id), submitted_at TIMESTAMPTZ DEFAULT NOW());