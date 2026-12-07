package inter07;

public class Driver {
	// 인터페이스 타입으로 구현 객체가 들어올 경우에는 해당 객체의 run()을 실행하고록 함
	public void drive(Vehicle vh) {
		vh.run();
	}

	// main매서드도 정적 매서드이므로 인스턴스 멤버를 사용할 경우 객체를 생성한다.
	public static void main(String[] args) {
		Driver driver = new Driver();
		Bus bus = new Bus();
		Taxi taxi = new Taxi();

		driver.drive(bus);
		driver.drive(taxi);
	}
}
