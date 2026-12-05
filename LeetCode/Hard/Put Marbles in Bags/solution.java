class Solution {
    public long putMarbles(int[] weights, int k) {
        int size = weights.length-1;
        int[] bag = new int[size];
        long min=0,max=0;

        for(int i=0;i<bag.length;i++){
            bag[i] = weights[i]+weights[i+1];
        } 

        Arrays.sort(bag);

        for (int j =0;j<k-1;j++){
            min += bag[j];
            max += bag[bag.length-j-1];
        }

        return max-min;
    }
}