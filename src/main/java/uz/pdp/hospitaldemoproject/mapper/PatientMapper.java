
package uz.pdp.hospitaldemoproject.mapper;



// File: com.example.hospitalmanagement.mapper.PatientMapper.java


import uz.pdp.hospitaldemoproject.dto.response.PatientResponse;
import uz.pdp.hospitaldemoproject.entity.Patient;

public class PatientMapper {

    // Converts Patient entity to PatientResponse DTO
    public static PatientResponse toPatientResponse(Patient patient) {
        if (patient == null) {
            return null;
        }

        PatientResponse response = new PatientResponse();
        response.setPatientId(patient.getPatientId());
        response.setFirstName(patient.getFirstName());
        response.setLastName(patient.getLastName());
        response.setEmail(patient.getEmail());
        response.setPhoneNumber(patient.getPhoneNumber());
        response.setGender(patient.getGender());
        response.setDateOfBirth(patient.getDateOfBirth());
        response.setPinfl(patient.getPinfl());
        response.setCity(patient.getCity());
        response.setState(patient.getState());
        response.setCountry(patient.getCountry());

        return response;
    }
}

