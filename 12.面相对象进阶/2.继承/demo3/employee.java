public class employee {
    int id;
    String name;
    employee(){
    }
    employee(int id,String name){
        this.id = id;
        this.name = name;
    }
    int getId(){
        return id;
    }
    String getName(){
        return name;
    }
    void setId(int id){
        this.id = id;
    }
    void setName(String name){
        this.name = name;
    }
    void work(){
        System.out.println("员工在工作");
    }
}
