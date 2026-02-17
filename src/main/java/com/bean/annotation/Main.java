package com.bean.annotation;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);

        Staff doctor = context.getBean(Doctor.class);
        doctor.assist();

        Staff doctor1 = context.getBean(Doctor.class);
        doctor1.assist();




    }
}
