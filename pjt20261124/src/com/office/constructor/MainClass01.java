package com.office.constructor;

public class MainClass01 {

	public static void main(String[] args) {
	
		Student01 student1 = new Student01("홍길동", 1, 20, "computer");
		Student01 student2 = new Student01("박찬호", 1, 20, "baseball");
		
		student1.printInfo();
		student2.printInfo();
		
		Student01 student3 = new Student01("박세리", 1, 20);
		
		student3.printInfo();
		
		System.out.println(student2.name);		// 가능
		System.out.println(student2.grade);		// 가능
		//System.out.println(student2.age);		// 불가
		//System.out.println(student2.major);	// 불가
		
		// 생성한 Getter method 를 사용하여 접근 가능
		System.out.println(student2.getAge()); 		// 가능 20
		System.out.println(student2.getMajor()); 	// 가능 baseball
		
		//student2.setAge(21);
		//System.out.println(student2.getAge());		// 가능 21로 변경됨
		
		// 아니 그러면 걍 private 로 하면 안되나?
		// ㄴㄴ 만약에 학생의 나이를 변경하는 권한은 교장님만 할 수 있다.
		// 교장님의 key ==> '1234'
		
		student2.setAge(22,"1234");
		System.out.println(student2.getAge());
		// 이건 변경 가능 : 22
		
		student2.setAge(23,"9999");
		System.out.println(student2.getAge());
		// 이번 변경할 수 없음 권한 문제로 학생의 나이를 변경할 수 없습니다.
	}
}
