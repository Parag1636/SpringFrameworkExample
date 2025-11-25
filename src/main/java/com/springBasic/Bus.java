package com.springBasic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Bus implements Vehicle{

    /*
    // Field Injection
    @Autowired
    @Qualifier("tataMotorsImpl")*/
    public TataMotors tataMotors;


    // Constructor Injection
    @Autowired
    public Bus(@Qualifier("tataMotorsImpl") TataMotors tataMotors) {
        this.tataMotors = tataMotors;
    }

    /*
    // Setter Injection
    @Autowired
    @Qualifier("tataMotorsImpl")
    public void setTataMotors(TataMotors tataMotors) {
        this.tataMotors = tataMotors;
    }*/

    @Override
    public String getMileage() {
        return "Mileage of Bus : 18Kmpl";
    }

    @Override
    public String getFuelType() {
        return "Fuel Type of Bus : Diesel";
    }

    public int getManufacturingYear() {
        return this.tataMotors.getManufacturingYear();
    }

    public int getModel() {
        return this.tataMotors.getModel();
    }
}
