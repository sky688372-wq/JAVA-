# Java 인터페이스 정리

## 1. 인터페이스란 무엇일까?

인터페이스(Interface)는 클래스가 **어떤 기능을 제공해야 하는지 정해두는 약속**이다. 인터페이스는 기능의 이름과 형태를 선언하고, 실제 동작은 이를 구현하는 클래스가 작성한다.

리모컨을 떠올려 보자. TV와 오디오는 내부 구조가 다르지만, 둘 다 전원을 켜고 끄거나 볼륨을 조절할 수 있다. `Remocon` 인터페이스는 이런 공통 기능의 이름과 규칙을 정할 수 있다.

> 인터페이스는 기능이 **무엇을 해야 하는지** 정하고, 구현 클래스는 **그 기능을 어떻게 수행할지** 정한다.

### (1) 인터페이스는 어떤 역할을 할까?

TV와 오디오가 각각 `Remocon`을 구현하면, 두 클래스는 리모컨 기능을 제공한다는 같은 규칙을 따르게 된다.

![인터페이스 구현과 다형성](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch05/images/interface-polymorphism.svg)

> [Remocon 인터페이스 전체 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Remocon.java) · [TV 구현 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Tv.java) · [Audio 구현 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Audio.java)

```java
public interface Remocon {
    int MAX_VOLUME = 10;
    int MIN_VOLUME = 0;

    void turnOn();
    void turnoOff();
    void setVolum(int volume);
}
```

`Remocon`은 전원 켜기, 전원 끄기, 볼륨 설정 기능을 선언한다. `Tv`와 `Audio`는 이 메서드들을 각 기기의 동작에 맞게 구현한다. 수업 실습 파일의 메서드 이름 `turnoOff`, `setVolum`은 링크된 원본 코드의 철자를 따랐다.

그러면 자연스럽게 이런 의문이 생긴다.

> **추상 클래스도 구현해야 할 메서드를 정할 수 있는데, 인터페이스와는 무엇이 다를까?**

### (2) 추상 클래스와 무엇이 다를까?

둘 다 직접 객체를 만들 수 없고, 하위 타입이 메서드를 구현하도록 요구할 수 있다. 차이는 주로 **공통된 상태와 동작을 물려주는가**, 아니면 **클래스에 기능 규칙을 적용하는가**에 있다.

| 비교 기준 | 추상 클래스 | 인터페이스 |
|---|---|---|
| 중심 역할 | 관련 클래스의 공통 기반 | 클래스가 제공할 기능의 규칙 |
| 관계를 표현할 때 | “A는 B의 한 종류다” | “A는 이 기능을 할 수 있다” |
| 인스턴스 필드 | 가질 수 있음 | 가질 수 없음. 필드는 상수만 가능 |
| 생성자 | 가질 수 있음 | 가질 수 없음 |
| 메서드 구현 | 추상 메서드와 일반 메서드 모두 가능 | 추상 메서드와 `default`, `static` 메서드 등 가능 |
| 클래스에서 적용하는 개수 | 클래스는 클래스 하나만 상속 가능 | 클래스는 인터페이스 여러 개 구현 가능 |

![추상 클래스와 인터페이스 비교](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch05/images/interface-vs-abstract.svg)

수업 실습의 `Device`는 출력 기능을 갖는 기기의 추상 기반이고, `Connectable`은 USB로 연결할 수 있다는 기능 규칙이다. 프린터와 USB 메모리는 서로 다른 기기지만 둘 다 `Device`이면서 `Connectable`일 수 있다.

> [Device.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter11/Device.java) · [Connectable.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter11/Connectable.java) · [Hpprinter.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter11/Hpprinter.java)

아래 코드는 이해하기 쉽도록 세 파일의 내용을 한곳에 모아 보여준다. 실제 Java 파일은 각각 분리되어 있다.

```java
public abstract class Device {
    public abstract void print();
}

public interface Connectable {
    String NAME = "연결방법 : USB";
    void connect();
}

public class Hpprinter extends Device implements Connectable {
    @Override
    public void print() {
        System.out.println("HP프린터 입니다.");
    }

    @Override
    public void connect() {
        System.out.println(NAME + "HP프린터를 연결합니다.");
    }
}
```

