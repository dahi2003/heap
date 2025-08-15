import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class top_k_frequent_numbers {
    public static void main(String[] args) {
        int []arr={1,1,1,3,2,2,4};
        int k=2;
        ArrayList<Integer>ans=new ArrayList<>();
        PriorityQueue<int[]>mh=new PriorityQueue<>(
                (a,b)->b[1]-a[1]// sort by frequency
        );
        HashMap<Integer,Integer>h=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            h.put(arr[i],h.getOrDefault(arr[i],0)+1);
        }
        for(Map.Entry<Integer,Integer>entry:h.entrySet()){
            mh.offer(new int[]{entry.getKey(),entry.getValue()});
        } for(int i=0;i<k && !mh.isEmpty();i++){
            ans.add(mh.poll()[0]);
        }
        System.out.println(ans);
    }
}
