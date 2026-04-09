<?php
// config/database.php
// Database configuration for XAMPP [citation:2][citation:3]
$host = 'localhost';
$user = 'root';
$password = '';
$database = 'socmed_db';

// Create connection with error reporting [citation:6]
$conn = new mysqli($host, $user, $password, $database);

// Check connection
if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

// Set charset for proper encoding
$conn->set_charset("utf8");
?>