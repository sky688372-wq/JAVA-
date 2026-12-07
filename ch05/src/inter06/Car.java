package inter06;

public class Car {
	// 필드 
	Tire fL = new HankookTire();
	Tire fR = new HankookTire();
	Tire bL = new HankookTire();
	Tire bR = new HankookTire();
	
	void run() {
		fL.roll();
		fR.roll();
		bL.roll();
		bL.roll();
	}
	
	public static void main(String[] args) {
		Car car = new Car();
		car.run();
		
		System.out.println();
		System.out.println("--- 앞쪽 타이어가 교체");
		System.out.println();
		
		car.fL = new KumhoTire();
		car.fR = new KumhoTire();
		
		car.run();
				
	}
}
