package uz.pdp.hospitaldemoproject.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.hospitaldemoproject.dto.request.PatientHistoryRequest;
import uz.pdp.hospitaldemoproject.dto.response.PatientHistoryResponse;
import uz.pdp.hospitaldemoproject.entity.Patient;
import uz.pdp.hospitaldemoproject.entity.PatientHistory;
import uz.pdp.hospitaldemoproject.entity.Sickness;
import uz.pdp.hospitaldemoproject.repository.PatientHistoryRepository;
import uz.pdp.hospitaldemoproject.service.PatientService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientHistoryService {
    private final PatientHistoryRepository patientHistoryRepository;
    private final PatientServiceImpl patientService;
    private final SicknessService sicknessService;

    public PatientHistoryResponse createPatientHistory(PatientHistoryRequest patientHistoryRequest) {
        PatientHistory patientHistory = new PatientHistory();
        Patient patient = patientService.getPatientById(patientHistoryRequest.getPatientId());
        Sickness sickness = sicknessService.getSicknessById(patientHistoryRequest.getSicknessId());
        patientHistory.setPatient(patient);
        patientHistory.setSickness(sickness);
        patientHistory.setComment(patientHistoryRequest.getComment());
        patientHistory.setDate(patientHistoryRequest.getDate());
        patientHistoryRepository.save(patientHistory);
        return new PatientHistoryResponse(patientHistory);
    }

    public PatientHistoryResponse updatePatientHistory(PatientHistoryRequest patientHistoryRequest) {
        PatientHistory patientHistory = patientHistoryRepository.findById(patientHistoryRequest.getId()).orElse(null);
        if (patientHistory != null) {
            patientHistory.setComment(patientHistoryRequest.getComment());
            patientHistory.setDate(patientHistoryRequest.getDate());
            patientHistoryRepository.save(patientHistory);
            return new PatientHistoryResponse(patientHistory);
        }else return null;
    }

    public String delete (Long id) {
        PatientHistory patientHistory = patientHistoryRepository.findById(id).orElse(null);
        if (patientHistory != null) {
            patientHistoryRepository.delete(patientHistory);
            return "PatientHistory deleted";
        }
        return "PatientHistory not found";
    }

    public List<PatientHistoryResponse> listAllPatientHistory() {
        List<PatientHistory> patientHistoryList = patientHistoryRepository.findAll();
        List<PatientHistoryResponse> patientHistoryResponseList = new ArrayList<>();
        for (PatientHistory patientHistory : patientHistoryList) {
            patientHistoryResponseList.add(new PatientHistoryResponse(patientHistory));
        }
        return patientHistoryResponseList;
    }

    public PatientHistoryResponse getPatientHistoryById(Long id) {
        PatientHistory patientHistory = patientHistoryRepository.findById(id).orElse(null);
        if (patientHistory != null) {
            return new PatientHistoryResponse(patientHistory);
        }
        return null;
    }


    public List<PatientHistoryResponse> getPatientHistoryByPatientId(Long id) {
        List<PatientHistory> patientHistoryList = patientHistoryRepository.findAllByPatientId(id);
        List<PatientHistoryResponse> patientHistoryResponseList = new ArrayList<>();
        for (PatientHistory patientHistory : patientHistoryList) {
            patientHistoryResponseList.add(new PatientHistoryResponse(patientHistory));
        }
        return patientHistoryResponseList;
    }
}
