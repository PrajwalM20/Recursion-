public class Recursion1{  
    // public static void printNumb(int n){
    //     if (n==0){
    //         return;

    //     }
    //     System.out.println(n);
    //     printNumb(n-1);
    // }
    // public static void main (String args[]){
    //     int n = 5;
    //     printNumb(n);
    // }
     
    // output:
    //5
    //4
    //3
    //2
    //1


      public static void printNumb(int n){
        if (n==6){
            return;

        }
        System.out.println(n);
        printNumb(n+1);
    }
    public static void main (String args[]){
        int n = 1;     //intial value
        printNumb(n);  //1
     }



    //output

    //1
    //2
    //3
    //4
    //5


}
