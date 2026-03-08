public class L7A7 {
    public static String decimalToOctal(int decimal)
    {
        if(decimal ==0)
        {
            return "0";
        }

        StringBuilder octal =new StringBuilder();
        while(decimal>0)
        {
            int remainder=decimal%8;
            octal.append(remainder);
            decimal/=8;
        }
        return octal.reverse().toString();
    }
    public static void main(String[] args) {
        int decimalNumber=42;
        String octalNumber=decimalToOctal(decimalNumber);
        System.out.println("Decimal :"+decimalNumber+",Octal:"+octalNumber);
    }
}
