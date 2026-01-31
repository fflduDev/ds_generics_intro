package ex3;

import java.util.Comparator;

public class AppleComparatorByCountry implements Comparator<Apple> {
	@Override
	public int compare(Apple apple1, Apple apple2) {

		return apple1.country.compareTo(apple2.country);
	}
}
