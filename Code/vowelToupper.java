public class vowelToupper {
    public static void main(String[] args) {
        String name ="my name is gopi gorain";
		int i=0;
		int n=name.length();
		while(i<n){
	    if(name.charAt(i)=='a'|| name.charAt(i)=='e'|| name.charAt(i)=='i'|| name.charAt(i)=='o'|| name.charAt(i)=='u' ){
		System.out.print(name.toUpperCase().charAt(i));
	    }else{
	    System.out.print(name.charAt(i));
	    }
		i++;
	}
    }
}
