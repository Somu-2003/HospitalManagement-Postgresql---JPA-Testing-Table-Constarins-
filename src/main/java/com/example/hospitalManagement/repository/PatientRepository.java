package com.example.hospitalManagement.repository;

import com.example.hospitalManagement.dto.BloodGroupCountResponse;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.entity.type.BloodGroupType;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.print.Pageable;
import java.security.UnresolvedPermission;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    //Generating premade JPA Query method

    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);

    List<Patient> findByBirthDateBetween(LocalDate startDate,LocalDate endDate);

    //Generating JPQL Query Method (Those complex queries which are not )

    //Find the patients whose bloodGroup type is a specific one
    @Query("SELECT p FROM Patient p where p.bloodGroup=:bloodGroup") // in this JPQL query we used ':bloodGroup' as a parameter so we have to use @Param("property of the entity")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    //Find the name and the gander of the patients whose birthDate is after a date
    @Query("SELECT p.name,p.gender FROM Patient p where p.birthDate>:birthDate")
    List<Object[]> findBirthAfterADate(@Param("birthDate") LocalDate birthDate);

    //Find the number of patients in each blood group
    @Query("SELECT p.bloodGroup,Count(p) from Patient p  GROUP BY p.bloodGroup")
    List<Object[]> countByBloodGroup();

    //Modifying Query (Update the name of a patient using id and print the count of that updated rows )
    @Modifying
    @Query("UPDATE Patient p set p.name=:name where p.id=:id")
    int updateNameWithID(@Param("name")String name,@Param("id")Long id);

    //Projection Query(Select some specific rows without using object[] and by creating a dto)
    //Find the number of patients in each blood group
    @Query("select new com.example.hospitalManagement.dto.BloodGroupCountResponse(p.bloodGroup,Count(p))from Patient p group by p.bloodGroup")
    List<BloodGroupCountResponse> countEachBloodGroupType();

//    //Pagination Query(Show a sample data at a time when a query is run not the whole data in the database )
//    // Show sample patient data
//    @Query("Select * from Patient")
//    List<Patient> patientDetails(Pageable pageable);
}
// JPA Query methods and JPQL Query methods for different type of SQL queries can be seen in (google->Spring Data JPA->JPA Query Method)
