<?php
// header.php – Common header for logged-in pages
session_start();

// Check if user is logged in (for pages that require login)
// Uncomment the line below if the header is used only on protected pages
// if (!isset($_SESSION['user_id'])) {
//     header("Location: login.php");
//     exit;
// }

// Include database connection
require_once 'config/database.php';

// Optionally define a page title that can be set before including header
if (!isset($page_title)) {
    $page_title = 'Social Media';
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo htmlspecialchars($page_title); ?></title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<?php
// Include navigation bar only if user is logged in
if (isset($_SESSION['user_id'])) {
    include 'includes/navbar.php';
}
?>