`Hpprinter`는 `Device`를 상속해 출력 기기의 공통 타입을 따르고, `Connectable`을 구현해 연결 기능도 제공한다. 추상 클래스와 인터페이스는 함께 사용할 수 있으며 서로 대체 관계가 아니다.

### (3) 인터페이스의 특징은 무엇일까?

#### 인터페이스는 직접 객체를 만들 수 없다

인터페이스는 규칙을 정의하는 타입이므로 `new`로 직접 객체를 만들 수 없다. 구현 클래스의 객체를 만든 뒤 인터페이스 타입으로 참조한다.

> [Remocon을 구현한 TV와 Audio를 다루는 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Test.java)

```java
Remocon remocon = new Tv();
remocon.turnOn();

remocon = new Audio();
remocon.turnOn();
```

`remocon`의 선언 타입은 `Remocon`이고 실제 객체는 처음에는 `Tv`, 다음에는 `Audio`다. 인터페이스를 구현한 객체라면 같은 인터페이스 타입 변수에 대입할 수 있다.

#### 인터페이스는 생성자를 가질 수 없다

인터페이스는 객체를 생성해 인스턴스 필드를 초기화하는 구조가 아니다. 따라서 생성자를 선언할 수 없다. 반면 구현 클래스는 자신의 인스턴스 필드와 객체를 초기화하기 위해 생성자를 가질 수 있다.

#### 클래스는 여러 인터페이스를 구현할 수 있다

Java 클래스는 클래스 하나만 상속할 수 있지만 인터페이스는 여러 개를 구현할 수 있다. 수업 실습의 `SmartTv`는 리모컨 기능과 URL 검색 기능을 함께 제공한다.

> [SmartTv.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter02/SmartTv.java) · [Remocon.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter02/Remocon.java) · [Search.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter02/Search.java)

아래는 클래스 선언부만 줄여서 나타낸 코드다.

```java
public class SmartTv implements Search, Remocon {
    @Override
    public void turnOn() {
        System.out.println("SmartTv를 켭니다.");
    }

    @Override
    public void turnoOff() {
        System.out.println("SmartTv를 끕니다.");
    }

    @Override
    public void urlSearch(String url) {
        System.out.println(url + "을 검색합니다.");
    }

    @Override
    public void setVolum(int volume) {
        System.out.println("현재 SmartTv 볼륨: " + volume);
    }
}
```

`implements Search, Remocon`처럼 쉼표로 인터페이스를 나열한다. 클래스는 나열한 인터페이스가 요구하는 추상 메서드를 모두 구현해야 한다.

### (4) 인터페이스는 언제 사용할까?

서로 다른 클래스에 **같은 방식으로 호출할 기능**이 필요할 때 인터페이스를 사용한다. 버스와 택시는 서로 다른 객체지만, 운전자는 둘 다 `Vehicle`로 받아 `run()`을 호출할 수 있다.

> [Vehicle.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Vehicle.java) · [Driver.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Driver.java) · [Bus.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Bus.java) · [Taxi.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Taxi.java)

아래 두 코드는 각각 `Vehicle.java`와 `Driver.java`에 작성한다.

```java
public interface Vehicle {
    void run();
}

public class Driver {
    public void drive(Vehicle vehicle) {
        vehicle.run();
    }
}
```

`drive()`는 버스인지 택시인지 확인하지 않는다. `Vehicle`을 구현한 객체라면 `run()`을 호출할 수 있기 때문이다.

| 상황 | 인터페이스를 사용하면 좋은 이유 |
|---|---|
| 서로 다른 클래스가 같은 기능을 제공해야 함 | 공통된 메서드 규칙을 적용할 수 있음 |
| 사용하는 코드가 구체 클래스에 묶이지 않도록 하고 싶음 | 매개변수나 변수 타입을 인터페이스로 둘 수 있음 |
| 나중에 구현 클래스를 더 추가할 수 있음 | 기존 호출 코드를 바꾸지 않고 새 구현을 전달할 수 있음 |

> **“이 클래스들은 같은 종류라 공통 상태와 동작을 물려받아야 할까?”** → 추상 클래스
>
> **“이 클래스들은 달라도 같은 기능을 제공해야 할까?”** → 인터페이스

---

## 2. 인터페이스가 가질 수 있는 멤버

