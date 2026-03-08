public class ownpattern10 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
                for(int k=4;k>=1;k--){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        //System.out.println();
    }
}
