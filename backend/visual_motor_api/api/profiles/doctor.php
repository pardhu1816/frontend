<?php
// ...
include_once '../config/db.php';
include_once '../utils/functions.php';

$method = $_SERVER['REQUEST_METHOD'];
$userId = $_GET['user_id'] ?? null;

if ($method === 'GET') {
    if (!$userId) {
        sendResponse(false, 'User ID is required', null, 400);
    }
    
    $stmt = $conn->prepare("SELECT * FROM doctor_profiles WHERE user_id = ?");
    $stmt->execute([$userId]);
    $profile = $stmt->fetch(PDO::FETCH_ASSOC);
    
    if ($profile) {
        sendResponse(true, 'Profile found', $profile);
    } else {
        sendResponse(false, 'Profile not found', null, 404);
    }

} elseif ($method === 'POST' || $method === 'PUT') {
    $data = getJsonInput();
    $userId = $data['user_id'] ?? $userId; 
    
    if (!$userId) {
        sendResponse(false, 'User ID is required', null, 400);
    }
    
    $specialization = $data['specialization'] ?? null;
    $hospital = $data['hospital_affiliation'] ?? null;
    $licenseNumber = $data['license_number'] ?? null;
    $years = $data['years_of_experience'] ?? 0;
    
    // Check if profile exists
    $check = $conn->prepare("SELECT id FROM doctor_profiles WHERE user_id = ?");
    $check->execute([$userId]);
    
    if ($check->rowCount() > 0) {
        // Update
        $sql = "UPDATE doctor_profiles SET specialization = ?, hospital_affiliation = ?, license_number = ?, years_of_experience = ? WHERE user_id = ?";
        $stmt = $conn->prepare($sql);
        if ($stmt->execute([$specialization, $hospital, $licenseNumber, $years, $userId])) {
             // Return updated
            $stmt = $conn->prepare("SELECT * FROM doctor_profiles WHERE user_id = ?");
            $stmt->execute([$userId]);
            $updated = $stmt->fetch(PDO::FETCH_ASSOC);
            sendResponse(true, 'Profile updated successfully', $updated);
        } else {
            sendResponse(false, 'Update failed', null, 500);
        }
    } else {
        // Create
        $sql = "INSERT INTO doctor_profiles (user_id, specialization, hospital_affiliation, license_number, years_of_experience) VALUES (?, ?, ?, ?, ?)";
        $stmt = $conn->prepare($sql);
        if ($stmt->execute([$userId, $specialization, $hospital, $licenseNumber, $years])) {
             $id = $conn->lastInsertId();
             $stmt = $conn->prepare("SELECT * FROM doctor_profiles WHERE id = ?");
             $stmt->execute([$id]);
             $new = $stmt->fetch(PDO::FETCH_ASSOC);
            sendResponse(true, 'Profile created successfully', $new);
        } else {
            sendResponse(false, 'Creation failed', null, 500);
        }
    }

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
