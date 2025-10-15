/*
Unit testing
 */

package com.example.hospitalManagement;

import com.example.hospitalManagement.dto.BloodGroupCountResponse;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.entity.type.BloodGroupType;
import com.example.hospitalManagement.repository.PatientRepository;
import com.example.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    //This is the testing of the premade method or jpa operations which come while using "extends JpaRepository<<Table>,<id type>>"
    //CURD operation testing
    @Test
    public void testPatientRepository(){
         List<Patient> patientList= patientRepository.findAll();
        System.out.println(patientList);
    }


    @Test
    public void testTransactionMethods(){
        //JPA Query testing  or JPA query method testing
        Patient patient=patientService.getPatientByID(2L);
        System.out.println(patient);
        /*
        In this testing as we have used getPatientByID once but in the service method two times findPatientByID is called
        so 2 times hibernate calling is done in console .
        To avoid this we need to manage the transactions by using @Transactional annotation in the method of the service
        */
        Patient patient1=patientService.getPatientByName("Puki");
        System.out.println(patient1);

        List<Patient> patient2=patientService.getPatientByBirthDateorEmail(LocalDate.of(2003,1,11),"somu@email.com");
        for(Patient p:patient2){
        System.out.println(p);
        }

        List<Patient> patient3=patientService.getPatientByBirthDateBetween(LocalDate.of(2002,1,1),LocalDate.of(2004,1,1));
        for(Patient p:patient3){
            System.out.println(p);
        }

        //JPQL query method testing
        List<Patient> patient4=patientService.getPatientByBloodGroup(BloodGroupType.O_POSITIVE);
        for(Patient p:patient4){
            System.out.println(p);
        }

        List<Object[]> partialPatient=patientService.getPatientByBirthAfterDate(LocalDate.of(2003,1,10));
        for(Object[] pp:partialPatient){
            System.out.println(pp[0]+" "+pp[1]);
        }

        List<Object[]> bloodGroupCount=patientService.countPatientByBloodGroup();
        for(Object[] bcount:bloodGroupCount){
            System.out.println(bcount[0]+" "+bcount[1]);
        }

        int countUpdatedRow=patientService.countUpdatedRowByid("Sk", 2L);
        System.out.println(countUpdatedRow);

        List<BloodGroupCountResponse> abc=patientService.countByTypeOfBloodGroup();
        for (BloodGroupCountResponse bg:abc){
            System.out.println(bg);
        }

//        List<Patient> patientList=patientRepository.patientDetails((java.awt.print.Pageable) Pageable.ofSize(2));
//        for(Patient p:patientList){
//            System.out.println(p);
//        }
    }

}