인터페이스의 멤버는 클래스와 규칙이 다르다. 특히 필드가 모두 상수라는 점과 메서드 종류를 구분하는 것이 중요하다.

![인터페이스의 멤버](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch05/images/interface-members.svg)

### (1) 상수 필드

인터페이스에서 선언한 필드는 자동으로 `public static final`이 된다. 그래서 선언과 동시에 값을 초기화해야 하며 이후 값을 변경할 수 없다.

> [Remocon의 볼륨 상수 선언 전체 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Remocon.java)

```java
int MAX_VOLUME = 10;
int MIN_VOLUME = 0;
```

위 선언은 다음과 같은 의미다.

> [Remocon.java 전체 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Remocon.java)

```java
public static final int MAX_VOLUME = 10;
public static final int MIN_VOLUME = 0;
```

상수는 객체를 만들지 않고 `Remocon.MAX_VOLUME`처럼 인터페이스 이름으로 접근할 수 있다. 인터페이스에는 객체마다 값이 달라지는 인스턴스 필드를 선언할 수 없다.

### (2) 추상 메서드

인터페이스에서 일반적으로 선언하는 메서드는 기본적으로 `public abstract`다. 메서드 본문이 없고, 구현 클래스가 동작을 작성한다.

> [IStack.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter04/IStack.java) · [FixedStack.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter04/FixedStack.java)

```java
public interface IStack {
    void push(int value);
    int pop();
}
```

`public abstract`는 생략할 수 있다. 따라서 `void push(int value);`도 `public abstract void push(int value);`와 같은 의미다. 구현 클래스는 메서드의 접근 범위를 좁힐 수 없으므로 `public`으로 오버라이딩한다.

### (3) `default` 메서드

`default` 메서드는 인터페이스가 기본 동작까지 제공하는 인스턴스 메서드다. 구현 클래스가 재정의하지 않으면 기본 구현을 그대로 사용할 수 있다.

> [Flyable.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter05/Flyable.java) · [Swimmable.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter05/Swimmable.java) · [SuperHero.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter05/SuperHero.java)

```java
public interface Flyable {
    default void exercise() {
        System.out.println("하늘을 납니다.");
    }
}
```

두 인터페이스가 같은 이름과 매개변수의 `default` 메서드를 제공하면 구현 클래스가 충돌을 해결해야 한다. 실습의 `SuperHero`처럼 `Flyable.super.exercise()`와 `Swimmable.super.exercise()`로 각각의 기본 구현을 호출하거나, 필요한 동작을 직접 작성한다.

### (4) `static` 메서드

인터페이스에도 `static` 메서드를 선언할 수 있다. 이 메서드는 구현 객체가 아니라 인터페이스에 속하므로 인터페이스 이름으로 호출한다. 예를 들어 `Vehicle.description()`처럼 사용한다.

### (5) `private` 메서드

Java 9부터 인터페이스 내부에서 사용할 `private` 메서드를 선언할 수 있다. `default`나 `static` 메서드에서 반복되는 코드를 분리할 때 쓰며, 구현 클래스에서는 직접 호출할 수 없다.

| 멤버 | 핵심 규칙 | 기억할 점 |
|---|---|---|
| 필드 | 자동으로 `public static final` | 상수이며 선언과 동시에 초기화 |
| 추상 메서드 | 기본적으로 `public abstract` | 구현 클래스가 구현 |
| `default` 메서드 | 본문이 있는 인스턴스 메서드 | 구현 클래스에서 재정의 가능 |
| `static` 메서드 | 인터페이스에 속하는 메서드 | 인터페이스 이름으로 호출 |
| `private` 메서드 | 인터페이스 내부 전용 | Java 9 이상에서 사용 가능 |

---

## 3. 인터페이스를 구현하고 사용하기

### (1) `implements`로 구현하기

클래스는 `implements` 키워드로 인터페이스를 구현한다. 구현 클래스는 인터페이스가 선언한 추상 메서드를 모두 작성해야 한다.

> [IStack.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter04/IStack.java) · [FixedStack.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter04/FixedStack.java) · [StackTest.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter04/StackTest.java)

