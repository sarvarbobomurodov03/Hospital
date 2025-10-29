package uz.pdp.hospitaldemoproject.service;

import uz.pdp.hospitaldemoproject.dto.request.PatientRegistrationRequest;
import uz.pdp.hospitaldemoproject.dto.response.PatientResponse;

import java.util.List;


public interface PatientService {

	PatientResponse getPatientByEmail(String email);

	public PatientResponse registerPatient(PatientRegistrationRequest request);

	public PatientResponse updatePatient(String email, PatientResponse response);

	public boolean deletePatient(String email);

	List<PatientResponse> getAllPatients();

	List<PatientResponse> getPatientByPinfl(String pinfl);
}
