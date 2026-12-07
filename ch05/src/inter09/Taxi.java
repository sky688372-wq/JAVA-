package inter09;

public class Taxi implements Vehicle {
	@Override
	public void run() {
		System.out.println("택시가 달립니다.");
	}

	// 기본적인 매서드
	public void checkFair() {
		System.out.println("택시 요금을 정산합니다.");
	}
}
