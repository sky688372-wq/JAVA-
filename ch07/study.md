# Java API 정리: String, StringBuffer, 래퍼 클래스, Math

## 1. `String` 클래스

### (1) `String` 객체의 특징

`String`은 문자열을 다루는 클래스다. `String` 객체가 만들어진 뒤 문자열의 내용을 변경하는 메서드를 호출해도 기존 객체의 내용은 바뀌지 않는다. 변경된 내용을 담은 새로운 문자열이 반환된다.

![String과 StringBuffer의 차이](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch07/images/string-stringbuffer.svg)

### (2) 문자열 생성

문자 배열과 바이트 배열을 이용해 문자열을 만들 수 있다. 배열 전체를 사용할 수도 있고, 시작 위치와 사용할 길이를 지정할 수도 있다.

[문자 배열로 문자열을 만드는 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/CharClass.java)

```java
char[] chars = { 'h', 'e', 'l', 'l', 'o' };

String text1 = new String(chars);
String text2 = new String(chars, 1, 3);

System.out.println(text1); // hello
System.out.println(text2); // ell
```

`byte[]`로 문자열을 만들 때는 문자 인코딩을 고려해야 한다. 문자셋을 지정하지 않는 생성자는 실행 환경의 기본 문자셋을 사용한다.

[바이트 배열로 문자열을 만드는 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/ByteString.java)

```java
byte[] bytes = { 72, 101, 108, 108, 111 };

String text1 = new String(bytes);
String text2 = new String(bytes, 1, 3);

System.out.println(text1); // Hello
System.out.println(text2); // ell
```

### (3) 문자열의 길이와 문자 확인

| 메서드 | 기능 | 반환값 |
|---|---|---|
| `length()` | 문자열의 길이를 반환한다. | `int` |
| `charAt(index)` | 지정한 인덱스의 문자를 반환한다. | `char` |

문자열의 인덱스는 `0`부터 시작한다. 따라서 마지막 문자의 인덱스는 `length() - 1`이다.

[문자열 길이 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/StringLength.java)

```java
String ssn = "040101-3456789";

int length = ssn.length();
System.out.println(length); // 14
```

`charAt()`은 지정한 위치의 문자 하나를 확인할 때 사용한다.

[문자열에서 문자 하나를 확인하는 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/CharAt.java)

```java
String ssn = "011124-4567890";

char genderCode = ssn.charAt(7);
System.out.println(genderCode); // 4
```

### (4) 문자열 비교와 검색

| 메서드 | 기능 | 반환값 |
|---|---|---|
| `equals(value)` | 문자열의 내용을 비교한다. | `boolean` |
| `indexOf(value)` | 문자열에서 지정한 값이 처음 나타나는 위치를 찾는다. | `int` |

`==`는 두 참조가 같은 객체를 가리키는지 비교하고, `equals()`는 문자열의 내용이 같은지 비교한다.

[문자열 비교 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/EqulasString.java)

```java
String str1 = new String("최가을");
String str2 = new String("최가을");

System.out.println(str1 == str2);       // false
System.out.println(str1.equals(str2));  // true
```

`indexOf()`는 찾는 문자열이 없으면 `-1`을 반환한다. 따라서 검색 결과를 확인할 때 `-1`인지 검사할 수 있다.

[문자열 검색 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/IndexOf.java)

```java
String bookTitle = "프로그래밍 java";

int location = bookTitle.indexOf("java");

if (location != -1) {
    System.out.println("java와 관련된 책");
}
```

### (5) 문자열 추출과 변환

| 메서드 | 기능 | 반환값 |
|---|---|---|
| `substring(beginIndex)` | 시작 인덱스부터 끝까지 추출한다. | 새로운 `String` |
| `substring(beginIndex, endIndex)` | 시작 인덱스부터 끝 인덱스 직전까지 추출한다. | 새로운 `String` |
| `replace(oldValue, newValue)` | 지정한 문자열을 다른 문자열로 바꾼다. | 새로운 `String` |
| `toLowerCase()` | 영문자를 소문자로 변환한다. | 새로운 `String` |
| `repeat(count)` | 문자열을 지정한 횟수만큼 반복한다. | 새로운 `String` |

