package inter11;

public class Hpprinter extends Device  implements Connectable{
	@Override
	public void connect() {
		System.out.println(NAME + "HP프린터를 연결합니다.");
	}
	
	@Override
	public void print() {
		System.out.println("HP프린터 입니다.");
	}
}
