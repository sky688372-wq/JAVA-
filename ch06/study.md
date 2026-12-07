# 자바 예외 처리: Exception, try-catch, throw와 throws

## 1. 오류와 예외

### (1) 프로그램 오류란?

프로그램을 실행하는 동안에는 예상하지 못한 문제가 발생할 수 있다. 배열에 존재하지 않는 인덱스로 접근하거나 숫자가 아닌 문자열을 숫자로 변환하려는 경우가 그 예다.

자바에서는 이와 같은 문제를 `Error`와 `Exception`으로 나누어 다룬다.

### (2) `Error`와 `Exception`의 차이

| 구분 | 의미 | 예시 |
|---|---|---|
| `Error` | JVM이나 시스템에서 발생하는 심각한 문제 | 메모리 부족 |
| `Exception` | 프로그램 실행 중 발생하며 코드에서 처리할 수 있는 예외 상황 | 클래스를 찾을 수 없음 |

예외 처리는 예외가 발생했을 때 실행할 동작을 지정하는 방법이다. 이를 통해 예외 상황에 대응하고 프로그램의 실행 흐름을 관리할 수 있다.

### (3) 예외 처리의 기본 구조

예외가 발생할 가능성이 있는 코드는 `try` 블록에 작성하고, 예외가 발생했을 때 실행할 코드는 `catch` 블록에 작성한다.

실습에서 사용한 `Class.forName()`은 전달한 이름의 클래스를 찾지 못하면 `ClassNotFoundException`을 발생시킨다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch02.java)

```java
try {
    Class.forName("java.lang.Scanner");
} catch (ClassNotFoundException e) {
    System.out.println("해당하는 클래스가 없습니다.");
} finally {
    System.out.println("프로그램 종료");
}
```

> 예외가 발생하면 `try` 블록의 남은 코드는 건너뛰고, 해당 예외를 처리할 수 있는 `catch` 블록으로 이동한다.

## 2. `Exception` 클래스와 예외 계층 구조

### (1) `Throwable`에서 시작하는 예외 계층

자바에서 오류와 예외는 `Throwable` 클래스를 상속한다. `Throwable`의 주요 하위 클래스는 `Error`와 `Exception`이다.

![자바 예외 클래스 계층도](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch06/images/exception-hierarchy.svg)

`ClassNotFoundException`과 `RuntimeException`은 모두 `Exception` 계열에 속하지만, 상속 경로와 예외 분류는 서로 다르다.

```text
Throwable
├── Error
└── Exception
    ├── ReflectiveOperationException
    │   └── ClassNotFoundException
    └── RuntimeException
        ├── ArrayIndexOutOfBoundsException
        └── NumberFormatException
```

### (2) `Exception` 클래스

`Exception`은 프로그램에서 발생할 수 있는 예외 상황을 나타내는 클래스다. 구체적인 예외 클래스들은 발생 상황에 따라 `Exception` 또는 그 하위 클래스를 상속한다.

예를 들어 `ClassNotFoundException`은 `ReflectiveOperationException`을 거쳐 `Exception`을 상속한다. `ArrayIndexOutOfBoundsException`과 `NumberFormatException`은 `RuntimeException`을 거쳐 `Exception` 계열에 속한다.

### (3) `RuntimeException` 클래스

`RuntimeException`은 실행 중 발생하는 예외들의 부모 클래스다. 이 클래스를 상속하는 예외는 일반적으로 실행 예외라고 부른다.

실습에 등장한 예외 중 다음 두 클래스가 `RuntimeException`의 하위 클래스다.

- `ArrayIndexOutOfBoundsException`
- `NumberFormatException`

`Error`는 `Exception`의 하위 클래스가 아니다. 따라서 `catch (Exception e)`는 `Exception` 계열의 예외를 처리하지만 `Error`까지 처리하지는 않는다.

## 3. 실습에서 만나는 대표적인 예외

### (1) `ClassNotFoundException`

`ClassNotFoundException`은 지정한 이름의 클래스를 찾지 못했을 때 발생한다.

실습의 `trycatch01.java`에서는 존재하는 `java.util.Scanner` 클래스를 찾고, `trycatch02.java`에서는 존재하지 않는 `java.lang.Scanner`를 찾는다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch02.java)

```java
try {
    Class.forName("java.lang.Scanner");
} catch (ClassNotFoundException e) {
    System.out.println("해당하는 클래스가 없습니다.");
}
```

`ClassNotFoundException`은 일반 예외다. 컴파일러가 예외 처리 여부를 확인하므로 `try-catch`로 처리하거나 `throws`로 선언해야 한다.

