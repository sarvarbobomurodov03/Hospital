package uz.pdp.hospitaldemoproject.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.pdp.hospitaldemoproject.entity.User;
import uz.pdp.hospitaldemoproject.exception.EmailAlreadyExistsException;
import uz.pdp.hospitaldemoproject.repository.UserRepository;
import uz.pdp.hospitaldemoproject.service.UserService;


@Service
public class UserServiceimpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public User createUser(String email, String password, String role) {
		if (userRepository.findByEmail(email).isPresent()) {
			throw new EmailAlreadyExistsException("Email is already registered");
		}

		// Using Builder pattern to create the User object
		User user = User.builder().email(email).password(passwordEncoder.encode(password)).role(role).isActive(true)
				.build();

		return userRepository.save(user);
	}

}
