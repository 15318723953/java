package statucdeno3;

public class muthArr {
    private muthArr(){
        
    }
    public static int max(stutent[] arr){
        int max = arr[0].getAge();
        for(int i=0;i<arr.length;i++){
            if(arr[i].getAge()>max){
                max = arr[i].getAge();
            }
        }
        return max;
    }
}
