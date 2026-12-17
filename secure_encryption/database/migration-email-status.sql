-- MySQL 5.0 compatible migration for access-key email delivery status.
-- Run only on databases created with the older schema.

ALTER TABLE access_keys
  ADD COLUMN email_sent TINYINT(1) NOT NULL DEFAULT 0;

ALTER TABLE access_keys
  ADD COLUMN email_sent_at TIMESTAMP NULL;

-- Optional for new deployments; skip if duplicate request_id rows exist:
-- ALTER TABLE access_keys ADD UNIQUE INDEX uk_access_keys_request (request_id);