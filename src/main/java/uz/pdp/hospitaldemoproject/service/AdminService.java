package uz.pdp.hospitaldemoproject.service;


import uz.pdp.hospitaldemoproject.dto.response.AdminResponse;

public interface AdminService {

	public AdminResponse getAdminData(String email);

}
