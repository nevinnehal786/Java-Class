package javacls;

public class MatrixSample {
	public static void main(String[] args) {

		int[][] firstMatrix = {
				{1, 2, 3},
				{4, 5, 6},
				{7, 8, 9}
		};

		int[][] secondMatrix = {
				{9, 8, 7},
				{6, 5, 4},
				{3, 2, 1}
		};

		int[][] sum = new int[3][3];

		// Addition logic
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				sum[i][j] = firstMatrix[i][j] + secondMatrix[i][j];
			}
		}

		// Print result
		System.out.println("Sum of matrices:");
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.print(sum[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("#############");

		//multiplication matrix


		int[][] zMatrix = {
				{1, 2, 3},
				{4, 5, 6},
				{7, 8, 9}
		};

		int[][] xMatrix = {
				{9, 8, 7},
				{6, 5, 4},
				{3, 2, 1}
		};

		int[][] result = new int[3][3];

		// Multiplication logic
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				for(int k = 0; k < 3; k++) {
					result[i][j] += zMatrix[i][k] * xMatrix[k][j];
				}
			}
		}

		// Print result
		System.out.println("Result of multiplication:");
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				System.out.print(result[i][j] + " ");
			}
			System.out.println();
		}
	}

}



