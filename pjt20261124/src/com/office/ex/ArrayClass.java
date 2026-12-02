package com.office.ex;

public class ArrayClass {

	public static void main(String[] args) {
		
		// 학급 학생 명단 
		// 플레이 리스트
		// 상품 가격표
		// 이런 것들은 단일 데이터를 관리하는게 아닌 묶어서 관리를 함
		// 여러 개의 데이터를 묶음으로 관리하는 것을 '컨테이너 자료형' 이라고 한다.
		// 컨테이너 자료형 : Array, ArrayList, Vector, HashMap ...
		
		// Array(배열)
		// 배열 선언 방법
		
		// 10, 20, 30, 40, 50 -> 하나의 컨테이너로 묶어서 관리하려고 한다.
		// 해당 데이터들의 타입은 int
		
		// 1. 첫번째 방법 : 가장 많이 씀
		int[] nums1 = {10, 20, 30, 40, 50}; // 메모리 공간을 확보하고 데이터를 담음
		
		// 2. 두번째 방법
		int[] nums2 = new int[5]; // 메모리 공간 5개의 방만 확보한 상태
		nums2[0] = 10; // 확보한 방에 방 번호를 기입해서 데이터를 넣음
		nums2[1] = 20;
		nums2[2] = 30;
		nums2[3] = 40;
		nums2[4] = 50;
		
		//3. 세번째 방법
		int[] nums3 = new int[] {10, 20, 30, 40, 50}; // 방을 확보하면서 중괄호를 이용하여 데이터를 바로 담음
		
		// python list == java Array
		
		// 인덱스를 이용한 데이터 조회 및 수정
		
		System.out.println(nums3[0]); // 10
		System.out.println(nums3[4]); // 50
		//System.out.println(nums3[5]); 존재하지 않는 인덱스 데이터 조회는 에러남
		
		nums3[2] = 300; // 수정은 할당 연산자로 재할당 가능
		System.out.println(nums3[2]); // 300
		
		// 배열의 전체 데이터 조회
		String[] strs = {"A", "B", "C", "D", "E", "F"};
		for(int i =  0; i < strs.length; i++) {
			System.out.println(strs[i]);
		}
		//.length 라는 속성은 배열의 길이를 나타내는 속성임
		
		// for ~ each 
		/*
		for (String str : strs) {
			System.out.println(str);
		}
		
		*/
		// 이걸 쓰면 인덱스의 값은 구하지 못함 
		// 괄호 안의 내용
		// ( 배열을 받을 함수 : 리스트 이름 )
		
		// java 에서의 배열은 딱 한가지 데이터 타입만 들어갈 수 있다.
		
		int[] ns = new int[3];
		System.out.println("ns: "+ ns);
		
		int n = 10;
		System.out.println("n: "+ n);
		
		// 배열을 생성만 하고 초기화 하지 않으면 어떻게 될까요?
		int [] classes = new int[5]; // int 정수형의 크기 4byte = 4byte * 5 = 20byte
		for (int i = 0; i < classes.length; i++) {
			System.out.println(classes[i]);
		}
		
		float[] fs = new float[5];
		for (int i = 0; i < fs.length; i++) {
			System.out.println(fs[i]);
		}
		
		
		// 기초데이터 타입의 데이터 복사 : 데이터의 전체가 복사된다 - 깊은 복사
		int number1 = 10;
		int number2 = number1;
		
		// number1 : 10
		// number2 : 10
		
		System.out.println("number1: " + number1); // 10
		System.out.println("number2: " + number2); // 10
		
		number1 = 20;
		
		System.out.println("number1: " + number1); // 20
		System.out.println("number2: " + number2); // 10
		
		
		// 참조 타입의 배열 복사 : 데이터의 껍데기만 복사된다 - 얕은 복사
		
		int[] numbers1 = {10, 20, 30};
		int[] numbers2 = numbers1; // numbers2 는 numbers1 배열의 인덱스 0번의 메모리 주소값을 가지고 있음
		
		for (int i = 0; i < numbers1.length; i++) {
			System.out.println(numbers1[i]); // 10, 20, 30
		}
		
		for (int i = 0; i < numbers2.length; i++) {
			System.out.println(numbers2[i]); // 10, 20, 30
		}
		
		numbers1[1] = 200;
		System.out.println(numbers1[1]); // 200
		
		System.out.println(numbers2[1]); // 200
		
		int[] numbers3 = numbers2;
		numbers3[1] = 2000;
		
		// 깊은 복사를 하고 싶다.
		int[] numbers4 = new int[numbers3.length];
		numbers4[0] = numbers3[0];
		numbers4[1] = numbers3[1];
		numbers4[2] = numbers3[2];
		
		for (int i = 0; i < numbers4.length; i++) {
			System.out.println(numbers4[i]); // 10, 2000, 30
		}
		
		numbers4[1] = 999;
		System.out.println(numbers4[1]); // 999
		System.out.println(numbers3[1]); // 2000
		
		
		
		
	}
	
}