`substring(beginIndex, endIndex)`에서 `endIndex`는 추출 범위에 포함되지 않는다.

[문자열 추출 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/SubString.java)

```java
String email = "winter2026@example.com";
int atIndex = email.indexOf('@');

String id = email.substring(0, atIndex);
String domain = email.substring(atIndex + 1);

System.out.println(id);     // winter2026
System.out.println(domain); // example.com
```

문자열을 변경하는 메서드를 호출해도 기존 문자열은 그대로 유지된다. 결과를 사용하려면 반환값을 변수에 저장해야 한다.

[문자열 치환 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/Replace.java)

```java
String oldText = "이제 가을이 시작됩니다.";
String newText = oldText.replace("가을", "겨울");

System.out.println(oldText); // 이제 가을이 시작됩니다.
System.out.println(newText); // 이제 겨울이 시작됩니다.
```

`repeat()`은 문자열을 반복해서 새 문자열을 만든다. 실습에서는 이를 이용해 문자열 일부를 마스킹한다. 이 메서드는 Java 11부터 사용할 수 있다.

[문자열 반복 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/Repeat.java)

```java
String mark = "*".repeat(5);
System.out.println(mark); // *****
```

대소문자를 구분하지 않고 비교하려면 양쪽 문자열을 같은 대소문자로 변환한 다음 비교할 수 있다.

[대소문자 변환 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/UpLow.java)

```java
String str1 = "Java";
String str2 = "JAVA";

System.out.println(str1.equals(str2)); // false
System.out.println(str1.toLowerCase().equals(str2.toLowerCase())); // true
```

### (6) 문자열과 바이트 변환

`getBytes()`는 문자열을 바이트 배열로 인코딩한다. 바이트 배열을 다시 문자열로 만들 때는 인코딩에 사용한 문자셋과 같은 문자셋을 지정해야 한다.

| 문자셋 | 설명 |
|---|---|
| `UTF-8` | 여러 언어에서 널리 사용하는 문자 인코딩 |
| `MS949` | 한국어 Windows 환경에서 사용되어 온 문자 인코딩 |
| `EUC-KR` | 한국어를 표현하는 문자 인코딩 |

[문자셋 변환 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/GetByte.java)

```java
String text = "안녕하세요.";

byte[] bytes = text.getBytes("UTF-8");
String decodedText = new String(bytes, "UTF-8");

System.out.println(decodedText); // 안녕하세요.
```

실습에서는 기본 문자셋을 확인하기 위해 `Charset.defaultCharset()`도 사용한다. 기본 문자셋은 실행 환경에 따라 달라질 수 있다.

키보드 입력 실습에서는 `System.in.read()`로 바이트를 읽고, 읽은 바이트 배열을 문자열로 변환한다.

[키보드 입력 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/KeyboardString.java)

```java
byte[] bytes = new byte[100];

int count = System.in.read(bytes);
String text = new String(bytes, 0, count - 2);

System.out.println(text);
```

### (7) `String.valueOf()`

`String.valueOf()`는 문자 배열이나 기본형 값 등을 문자열로 변환하는 정적 메서드다. 문자 배열의 일부만 문자열로 만들 때는 시작 인덱스와 길이를 지정할 수 있다.

[문자 배열을 문자열로 변환하는 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api01/Valueof.java)

```java
char[] code = { 'J', 'A', 'V', 'A', '-', '2', '0', '2', '6' };

String full = String.valueOf(code);
String year = String.valueOf(code, 5, 4);

System.out.println(full); // JAVA-2026
System.out.println(year); // 2026
```

## 2. `StringBuffer` 클래스

### (1) `StringBuffer`의 특징

`StringBuffer`는 문자열 내용을 변경할 수 있는 클래스다. `String`과 달리 `append()`, `insert()`, `delete()`, `replace()` 등의 메서드가 기존 객체의 내용을 변경한다.

