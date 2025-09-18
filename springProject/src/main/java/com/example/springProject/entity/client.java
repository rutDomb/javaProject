package com.example.springProject.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.Session;
import org.hibernate.Transaction;

@Data
@Entity
@Table(name = "clients")
public class client {
    @Id
    private int id;
    private String Password;
    private String  last_name;
    private String  first_name;
    @Embedded
    ContactDetails contactDetails;







}
