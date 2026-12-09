// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

/** Add your docs here. */
public interface ElevatorIO {

    @AutoLog
    public static class ElevatorIOInputs{
        public double targetHeight = 0;
        public double position = 0;
        public double velocity = 0;
        public double appliedVolt = 0;
        public double currentAmps = 0;
        
    }

    public default void updateInputs(ElevatorIOInputs in) {}
    public default void setVolts(double volts){}
    public default void setControl(double position){}
    public default void resetEncoder(){}
}