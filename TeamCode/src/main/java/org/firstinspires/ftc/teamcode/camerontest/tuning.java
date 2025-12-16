package org.firstinspires.ftc.teamcode.camerontest;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp()
public class tuning extends OpMode {
    private DcMotor intakeMotor;
    private DcMotor flywheel;
    private Servo servo;
    private Servo spindexer;

    private final float servoIncrement = 0.005f;

    private boolean trianglePress;


    @Override
    public void init() {
        intakeMotor = hardwareMap.get(DcMotor.class, "intake");
        intakeMotor.setZeroPowerBehavior((DcMotor.ZeroPowerBehavior.BRAKE));
        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        servo = hardwareMap.get(Servo.class, "servo");
        spindexer = hardwareMap.get(Servo.class, "spindexer");
        servo.setPosition(0.2639f);
        gamepad1.setLedColor(195, 247, 202,10);
    }

    @Override
    public void loop() {
        if(gamepad1.square){
            intake();
        }else{
            intakeMotor.setPower(0);
        }

        if(gamepad1.dpad_up){
            servo(0);
        }
        if(gamepad1.dpad_down){
            servo(0.2639f);
        }

        if(gamepad1.triangle){
            flywheel(0.75f);
        }else{
            trianglePress=false;
        }
        if(gamepad1.circle){
            flywheel(0);
        }else{
            trianglePress=false;
        }

        if(gamepad1.dpad_left){
            spindexer(0);
        }
        if(gamepad1.dpad_right){
            spindexer(.9f);
        }

        telemetry.addData("servo pos", servo.getPosition());
        telemetry.update();

        telemetry.addData("spindex pos", spindexer.getPosition());
        telemetry.update();

    }

    private void intake(){
        intakeMotor.setPower(1);
    }


    private void servo(float servoDirection){
        servo.setPosition(servoDirection);
    }

    private void spindexer(float servoDirection){
        spindexer.setPosition(servoDirection);
    }

    private void flywheel(float flywheelDirection){
        if(!trianglePress) {
            flywheel.setPower(flywheelDirection);
            trianglePress = true;
        }
    }
}
