package Chapter03.whileTest;

import java.lang.invoke.ClassSpecializer.Factory;

public class Example_02 {

	public static void main(String[] args) {
		// 팩토리얼 알고리즘
		/*
		 * 5! -> 5x4x3x2x1 => n! -> n*(n-1)*(n-2)*(n-3)*(n-4)
		 */
		int number = 5;
		int factorial = 1; // factorial = factorial * number => factorial *= number

		System.out.println("-----------------------------------------------------");

		// #1 for문을 사용한 팩토리얼 계산
		for (number = 5; number >= 1; number--) {
			factorial *= number; // factorial = factorial * i
		
		}
		

		System.out.println("-----------------------------------------------------");

		// #2 숫자가(number) 0이하가 아닐때까지 반복하는 팩토리얼
		while (number >= 1) {
			factorial *= number;
			number--;

			
			
			

		} // while

		System.out.println("팩토리얼 결과 값: " + factorial);

		System.out.println("-----------------------------------------------------");

		while (true) {
			factorial *= number; // 5*1 4*1
			number--; // 1
			if (number == 0) {
				break;
			}
		}
	}

}
