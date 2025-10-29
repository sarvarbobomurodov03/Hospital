package uz.pdp.hospitaldemoproject.service;

import uz.pdp.hospitaldemoproject.dto.request.DoctorRequest;
import uz.pdp.hospitaldemoproject.dto.response.DoctorResponse;

import java.util.List;



public interface DoctorService {

	public DoctorResponse registerDoctor(DoctorRequest request);

	public DoctorResponse fetchDoctorByEmail(String email);

	public List<DoctorResponse> fetchAllDoctors();

	public DoctorResponse updateDoctor(String eamil, DoctorResponse request);

	public boolean deleteDoctor(String email);

}
