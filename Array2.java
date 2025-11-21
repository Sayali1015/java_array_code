import java.util.Scanner;
class Array2 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the size of an Array");
		int size = scan.nextInt();
		int [] arr=new int[size];
		System.out.println("Enter the "+arr.length+ " Elements");
		//The Below loop is used to store the elements in the array
		for(int i=0; i<arr.length; i++){
			arr[i]=scan.nextInt();
		}
		// The Below is loop used to access elements from the array
				System.out.println("The result is :" );
				for(int i=0; i<arr.length;i++){
					System.out.println(arr[i]);
				}
	}
}
