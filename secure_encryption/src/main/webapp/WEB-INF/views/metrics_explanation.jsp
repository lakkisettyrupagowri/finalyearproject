<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Metrics Explanation</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<link rel="stylesheet"
href="css/style.css">

<style>

body{

background:
linear-gradient(
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_analyst_bg.png");

}

.metric-box{

background:
rgba(255,255,255,0.95);

padding:20px;

border-radius:15px;

margin-bottom:20px;

box-shadow:
0px 5px 20px rgba(0,0,0,0.3);
}

.metric-title{

color:#0d6efd;

font-weight:bold;
}

</style>

</head>

<body>

<nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand" href="#">

<i class="fas fa-user-secret"></i>

Security Analyst

</a>

<div class="collapse navbar-collapse">

<ul class="navbar-nav ms-auto">

<li class="nav-item">
<a class="nav-link" href="index">
Home
</a>
</li>

<li class="nav-item">
<a class="nav-link"
href="analyst_dashboard">
Dashboard
</a>
</li>

<li class="nav-item dropdown">

<a class="nav-link dropdown-toggle"
href="#"
role="button"
data-bs-toggle="dropdown">

Reports

</a>

<ul class="dropdown-menu">

<li><a class="dropdown-item" href="entropy_report">Entropy</a></li>

<li><a class="dropdown-item" href="npcr_report">NPCR</a></li>

<li><a class="dropdown-item" href="uaci_reports">UACI</a></li>

<li><a class="dropdown-item" href="mse_reports">MSE</a></li>

<li><a class="dropdown-item" href="psnr_report">PSNR</a></li>

<li><a class="dropdown-item" href="correlation_report">Correlation</a></li>

<li><a class="dropdown-item" href="execution_time_report">Execution Time</a></li>

</ul>

</li>

<li class="nav-item">

<a class="nav-link"
href="GenerateSecurityReportServlet">

PDF Report

</a>

</li>

<li class="nav-item">

<a class="btn btn-danger ms-2"
href="analyst_login">

Logout

</a>

</li>

</ul>

</div>

</div>

</nav>

<div class="container content">

<h2 class="page-title">

Security Metrics Explanation

</h2>

<div class="metric-box">

<h4 class="metric-title">

Entropy

</h4>

<p>

Entropy measures randomness in the encrypted image.

Formula:

Entropy = -Σ P(i) log₂ P(i)

Ideal value is close to 8.

Higher entropy indicates stronger encryption and better resistance against statistical attacks.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

NPCR (Number of Pixel Change Rate)

</h4>

<p>

NPCR measures the percentage of pixels changed after encryption.

Formula:

(Number of Changed Pixels / Total Pixels) × 100

Ideal value is greater than 99%.

Higher NPCR values indicate strong resistance against differential attacks.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

UACI (Unified Average Changing Intensity)

</h4>

<p>

UACI measures the average intensity difference between original and encrypted images.

Ideal value is approximately 33%.

Higher UACI values indicate stronger encryption quality.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

MSE (Mean Square Error)

</h4>

<p>

MSE measures the average squared difference between original and encrypted images.

Higher values indicate significant visual distortion introduced by encryption.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

PSNR (Peak Signal to Noise Ratio)

</h4>

<p>

Formula:

PSNR = 10 × log₁₀(255² / MSE)

PSNR measures similarity between images.

It helps evaluate image reconstruction quality after decryption.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

Correlation Coefficient

</h4>

<p>

Correlation measures the relationship between adjacent pixels.

Horizontal Correlation

Vertical Correlation

Diagonal Correlation

For secure encryption these values should be close to zero.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

Encryption Time

</h4>

<p>

Encryption Time represents the total time required to encrypt an image.

Lower values indicate better performance and faster execution.

</p>

</div>

<div class="metric-box">

<h4 class="metric-title">

Decryption Time

</h4>

<p>

Decryption Time represents the total time required to recover the original image.

Lower values indicate efficient decryption performance.

</p>

</div>

</div>

<div class="footer">

© 2026 Secure Image Encryption and Sharing System

<br>

Hybrid Fibonacci - Tribonacci - SVD Encryption Technique

</div>

<script src=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
