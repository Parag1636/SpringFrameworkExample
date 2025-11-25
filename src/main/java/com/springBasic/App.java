package com.springBasic;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Vehicle myCar = context.getBean("bus", Vehicle.class);
        System.out.println("*******************************************************");
        System.out.println(myCar.getMileage());
        System.out.println(myCar.getFuelType());
        System.out.println("Manufacture Year : " + myCar.getManufacturingYear());
        System.out.println("Model Year : " + myCar.getModel());
        //System.out.println("Brand Name : " + myCar.getMake());
        //System.out.println("Price of Vehicle : " + myCar.getPrice());
        System.out.println("*******************************************************");
    }
}
