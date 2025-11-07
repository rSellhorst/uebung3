package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int jahr=2024; 
	boolean schalt=false;
	if (jahr%4==0) {
		schalt=true;
		if (jahr%100==0) {
			schalt=false;
			if(jahr%400==0) {
			schalt=true;
	   } 
	 }
	}
	else {
		schalt=false;
	}
	System.out.print(schalt);
 }
}
