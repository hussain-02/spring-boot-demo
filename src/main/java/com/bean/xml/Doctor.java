package com.bean.xml;

import com.bean.annotation.Staff;
import org.springframework.stereotype.Component;

@Component
public class Doctor implements Staff {

//    private String qulaification;
//    private Nurse nurse;
//
//    public Nurse getNurse() {
//        return nurse;
//    }
//
//    public void setNurse(Nurse nurse) {
//        this.nurse = nurse;
//    }
//
//    public String getQulaification() {
//        return qulaification;
//    }
//
//    public void setQulaification(String qulaification) {
//        this.qulaification = qulaification;
//    }
//
//
//
//    public Doctor(String qulaification) {
//        this.qulaification = qulaification;
//    }

    public void assist() {
        System.out.println("Doctor is assisting");
    }
}
