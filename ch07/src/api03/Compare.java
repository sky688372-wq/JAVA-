package api03;

public class Compare {
    public static void main(String[] args) {
        // 비교할 정수 데이터를 Integer 객체로 선언 (오토박싱 적용)
        Integer score1 = 90;
        Integer score2 = 85;
        Integer score3 = 90;
        
        // 1. equals() 메서드
        // - 두 객체의 '값(Value)'이 같은지 비교하여 boolean(true/false) 값을 반환합니다.
        // - score1(90)과 score2(85)의 값이 다르므로 false가 출력됩니다.
        System.out.println("equals(90 vs 85) : " + score1.equals(score2)); // 주석 내용 수정 반영 (score1 vs score2)

        // 2. compareTo() 메서드 (인스턴스 메서드)
        // - 호출한 객체의 값과 전달된 객체의 값을 비교합니다.
        // - 앞의 값이 크면 양수(1), 같으면 0, 작으면 음수(-1)를 반환합니다.
        // - score1(90)이 score2(85)보다 크므로 양수(1)가 출력됩니다.
        System.out.println("compare(90 vs 85) : " + score1.compareTo(score2));

        // 3. Integer.compare() 메서드 (정적(static) 메서드)
        // - 두 기본형 또는 Wrapper 객체의 값을 비교하여 앞의 값이 작으면 음수, 같으면 0, 크면 양수를 반환합니다.
        // - score2(85)와 score1(90)을 비교할 때, 앞의 값(85)이 뒤의 값(90)보다 작으므로 음수(-1)가 출력됩니다.
        System.out.println("Integer.compare(85 vs 90) : " + Integer.compare(score2, score1));
        
    }
}