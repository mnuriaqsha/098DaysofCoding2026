import java.util.Scanner;
public class Day98 {
static int ab(int n){
if (n == 1 || n == 2){
return 1;
}
return ab ( n - 1 ) + (n - 2);
}
public static void main(String[]args){
Scanner hi = new Scanner(System.in);

System.out.print("Masukkan jumlah suku: ");  
    int n = hi.nextInt();  
      
    System.out.println("Deretan angka fibonacci: ");  
      
    for (int i = 1; i <= n; i++){  
          
    System.out.print(ab(i)+ " ");  
    }  
}

}
