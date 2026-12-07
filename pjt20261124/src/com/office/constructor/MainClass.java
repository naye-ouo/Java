package com.office.constructor;

public class MainClass {

	public static void main(String[] args) {
		
		// 홍길동
		Student student1 = new Student("홍길동",1,20,"computer"); // 여기 있는 중괄호는 생성자를 호출함
		
//		student1.name = "홍길동";
//		student1.grade = 1;
//		student1.age = 20;
//		student1.major = "computer";
		
		// 박찬호
		Student student2 = new Student("박찬호", 1, 20,"baseball");
		
		// 박세리
		Student student3 = new Student("박세리", 1, 20,"golf");
		
		student1.printInfo(1);
		student2.printInfo(2);
		student3.printInfo(5);
		
		//new Student(); 디폴트 생성자
		//new Student("홍길동");  이름만 생성
		//new Student("홍길동",1,20,"computer"); 4개의 속성을 넣어 생성
		
		Student student4 = new Student("강호동", 1, 20, "씨름");
		
		student4.printInfo(3); // 선언부에서 반환되는 데이터를 반드시 받을 의무는 없음
		// 위와같은 상황은 변수를 받지 않은 상황
		// int rst = student4.printInfo(); 출력하면 10이 나옴
		
		
		
	}
	
}
