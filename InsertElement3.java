import java.util.Arrays;
import java.util.Scanner;
class InsertElement3
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Size of an Array:");
		int size= sc.nextInt();
		int[] arr=new int[size];
		int [] mod = new int[size];
        System.out.println("Enter the "+ arr.length+ " Elements");
		for(int i=0; i<size; i++){
			arr[i]= sc.nextInt();
			
		}
		System.out.println("Enter the Index Position where you want to Insert the Number");
        int pos=sc.nextInt();
		System.out.println("Enter the Element you want to Insert ");
        int ele=sc.nextInt();
		
		if(pos<0 || pos>size-1){
			System.out.println("Invalid Index Position");
		}
		else{
		for (int i=arr.length-1; i>pos; i--){
			arr[i]=arr[i-1];
		}
		mod[pos]=ele;
		for(int i =0; i <pos; i++)
			mod[i]= arr[i]
		System.out.println(Arrays.toString(arr));
			System.out.println(Arrays.toString(mod));
		}		
	}
}