import java.util.Scanner;
class CountArray
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the size of an Array");
		int size = scan.nextInt();
		int [] arr=new int[size];
		int count=0;
		System.out.println("Enter the "+arr.length+ " Elements in the array");
		
		for(int i =0; i<arr.length;i++){
			arr[i]=scan.nextInt();
		}
				for(int i=0; i<arr.length;i++){
				count++;
				}
				System.out.println("The count of any array is :  " + count);
				
	}
}
