package com.avb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User{
    @Id
    @GeneratedValue
    private Integer id;

    private String name;
    private String fam;
    private String phoneNumber;
    private Integer companyId;

//    public Integer getId(){
//        return this.id;
//    }

//    public Integer getCompanyId(){
//        return this.companyId;
//    }
}
