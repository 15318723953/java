public class adminStaff extends employee {
    adminStaff(){
    }
    adminStaff(int id,String name){
        super(id,name);
    }
    void work(){
        System.out.println("管理员在工作");
    }
}
