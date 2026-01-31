package org.pm.patientservice.service;

import org.pm.patientservice.dto.PatientResponseDTO;
import org.pm.patientservice.repository.PatientRecord;
import org.springframework.stereotype.Service;
import org.pm.patientservice.models.patient;
import java.util.List;

@Service
public class PatientService {

    private final PatientRecord patientRecord;

    public PatientService(PatientRecord patientRecord) {
        this.patientRecord = patientRecord;
    }
        public List<PatientResponseDTO> getAllPatient(){

        List<patient> patientList = patientRecord.findAll();
        return patientList.stream().map(patient -> patient.getAddress() );
    }
}
