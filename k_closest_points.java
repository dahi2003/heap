import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class k_closest_points {
    public static void main(String[] args) {
        int[][] arr = {{1, 2}, {-2, 2}, {5, 8}, {0, 1}};
        int k=3;
        PriorityQueue<int[]> h = new PriorityQueue<>((a, b) -> Integer.compare(distance(b), distance(a)));
         for(int []point:arr){
             h.offer(point);
             if(h.size()>k){
                 h.poll();
             }
         }
         int [][]result=new int[k][2];
         for(int i=0;i<k;i++){
             result[i]=(h.poll());
         }
        System.out.println(Arrays.deepToString(result));
    }
    static int distance(int []point){
        return point[0]*point[0]+point[1]*point[1];
    }
}
