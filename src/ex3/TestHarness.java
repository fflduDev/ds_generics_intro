package ex3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestHarness {

	private static List<Apple> myAppleList = new ArrayList<>();

	public static void main(String[] args) {
		init();
		System.out.println("--apples sorted by weight--");
		TEST_Comparator("ByWeight");
		print();
		System.out.println("--apples sorted by country--");
		TEST_Comparator("ByCountry");
		
		print();

		System.out.println("--apples sorted by color --");
		TEST_Comparator("ByColor");
		print();
	}

	public static void init() {

		myAppleList.add(new Apple("USA", 400, "red"));
		myAppleList.add(new Apple("China", 700, "yellow"));
		myAppleList.add(new Apple("England", 340, "pink"));
		myAppleList.add(new Apple("Australia", 500, "green"));
		myAppleList.add(new Apple("China", 300, "Orange"));
		myAppleList.add(new Apple("China", 400, "yellow"));
		myAppleList.add(new Apple("India", 800, "Red"));

	}

	/*
	 * a comparator IS A AppleComparatorByWeight or ..ByCountry or ..ByColor
	 * 
	 *  each implement the comparator interface
	 * 
	 */
	public static void TEST_Comparator(String choice) {

		Comparator<Apple> comparator;
		
		// Based on the choice , call the appropriate Comparator.
		switch (choice) {
		case "ByWeight":
			comparator = new AppleComparatorByWeight();
			break;
		case "ByCountry":
			comparator = new AppleComparatorByCountry();
			break;
		case "ByColor":
			comparator = new AppleComparatorByColor();
			break;
		default:
			throw new IllegalArgumentException("Invalid choice");
		}

		// Sort the list based on the chosen comparator
		Collections.sort(myAppleList, comparator);

	}

	public static void print() {

		// Print the sorted list
		for (Apple apple : myAppleList) {
			System.out.println("Country: " + apple.country + ", Weight: " + apple.weight + ", Color: " + apple.color);
		}

	}

}
