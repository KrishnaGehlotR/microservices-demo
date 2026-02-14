package org.dev.microservices.elevators;

public interface IElevator {

	public boolean goUp();
	public boolean goDown();
	public int getLevel();
	public void setLevel(int level);
	public boolean canAddLevel(int level);
	
	
}
