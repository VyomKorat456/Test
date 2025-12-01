import java.util.Arrays;

public class P7 {
    public static <T> void swapElements(T[] array,int i,int j){
        T temp = array[i];
        array[i]=array[j];
        array[j]=temp;
    }
    public static void main(String[] args){
        Integer[] arr = {1,2,3,4,5};
        swapElements(arr,1,3);
        System.out.println(Arrays.toString(arr));
    }
}
