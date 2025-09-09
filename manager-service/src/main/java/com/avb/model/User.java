package com.avb.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User{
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
