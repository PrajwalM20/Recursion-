public class RQA11 {
    public static int PlaceTiles(int n , int m){
        if(n==m){
            return 2;
        }
        if(n<m){
            return 1;
        }



        // verticallu 
        int verPlacments = PlaceTiles(n-m, m);
        //horizontally 
        int horizontally = PlaceTiles(n-1, m);
        
        return verPlacments + horizontally;
    }
    public  static void main(String args[]){
        int n =2 ;int m=3;
        System.out.println(PlaceTiles(n, m));
    } 
}
 