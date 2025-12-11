class HighPriority extends Thread{
    public void run(){
        for(int i=0;i<=4;i++){
            System.out.println("HighPriority");
            try{
                Thread.sleep(1000); 
            }catch(Exception e){}
        }
    }
}
class LowPriority extends Thread{
    public void run(){
        for(int i=0;i<=4;i++){
            System.out.println("LowPriority");
            try{
                Thread.sleep(1000); 
            }catch(Exception e){}
        }
    }
}
class NormalPriority extends Thread{
    public void run(){
        for(int i=0;i<=4;i++){
            System.out.println("NormalPriority");
            try{
                Thread.sleep(1000); 
            }catch(Exception e){}
        }
    }
}
public class prog3 {
    public static void main(String[] args){
        HighPriority obj1=new HighPriority();
        LowPriority obj2=new LowPriority();
        NormalPriority obj3=new NormalPriority();
        obj1.setPriority(10);
        obj2.setPriority(1);
        obj3.setPriority(8);
        obj1.start();
        obj2.start();
        obj3.start();
    }
}
