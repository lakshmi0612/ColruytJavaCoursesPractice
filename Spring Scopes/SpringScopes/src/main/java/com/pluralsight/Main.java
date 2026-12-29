package com.pluralsight;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);

        Single single1 = applicationContext.getBean(Single.class);
        Single single2 = applicationContext.getBean(Single.class);

        System.out.println(single1.getProto()==single2.getProto());

    }
}