class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int []> res=new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int j=0;res.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=res.get(j)[1]){
                res.get(j)[1]=Math.max(res.get(j)[1],intervals[i][1]);
            }
            else {res.add(intervals[i]);j++;}
        }
        int a[][]=new int[res.size()][2];
        int i=0;
        for(int []x:res){
            a[i++]=x;
        }
        return a;
    }
}
