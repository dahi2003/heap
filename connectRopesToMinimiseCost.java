import java.util.PriorityQueue;

public class connectRopesToMinimiseCost {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int ans=0;
        PriorityQueue<Integer>mh=new PriorityQueue<>();
        for(int a:arr) {
            mh.add(a);
        }
        while(mh.size()>1){
            int first=mh.poll();
            int second=mh.poll();
            int cost=first+second;
            ans+=cost;
            mh.add(cost);
        }
        System.out.println(ans);
    }
}
