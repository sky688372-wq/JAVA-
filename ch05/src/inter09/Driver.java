package inter09;

public class Driver {
	public void drive(Vehicle vh) {
		if (vh instanceof Bus) { // 버스 구현 객체라면
			Bus bus = (Bus)vh;
			bus.checkFair();
			bus.run();
			return;
		}
		
		// 해당 객체가 택시라면
		Taxi taxi = (Taxi)vh;
		taxi.run();
		taxi.checkFair();
	}
	
	public static void main(String[] args) {
		Driver dr = new Driver();
		Bus bus = new Bus();
		Taxi taxi = new Taxi();
		
		dr.drive(bus);
		dr.drive(taxi);
		
	}

}
