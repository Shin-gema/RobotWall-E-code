package hello;

import lejos.robotics.*;

import lejos.hardware.sensor.*;


import lejos.utility.Delay;

import lejos.hardware.motor.Motor;

import lejos.robotics.subsumption.Behavior;



class DriveForward implements Behavior
{
	
  public boolean takeControl()
  {
    return true;  // this behavior always wants control.
  }

  public void suppress()
  {
    Motor.A.stop();
    Motor.D.stop();
  }

  public void action()
  {
    Motor.A.backward();
    Motor.D.backward();
  }
}


