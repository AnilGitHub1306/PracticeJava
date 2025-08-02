package overRiding;

public class b extends a {

	public void method1() {
		System.out.println(" class b");
	}

//	public String method2() {
//		System.out.println(" class a");
//		String a="asd";
//		return a;
//	}

	public static void main(String[] args) {
		b x = new b();
		x.method1();
	}
}
