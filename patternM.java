public class patternM {
    public static void main(String[] args) {
        int row =5;  int col=10;
        for(int i = 1; i < row; i++) 
        {  
            
            for(int j = 1; j <= col; j++) 
            {  
                if(j == col || j==1 || i==j ||i+j==11 ) 
                {  
                    System.out.print("*");  
                }
                else 
                {  
                    System.out.print(" ");  
                }  
            }  
              
             System.out.println();
        }  
    }
    
}
