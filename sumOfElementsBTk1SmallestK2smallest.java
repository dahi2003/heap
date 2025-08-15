import java.util.PriorityQueue;

public class sumOfElementsBTk1SmallestK2smallest {
    public static void main(String[] args) {
        int []arr={1,3,12,5,15,11};
        int k1=3;
        int k2=6;
        int ans=0;
        PriorityQueue<Integer>mh=new PriorityQueue<>();
        for(int a:arr) {
            mh.add(a);
        }
        for(int i=0;i<k1;i++){
            mh.poll();
        }for (int i=0;i<k2-k1-1;i++){
            ans+=mh.poll();
        }
        System.out.println(ans);
    }
}
