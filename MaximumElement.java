public class MaximumElement {
    public static void main(String[] args) {
        int[] arr={4,7,6,9};
        int n=arr.length;
        int max=0;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max+" ");
    }
    
}
