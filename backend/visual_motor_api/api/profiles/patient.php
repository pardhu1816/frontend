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
    
    $stmt = $conn->prepare("SELECT * FROM patient_profiles WHERE user_id = ?");
    $stmt->execute([$userId]);
    $profile = $stmt->fetch(PDO::FETCH_ASSOC);
    
    if ($profile) {
        // Decode JSON fields
        $profile['medical_conditions'] = json_decode($profile['medical_conditions'] ?? '[]', true);
        $profile['therapy_goals'] = json_decode($profile['therapy_goals'] ?? '[]', true);
        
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
    
    $full_name = null; // Usually comes from Users table logic but can be here too? 
                       // Check if Register request saves full_name to Profile or User. 
                       // For now, let's allow updating it if passed.
    
    $age = $data['age'] ?? null;
    $gender = $data['gender'] ?? null;
    $medicalConditions = isset($data['medical_conditions']) ? json_encode($data['medical_conditions']) : '[]';
    $therapyGoals = isset($data['therapy_goals']) ? json_encode($data['therapy_goals']) : '[]';
    
    // Check if profile exists
    $check = $conn->prepare("SELECT id FROM patient_profiles WHERE user_id = ?");
    $check->execute([$userId]);
    
    if ($check->rowCount() > 0) {
        // Update
        $sql = "UPDATE patient_profiles SET age = ?, gender = ?, medical_conditions = ?, therapy_goals = ? WHERE user_id = ?";
        $stmt = $conn->prepare($sql);
        if ($stmt->execute([$age, $gender, $medicalConditions, $therapyGoals, $userId])) {
            
            // Return the updated profile
            $stmt = $conn->prepare("SELECT * FROM patient_profiles WHERE user_id = ?");
            $stmt->execute([$userId]);
            $updatedProfile = $stmt->fetch(PDO::FETCH_ASSOC);
            $updatedProfile['medical_conditions'] = json_decode($updatedProfile['medical_conditions'], true);
            $updatedProfile['therapy_goals'] = json_decode($updatedProfile['therapy_goals'], true);
            
            sendResponse(true, 'Profile updated successfully', $updatedProfile);
        } else {
            sendResponse(false, 'Update failed', null, 500);
        }
    } else {
        // Create
        $sql = "INSERT INTO patient_profiles (user_id, age, gender, medical_conditions, therapy_goals) VALUES (?, ?, ?, ?, ?)";
        $stmt = $conn->prepare($sql);
        if ($stmt->execute([$userId, $age, $gender, $medicalConditions, $therapyGoals])) {
             $id = $conn->lastInsertId();
             // Fetch structure matching API model
             $stmt = $conn->prepare("SELECT * FROM patient_profiles WHERE id = ?");
             $stmt->execute([$id]);
             $newProfile = $stmt->fetch(PDO::FETCH_ASSOC);
             $newProfile['medical_conditions'] = json_decode($newProfile['medical_conditions'], true);
             $newProfile['therapy_goals'] = json_decode($newProfile['therapy_goals'], true);

            sendResponse(true, 'Profile created successfully', $newProfile);
        } else {
            sendResponse(false, 'Creation failed', null, 500);
        }
    }

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
