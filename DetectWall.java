package hello;

import lejos.robotics.*;
import lejos.hardware.sensor.*;
import lejos.hardware.Button;
import lejos.hardware.Sound;
import lejos.hardware.port.SensorPort;

import lejos.hardware.motor.Motor;
import lejos.utility.Delay;

import lejos.robotics.subsumption.Arbitrator;
import lejos.robotics.subsumption.Behavior;

import lejos.hardware.sensor.EV3IRSensor;


class DetectWall implements Behavior
{
	// Initialize touch sensor
	public	EV3IRSensor IRsensor = new EV3IRSensor(SensorPort.S1);
	public	SampleProvider distMode = IRsensor.getDistanceMode();
	public	float[] sample = new float[distMode.sampleSize()];
	public int actionCount= 0;
	
  public boolean takeControl(){	
	  
	  distMode.fetchSample(sample, 0);
	  if(sample[0] > 0 && sample[0] < 15) { // touch detected
		Sound.beep();
		return true;
	}
	  actionCount = 0; 
	  return false;
  }

  public void suppress()
  {
    Motor.A.stop();
    Motor.D.stop();
  }

  public void action()
  {
	  
      Motor.A.forward();
      Motor.D.forward();
      
      Delay.msDelay(300);
      Motor.A.backward();
      
      Delay.msDelay(2500);
      
      Motor.A.stop();
      Motor.D.stop();
      actionCount++;
  }
  
  public void close() {
	  IRsensor.close(); // Close when done
  }
  
}

