package inter01;

public class Test {
	public static void main(String[] args) {
		Remocon re = new Tv(); //업 캐스팅
		re.turnOn();
		re.setVolum(25);
		re.setVolum(5);
		re.turnoOff();
		
		System.out.println("----------------------------");
		
		re = new Audio(); // 업 캐스팅 대상 변경
		re.turnOn();
		re.setVolum(-5);
		re.setVolum(7);
		re.turnoOff(); //오타 존재함
	}
}
