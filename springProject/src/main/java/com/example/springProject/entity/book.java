package com.example.springProject.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
public class book extends item{
    private String title;
    private String author;
    @Enumerated(EnumType.ORDINAL)
    private category category;

}
