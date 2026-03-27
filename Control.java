package hello;

import lejos.hardware.motor.Motor;
import lejos.utility.Delay;

public class Control {

	public void forward() {
		this.forward(0);
	}
	
	public void forward(int delay) {
		Motor.A.backward();
		Motor.D.backward();
		Delay.msDelay(delay);
	}
	
	public void backward() {
		this.backward(0);
	}
	
	public void backward(int delay) {
		Motor.A.forward();
		Motor.B.forward();
		Delay.msDelay(delay);
	}
	
	public void turnLeft(int degree) {
		
	}
}
