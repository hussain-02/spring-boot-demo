package com.bean.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Doctor implements Staff {

    private String qualification;
    @Autowired
    @Qualifier("nurse")
    private Staff staff;

    private String role;

//    @Autowired
//    public Doctor( Nurse nurse) {
//        this.nurse = nurse;
//    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "qualification='" + qualification + '\'' +
                ", staff=" + staff +
                ", role='" + role + '\'' +
                '}';
    }
}
