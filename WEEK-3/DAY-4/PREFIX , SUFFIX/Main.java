public class Main{
    public  static void main(String[] args) {
        int[] a={2,4,6,8,10};
        int len=a.length;
        int[] prefixSum=new int[len];
        prefixSum[0]=a[0];
        for(int i=1;i<a.length;i++){
            prefixSum[i]=prefixSum[i-1]+a[i];
        }
        for(int i=1;i<a.length;i++){
            System.out.print(prefixSum[i]+" ");
        }
    }
}