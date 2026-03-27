package hello;

import lejos.hardware.Button;
import lejos.hardware.motor.Motor;
import lejos.robotics.subsumption.Arbitrator;
import lejos.robotics.subsumption.Behavior;

public class BehaviourBasedDriving {

  public static void main(String[] args)
  {
	Motor.A.setSpeed(200);
	Motor.D.setSpeed(200);
	Behavior b0 = new Leave();
    Behavior b1 = new DriveForward();
    Behavior b2 = new DetectWall();
    Behavior b3 = new DetectColors();
    Behavior[] behaviorList =
    {
       b1, b2, b3, b0
    };
    Arbitrator arbitrator = new Arbitrator(behaviorList);
    // LCD.drawString("We are starting",0,1);
    Button.LEDPattern(6);
    Button.waitForAnyPress();
    arbitrator.go();

  }
}
