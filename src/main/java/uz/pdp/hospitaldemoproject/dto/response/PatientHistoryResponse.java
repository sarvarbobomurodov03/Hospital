package uz.pdp.hospitaldemoproject.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import uz.pdp.hospitaldemoproject.entity.PatientHistory;

import java.util.Date;

@Data
public class PatientHistoryResponse {
    private Long patientId;
    private Long sicknessId;
    private String comment;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date date;
    private Long id;

    public PatientHistoryResponse(PatientHistory patientHistory) {
        setId(patientHistory.getId());
        setComment(patientHistory.getComment());
        setDate(patientHistory.getDate());
        setPatientId(patientHistory.getPatient().getPatientId());
        setSicknessId(patientHistory.getSickness().getId());
    }
}
