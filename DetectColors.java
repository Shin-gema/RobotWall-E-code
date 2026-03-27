package hello;

import lejos.hardware.Sound;
import lejos.hardware.motor.Motor;
import lejos.hardware.port.SensorPort;
import lejos.hardware.sensor.EV3ColorSensor;
import lejos.robotics.SampleProvider;
import lejos.robotics.subsumption.Behavior;
import lejos.utility.Delay;
import lejos.robotics.Color;

public class DetectColors implements Behavior {
	// Initialize touch sensor
	public	EV3ColorSensor colorsensor = new EV3ColorSensor(SensorPort.S2);
	public	SampleProvider rgbMode = colorsensor.getColorIDMode();
	public	float[] sample = new float[rgbMode.sampleSize()];
  
  public boolean takeControl(){	
	  rgbMode.fetchSample(sample, 0);
	  System.out.println(sample[0]);
	  System.out.flush();
	  if(sample[0] != Color.BLACK) { // touch detected
		//Sound.beep();
		return true;
	}
				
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
      Delay.msDelay(600);
      Motor.A.setSpeed(100);
      Motor.A.backward();
      
      Delay.msDelay(800);
      
      Motor.A.stop();
      Motor.D.stop();
      Motor.A.setSpeed(200);
  }
  
  public void close() {
	  colorsensor.close(); // Close when done
  }
}
