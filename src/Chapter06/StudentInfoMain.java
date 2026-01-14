package Chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {
		
		//오버로드 생성자
		StudentInfo_06 studentchoi = new StudentInfo_06(1004, "최백설", 9, "일산동구");
		
		//출력 
		System.out.println(studentchoi.studentID);
		System.out.println(studentchoi.grade);
		System.out.println(studentchoi.address);
		System.out.println(studentchoi.getStudentName());
		
		System.out.println();
		//기본 생성자
		StudentInfo_06 studenKim = new StudentInfo_06();
		studenKim.setStudentName("김군");
		System.out.println(studenKim.getStudentName());
		
		studenKim.address = "종로구";
		System.out.println(studenKim.address);
	}

}
