package org.pm.patientservice.repository;

import org.pm.patientservice.models.patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRecord extends JpaRepository<patient, UUID> {

boolean existsByEmail(String email);
boolean existsByEmailAndIdNot(String email, UUID Id);

}
