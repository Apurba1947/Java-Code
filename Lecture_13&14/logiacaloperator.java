public class logiacaloperator {
    public static void main(String[] args) {
        // int a = 10, b = 20, c = 30;
        // System.out.println(a < b && b < c);
        // System.out.println(a < b || b < c);
        // System.out.println(! (a<b ));


        // Bitwise AND Operation(&)
        
        // int a = 5,b = 3;
        // int c = ((a)&(b));
        // System.out.println("Bitwise And is " +c);
          
         //(&&) Boolean Operation 

        //int x = 101, y = 011;
        // if (x > 5 && y > 10) {
        //     System.out.println("Both condition are true");
        // } else {
        //     System.out.println("At least one condition is false");
        // }
         
        // Shift Left Operation

        int a = 5;          // Binary: 0000 0101
        int b = a << 1;     // Shift left by 1 -> 0000 1010
        int c = a << 2;     // Shift left by 2 -> 0001 0100
        
        System.out.println("a = " + a);   // 5
        System.out.println("a << 1 = " + b); // 10
        System.out.println("a << 2 = " + c); // 20
    }
}

    