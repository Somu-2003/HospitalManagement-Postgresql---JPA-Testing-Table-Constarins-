package com.example.hospitalManagement.entity;

import com.example.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Data // To avoid getter setter
@NoArgsConstructor // To create default constructor
@ToString //This annotation is because of the string format print while testing
@Table(   //This annotation will define the constraints of  the schema/table

       uniqueConstraints = {
               //Make the combination of name & birthdate as a candidate key or unique
               @UniqueConstraint(name = "unique_patient_name&birthDate",columnNames ={"name","birthDate"})
       },
       //Indexing(1.making search faster 2. make these columns used in endpoint ) of a particular column
        indexes = {
                @Index(name = "idx_patient_email_birthDate",columnList ="email,birthDate")
        }
)
public class Patient {

    @Id // this will make id as a primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 40)//name should not be exceeded 40 characters
    private  String name;

    @ToString.Exclude  // This annotation would exclude this column data while testing and printing in the console
    @Column(updatable = false) //this will make the birthDate entity non-updatable in future
    private LocalDate birthDate;

    @Column(unique = true) //Make this  a unique entity
    @NonNull
    private String email;

    private String gender;

    @Enumerated(EnumType.STRING) //This bounds the bloodGroup with some specific values mentioned in the enumerated class
    private BloodGroupType bloodGroup;
}
//indexes are automatically made in the unique columns also
//@Enumerated -> this provides that specific column with some specific values