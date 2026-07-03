CREATE TABLE IF NOT EXISTS schema_version (
                                              id BIGSERIAL PRIMARY KEY,
                                              version VARCHAR(50) NOT NULL
    );

INSERT INTO schema_version(version) VALUES ('baseline');