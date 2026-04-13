package classes;

public interface Animal {
	void canSwim();
	void makeSound();
	default void canDie() {
		 System.out.println("All animals will die.....");
	}
	

}