![String과 StringBuffer의 차이](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch07/images/string-stringbuffer.svg)

### (2) 내용 추가와 삽입

| 메서드 | 기능 | 원본 변경 |
|---|---|---|
| `append(value)` | 문자열 뒤에 값을 추가한다. | 변경한다. |
| `insert(index, value)` | 지정한 위치에 값을 삽입한다. | 변경한다. |

`append()`는 기존 내용의 뒤에 문자열을 이어 붙인다.

[문자열 추가 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/Append.java)

```java
StringBuffer buffer = new StringBuffer("java programming");

buffer.append(" project");
System.out.println(buffer); // java programming project
```

`insert()`는 지정한 인덱스에 값을 삽입한다.

[문자열 삽입 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/Insert.java)

```java
StringBuffer buffer = new StringBuffer("Java 21");

buffer.insert(4, " SE");
System.out.println(buffer); // Java SE 21
```

### (3) 내용 삭제와 교체

| 메서드 | 기능 | 원본 변경 |
|---|---|---|
| `delete(start, end)` | `start`부터 `end` 직전까지 삭제한다. | 변경한다. |
| `replace(start, end, value)` | `start`부터 `end` 직전까지 지정한 값으로 교체한다. | 변경한다. |

[문자열 삭제 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/Delete.java)

```java
StringBuffer phone = new StringBuffer("[KR] 010-1234-5678");

phone.delete(0, 5);
System.out.println(phone); // 010-1234-5678
```

[문자열 교체 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/ReplaceStringBuffer.java)

```java
StringBuffer buffer = new StringBuffer("Hello java");

buffer.replace(5, buffer.length(), " world");
System.out.println(buffer); // Hello world
```

### (4) 내용 추출과 순서 변경

| 메서드 | 기능 | 반환값 및 원본 변경 |
|---|---|---|
| `substring(start)` | 시작 인덱스부터 끝까지 추출한다. | 새로운 `String`을 반환하며 원본은 변경하지 않는다. |
| `substring(start, end)` | 시작부터 끝 인덱스 직전까지 추출한다. | 새로운 `String`을 반환하며 원본은 변경하지 않는다. |
| `reverse()` | 문자 순서를 반대로 바꾼다. | 기존 `StringBuffer`를 변경한다. |

[문자열 순서 변경 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/Reverse.java)

```java
StringBuffer buffer = new StringBuffer("java");

buffer.reverse();
System.out.println(buffer); // avaj
```

`substring()`은 `StringBuffer`의 내용을 추출해 `String`으로 반환한다. `append()`나 `insert()`와 달리 원본 내용은 바뀌지 않는다.

[문자열 추출 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/SubStringBuffer.java)

```java
StringBuffer buffer = new StringBuffer("This is pencil");

String text = buffer.substring(5);
System.out.println(text);   // is pencil
System.out.println(buffer); // This is pencil
```

### (5) `toString()`

`toString()`은 `StringBuffer`의 내용을 `String`으로 변환한다. 문자열 메서드를 이어서 사용하거나 `String` 변수에 저장할 때 활용한다.

[문자열 변환 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api02/ToString.java)

```java
StringBuffer buffer = new StringBuffer("java, Python");

String text = buffer.toString();
System.out.println(text); // java, Python
```

### (6) `String`과 `StringBuffer` 비교

| 구분 | `String` | `StringBuffer` |
|---|---|---|
| 내용 변경 | 기존 객체의 내용을 변경하지 않는다. | 기존 객체의 내용을 변경한다. |
| 메서드 예시 | `replace()`, `toLowerCase()` | `append()`, `insert()`, `delete()` |
| 변경 결과 | 변경된 새 문자열을 반환한다. | 대체로 변경된 자기 자신을 반환한다. |
| 추출 메서드 | `substring()` | `substring()`은 `String`을 반환하며 원본을 바꾸지 않는다. |

## 3. 래퍼 클래스

### (1) 래퍼 클래스란?

