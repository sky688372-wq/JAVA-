package inter08;

public class VeicleTest {
	public static void main(String[] args) {
		Vehicle vc = new Bus(); // 업캐스팅 객체 생성
		
		vc.run(); // 업 캐스팅된 상태에서 매서드 호출
		
		// 다운 캐스팅
		Bus bus = (Bus)vc;
		
		bus.run();
		bus.chaeckFair();
	}
}
