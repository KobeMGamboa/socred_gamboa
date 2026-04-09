<?php
session_start();

// Destroy all session data [citation:2]
session_unset();
session_destroy();

// Redirect to login page
header("Location: login.php");
exit;
?>