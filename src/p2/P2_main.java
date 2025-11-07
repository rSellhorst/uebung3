package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int a=3;
	int b=4; 
	int c=5;
	int d=6;
	d=0;
	//Eigenschaft E1
	if (a==b) {
		d++;
	}
	//Eigenschaft E2
	if (a==b) {
		d++;
	}
	else if (a==c) {
		d++;
	}
	//Eigenschaft E3
	if (a+b>=c) {
		d++;
		}
	//Eigenschaft E4
	if (a+b+c>=100) {
		d++;
	}
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(d);
	}

}
