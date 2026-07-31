public class lecturer extends teacher {
    lecturer(){
    }
    lecturer(int id,String name){
        super(id,name);
    }
    void work(){
        System.out.println("讲师在工作");
    }
}
