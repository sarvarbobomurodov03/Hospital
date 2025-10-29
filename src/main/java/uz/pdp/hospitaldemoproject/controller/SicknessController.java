package uz.pdp.hospitaldemoproject.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.hospitaldemoproject.dto.request.PatientHistoryRequest;
import uz.pdp.hospitaldemoproject.dto.request.SicknessRequest;
import uz.pdp.hospitaldemoproject.dto.response.PatientHistoryResponse;
import uz.pdp.hospitaldemoproject.dto.response.SicknessResponse;
import uz.pdp.hospitaldemoproject.serviceImpl.SicknessService;

import java.util.List;

@RestController
@RequestMapping("/api/sickness")
@RequiredArgsConstructor
public class SicknessController {
    private final SicknessService sicknessService;



    @PostMapping(value = "create")
    public ResponseEntity<SicknessResponse> createPatient(@RequestBody SicknessRequest patientDto) {
        return ResponseEntity.ok(sicknessService.createSickness(patientDto));
    }


    @GetMapping(value = "/list")
    public ResponseEntity<List<SicknessResponse>> getAllPatients() {
        return ResponseEntity.ok(sicknessService.listAllSickness());
    }


    @GetMapping(value = "get-by-id/{id}")
    public ResponseEntity<SicknessResponse> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(sicknessService.getById(id));
    }


    @PutMapping(value = "update")
    public ResponseEntity<SicknessResponse> updatePatient(@RequestBody SicknessRequest patientDto) {
        return ResponseEntity.ok(sicknessService.updateSickness(patientDto));
    }


    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Long id) {
        return ResponseEntity.ok(sicknessService.delete(id));
    }
}
