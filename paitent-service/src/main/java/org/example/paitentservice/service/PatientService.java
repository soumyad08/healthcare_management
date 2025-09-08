package org.example.paitentservice.service;

import org.example.paitentservice.dto.PatientRequestDTO;
import org.example.paitentservice.dto.PatientResponseDTO;
import org.example.paitentservice.mapper.PatientMapper;
import org.example.paitentservice.model.Patient;
import org.example.paitentservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository){

        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getAllPatients(){
         List<Patient> patients = patientRepository.findAll();
        return patients.stream()
                .map(PatientMapper::patientResponseDTO).toList();
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){
        Patient newPatient = patientRepository.
                save(PatientMapper.toModel(patientRequestDTO));
        return PatientMapper.patientResponseDTO(newPatient);
    }


}
