package ex3;

import java.util.Comparator;

public class AppleComparatorByColor implements Comparator<Apple> {
	@Override
	public int compare(Apple apple1, Apple apple2) {

		return apple1.color.compareTo(apple2.color);
	}
}
