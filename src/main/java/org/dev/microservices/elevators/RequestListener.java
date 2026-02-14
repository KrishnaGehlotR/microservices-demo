package org.dev.microservices.elevators;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RequestListener implements Runnable {

	@Override
	public void run() {
		while (true) {
			String floorNumberStr = null;
			try {
				BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
				floorNumberStr = bufferedReader.readLine();
			} catch (Exception e) {
				e.printStackTrace();
			}

			if (isValidFloorNumber(floorNumberStr)) {
				System.out.println("User Pressed : " + floorNumberStr);
				Elevator elevator = Elevator.getInstance();
				elevator.addFloor(Integer.parseInt(floorNumberStr));
			} else {
				System.out.println("Floor request Invalid: " + floorNumberStr);
			}
		}
	}

	/**
	 * This method is used to define maximum floors this elevator can process.
	 * 
	 * @param - requested floor
	 * @return true if requested floor is integer and upto two digits. (max floor =
	 *         99)
	 */
	private boolean isValidFloorNumber(String floorNumberStr) {
		return (floorNumberStr != null) && floorNumberStr.matches("\\d{1,2}");
	}

}
