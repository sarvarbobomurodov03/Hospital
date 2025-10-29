package uz.pdp.hospitaldemoproject.repository;

//File: com.example.hospitalmanagement.repository.PatientRepository.java


import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uz.pdp.hospitaldemoproject.entity.Patient;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
	
	Optional<Patient> findByEmail(String email);

	Optional<Patient> findByPhoneNumber(String phoneNumber);

	@Query("select a from Patient a where a.pinfl like %?1% ")
    List<Patient> findByPinfl(String pinfl);
}
