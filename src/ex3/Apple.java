package ex3;

class Apple {
	String country;
	int weight;
	String color;

	public Apple(String country, int weight, String color) {
		this.country = country;
		this.weight = weight;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Apple{" + "country='" + country + '\'' + ", weight=" + weight + ", color='" + color + '\'' + '}';
	}

}