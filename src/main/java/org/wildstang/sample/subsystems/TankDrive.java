package org.wildstang.sample.subsystems;

import org.wildstang.framework.io.inputs.Input;
import org.wildstang.framework.subsystems.Subsystem;
import org.wildstang.hardware.roborio.inputs.WsJoystickAxis;
import org.wildstang.hardware.roborio.outputs.WsSpark;
import org.wildstang.sample.robot.WsInputs;
import org.wildstang.sample.robot.WsOutputs;

import edu.wpi.first.wpilibj.AnalogInput;

public class TankDrive implements Subsystem{

    WsJoystickAxis leftJoystickYAxis, rightJoystickXAxis;
    AnalogInput leftJoystickY, rightJoystickX;

    WsSpark leftFrontDriveMotor, leftRearDriveMotor, rightFrontDriveMotor, rightRearDriveMotor;

    double leftDriveMotorSpeed, rightDriveMotorSpeed;

    public void init(){
        leftJoystickYAxis = (WsJoystickAxis) WsInputs.DRIVER_LEFT_JOYSTICK_VERTICAL.get();
        leftJoystickYAxis.addInputListener(this);
        rightJoystickXAxis = (WsJoystickAxis) WsInputs.DRIVER_LEFT_JOYSTICK_HORIZONTAL.get();
        rightJoystickXAxis.addInputListener(this);

        leftFrontDriveMotor = (WsSpark) WsOutputs.LEFT_REAR_DRIVE.get();
        leftFrontDriveMotor.setBrake();
        leftRearDriveMotor = (WsSpark) WsOutputs.LEFT_REAR_DRIVE.get();
        leftRearDriveMotor.setBrake();
        rightFrontDriveMotor = (WsSpark) WsOutputs.LEFT_REAR_DRIVE.get();
        rightFrontDriveMotor.setBrake();
        rightRearDriveMotor = (WsSpark) WsOutputs.LEFT_REAR_DRIVE.get();
        rightRearDriveMotor.setBrake();

    }

    @Override
    public void inputUpdate(Input source) {
        if(source.equals(leftJoystickYAxis)) {
            leftDriveMotorSpeed = leftJoystickYAxis.getValue();
        }else if(source.equals(rightJoystickXAxis)){
            rightDriveMotorSpeed = rightJoystickXAxis.getValue()
        }else{
            leftDriveMotorSpeed = 0;
            rightDriveMotorSpeed = 0;
        }
       
    }

    @Override
    public void update() {
        leftFrontDriveMotor.setSpeed(leftDriveMotorSpeed);
        leftRearDriveMotor.setSpeed(leftDriveMotorSpeed);

    }

    @Override
    public void resetState() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resetState'");
    }

    @Override
    public void initSubsystems() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'initSubsystems'");
    }

    @Override
    public String getName() {
        return "Tank Drive";
    }

    @Override
    public void selfTest() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selfTest'");
    }

}
