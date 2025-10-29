package uz.pdp.hospitaldemoproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.pdp.hospitaldemoproject.entity.Sickness;

@Repository
public interface SicknessRepository extends JpaRepository<Sickness, Long> {
}
