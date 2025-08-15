import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class frequency_sort {
    public static void main(String[] args) {
        int []arr={1,1,1,3,2,2,4};
        PriorityQueue<int[]>mh=new PriorityQueue<>(
                (a,b)->b[1]-a[1]//sorting on frequency
        );
        ArrayList<Integer>ans=new ArrayList<>();
        HashMap<Integer,Integer>h=new HashMap<>();
        for(int i:arr){
            h.put(i, h.getOrDefault(i,0)+1);
        }for(Map.Entry<Integer,Integer>entry:h.entrySet()){
            mh.offer(new int[]{entry.getKey(),entry.getValue()});
        }while(!mh.isEmpty()){
//            ans.add(mh.poll()[0]);return 1234
            int[] top = mh.poll();
            int num = top[0];
            int freq = top[1];
            for (int i = 0; i < freq; i++) {
                ans.add(num);

            }}
        System.out.println(ans);
    }
}
