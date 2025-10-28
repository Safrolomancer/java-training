public class Exercise6 
{
    public static void main(String[] args) 
    {
        int x = 3;
        int y = 7;
        
        System.out.println("x contains " + x + " and y contains " + y);

        int temp = x;
        x = y;
        y = temp;

        System.out.println("x contains " + x + " and y contains " + y);
    }
}
