package com.bean.autowire;

import org.springframework.stereotype.Component;

@Component
public class Nurse implements  Staff {

    private String qulification;
    private String role;

    public String getQulification() {
        return qulification;
    }

    public void setQulification(String qulification) {
        this.qulification = qulification;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Nurse{" +
                "qulification='" + qulification + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
