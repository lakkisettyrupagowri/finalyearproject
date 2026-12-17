# Route Mapping (Legacy Servlets -> Spring MVC)

The migrated application retains the legacy servlet-style paths for direct compatibility
with the existing JSP forms, while the service layer has been refactored.

| Legacy Servlet URL | HTTP | New Spring handler | Controller | Required role |
|---|---|---|---|---|
| `/AdminLoginServlet` | POST | same path | AuthController.adminLogin | ADMIN (hardcoded) |
| `/AnalystLoginServlet` | POST | same path | AuthController.analystLogin | ANALYST (hardcoded) |
| `/OwnerLoginServlet` | POST | same path | AuthController.ownerLogin | OWNER (DB) |
| `/RequestUserLoginServlet` | POST | same path | AuthController.requestUserLogin | REQUEST_USER (DB) |
| `/OwnerRegisterServlet` | POST | same path | AuthController.ownerRegister | public |
| `/UserRegisterServlet` | POST | same path | AuthController.userRegister | public |
| `/UploadImageServlet` | POST (multipart) | same path | ImageController.upload | OWNER |
| `/EncryptImageServlet` | GET | same path | ImageController.encrypt | OWNER (owner check) |
| `/ViewImageServlet` | GET | same path | ImageController.view | see note |
| `/DownloadEncryptedServlet` | GET | same path | ImageController.downloadEncrypted | session recorded |
| `/DownloadOriginalServlet` | GET | same path | ImageController.downloadOriginal | see note |
| `/DecryptionDownloadServlet` | GET | same path | ImageController.decryptionDownload | REQUEST_USER session |
| `/ApproveRequestServlet` | POST | `/ApproveRequestServlet` | RequestController | OWNER |
| `/GenerateAccessKeyServlet` | POST | `/GenerateAccessKeyServlet` | RequestController | OWNER |
| `/SendRequestServlet` | POST | `/SendRequestServlet` | RequestController | REQUEST_USER |
| `/ValidateAccessKeyServlet` | POST | `/ValidateAccessKeyServlet` | RequestController | REQUEST_USER |
| `/ApproveUserServlet` | POST | `/ApproveUserServlet` | UserAdminController | ADMIN |
| `/BlockUserServlet` | POST | `/BlockUserServlet` | UserAdminController | ADMIN |
| `/GenerateSecurityReportServlet` | GET/POST | `/GenerateSecurityReportServlet` | ReportController | OWNER / ANALYST |

Note: View/download original endpoints currently perform entity existence checks; backend
authorization against the logged-in principal should be tightened for production use.