```java
public class FixedStack implements IStack {
    private int[] stack;
    private int top = -1;

    public FixedStack(int size) {
        stack = new int[size];
    }

    @Override
    public void push(int value) {
        if (top == stack.length - 1) {
            System.out.println("스택이 가득 찼습니다.");
            return;
        }
        stack[++top] = value;
    }

    @Override
    public int pop() {
        if (top == -1) {
            System.out.println("스택이 비어 있습니다.");
            return 0;
        }
        return stack[top--];
    }
}
```

인터페이스 `IStack`은 자료를 넣고 꺼내는 기능만 정한다. `FixedStack`은 배열을 사용해 그 기능을 구현한다. 인터페이스는 구현 방식을 강제하지 않으므로 다른 클래스는 연결 리스트 등 다른 자료 구조로 같은 기능을 구현할 수도 있다.

### (2) 인터페이스 타입으로 참조하기

구현 객체를 인터페이스 타입 변수에 대입할 수 있다. 수업 실습에서는 이를 업캐스팅으로 확인했다.

> [IStack 타입으로 FixedStack을 사용하는 실행 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter04/StackTest.java)

```java
IStack stack = new FixedStack(5);
stack.push(10);
System.out.println(stack.pop());
```

변수의 선언 타입은 `IStack`이고 실제 객체는 `FixedStack`이다. 인터페이스 타입 변수로는 `IStack`에 선언된 메서드만 바로 호출할 수 있다. 이렇게 하면 사용하는 쪽 코드가 `FixedStack`의 내부 구현에 덜 의존한다.

---

## 4. 인터페이스로 다형성 이해하기

### (1) 서로 다른 구현 객체를 같은 타입으로 다루기

인터페이스 타입 변수는 그 인터페이스를 구현한 여러 객체를 참조할 수 있다. 같은 메서드를 호출해도 실제 객체가 무엇인지에 따라 오버라이딩된 구현이 실행된다.

> [Remocon 타입으로 TV와 Audio를 차례로 참조하는 코드 보기](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter01/Test.java)

```java
Remocon remocon = new Tv();
remocon.turnOn();

remocon = new Audio();
remocon.turnOn();
```

`remocon.turnOn()`을 호출했을 때 실제 객체가 TV라면 TV의 메서드가 실행되고, 오디오라면 오디오의 메서드가 실행된다.

> **인터페이스 타입은 공통으로 호출할 수 있는 범위를 정하고, 실제 객체는 실행할 구현을 결정한다.**

### (2) 메서드 매개변수에 인터페이스 사용하기

매개변수 타입을 인터페이스로 선언하면, 그 인터페이스를 구현한 어떤 객체든 전달할 수 있다.

> [Driver.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Driver.java) · [Vehicle.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Vehicle.java) · [Bus.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Bus.java) · [Taxi.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter07/Taxi.java)

```java
public void drive(Vehicle vehicle) {
    vehicle.run();
}
```

`Driver`는 버스와 택시를 각각 받는 메서드를 따로 만들 필요가 없다. `Vehicle`을 구현한 객체라면 `drive()`에 전달할 수 있다.

### (3) 인터페이스 타입에서 호출할 수 있는 범위

참조 변수의 타입이 인터페이스라면 그 인터페이스에 선언된 메서드를 호출할 수 있다. 실제 객체의 클래스에만 있는 별도 메서드는 인터페이스 타입 변수를 통해 바로 호출할 수 없다.

> [Vehicle.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter08/Vehicle.java) · [Bus.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter08/Bus.java) · [VeicleTest.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter08/VeicleTest.java)

예를 들어 `Bus`에만 있는 `checkFair()`가 `Vehicle`에 선언되어 있지 않다면 `Vehicle` 타입 변수에서 `checkFair()`를 바로 호출할 수 없다. 공통으로 필요한 기능이라면 인터페이스에 선언하는 것이 적절한지 생각해 볼 수 있다.

---

## 5. 인터페이스 여러 개 구현하고 상속하기

### (1) 클래스가 인터페이스 여러 개 구현하기

클래스는 쉼표로 인터페이스를 나열해 여러 기능 규칙을 한 번에 구현할 수 있다. `SmartTv` 실습이 `Search`와 `Remocon`을 함께 구현하는 예다.

> [SmartTv.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter02/SmartTv.java) · [Search.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter02/Search.java) · [Remocon.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter02/Remocon.java)

