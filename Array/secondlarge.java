public class secondlarge {
    public static void main(String[] args) {
        int arr[] = { 10,5,10 };

        int large = Integer.MIN_VALUE;
        int seclarg = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (large == arr[i]) {
                continue;
            } else if (large < arr[i]) {
                seclarg = large;
                large = arr[i];
             }else if(arr[i]< large && arr[i]> seclarg){
                seclarg = arr[i];
             }
        }
        System.out.println(seclarg);
    }
}
