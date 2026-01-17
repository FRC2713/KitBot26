package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class Shooter {
    private double commandedrpm;
    private SparkMax i=new SparkMax (0,MotorType.kBrushed);

    public void shooterRPM(double shooterRPMset){
commandedrpm=shooterRPMset;
i.getClosedLoopController().setReference(commandedrpm, ControlType.kVelocity);

    }
}
