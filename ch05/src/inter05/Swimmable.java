package inter05;

public interface Swimmable {
	default void exercise() {
		System.out.println("물속을 수영합니다.");
	}
}
