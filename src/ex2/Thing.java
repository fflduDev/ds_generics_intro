package ex2;

public class Thing<T> implements ThingInterface<T> {
	
	T firstThing;
 	
	public Thing(T thing) {
		firstThing = thing;
	}
	
	public void display() {
		System.out.println("This thing: " + firstThing);
	}
 
}
