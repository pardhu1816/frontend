<?php
/**
 * User Registration Endpoint
 */
include_once '../config/db.php';
include_once '../utils/functions.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    sendResponse(false, 'Method Not Allowed', null, 405);
}

$data = getJsonInput();

$email = $data['email'] ?? '';
$password = $data['password'] ?? '';
$fullName = $data['full_name'] ?? '';
$phoneNumber = $data['phone_number'] ?? '';
$role = $data['role'] ?? 'patient';

if (empty($email) || empty($password)) {
    sendResponse(false, 'Email and password are required', null, 400);
}

// Check if user exists
$stmt = $conn->prepare("SELECT id FROM users WHERE email = ?");
$stmt->execute([$email]);

if ($stmt->rowCount() > 0) {
    sendResponse(false, 'Email already registered', null, 409);
}

// Hash password
$password_hash = password_hash($password, PASSWORD_DEFAULT);
$createdAt = time() * 1000;

try {
    $conn->beginTransaction();

    // Insert user into users table with all details
    $stmt = $conn->prepare("INSERT INTO users (email, password_hash, fullName, phoneNumber, role, createdAt) VALUES (?, ?, ?, ?, ?, ?)");
    if ($stmt->execute([$email, $password_hash, $fullName, $phoneNumber, $role, $createdAt])) {
        $userId = $conn->lastInsertId();
        
        // Create corresponding profile entry
        if ($role === 'patient') {
            $stmtProfile = $conn->prepare("INSERT INTO patient_profiles (user_id) VALUES (?)");
            $stmtProfile->execute([$userId]);
        } else {
            $stmtProfile = $conn->prepare("INSERT INTO doctor_profiles (user_id) VALUES (?)");
            $stmtProfile->execute([$userId]);
        }
        
        $conn->commit();

        $token = generateToken($userId, $role);
        
        sendResponse(true, 'User registered successfully', [
            'id' => (int)$userId,
            'email' => $email,
            'role' => $role,
            'token' => $token
        ], 201);
    } else {
        $conn->rollBack();
        sendResponse(false, 'Failed to create user', null, 500);
    }
} catch (Exception $e) {
    if ($conn->inTransaction()) {
        $conn->rollBack();
    }
    sendResponse(false, 'Database error: ' . $e->getMessage(), null, 500);
}
?>
