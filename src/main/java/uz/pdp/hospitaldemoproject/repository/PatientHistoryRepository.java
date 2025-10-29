package uz.pdp.hospitaldemoproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uz.pdp.hospitaldemoproject.entity.PatientHistory;

import java.util.List;

@Repository
public interface PatientHistoryRepository extends JpaRepository<PatientHistory, Long> {

    @Query("select a from PatientHistory a where a.patient.patientId=?1 order by a.date desc ")
    List<PatientHistory> findAllByPatientId(Long id);
}