래퍼 클래스는 기본형 값을 객체로 다룰 수 있도록 감싸는 클래스다.

| 기본형 | 래퍼 클래스 |
|---|---|
| `int` | `Integer` |
| `float` | `Float` |
| `boolean` | `Boolean` |
| `char` | `Character` |

![래퍼 클래스와 박싱·언박싱](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch07/images/wrapper-boxing.svg)

### (2) 박싱과 언박싱

기본형 값을 래퍼 객체로 바꾸는 것을 **박싱**이라고 한다. 래퍼 객체에서 기본형 값을 꺼내는 것은 **언박싱**이다.

| 구분 | 변환 | 예시 |
|---|---|---|
| 박싱 | 기본형 → 래퍼 객체 | `int` → `Integer` |
| 언박싱 | 래퍼 객체 → 기본형 | `Integer` → `int` |
| 자동 박싱 | 대입 과정에서 자동 변환 | `Integer number = 55;` |
| 자동 언박싱 | 대입이나 연산 과정에서 자동 변환 | `int value = number;` |

[박싱과 언박싱 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/BoxingUnBoxing.java)

```java
Integer number = 55;       // 자동 박싱
int value = number;        // 자동 언박싱

Integer boxed = Integer.valueOf(25); // 명시적 박싱
int unboxed = boxed.intValue();      // 명시적 언박싱
```

산술 연산에 래퍼 객체를 사용하면 필요한 경우 자동 언박싱이 일어난다.

[래퍼 객체 연산 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/BoxingUnBoxing.java)

```java
Integer first = 25;
Integer second = 10;

int sum = first + second;
System.out.println(sum); // 35
```

### (3) 문자열을 기본형 값으로 변환하기

래퍼 클래스의 `parse` 계열 정적 메서드는 문자열을 해당 기본형 값으로 변환한다.

| 메서드 | 반환 타입 | 예시 |
|---|---|---|
| `Integer.parseInt(value)` | `int` | `"10"` → `10` |
| `Float.parseFloat(value)` | `float` | `"3.14"` → `3.14f` |
| `Boolean.parseBoolean(value)` | `boolean` | `"true"` → `true` |

`Boolean.parseBoolean()`은 문자열이 `"true"`와 같을 때 `true`를 반환하며, 그 외의 문자열은 `false`를 반환한다.

[문자열을 기본형으로 변환하는 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/StringToByte.java)

```java
int number = Integer.parseInt("10");
float decimal = Float.parseFloat("3.14f");
boolean flag = Boolean.parseBoolean("true");

System.out.println(number);  // 10
System.out.println(decimal); // 3.14
System.out.println(flag);    // true
```

### (4) `valueOf()`로 래퍼 객체 만들기

`valueOf()`는 값을 래퍼 객체로 변환한다. `Integer.valueOf()`는 문자열이나 기본형 값, 진법을 지정한 문자열을 받을 수 있다.

[래퍼 객체 생성 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/BoxingUnBoxing.java)

```java
Integer number1 = Integer.valueOf(25);
Integer number2 = Integer.valueOf("200");
Integer number3 = Integer.valueOf("1010", 2);

System.out.println(number1); // 25
System.out.println(number2); // 200
System.out.println(number3); // 10
```

마지막 예시의 `2`는 문자열 `"1010"`을 2진수로 해석한다는 뜻이다.

### (5) 래퍼 객체 비교

래퍼 객체의 값을 비교할 때는 `equals()`, `compareTo()`, `Integer.compare()` 등을 사용할 수 있다.

| 메서드 | 비교 결과 |
|---|---|
| `equals(value)` | 두 객체의 값이 같으면 `true`, 다르면 `false` |
| `compareTo(value)` | 비교 대상보다 작으면 음수, 같으면 `0`, 크면 양수 |
| `Integer.compare(a, b)` | 두 정수 값을 비교해 음수, `0`, 양수 중 하나를 반환 |

[래퍼 객체 비교 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/Compare.java)

