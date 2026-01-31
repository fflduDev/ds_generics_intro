package ex2;

public class TestHarness {
	
	
	public static void main(String[] args) {
		TEST_Generic();
	
	
	}

	public static void TEST_Generic() {
		System.out.println("Thing 1: ");
	
		Thing<String> thing1 = new Thing<>("silly thing");
		thing1.display();

		Thing<Integer> thing2 = new Thing<>(144);
		System.out.println("Thing 2: ");
		thing2.display();
		
	}

}
