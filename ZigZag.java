import java.util.Arrays;
import java.util.Scanner;
class ZigZag 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of an Array1");
		int size1= sc.nextInt();
		int[] arr1=new int[size1];
		System.out.println("Enter the "+ arr1.length+ " Elements in an Array1");
		for(int i=0; i<arr1.length; i++){
			arr1[i]= sc.nextInt();
		}
		System.out.println("Enter the Size of an Array2");
		int size2= sc.nextInt();
		int[] arr2=new int[size2];
        System.out.println("Enter the "+ arr2.length+ " Elements in an Array2");
		for(int i=0; i<arr2.length; i++){
			arr2[i]= sc.nextInt();
		}
		
		//Creating Array Object arr1+arr2
		int[] arr3=new int[arr1.length+arr2.length];
		int x=0;
		int y=0;
		int z=0;
		while(z<arr3.length){
			if(x<arr1.length){
				arr3[z++]=arr1[x++];
			}
			if(y<arr2.length){
				arr3[z++]=arr2[y++];
			}
		}
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		System.out.println(Arrays.toString(arr3));
	}
}