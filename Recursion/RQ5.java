public class RQ5 {
    public static void towerofHonoi(int n ,String src , String helper ,String Dest ){
        if (n==1){
            System.out.println("transfer disk "+ n +" from "+ src +" to "+Dest);
            return;
        }
        towerofHonoi(n-1,src , helper, Dest);
        System.out.println("transfer disk "+n+" from "+src+" to "+Dest);
        towerofHonoi(n-1,helper,src,Dest);
    }
    public static void main(String args[]){
        int n=3;
        towerofHonoi(n, "s", "H", "D");
    }
}
