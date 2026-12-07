package inter03;

public class Audio implements Remocon {
	private int volume;
	
	@Override
	public void setVolum(int vol) { // 최대·최소값보다 크거나 작으면 해당 값으로 처리
		if (vol > MAX_VOLUME) {
			this.volume = MAX_VOLUME;
		} else if (vol < MIN_VOLUME) {
			this.volume = MIN_VOLUME;
		} else {
			this.volume = vol;
		}
		
		System.out.println("현재 Audio 볼륨 : " + this.volume);
	}
	
	@Override
	public void turnOn() {
		System.out.println("Audio를 켭니다.");
	}
	
	@Override
	public void turnoOff() {
		System.out.println("Audio를 끕니다.");
	}
}
