package com.office.constructor;

public class Student {

	// 속성(전역변수)			// 초기화 되는 값
	String name;    			// null
	int grade;					// 0
	int age;					// 0
	String major;				// null
	
	// 생성자 : 생성된 객체를 온전히 자리잡게 함
	
	// 생성자 오버로딩(overloading, 과적) : 생성자를 여러개 명시
	// 생성자 오버로딩의 조건은 매개변수의 갯수나 타입이 달라야함
	
	// 생성자를 명시 하지 않아도 컴파일러가 알아서 넣어줌
	// 이걸 default 생성자라고 함
	// 컴파일러가 디폴트 생성자를 만드는 조건은 생성자가 아무것도 없어야함
	
	
	// 아래의 매개변수로 생성된 애들은 지역변수라 생성자 안에서만 사용가능함
	public Student(String name, int grade, int age, String major) {
		System.out.println("constructor");
		
		//전역변수 = 지역변수
		//name = name;
		//grade = grade;
		//age = age;
		//major = major;
		// 원래라면 전역변수 name 의 값에 지역변수 name 의 값을 넣어야하지만
		// 변수의 특징은 제일 가까운 값을 취하기 때문에 지금같은 형태는
		// 지역변수 = 지역변수; 이렇게 되어있기 때문에 printinfo 를 하면 초기화 값이 뜸
		
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
		// 해결하려면 앞에 this. 를 붙이면 전역의 의미를 갖게 됨
		// this. 은 현재 만들어져 있는 객체 자기 자신을 가리키는 키워드이다.
		
	}
	
	public Student(String name) {
		System.out.println("constructor");
		
		this.name = name;
		
	}
	
	
	// 메서드
	// 기능
	public int printInfo(int classNo) {
		System.out.println(classNo + "반 학생 정보");
		System.out.println("Name: " + name);
		System.out.println("Grade: " + grade);
		System.out.println("Age: " + age);
		System.out.println("Major: " + major);
		
		// 데이터를 반환
		return 10;
	}
	
	// 접근 제한자(제어자)
	
	// public : 공개
	// default : 같은 패키지 안에 있는 클래스인 경우에만 공개
	// 접근제한자를 아무것도 명시하지 않으면 그게 default 
	// protected : 상속관계에 있을 때만 공개
	// private : 비공개
	
	// 메서드 이름 : 동사 + 목적어
	// () : 파라미터 받는 곳
	// {...} : 메서드 실행 구문
	// void : 이 부분에는 반환되는 데이터의 타입을 명시
	// void 는 반환하는 데이터가 없음을 명시
	// 만약 정수가 반환되는 거라면 int 등등...

	
}
