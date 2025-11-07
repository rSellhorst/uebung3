package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    double guthaben=-8;
    double monEingang=9;
    int rating=5;
    boolean warnhinweis=false;
    boolean negativ=true;
    
    if (guthaben<0) {
    	negativ=true;
    } else {
    	negativ=false;
    }
    System.out.print(negativ);
    
    if (guthaben>0) {
    	rating=rating+3;
    }
    if (guthaben==0) {
    	rating=rating+2;
    }
    if (guthaben<0 && Math.abs(monEingang)>= Math.abs(guthaben)){
    	rating=rating+1;
    }
    if (guthaben<0 && Math.abs(monEingang)<= Math.abs(guthaben)){
    	rating=rating-1;
    }
    System.out.print(rating);
    
    if (guthaben<0 && Math.abs(monEingang)<= Math.abs(guthaben) && rating<0) {
    	warnhinweis=true;
    } else {
    	warnhinweis=false;
    }
    System.out.print(warnhinweis);
	}
}
