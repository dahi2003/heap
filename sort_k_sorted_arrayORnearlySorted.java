import java.util.ArrayList;
import java.util.PriorityQueue;

public class sort_k_sorted_arrayORnearlySorted {
    public static void main(String[] args) {
        int []arr={6,5,3,2,8,10,9};
        int k=3;
        ArrayList<Integer>ans=new ArrayList<>();
        PriorityQueue<Integer>p=new PriorityQueue<>();
        for(int i=0;i<arr.length;i++){
            p.add(arr[i]);
            if(p.size()>k){
                ans.add(p.poll());
            }
        }while(!p.isEmpty()){
            ans.add(p.poll());
        }
        System.out.println(ans);
    }
}