아래는 클래스 선언부만 줄여서 나타낸 코드다.

```java
class SmartTv implements Search, Remocon {
    // Search와 Remocon이 요구하는 추상 메서드를 모두 구현
}
```

### (2) 인터페이스가 다른 인터페이스 상속하기

인터페이스는 `extends`를 사용해 다른 인터페이스를 상속할 수 있다. 인터페이스는 여러 인터페이스를 동시에 상속할 수도 있다.

> [A.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter10/A.java) · [B.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter10/B.java) · [C.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter10/C.java) · [D.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter10/D.java)

각 인터페이스는 실제로 별도의 파일에 작성한다.

```java
interface A {
    void mA();
}

interface B {
    void mB();
}

interface C extends A, B {
    void mC();
}
```

`C`는 `mC()`뿐 아니라 `A`의 `mA()`와 `B`의 `mB()`도 이어받는다. 따라서 `C`를 구현하는 클래스는 세 메서드를 모두 구현해야 한다.

![인터페이스 다중 구현과 상속](https://raw.githubusercontent.com/sky688372-wq/JAVA-/main/ch05/images/interface-composition.svg)

### (3) `extends`와 `implements` 순서

클래스가 부모 클래스를 상속하면서 인터페이스도 구현할 때는 `extends`가 먼저 오고 `implements`가 뒤에 온다.

> [Device.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter11/Device.java) · [Connectable.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter11/Connectable.java) · [Hpprinter.java](https://github.com/sky688372-wq/JAVA-/blob/main/ch05/src/inter11/Hpprinter.java)

```java
class Hpprinter extends Device implements Connectable {
    // Device와 Connectable이 요구하는 메서드를 구현
}
```

---

## 6. 추상 클래스와 인터페이스 선택하기

앞에서 본 내용을 상황별로 다시 비교해 보자.

| 설계하려는 것 | 더 잘 맞는 선택 | 이유 |
|---|---|---|
| 여러 클래스가 공통으로 저장할 상태 | 추상 클래스 | 인스턴스 필드를 둘 수 있음 |
| 자식 클래스에 공통 기본 동작 제공 | 추상 클래스 | 일반 메서드와 생성자를 가질 수 있음 |
| 관계없는 클래스에도 같은 기능 규칙 적용 | 인터페이스 | 클래스 계층과 별개로 구현 가능 |
| 한 클래스에 여러 기능 역할 부여 | 인터페이스 | 여러 인터페이스를 구현할 수 있음 |
| 모든 구현체가 같은 기능을 제공하도록 강제 | 인터페이스 | 추상 메서드 구현을 요구할 수 있음 |

> 추상 클래스는 **공통점을 모아 만든 부모**, 인터페이스는 클래스가 맡을 수 있는 **기능 역할의 약속**이라고 기억하면 구분하기 쉽다.

둘은 함께 사용할 수 있다. 예를 들어 프린터는 `Device`라는 공통 부모를 상속하면서 `Connectable`과 같은 기능 인터페이스도 구현할 수 있다.

---

## 7. 시험에 자주 나오는 포인트

| 확인할 내용 | 기억할 점 |
|---|---|
| 인터페이스 구현 키워드 | 클래스는 `implements` 사용 |
| 인터페이스 상속 키워드 | 인터페이스는 `extends` 사용 |
| 클래스의 상속과 구현 순서 | `extends 부모클래스 implements 인터페이스` |
| 인터페이스 필드 | 모두 `public static final` 상수 |
| 일반 추상 메서드 | 기본적으로 `public abstract`, 구현 클래스에서 `public`으로 구현 |
| 생성자와 객체 생성 | 인터페이스는 생성자와 직접 객체 생성 불가 |
| 다중 관계 | 클래스는 여러 인터페이스 구현 가능, 인터페이스도 여러 인터페이스 상속 가능 |
| 인터페이스 타입 변수 | 선언된 인터페이스 멤버만 바로 호출 가능 |
| `default` 메서드 충돌 | 구현 클래스가 오버라이딩해 해결 |

> **추상 클래스는 공통 상태와 구현을 물려주고, 인터페이스는 타입이 달라도 공통 기능을 약속한다.** 문제에서 “무엇을 공유하는가?”와 “어떤 기능을 할 수 있는가?”를 구분해 보자.
