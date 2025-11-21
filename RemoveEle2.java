import java.util.Arrays;
class RemoveEle2 
{
	public static void main(String[] args) 
	{
		int[] arr ={1,2,3,4,5};
		int[] b =new int[arr.length-1];
		
		int pos = 2;
		int j =0;
		for(int i =0; i<arr.length;i++){
			if(i==pos){
				i++;
			}
			b[j++]=arr[i];
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(b));
	}
}

