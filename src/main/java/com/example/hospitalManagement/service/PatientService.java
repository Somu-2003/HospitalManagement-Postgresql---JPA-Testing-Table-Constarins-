package com.example.hospitalManagement.service;

import com.example.hospitalManagement.dto.BloodGroupCountResponse;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.entity.type.BloodGroupType;
import com.example.hospitalManagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    //implementing CURD Operation
    @Transactional //This is to avoid multiple hibernate calling/transaction while testing
    public Patient getPatientByID(Long id){
        Patient p1=patientRepository.findById(id).orElseThrow();
        Patient p2=patientRepository.findById(id).orElseThrow();

        // the @Transactional annotation would also be able to change the entry or datapoint in database
        // p1.setName("Yoyo");

        return p1;
    }


    //implementing JPA Query method
    @Transactional
    public Patient getPatientByName(String name) {

        return patientRepository.findByName(name);
    }
    @Transactional
    public List<Patient> getPatientByBirthDateorEmail(LocalDate birthDate, String email){
        List<Patient> patient=patientRepository.findByBirthDateOrEmail(birthDate,email);
        return patient;
    }
    @Transactional
    public List<Patient> getPatientByBirthDateBetween(LocalDate startDate, LocalDate endDate){
        List<Patient> patient=patientRepository.findByBirthDateBetween(startDate,endDate);
        return patient;
    }


    //implementing JPQL query methods
    @Transactional
    public List<Patient> getPatientByBloodGroup(BloodGroupType bloodGroupType){
        List<Patient> patient=patientRepository.findByBloodGroup(bloodGroupType);
        return patient;
    }
    @Transactional
    public List<Object[]> getPatientByBirthAfterDate(LocalDate Date){
        List<Object[]> partialPatient=patientRepository.findBirthAfterADate(Date);
        return partialPatient;
    }
    @Transactional
    public  List<Object[]> countPatientByBloodGroup(){
        List<Object[]> countBloodGroup=patientRepository.countByBloodGroup();
        return  countBloodGroup;
    }
    @Transactional
    public int countUpdatedRowByid(String name,Long id){
        int countUpdatedRow=patientRepository.updateNameWithID(name,id);
        return countUpdatedRow;
    }
    @Transactional
    public List<BloodGroupCountResponse> countByTypeOfBloodGroup(){
        List<BloodGroupCountResponse> countOfEveryBloodGroupType=patientRepository.countEachBloodGroupType();
        return countOfEveryBloodGroupType;
    }
//    @Transactional
//    public List<Patient> showAllPatient(Pageable pageable){
//        List<Patient> p1=patientRepository.patientDetails(pageable);
//        return p1;
//    }
}