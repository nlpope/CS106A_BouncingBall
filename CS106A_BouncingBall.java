//CS106A_BouncingBall.java
import acm.program.*;
import acm.graphics.*;
public class CS106A_BouncingBall extends GraphicsProgram {
		/** Size (diameter) of the ball */
	private static final int DIAM_BALL = 30;
	/** Amount Y velocity is increased each cycle as a
	* result of gravity */
	private static final double GRAVITY = 3;
	/** Animation delay or pause time between ball moves */
	private static final int DELAY = 50;
	/** Initial X and Y location of ball */
	private static final double X_START = DIAM_BALL / 2;
	private static final double Y_START = 100;
	/** X Velocity */
	private static final double X_VEL = 5;
	/** Amount Y Velocity is reduced when it bounces */
	private static final double BOUNCE_REDUCE = 0.9;
	/** Starting X and Y Velocties */
	private double xVel = X_VEL;
	private double yVel = 0.0;
	
	/* private instance variable */
	private GOval ball;
	
	public void run()
	{
		setup();
		//Simulation ends when ball goes off right hand
		//end of screen
			while(ball.getX() < getWidth()){
				moveBall();
				checkForCollision();
				pause(DELAY);
			}
			println("donezo");
	}
	
	
	private void setup()
	{
		ball = new GOval(X_START,Y_START, DIAM_BALL,DIAM_BALL);
		ball.setFilled(true);
		add(ball);
	}
	
	
	private void moveBall()
	{
		//increase y vel due to gravity on each cycle
		yVel += GRAVITY;
		ball.move(xVel, yVel);
	}
	
	
	private void checkForCollision()
	{
		//determine if ball has dropped below the floor
		if (ball.getY() > getHeight() - DIAM_BALL){
			//deforming and reforming ball once it hits the floor
			ball.scale(1,0.5);
			yVel = -yVel * BOUNCE_REDUCE;
			pause(75);
			ball.scale(1, 2);
			
			
			
			
			double diff = ball.getY() - (getHeight() - DIAM_BALL);
			
			ball.move(0, -2 * diff);
			
		}
	}
}