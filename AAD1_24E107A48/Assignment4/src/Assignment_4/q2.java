import java.util.*;
public class q2 {

	public static void main(String[] args) {
		int value =4;
		int[]X= {1,5,4,3,7};
		int[]Y= {2,9,6,7,8};
		for (int i=0;i<X.length;i++) {
			for(int j=0;j<Y.length;j++) {
				if(Math.abs(X[i]-Y[j])==value) {
					System.out.println("("+X[i]+","+Y[j]+")");
				}
				  
					
				
			}
		}
		


	}

}
