package uz.pdp.hospitaldemoproject.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.hospitaldemoproject.dto.request.PatientHistoryRequest;
import uz.pdp.hospitaldemoproject.dto.response.PatientHistoryResponse;
import uz.pdp.hospitaldemoproject.serviceImpl.PatientHistoryService;

import java.util.List;

@RestController
@RequestMapping("/api/patient-history")
@RequiredArgsConstructor
public class PatientHistoryController {
    private final PatientHistoryService patientHistoryService;



    @PostMapping(value = "create")
    public ResponseEntity<PatientHistoryResponse> createPatient(@RequestBody PatientHistoryRequest patientDto) {
        return ResponseEntity.ok(patientHistoryService.createPatientHistory(patientDto));
    }


    @GetMapping(value = "/list")
    public ResponseEntity<List<PatientHistoryResponse>> getAllPatients() {
        return ResponseEntity.ok(patientHistoryService.listAllPatientHistory());
    }

    @GetMapping(value = "get-by-id/{id}")
    public ResponseEntity<PatientHistoryResponse> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientHistoryService.getPatientHistoryById(id));
    }


    @PutMapping(value = "update")
    public ResponseEntity<PatientHistoryResponse> updatePatient(@RequestBody PatientHistoryRequest patientDto) {
        return ResponseEntity.ok(patientHistoryService.updatePatientHistory(patientDto));
    }


    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Long id) {
        return ResponseEntity.ok(patientHistoryService.delete(id));
    }

    @GetMapping(value = "get-by-patient-id/{id}")
    public ResponseEntity<List<PatientHistoryResponse>> getByPatientId(@PathVariable Long id) {
        return ResponseEntity.ok(patientHistoryService.getPatientHistoryByPatientId(id));
    }
}
