package Chapter03.forTest;

import java.util.Scanner;

public class For06 {

	public static void main(String[] args) {
		
		// 1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요
		
		int sum = 0;
		
		for(int i = 1; i<=100;i++) {
			if (i%3==0) {
				sum=sum+i;
			}
			System.out.println("1부터 100까지의 수 중 3의 배수의 합 :"+ sum);
			
			
		}
		
	}

}
  //for문=(반복문 양식 초기값;조건;증가값)