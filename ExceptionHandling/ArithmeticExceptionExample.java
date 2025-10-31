package ExceptionHandling;

class ArithmeticExceptionExample{
    public static void main(String[] args) {

        System.out.println(" Program Start ");
        try {
            final int NUM = 78/0;
            System.out.println(NUM);
        }catch (ArithmeticException e){
            System.out.println("ArithmeticException");
        }finally{
            System.out.println("Program End ");
        }
    }
}