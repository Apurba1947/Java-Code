
public class Strings{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Apurba"); 
        System.out.println(sb);
        // char at index 0;

        System.out.println(sb.charAt(0));
        //set char at index 0
        sb.setCharAt(0, 'S');
        System.out.println(sb);

        // Add char at index 0;
        sb.insert(0, 'S');
        System.out.println(sb);
                                     
        // Delete the extra 
        sb.delete(0, 2);
        System.out.println(sb);
                                
    }
    
}