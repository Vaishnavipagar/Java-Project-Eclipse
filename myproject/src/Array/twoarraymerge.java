package Array;

// Take two arrays and merge them
// input={1,2,3 }and{4,5,6}
//output={1,2,3,4,5,6}
public class twoarraymerge {
	public static void main(String[] args) {
		int a[]= {1,2,3};
		int b[]= {4,5,6};
		int merge[]=new int [a.length+b.length];
		
		for(int i=0;i<a.length;i++) {
			merge[i]=a[i];
		}
		for(int j=0;j<b.length;j++) {
			merge[a.length+j]=b[j];
		}
		System.out.print("Merge Array:");
		for(int i=0;i<merge.length;i++) {
			System.out.print(merge[i]+" ");
		}
		
	}

}
