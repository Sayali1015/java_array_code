import java.util.Scanner;
class EvenArray
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the size of an Array");
		int size = scan.nextInt();
		int [] arr=new int[size];
		System.out.println("Enter the "+arr.length+ " Elements in the array");
		
		for(int i =0; i<arr.length;i++){
			arr[i]=scan.nextInt();
		}
				System.out.println("The result is :" );
				for(int i=0; i<arr.length;i++){
					if(arr[i] % 2==0){
					System.out.println(arr[i]);
				}
				}
	}
}
