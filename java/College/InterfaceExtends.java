interface Teacher{
   public void teach();
   public void prepareLessons();
}
interface Extra extends Teacher{
    public void organize();
}
interface Admin extends Teacher{
    public void academic();
}
class History implements Extra{
    public void teach(){
        System.out.println("Teaches with story");
    }
    public void prepareLessons(){
        System.out.println("Prepare Lessons From Maps");
    }
    public void organize(){
        System.out.println("Give Some Practical Assignments");
    }
} 
class Math implements Admin{
    public void teach(){
        System.out.println("Teaches with story");
    }
    public void prepareLessons(){
        System.out.println("Prepare Lessons From Maps");
    }
    public void academic(){
        System.out.println("Give Some Achademic Activity");
    }
} 
class InterfaceExtends{
    public static void main(String[] args){
        History obj1=new History();
        obj1.teach();
        obj1.prepareLessons();
        obj1.organize();
        Math obj2=new Math();
        obj2.teach();
        obj2.prepareLessons();
        obj2.academic();
    }
}