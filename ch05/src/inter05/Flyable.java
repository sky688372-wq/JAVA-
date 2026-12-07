package inter05;

public interface Flyable {
	default void exercise() {
		System.out.println("하늘을 날다");
	}
}
