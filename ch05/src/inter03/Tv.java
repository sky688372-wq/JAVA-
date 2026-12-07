package inter03;

public class Tv implements Remocon{
	private int volume;
	
	
	
	@Override
	public void setVolum(int volume) { // 최대, 최소값보다 크거나 작으면 해당 값으로 처리
		if (volume > MAX_VOLUME) {
			this.volume = MAX_VOLUME;
		} else if(volume < MIN_VOLUME) {
			this.volume = MIN_VOLUME;
		} else {
			this.volume = volume;
		}
		
		System.out.println("현재 Tv의 불륨 : " + this.volume);
	}
	
	@Override
	public void turnOn() {
		System.out.println("Tv를 킵니다.");
	}
	
	@Override
	public void turnoOff() {
		System.out.println("Tv를 끕니다.");		
	}
	
	
}
