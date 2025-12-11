public class Teacher {
        int id;
        String name;
        String address;
        float salary; 
    void setId(int id){
        this.id=id;
    }
    int getId(){
        return id;
    }
    void setName(String name){
        this.name=name;
    }
    String getName(){
        return name;
    }
    void setAddress(String address){
        this.address=address;
    }
    String getAddress(){
        return address;
    }
    void setSalary(float salary){
        this.salary=salary;
    }
    float getSalary(){
        return salary;
    }
    public static void main(String[] args){
        Teacher obj=new Teacher();
        obj.setId(10);
        obj.setName("chandan");
        obj.setAddress("Saradhapur");
        obj.setSalary(10000);
        System.out.println(obj.getId());
        System.out.println(obj.getName());
        System.out.println(obj.getAddress());
        System.out.println(obj.getSalary());
    }
}
