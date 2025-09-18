package com.example.springProject.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name= "Kind_book" )
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class item {
    @Id
    private int id;
    private String name;
}
