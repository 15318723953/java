/**
 * maintainer
 */
public class maintainer extends adminStaff {

    maintainer(){
    }
    maintainer(int id,String name){
        super(id,name);
    }
    void work(){
        System.out.println("维护人员在工作");
    }
}