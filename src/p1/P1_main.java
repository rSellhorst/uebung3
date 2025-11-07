package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int wuerfel= 7;
    if (wuerfel==1) {
    	System.out.println("gewonnen");
    }
    else if (wuerfel==4) {
    	System.out.println("gewonnen"); 
    }
	else if (wuerfel==2) {
		System.out.println("verloren");
	}
	else if (wuerfel==5) {
    		System.out.println("verloren");
    	}
    else { System.out.println("unklar");
  }
 }
}

