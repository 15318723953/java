public class teacher extends employee {
    teacher(){
    }
    teacher(int id,String name){
        super(id,name);
    }
    void work(){
        System.out.println("教师在工作");
    }
}
