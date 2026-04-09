<?php
// includes/navbar.php
// Only include if user is logged in
if (!isset($_SESSION['user_id'])) {
    header("Location: login.php");
    exit;
}
?>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
<nav class="navbar">
    <div class="nav-container">
        <a href="timeline.php" class="nav-brand">
            <i class="fas fa-globe"></i> SocialHub
        </a>
        <div class="nav-links">
            <a href="timeline.php" class="nav-item">
                <i class="fas fa-home"></i> Home
            </a>
            <a href="profile.php" class="nav-item">
                <i class="fas fa-user-circle"></i> Profile
            </a>
            <a href="logout.php" class="nav-item">
                <i class="fas fa-sign-out-alt"></i> Logout
            </a>
        </div>
    </div>
</nav>