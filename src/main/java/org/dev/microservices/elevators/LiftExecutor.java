package org.dev.microservices.elevators;

public class LiftExecutor {

	public static void main(String[] args) {
		System.out.println("Welcome to MyLift");
		Thread requestListenerThread = new Thread(new RequestListener(), "RequestListener");

		Thread requestProcessorThread = new Thread(new RequestProcessor(), "RequestProcessor");

		Elevator.getInstance().setRequestProcessorThread(requestProcessorThread);

		requestListenerThread.start();
		requestProcessorThread.start();
	}
}
