package com.tk.tag.bmi;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class BmiInfo {
    private String name ;
    private double height;
    private double weight;
    private String bmiS;
    private String img;
    private String status;



}
