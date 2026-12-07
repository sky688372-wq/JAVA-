package inter05;

public class SuperHero implements Flyable, Swimmable {
	@Override
	public void exercise() {
		Flyable.super.exercise();
		Swimmable.super.exercise();
		System.out.println("슈퍼히어로가 지구를 구합니다.");
	}

	public static void main(String[] args) {
		Flyable flyable = new SuperHero();
		Swimmable swimmable = new SuperHero();

		flyable.exercise();

		System.out.println();

		swimmable.exercise();

	}
}
