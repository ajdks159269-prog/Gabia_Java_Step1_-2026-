package Chapter03.whileTest;

import java.util.Scanner;

public class Example_07 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu;
		int totalPrice = 0;
		
		
		while(run) {
			System.out.println("\n╔═══════════════════════════════════════╗");
            System.out.println("║            📜 영 수 증 📜             ║");
            System.out.println("╠═══════════════════════════════════════╣");
            System.out.println("║  스마트 카페에서 구매해주셔서        ║");
            System.out.println("║  감사합니다!                        ║");
            System.out.println("╚═══════════════════════════════════════╝\n");
            
            choice = Integer.parseInt(scan.nextLine());
            
            if(choice == 1) { //커피주문
            	System.out.println("주문 수령");
            	count = Integer.parseInt(scan.nextLine());
            			
            System.out.println("온도 선택 (1.HOT / 2.ICE: ");
            temperature = Integer.parseInt(scan.nextLine());
            		
            System.out.println("사이즈 (1. Regular / 2.Large): ");
            size = Integer.parseInt(scan.nextLine());
            
            System.out.println("\n ===커피 주문 내역 === ");
            
            int price = 0;
            String tempStr = "";
            String sizeStr = "";
            
            //if문으로 온도 판단
            if(temperature == 1) {
            	tempStr = "HOT";
            	price = 4000;
            }else if(temperature == 2) {
            	tempStr = "ICE"
            	price = 4500;
            }else {
            	
            }
            }
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            switch (num) {
            case 1.
            System.out.println("커피 주문");
            choice = Integer.parseInt(scan.nextLine());
            for (int >= 1; ) {
            	System.out.println("커피 "+1+ "주문");
            	}
            size = scan.nextLine;
            System.out.println("커피 " + i + "주문이 완료되었습니다.");
            break;
            
            }
		}                

	}

}
