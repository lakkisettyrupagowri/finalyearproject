PASSWORD STORAGE NOTE
=====================

This build stores newly registered OWNER and REQUEST_USER passwords exactly as entered in users.password. Login compares the entered password directly with the database value.

The existing users.password column is VARCHAR(255), which is sufficient for ordinary plain-text passwords. No schema change is required.

IMPORTANT FOR EXISTING ACCOUNTS:
If an account was created by a previous BCrypt build, its database value begins with a BCrypt marker such as $2a$, $2b$, or $2y$. BCrypt hashes cannot be reversed to recover the original password. Set a new password manually for those accounts before logging in, for example:

UPDATE users SET password = 'NewPassword123' WHERE username = 'your_username';

Replace the example username and password with the intended account values. Do not run the example unchanged.

SECURITY WARNING: Plain-text password storage is unsafe. Use only where explicitly required for a controlled academic demonstration, never for production or internet-facing deployment.
