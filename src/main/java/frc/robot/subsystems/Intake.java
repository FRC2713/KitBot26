package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class Intake {
    private SparkMax i=new SparkMax(0, MotorType.kBrushed);
    private double rotationsperminute=1000.0;
    private boolean state=false;
    private double trackedvoltage=0; 



    public void turnon() {
        state=true;  
    }

    public void turnoff() {
        state=false;
    }

    public void setRPM (double commandedrpm) {  
        i.getClosedLoopController().setReference(commandedrpm, ControlType.kVelocity);
        rotationsperminute=commandedrpm;
    }


    public void setVoltage (double commandedVoltage) {
        i.setVoltage(commandedVoltage);
        trackedvoltage=commandedVoltage;
    }

}

