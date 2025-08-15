import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class k_closest_number {
    public static void main(String[] args) {
        int []arr={5,6,7,8,9};
        int k=3;
        int X=7;
        ArrayList<Integer>ans=new ArrayList<>();
        PriorityQueue<int[]>mh=new PriorityQueue<>(
                (a,b)->b[0]-a[0]//sort by number
        );
        for(int i:arr){
            int key=Math.abs(i-X);
            mh.offer(new int[]{key,i});
            if(mh.size()>k){
             mh.poll();
            }
        }
        for(int[]pair:mh){
            ans.add(pair[1]);
        }
        Collections.reverse(ans);
        System.out.println(ans);
    }
}