### (2) `ArrayIndexOutOfBoundsException`

`ArrayIndexOutOfBoundsException`은 배열에서 사용할 수 있는 인덱스 범위를 벗어났을 때 발생한다.

배열의 길이가 4라면 사용할 수 있는 인덱스는 `0`부터 `3`까지다. 인덱스 `4`에 접근하면 실행 중 예외가 발생한다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch04.java)

```java
String[] animals = { "강아지", "고양이", "원숭이", "호랑이" };

try {
    String animal = animals[4];
    System.out.println(animal);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("배열 인덱스 범위를 벗어났습니다.");
}
```

### (3) `NumberFormatException`

`NumberFormatException`은 숫자로 바꿀 수 없는 문자열을 숫자로 변환하려 할 때 발생한다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch04.java)

```java
String animal = "강아지";

try {
    int number = Integer.parseInt(animal);
    System.out.println(number);
} catch (NumberFormatException e) {
    System.out.println("숫자로 바꿀 수 없는 문자열입니다.");
}
```

### (4) 세 예외의 상속 관계와 분류

| 예외 클래스 | 상속 관계 | 분류 | 발생 상황 |
|---|---|---|---|
| `ClassNotFoundException` | `Exception` 계열 | 일반 예외 | 지정한 클래스를 찾지 못함 |
| `ArrayIndexOutOfBoundsException` | `RuntimeException` 계열 | 실행 예외 | 배열 인덱스 범위를 벗어남 |
| `NumberFormatException` | `RuntimeException` 계열 | 실행 예외 | 문자열을 숫자로 변환할 수 없음 |

## 4. 일반 예외와 실행 예외

### (1) 일반 예외

일반 예외는 컴파일러가 예외 처리 여부를 확인하는 예외다. 처리하지 않으면 컴파일 오류가 발생한다.

`ClassNotFoundException`이 실습에서 다룬 일반 예외다. 예외를 직접 처리하거나 `throws`를 사용해 호출한 메서드에 전달해야 한다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch01.java)

```java
try {
    Class.forName("java.util.Scanner");
} catch (ClassNotFoundException e) {
    System.out.println("해당하는 클래스가 없습니다.");
}
```

### (2) 실행 예외

실행 예외는 프로그램 실행 중 발생하는 예외다. 컴파일러가 처리를 강제하지 않지만, 실행 중 문제가 발생하면 프로그램의 흐름이 바뀐다.

실습에서 다룬 실행 예외는 다음과 같다.

- `ArrayIndexOutOfBoundsException`: 배열 인덱스가 범위를 벗어났을 때 발생한다.
- `NumberFormatException`: 숫자로 바꿀 수 없는 문자열을 변환하려 할 때 발생한다.

### (3) 일반 예외와 실행 예외 비교

| 구분 | 일반 예외 | 실행 예외 |
|---|---|---|
| 컴파일러의 처리 확인 | 확인함 | 강제하지 않음 |
| 예외 발생 시점 | 컴파일 단계에서 처리 여부 확인 | 프로그램 실행 중 발생 |
| 실습 예시 | `ClassNotFoundException` | `ArrayIndexOutOfBoundsException`, `NumberFormatException` |

## 5. `try-catch-finally` 예외 처리

### (1) `try`와 `catch`의 기본 구조

```text
try {
    예외가 발생할 수 있는 코드
} catch (예외 클래스 변수) {
    예외가 발생했을 때 실행할 코드
}
```

예외가 발생하지 않으면 `try` 블록이 순서대로 실행된다. 예외가 발생하면 예외가 발생한 지점 아래의 `try` 코드는 건너뛰고, 일치하는 `catch` 블록이 실행된다.

![try-catch-finally 실행 흐름](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch06/images/try-catch-finally-flow.svg)

### (2) 여러 `catch` 블록 사용하기

예외 종류별로 다른 처리가 필요하면 `catch` 블록을 여러 개 작성할 수 있다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch04.java)

```java
try {
    int number = Integer.parseInt(animals[0]);
    System.out.println(number);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("배열 인덱스 오류");
} catch (NumberFormatException e) {
    System.out.println("숫자 변환 오류");
} catch (Exception e) {
    System.out.println("그 밖의 예외");
}
```

부모 예외를 처리하는 `catch`는 자식 예외보다 뒤에 작성해야 한다. `catch (Exception e)`를 먼저 작성하면 뒤에 있는 구체적인 예외 처리 블록에 도달할 수 없어 컴파일 오류가 발생한다.

### (3) `finally` 블록

