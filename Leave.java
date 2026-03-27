package hello;

import lejos.robotics.*;
import lejos.hardware.sensor.*;
import lejos.utility.Delay;
import lejos.hardware.Sound;
import lejos.hardware.motor.Motor;
import lejos.robotics.subsumption.Behavior;
import lejos.hardware.Button;

public class Leave implements Behavior {

	  public boolean takeControl(){	
		  
		  if(Button.ESCAPE.isDown()) {
		  	return true;
		}
					
		  return false;
	  }

	  public void suppress()
	  {

	  }

	  public void action()
	  {
		  Motor.A.stop();
		  Motor.D.stop();
		  System.out.println("exit");
		  System.exit(0);
	  }
	  
	  public void close() {
		  
	  }	
}
