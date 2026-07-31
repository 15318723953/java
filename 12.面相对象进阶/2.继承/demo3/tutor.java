public class tutor extends teacher {
    tutor(){
    }
    tutor(int id,String name){
        super(id,name);
    }
    void work(){
        System.out.println("导师在工作");
    }
}