```java
Integer score1 = 90;
Integer score2 = 85;

System.out.println(score1.equals(score2)); // false
System.out.println(score1.compareTo(score2)); // 양수
System.out.println(Integer.compare(score2, score1)); // 음수
```

비교 메서드의 결과는 부호를 기준으로 해석한다. 음수인지, `0`인지, 양수인지가 비교 결과를 나타낸다.

## 4. `Math` 클래스

### (1) `Math` 클래스의 특징

`Math`는 수학 계산에 사용하는 정적 메서드와 상수를 제공하는 클래스다. 객체를 만들지 않고 `Math.메서드명()` 또는 `Math.상수명` 형태로 사용한다.

### (2) 절댓값, 최댓값, 최솟값

| 멤버 | 기능 | 반환값 |
|---|---|---|
| `Math.abs(value)` | 절댓값을 구한다. | 전달한 값에 해당하는 숫자 타입 |
| `Math.max(a, b)` | 두 값 중 큰 값을 반환한다. | 전달한 값에 해당하는 숫자 타입 |
| `Math.min(a, b)` | 두 값 중 작은 값을 반환한다. | 전달한 값에 해당하는 숫자 타입 |

[Math의 기본 계산 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/MathPractice.java)

```java
int value = -15;
int first = 82;
int second = 91;

System.out.println(Math.abs(value));       // 15
System.out.println(Math.max(first, second)); // 91
System.out.println(Math.min(first, second)); // 82
```

### (3) 반올림, 올림, 내림

| 메서드 | 기능 | 반환값 |
|---|---|---|
| `Math.round(value)` | 반올림한다. | `float` 입력은 `int`, `double` 입력은 `long` |
| `Math.ceil(value)` | 올림한다. | `double` |
| `Math.floor(value)` | 내림한다. | `double` |

[Math의 반올림 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/MathPractice.java)

```java
double value = 86.666;

long rounded = Math.round(value);
double ceiling = Math.ceil(4.1);
double floor = Math.floor(4.9);

System.out.println(rounded);  // 87
System.out.println(ceiling);  // 5.0
System.out.println(floor);    // 4.0
```

소수점 둘째 자리까지 반올림하려면 값에 `100`을 곱해 반올림한 뒤 다시 `100.0`으로 나눈다.

[Math를 이용한 소수점 계산 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/MathPractice2.java)

```java
double value = 95.576;
double rounded = Math.round(value * 100) / 100.0;

System.out.println(rounded); // 95.58
```

### (4) 거듭제곱과 제곱근

| 메서드 | 기능 | 반환값 |
|---|---|---|
| `Math.pow(a, b)` | `a`의 `b` 제곱을 구한다. | `double` |
| `Math.sqrt(value)` | 제곱근을 구한다. | `double` |

[Math를 이용한 제곱근 계산 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/MathPractice.java)

```java
double square = Math.pow(3, 2);
double root = Math.sqrt(square + Math.pow(4, 2));

System.out.println(root); // 5.0
```

### (5) 원주율과 난수

`Math.PI`는 원주율 값을 제공하는 상수다. `Math.random()`은 `0.0` 이상 `1.0` 미만의 난수를 반환한다.

[Math의 원주율과 난수 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/MathPractice.java)

```java
double radius = 5;
double area = radius * radius * Math.PI;

int dice = (int) (Math.random() * 6) + 1;

System.out.println(area);
System.out.println(dice); // 1부터 6까지의 정수
```

### (6) 지정한 범위의 난수 만들기

`min`부터 `max`까지 정수를 포함하는 난수를 만들 때는 다음 공식을 사용한다.

[Math를 이용한 범위 난수 실습 코드](https://github.com/sky688372-wq/JAVA-/blob/main/ch07/src/api03/MathPractice2.java)

```java
static int randomInt(int min, int max) {
    return (int) (Math.random() * (max - min + 1)) + min;
}
```

`max - min + 1`에서 `1`을 더해야 최댓값도 난수 범위에 포함된다. 예를 들어 `randomInt(1, 6)`은 `1`부터 `6`까지의 정수를 반환한다.
