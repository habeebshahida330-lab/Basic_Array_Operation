public class Search {
    public static void main(String[] args) {
        int[] arr={2,3,5,7,4};
        int n=arr.length;
        int k=8;
        boolean found=false;
        for(int i=0;i<n;i++){
            if(k==arr[i]){
                found=true;
                System.out.println("target found:"+arr[i]);
            }
        }
        if(!found){
            System.out.println("target not found");
        }
    }
    
}
