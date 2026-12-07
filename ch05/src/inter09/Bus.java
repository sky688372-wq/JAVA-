package inter09;

public class Bus implements Vehicle {
	@Override
	public void run() {
		System.out.println("버스가 달립니다.");
	}
	
	public void checkFair() {
		System.out.println("버스요금을 체크합니다.");
	}
}
