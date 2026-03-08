public class pattern11 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1; i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

             for(int k=n;k<=1;i--){
               System.out.print("D");
            }
              
        System.out.println();
          }
      for(int i=1;i<=n;i++){
        for(int j=n-i;j>=1;j--){
            System.out.print("*");
        }
        System.out.println();
      }
      for(int i=1;i<=n;i++){
        for(int j=n-1;j>=1;j--){
            System.out.print("$");
        }
        System.out.println();
      }
    }
}
