package Chapter06;

public class Product {
		
		String name;
		int price;
		float discountRate;
			//객채를 만들 때 클래스 통해 이용
		//생성자  생성자 클래스 / 메서드 퍼블릭
		public Product() {
			// TODO Auto-generated constructor stub 
		}
		
		public Product(String name, int price) {
			super();
			this.name = name;
			this.price = price;
		}



		public Product(String name, int price, float discountRate) {
			this.name = name;
			this.price = price;
			this.discountRate = discountRate;
		}
		
		
		//메서드
		public void showInfo() {
			System.out.println("상품명 : " + name + " | 원가 : " + price + " | 할인율 : " + discountRate + " " + " | 할인된 가격 : " + getDiscountPrice());
		}

		public int getDiscountPrice() {
			return (int) (price - (price * discountRate));
		} 
		
		
}

