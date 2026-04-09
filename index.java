<?php
session_start();

// Redirect based on login status
if (isset($_SESSION['user_id'])) {
    header("Location: timeline.php");
} else {
    header("Location: login.php");
}
exit;
?>