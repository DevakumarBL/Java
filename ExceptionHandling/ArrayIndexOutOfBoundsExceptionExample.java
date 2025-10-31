package ExceptionHandling;

class ArrayIndexOutOfBoundsExceptionExample {
    public static void main(String[] args) {
        System.out.println(" Program Start ");
        try{
//            int [] arr = {23,34,45,56,67,78,89,90};
            int [] arr=new int[5];
            arr[0]=1;
            arr[1]=1;
            arr[2]=1;
            arr[3]=1;
            arr[4]=1;
            arr[5]=1;

            for (int num : arr){
                System.out.println(num);
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException");
        }finally {
            System.out.println(" Program End ");
        }
    }
}