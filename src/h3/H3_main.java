package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int max=200;
    int fix=150;
    int wartend=9;
    boolean istVoll=true;
    if (fix==max) {
    	istVoll=true;
    } else if (fix<max) {
    	istVoll=false;
    }
    System.out.print(istVoll);
    
    if((fix<max) && (wartend>=(max-fix))) {
    	fix=fix+(max-fix);
    } 
    if((fix<max)&& (wartend<(max-fix))) {
    	fix=fix+wartend;
    }
    else if ((fix<max)&& (wartend<0)){
    	fix=fix;
    }
    System.out.print(fix);
    
    
    }
}
