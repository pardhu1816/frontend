<?php
// ...
include_once '../config/db.php';
include_once '../utils/functions.php';

$method = $_SERVER['REQUEST_METHOD'];
$patientId = $_GET['patient_id'] ?? null;

if ($method === 'GET') {
    if (!$patientId) {
        sendResponse(false, 'Patient ID is required', null, 400);
    }
    
    // Join with doctor info to show who wrote the note
    $sql = "SELECT dn.*, dp.full_name as doctor_name 
            FROM doctor_notes dn 
            LEFT JOIN doctor_profiles dp ON dn.doctor_id = dp.user_id 
            WHERE dn.patient_id = ? 
            ORDER BY dn.created_at DESC";
            
    $stmt = $conn->prepare($sql);
    $stmt->execute([$patientId]);
    $notes = $stmt->fetchAll(PDO::FETCH_ASSOC);
    
    sendResponse(true, 'Notes retrieved', $notes);

} elseif ($method === 'POST') {
    $data = getJsonInput();
    
    $patientId = $data['patient_id'] ?? null;
    $doctorId = $data['doctor_id'] ?? null;
    $content = $data['note_content'] ?? null;
    
    if (!$patientId || !$doctorId || !$content) {
        sendResponse(false, 'Patient ID, Doctor ID, and Content are required', null, 400);
    }
    
    $stmt = $conn->prepare("INSERT INTO doctor_notes (patient_id, doctor_id, note_content) VALUES (?, ?, ?)");
    if ($stmt->execute([$patientId, $doctorId, $content])) {
        sendResponse(true, 'Note added', ['id' => $conn->lastInsertId()], 201);
    } else {
        sendResponse(false, 'Failed to add note', null, 500);
    }

} else {
    sendResponse(false, 'Method Not Allowed', null, 405);
}
?>
