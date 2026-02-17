package com.bean.xml;


import com.bean.annotation.Staff;
import org.springframework.stereotype.Component;

@Component
public class Nurse implements Staff {
    public void assist(){

        System.out.println("Nusre is Assisting");
    }
}
