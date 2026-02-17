package com.bean.autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);

        Nurse nurse = context.getBean(Nurse.class);
        nurse.setQulification("Nursing");
        nurse.setRole("NUR");
        Doctor doctor = context.getBean(Doctor.class);
        doctor.setRole("DCT");
        doctor.setQualification("MBBS");
        System.out.println(doctor.toString());
    }
}
