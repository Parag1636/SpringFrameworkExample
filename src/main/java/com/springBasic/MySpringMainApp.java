package com.springBasic;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MySpringMainApp {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        System.out.println("*******************************************************");
        Vehicle myVehicleBean = context.getBean("myVehicleBus", Vehicle.class);
        Vehicle myVehicleBean1 = context.getBean("myVehicleBus", Vehicle.class);
        System.out.println(myVehicleBean.getMileage());
        System.out.println(myVehicleBean.getFuelType());
        System.out.println("Manufacture Year : " + myVehicleBean.getManufacturingYear());
        System.out.println("Model Year : " + myVehicleBean.getModel());
        System.out.println("Brand Name : " + myVehicleBean.getMake());
        System.out.println("Price of Vehicle : " + myVehicleBean.getPrice());
        System.out.println("*******************************************************");
        if(myVehicleBean == myVehicleBean1){
            System.out.println("It is Following Singleton Pattern");
            System.out.println("It is sharing same memory location");
        }else{
            System.out.println("It is Following Prototype Pattern");
            System.out.println("It is sharing different memory location");
        }
    }
}
