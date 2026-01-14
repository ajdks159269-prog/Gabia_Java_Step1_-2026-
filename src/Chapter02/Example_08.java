package Chapter02;

public class Example_08 {

	public static void main(String[] args) {
		
		/*
		 * 1. 피자는 총 5판이 있고, 한 판당 8조각입니다.
		 * 2. 친구는 12명입니다.
		 * 3. 친구 한 명당 먹을 수 있는 피자 조각 수를 계산하세요.
		 * 4. 남는 피자 조각 수를 계산하세요.
		 * 5. 결과를 출력하세요.
		   주어진 입력값이 정해지지않음 Scanner <
		 */
		int pizza=5;
		int slicePerPizza=8;
		int friends=12;
		
		// 총 피자 조각 수
		int totalSlices = pizza * slicePerPizza; //40
		
		//친구 한 명당 먹을 수 있는 피자
		int slicePerFriend = totalSlices / friends;
		System.out.println("친구 한 명당: "+ slicePerFriend + "조각");
		
		//남는 피자 조각
		int leftover = totalSlices % friends;
		System.out.println("남는 조각: "+ leftover + "개");
		
		System.out.println("----------------------------");
		
		
		/*
		 * 1. 사탕은 총 100개가 있습니다.
		 * 2. 학생은 13명입니다.
		 * 3. 학생 한 명당 받을 수 있는 사탕 개수를 계산하세요.
		 * 4. 남는 사탕 개수를 계산하세요.
		 * 5. 결과를 출력하세요.
		 *    출력 형식:
		 *    1인당 사탕: 7개
		 *    남은 사탕: 9개
		 */
		
		 int student=13;
		 int candy=100;
		 
		 int studentPerCandy = candy / student;
		 System.out.println("학생 한명 당: "+ slicePerFriend + "개수");
		 
		 int leftover1 = candy % student;
		 System.out.println("남는 개수: "+ leftover1 + "개");
		
		
		
		

	}

}
