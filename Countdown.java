public class Main{
    public static void main(String[]args){
        int s=10;
        for(int i=s;i>=0;i--){
        System.out.println("more"+i); 
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e) {
                System.err.println("Countdown Error!");
        }
        }
        System.out.println("Over!");
        
    }
}