package inter02;

public class RemoconTest {
	public static void main(String[] args) {
		SmartTv stv = new SmartTv();
		Remocon rc = stv; //업 캐스팅 : 부모의 것과 자식의 재정의 된 매서드들만 접근 가능
		
		rc.turnOn();
		rc.setVolum(-3);
		rc.setVolum(2);
		rc.setVolum(11);
		stv.urlSearch("https://www.daim.net/");
		rc.turnoOff();
	}
}
