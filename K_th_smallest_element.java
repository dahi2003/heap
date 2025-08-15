import java.util.Collections;
import java.util.PriorityQueue;

public class K_th_smallest_element{

    static int heap1(int []arr,int k){
        PriorityQueue<Integer>max=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:arr){
            max.add(i);
            if(max.size()>k){
                max.poll();}
        }return max.poll();
    }
    public static void main(String[] args) {
       int []arr={7,10,4,3,20,15};
       heap1(arr,3);
        System.out.println(heap1(arr,3));
    }
}