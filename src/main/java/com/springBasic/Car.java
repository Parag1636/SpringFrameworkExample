package com.springBasic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle{

    // Field Injection
    @Autowired
    @Qualifier("rangeRover")
    public TataMotors tataMotors;

    /*
    //Constructor Injection
    @Autowired
    public Car( @Qualifier("rangeRover")TataMotors tataMotors) {
        this.tataMotors = tataMotors;
    }
    */

    /*
    // Setter Injection
    @Autowired
    @Qualifier("rangeRover")
    public void setTataMotors(TataMotors tataMotors) {
        this.tataMotors = tataMotors;
    }*/

    @Override
    public String getMileage() {
        return "Mileage of Car : 30Kmpl";
    }

    @Override
    public String getFuelType() {
        return "Fuel type of Car : Petrol + CNG";
    }

    public int getManufacturingYear() {
        return this.tataMotors.getManufacturingYear();
    }

    public int getModel() {
        return this.tataMotors.getModel();
    }

}
