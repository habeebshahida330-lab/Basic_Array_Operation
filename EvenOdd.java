public class EvenOdd {
    public static void main(String[] args) {
        int[] arr={2,4,3,5};
        int n=arr.length;
        int even=0;
        int odd=0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println(even+"");
        System.out.println(odd+"");
    }
    
}
