CREATE TABLE IF NOT EXISTS user_account (
  id TEXT PRIMARY KEY,
  username TEXT NOT NULL,
  real_name TEXT,
  role_code TEXT,
  org_id TEXT
);

CREATE TABLE IF NOT EXISTS ai_session (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL,
  scene TEXT NOT NULL,
  question TEXT NOT NULL,
  answer TEXT NOT NULL,
  sources TEXT,
  created_at TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS learning_progress (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL,
  course_id TEXT NOT NULL,
  chapter_id TEXT,
  progress_percent INTEGER NOT NULL,
  learned_seconds INTEGER NOT NULL,
  version INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS points_ledger (
  id TEXT PRIMARY KEY,
  user_id TEXT NOT NULL,
  biz_id TEXT NOT NULL,
  idempotency_key TEXT NOT NULL UNIQUE,
  change_value INTEGER NOT NULL,
  created_at TEXT NOT NULL
);
