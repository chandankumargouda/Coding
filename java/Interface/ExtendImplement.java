interface Teacher{
     void teach();
     void prepareLesson();
}
interface Extra extends Teacher{
    public void organize();
}
interface Administrate extends Teacher{
    public void Admin();
}
     class Math implements Administrate{
        public void teach(){
            System.out.println("Teaches us Equations");
        }
        public void prepareLesson(){
            System.out.println("Prepare from books");
        }
        public void Admin(){
            System.out.println("Prepare fro Maps");
        }
    }
     class History implements Extra{
        public void teach(){
            System.out.println("Teaches us Stories");
        }
        public void prepareLesson(){
            System.out.println("Prepare from Maps");
        }
        public void organize(){
            System.out.println("Prepare  Maps");
        }
    }

public class ExtendImplement {
    public static void main(String[] args){
        Math obj1=new Math();
        History obj2=new History();
        obj1.teach();
        obj1.prepareLesson();
        obj1.Admin();
        obj2.teach();
        obj2.prepareLesson();
        obj2.organize();
    }
}
