package com.avb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Company{
    @Id
    @GeneratedValue
    private Integer id;

    private String name;
    private double budget;
    Integer[] usersId;

//    public Integer getId(){
//        return this.id;
//    }
}
