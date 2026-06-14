public class Main {
    public static void main(String[] args) {
       try{
        int a = 10;
        int b = 2;
        int c = a / b;
        System.out.println(c);

       }catch(ArithmeticException e){
        System.out.println("Cannot divide by zero!");
       }
       try{
        int[] numbers = {1, 2, 3};
        System.out.println(numbers[5]);
       }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("IThat array position does not exist!");
       }

       finally{
        System.out.println("This always runs, no matter what");
       }

       
       }
       
    }

