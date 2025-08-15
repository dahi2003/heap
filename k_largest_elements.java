import java.util.ArrayList;
import java.util.PriorityQueue;

public class k_largest_elements {
    public static void main(String[] args) {
        int []arr={2,4,3,6,1,8,9};
        int k=3;
        PriorityQueue<Integer>p=new PriorityQueue<>();
       ArrayList<Integer>ans=new ArrayList<>();
        for(int a:arr){
            p.add(a);
            if(p.size()>k){
            p.poll();}
        }while(!p.isEmpty()){
            ans.add(p.poll());
        }
        System.out.println(ans);;
    }
}
