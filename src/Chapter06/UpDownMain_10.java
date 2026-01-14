package Chapter06;

import java.util.Scanner;

public class UpDownMain_10 {

	public static void main(String[] args) {
		
		int select;
		String check;
		int count=0;

		// 객체생성
		UpDown updown = new UpDown();

		Scanner scan = new Scanner(System.in);
		
		int collect = updown.random();
		
		while(true) {
			System.out.println("1 ~ 50 사이에 숫자를 맞춰보세요 : ");
			select = scan.nextInt();
			count++;
			if(select < collect) {
				System.out.println("UP");
			}else if(select > collect) {
				System.out.println("DOWN");
			}else if(select == collect) {
				System.out.println(count + "회 만에 " + "정답!");
				break;
			}
		} 
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}




