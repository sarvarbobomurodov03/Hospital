package uz.pdp.hospitaldemoproject.serviceImpl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uz.pdp.hospitaldemoproject.dto.response.AdminResponse;
import uz.pdp.hospitaldemoproject.entity.Admin;
import uz.pdp.hospitaldemoproject.repository.AdminRepository;
import uz.pdp.hospitaldemoproject.service.AdminService;


@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminRepository adminRepository;

	@Override
	public AdminResponse getAdminData(String email) {
		Admin admin = this.adminRepository.findByEmail(email);
		AdminResponse adminResponse = new AdminResponse();
		BeanUtils.copyProperties(admin, adminResponse);
		return adminResponse != null ? adminResponse : null;
	}

}
