package inter08;

public class Bus implements Vehicle {
	
	// Vehicle 을 구현했으므로 Vehicle 의 추상 매서드를 재정의(오버라이딩)해야함
	@Override
	public void run() {
		System.out.println("버스가 달립니다.");
	}
	
	// 자식에만 있는 매서드
	public void chaeckFair() {
		System.out.println("승차요금을 체크합니다.");
	}
}