`finally` 블록은 예외 발생 여부와 관계없이 마지막에 실행할 코드를 작성하는 곳이다. 실습에서는 `catch` 안에서 `return`을 실행하는 경우에도 `finally`가 먼저 실행되는 것을 확인한다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch04.java)

```java
static void returnTest(String[] animals) {
    try {
        String animal = animals[10];
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("인덱스 오류");
        return;
    } finally {
        System.out.println("finally 실행");
    }
}
```

실행 순서는 다음과 같다.

1. 배열 인덱스 예외가 발생한다.
2. `catch` 블록이 실행된다.
3. `return`을 만나 메서드 종료를 준비한다.
4. `finally` 블록이 실행된다.
5. 메서드가 종료된다.

## 6. `throw`와 `throws`

### (1) `throw`: 예외를 직접 발생시키기

`throw`는 예외 객체를 직접 발생시키는 데 사용한다. 다음 코드는 점수가 `0`보다 작거나 `100`보다 크면 `IllegalArgumentException`을 발생시킨다.

[throw 예제 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/throwExample.java)

```java
static void checkScore(int score) {
    if (score < 0 || score > 100) {
        throw new IllegalArgumentException(
            "점수는 0부터 100 사이여야 합니다."
        );
    }

    System.out.println("점수: " + score);
}
```

### (2) `throws`: 예외 전달을 선언하기

`throws`는 메서드에서 발생할 수 있는 예외를 선언한다. 메서드가 예외를 직접 처리하지 않고 호출한 쪽에 전달할 때 사용한다.

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch06.java)

```java
public static void m2() throws ClassNotFoundException {
    Class.forName("java.lang.String2");
}
```

`throws ClassNotFoundException`은 이 메서드에서 발생할 수 있는 예외를 호출한 쪽에 전달한다는 의미다.

### (3) 실습 코드에서 예외가 전달되는 과정

실습의 `m2()`에서 발생한 예외는 `m1()`을 거쳐 `m3()`으로 전달된다. `m3()`에서 `try-catch`로 예외를 처리한다.

![throws로 예외를 호출자에게 전달하는 흐름](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch06/images/throws-propagation.svg)

[실습 코드 전체 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch06/src/trycatch01/trycatch06.java)

```java
public static void m1() throws ClassNotFoundException {
    m2();
}

public static void m2() throws ClassNotFoundException {
    Class.forName("java.lang.String2");
}

public static void m3() {
    try {
        m1();
    } catch (ClassNotFoundException e) {
        System.out.println("해당하는 클래스가 없습니다.");
    }
}
```

```text
m2()에서 예외 발생
    ↓
m1()이 throws로 예외 전달
    ↓
m3()이 try-catch로 예외 처리
```

### (4) `throw`와 `throws` 비교

| 구분 | `throw` | `throws` |
|---|---|---|
| 역할 | 예외를 직접 발생시킨다. | 메서드에서 발생할 예외를 선언한다. |
| 위치 | 메서드 내부 | 메서드 선언부 |
| 예시 | `throw new IllegalArgumentException()` | `void method() throws IOException` |

> `throw`는 예외를 발생시키고, `throws`는 예외를 호출한 쪽으로 전달할 수 있음을 선언한다.

## 7. 실습 코드로 예외 처리 흐름 정리

### (1) 예외가 발생한 위치와 처리한 위치

- `try-catch`는 예외가 발생한 곳에서 직접 처리한다.
- `throws`는 예외 처리를 호출한 메서드에 맡긴다.

### (2) `catch`와 `finally`의 실행 순서

```text
예외가 발생하지 않은 경우:
try → finally

예외가 발생한 경우:
try → catch → finally
```

`try` 또는 `catch`에서 `return`을 만나도 메서드가 종료되기 전에 `finally`가 실행된다.

### (3) 실습 예외 분류

- `ClassNotFoundException`: 일반 예외이므로 처리하거나 `throws`로 선언한다.
- `ArrayIndexOutOfBoundsException`: 배열 인덱스가 범위를 벗어나면 발생하는 실행 예외다.
- `NumberFormatException`: 문자열을 숫자로 변환할 수 없을 때 발생하는 실행 예외다.

### (4) 시험에서 확인할 내용

- 예외가 발생하면 `try` 블록의 남은 문장은 실행되지 않는다.
- 발생한 예외에 맞는 `catch` 블록이 실행된다.
- 부모 예외를 처리하는 `catch`는 자식 예외보다 뒤에 작성한다.
- `finally`는 예외 발생 여부와 관계없이 마지막에 실행된다.
- `throw`는 예외를 발생시키고, `throws`는 예외 전달을 선언한다.
