package functions;

public class Constructor {

	int x;
	String name;

	public Constructor(int x) {
		this.x = x;
		this.name = "Karthick";
	}
	
	public Constructor(Constructor y) {
		this.x = y.x;
		this.name = y.name;
	}
	public Constructor(int x, String name) {
		this.x = ++x;
		this.name = name;
	}

	void learnConstructor() {
		System.out.println(x);
		System.out.println(name);
	}

	public static void main(String[] args) {
		Constructor print = new Constructor(28, "Maari");
		print.learnConstructor();

		Constructor print1 = new Constructor(20, "Siva");
		print1.learnConstructor();
		
		Constructor print2 = new Constructor(25);
		print2.learnConstructor();

		Constructor print3 = new Constructor(print);
		print3.learnConstructor();

	}
}
