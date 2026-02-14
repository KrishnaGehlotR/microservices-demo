package org.dev.microservices.elevators;

interface Animal {
	void eat();
	void makeSound();
}

interface Bird {
	Integer BIRD_LEGS = 2;
	void fly();
}

public class Parrot implements Bird, Animal {

	@Override
	public void eat() {
		System.out.println("Parrots can eat up to 100 gms in a day");

	}

	@Override
	public void makeSound() {
		System.out.println("Parrots make sound of screech");
	}

	@Override
	public void fly() {
		System.out.println("Parrots can fly up to 50 miles in a day");
	}

}
