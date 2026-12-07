package inter10;

public class ABCDTest {
	public static void main(String[] args) {
		D d1 = new D();

		// 여기서부터 시작
		A ia = d1;
		ia.mA();

		System.out.println();

		B ib = d1;
		ib.mB();

		System.out.println();

		C ic = d1;
		ic.mA();
		ic.mB();
		ic.mC();

		System.out.println();

		D d2 = (D) ic;
		d2.mD();

	}
}
