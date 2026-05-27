package multidimensional;

//create a 3*3 matrix and find only the sum of columns
//input 1 2 3=6
 //     4 5 6=15
//      7 8 9=24

public class matrixsum {
	public static void main(String[] args) {
		int matrix[][]= {{1,2,3},
				{4,5,6},
				{7,8,9}};
		
		for(int i=0;i<3;i++) {
			int sum=0;
			for(int j=0;j<3;j++) {
				sum+=matrix[i][j];
			}
			System.out.println("sum"+(i+1)+"="+sum);
				
		}
		
	}
}
