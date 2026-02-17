<?php
/**
 * Reset Password Endpoint
 */
include_once '../config/db.php';
include_once '../utils/functions.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    sendResponse(false, 'Method Not Allowed', null, 405);
}

$data = getJsonInput();
$email = $data['email'] ?? '';
// Matches the @SerializedName("new_password") in Android ApiModels.kt
$newPassword = $data['new_password'] ?? '';

if (empty($email) || empty($newPassword)) {
    sendResponse(false, 'Email and new password are required', null, 400);
}

try {
    // Check if user exists
    $stmt = $conn->prepare("SELECT id FROM users WHERE email = ?");
    $stmt->execute([$email]);

    if ($stmt->rowCount() == 0) {
        sendResponse(false, 'User not found', null, 404);
    }

    $password_hash = password_hash($newPassword, PASSWORD_DEFAULT);

    $updateStmt = $conn->prepare("UPDATE users SET password_hash = ? WHERE email = ?");
    if ($updateStmt->execute([$password_hash, $email])) {
        sendResponse(true, 'Password updated successfully');
    } else {
        sendResponse(false, 'Failed to update password', null, 500);
    }
} catch (PDOException $e) {
    sendResponse(false, 'Database error: ' . $e->getMessage(), null, 500);
}
?>
