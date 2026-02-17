<?php
// ...
include_once '../config/db.php';
include_once '../utils/functions.php';

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'GET') {
    // List all patients
    // In a real app we might filter by doctor_id if assignments exist
    
    $sql = "SELECT u.id as user_id, u.email, p.full_name, p.age, p.gender, p.medical_history 
            FROM users u 
            JOIN patient_profiles p ON u.id = p.user_id 
            WHERE u.role = 'patient'";
            
    $stmt = $conn->prepare($sql);
    $stmt->execute();
    $patients = $stmt->fetchAll(PDO::FETCH_ASSOC);
    
    sendResponse(true, 'Patients list retrieved', $patients);

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
