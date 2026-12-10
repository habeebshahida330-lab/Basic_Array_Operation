public class SumOfArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int n=arr.length;
        int sum=0;
        
        for(int i=1;i<n;i++){
            sum+=arr[i];

        }
        System.out.println(sum+"");
    }
}
