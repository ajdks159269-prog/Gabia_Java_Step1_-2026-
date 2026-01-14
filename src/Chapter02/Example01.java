package Chapter02;

public class Example01 {

	public static void main(String[] args) {
		// 534개의 책(books)을 학생(students) 30명에게 똑같은 갯수로 나눠줄 때,
		// 학생당 몇개씩 가지고, 최종적으로 몇개 남는지 구해보기
		
		int books=534;
		int students=30;
		
		// 학생당 한명이 가지는 책의 수
		int booksPerStudents = books / students;
		System.out.println(booksPerStudents);
		
		// 남의 책의 수
		int bookLeft = (books % students);
		System.out.println(bookLeft);
		
		
		int hak = books / students;  
		int na = books % students;   

		System.out.println("학생당: " + hak + "개");
		System.out.println("남는 책: " + na + "개");
		
		
		int age = 25;
		int count = 20;
		
				
	    int agecount = age / count;
	    System.out.println(agecount);


	}

}
