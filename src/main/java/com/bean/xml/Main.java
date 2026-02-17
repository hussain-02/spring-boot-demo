package com.bean.xml;

import com.bean.annotation.Nurse;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");


        //        Doctor doctor1 = context.getBean(Doctor.class);
//       // doctor1.assist();
//        doctor1.setQualification("MBBS");
//        System.out.println(doctor1.toString());
//
//        Doctor doctor2 = context.getBean(Doctor.class);
//        System.out.println(doctor2.toString());
//



//
//        Staff nurse = context.getBean(Nurse.class);
//        nurse.assist();

        //Doctor docter = context.getBean(Doctor.class);
        // docter.assist();
        //System.out.println(docter.getQulaification());

//        Staff staff1 = context.getBean(Docter.class);
//        staff1.assist();
//
//        Staff nurse = context.getBean(Nurse.class);
//        nurse.assist();

//        com.bean.annotation.Nurse nurse = (Nurse) context.getBean("nurse");
//        nurse.assist();
////        Docter docter = (Docter) context.getBean(Docter.class);
//        docter.assist();


//        Docter docter = context.getBean(Docter.class);
//        docter.assist();
//
//        Nurse nurse = context.getBean(Nurse.class);
//        nurse.assist();



//        Docter d = new Docter();
//        d.assist();
//        Doctor doctor = context.getBean(Doctor.class);
//        doctor.assist();
    }
}
