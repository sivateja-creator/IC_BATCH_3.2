import java.util.Arrays;
public class EquiIndex{
    public static void main(String[] args){
        int a[]={2,2,5,3,1};
        int n=a.length;
        int ts=0;
        for(int num:a){
         ts+=num;
        }
            int ls=0,rs=0;
        for(int i=0;i<n;i++){
             rs=ts-ls-a[i];
        if(ls==rs){
            System.out.println(i);
            return;
        }
        ls+=a[i];
    }
    System.out.println("NO EQUI:");
    }
}

