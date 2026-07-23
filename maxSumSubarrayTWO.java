public class maxSumSubarrayTWO {
    public static void maxSum(int a[]){
         int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[a.length];
        prefix[0] = a[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = prefix[i-1]+a[i];
        }
         for(int i=0;i<a.length;i++){
            int start = i;
            for(int j=i;j<a.length;j++){
                int end = j;
                 currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];
                  if(currSum>maxSum){
                    maxSum = currSum;
                }
            }
         }
         System.out.println("Max Sum :"+maxSum);
    }
    public static void main(String[] args) {
        int a[] = {2,4,6,8,10};
        maxSum(a);
    }
}
