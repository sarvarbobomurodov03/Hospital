package uz.pdp.hospitaldemoproject.service;


import uz.pdp.hospitaldemoproject.entity.User;

public interface UserService {

	public User createUser(String email, String password, String role);

}
