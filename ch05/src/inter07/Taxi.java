package inter07;

public class Taxi implements Vehicle {
	
	// Vehicle 을 구현했으므로 Vehicle 의 추상 매서드를 재정의(오버라이딩)해야함
	@Override
	public void run() {
		System.out.println("택시가 달립니다.");
	}
}
