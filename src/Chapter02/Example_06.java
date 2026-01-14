package Chapter02;

import java.util.Scanner;

public class Example_06 {

	public static void main(String[] args) {

		// 한 자릿수 숫자를 입력받아 (scan)
		// 숫자가 짝수인지 홀수인지 출력하는 프로그램(삼항 연산자 사용)

		Scanner scan = new Scanner(System.in);
		
		System.out.print("한 자릿수 숫자 입력");
		int number=scan.nextInt(); //5
		
		//Sting result=(number % 2 == 0)? "짝수" : "홀수";
		//System.out.println(result);
		
		int remainder=numder % 2;
		boolean isOdd=remainder == 1;
		
		String result2=isOdd? "홀수":"짝수";
		System.out.println(result2);
		
		
		System.out.println("-------------------------");
		
		// 한 자릿수 숫자를 입력받아 (scan)
		// 숫자가 짝수인지 홀수인지 출력하는 프로그램(삼항 연산자 사용)

		// Scanner scan = new Scanner(System.in);

		// System.out.println("한 자릿수 숫자 입력");
		// int num1 = scan.nextInt();

		// System.out.println("두번째 숫자 입력");
		// int num2 = scan.nextInt();

		// String result = isPositive ? "짝수입니다." : "홀수.";
		// System.out.println(result);

	}

}
