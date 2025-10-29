package uz.pdp.hospitaldemoproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.hospitaldemoproject.entity.Doctor;


import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
	
	Optional<Doctor> findByEmail(String email);
	
	
}
