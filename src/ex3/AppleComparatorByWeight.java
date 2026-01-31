package ex3;

import java.util.Comparator;

public class AppleComparatorByWeight implements Comparator<Apple> {
	@Override
	public int compare(Apple apple1, Apple apple2) {
		return Integer.compare(apple1.weight, apple2.weight);

	}
}