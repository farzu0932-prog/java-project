package arraypackages;

public class ArrayMultidim {

	public static void main(String[] args) {
		int [][] marks= new int[2][2];
		

		marks[0][0]=12;
		marks[0][1]=13;
		marks[1][0]=16;
		marks[1][1]=15;
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.print(marks[i][j]);
			}
			
		}
		

	}

}
