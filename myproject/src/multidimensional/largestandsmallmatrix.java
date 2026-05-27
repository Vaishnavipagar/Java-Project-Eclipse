package multidimensional;

//create a 3*3 matrix and find the largest and smallest number

public class largestandsmallmatrix {
	public static void main(String[] args) {
	int matrix[][]= {{11,22,45},
			{44,55,86},
			{71,8,90}};
	
	int min=matrix[0][0];
	int max=matrix[0][0];
	
	for(int i=0;i<3;i++) {
		for(int j=0;j<3;j++) {
			if(matrix[i][j]<min) {
				min=matrix[i][j];
			}
			if(matrix[i][j]>max) {
				max=matrix[i][j];
			}
			
		}
	}
	System.out.println("Smallest number:"+min);
	System.out.println("largest number:"+max);
	
	}
}
