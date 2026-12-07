package api03;

public class MathPractice {
    public static void main(String[] args) {
        int value = -15;
        int v1 = 82;
        int v2 = 91;
        
        System.out.println("-15의 절댓값 : " + Math.abs(value));
        System.out.println("두 수 중 최댓값 : " + Math.max(v1, v2)); // 최솟값 출력이므로 min으로 수정해도 좋습니다
        System.out.println("두 수 중 최솟값 : " + Math.min(v1, v2));
        
        System.out.println();
        
        double avg = 86.666;
        long roundAvg = Math.round(avg); // round는 long으로 리턴을 한다.
        double ceilVal = Math.ceil(4.1); 
        double floorVal = Math.floor(4.9);
        
        System.out.println("avg 반올림 : " + roundAvg); 
        System.out.print("ceil(4.1) : " + ceilVal + " "); 
        System.out.println("floor(4.9) : " + floorVal); 
        
        System.out.println();
        
        double roundTwo_avg = Math.round(avg * 10) / 10.0;
        System.out.println("소수점 둘째 자리 반올림 : " + roundTwo_avg);
        
        double radius = 5;
        double area = radius * radius * Math.PI;
        
        // 빗변 구하기: 직각삼각형 빗변 = sqrt(밑변^2 + 높이^2)
        double hyp = Math.sqrt(Math.pow(3, 2) + Math.pow(4, 2));
        
        System.out.println("반지름 5인 원의 넓이 : " + area);
        
        // %d 대신 실수형 포맷 %f 사용 (hyp는 double 타입이므로)
        System.out.printf("밑변 %d, 높이 %d인 직각삼각형 빗변의 길이 : %.1f\n", 3, 4, hyp);
        
        // 주사위 번호 뽑기 예시 (1 ~ 6)
        int dice = (int) (Math.random() * 6) + 1;
        System.out.println("주사위 눈 : " + dice);
    }
}