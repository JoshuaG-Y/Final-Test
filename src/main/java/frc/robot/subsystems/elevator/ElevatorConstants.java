// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator;

/** Add your docs here. */
public class ElevatorConstants {

    public enum Setpoint{
        DOWN(0.0),
        UP(1.0);

        public final double height;

        private Setpoint(double height){
            this.height = height;
        }
    }

    public static final double kP = 0;
    public static final double kI = 0;
    public static final double kD = 0;
    public static final double kG = 0;

    public static final int id = 0;
    public static final int currentLimit = 41;
    
}
