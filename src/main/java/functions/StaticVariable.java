package functions;

public class StaticVariable {
	int x = 0;
	static int y = 0;
	
	void LearnStatic() {
		x++;
		y++;
		System.out.println("Non Static Variable X = " + x + " & " + "Static Variable y = " + y );
	}

	public static void main(String[] args) {
		StaticVariable k = new StaticVariable();
		k.LearnStatic();
		k.LearnStatic();
		
		System.out.println("Values after declaring a method again");
		StaticVariable l = new StaticVariable();
		l.LearnStatic();
		l.LearnStatic();
		
		System.out.println("Values after declaring a method again");
		StaticVariable m = new StaticVariable();
		m.LearnStatic();
		m.LearnStatic();
	}

}
