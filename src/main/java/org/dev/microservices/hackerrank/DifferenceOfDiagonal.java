package org.dev.microservices.hackerrank;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DifferenceOfDiagonal {

	public static void main(String[] args) {
		Integer[][] intArr = { { 1, 6, 8 }, { 4, 5, 6 }, { 9, 8, 9 } };
		List<List<Integer>> listArray = Arrays.stream(intArr).map(Arrays::asList).collect(Collectors.toList());
		int diagonalDifference = diagonalDifference(listArray);
		System.out.println(diagonalDifference);
	}

	public static int diagonalDifference(List<List<Integer>> arr) {

		int[][] array = arr.stream().map(l -> l.stream().mapToInt(Integer::intValue).toArray()).toArray(int[][]::new);
		int n = array.length;
		int principalDiagonal = 0;
		int secondaryDiagnoal = 0;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {

				if (i == j) {
					principalDiagonal += array[i][j];
				}

				if ((i + j) == (n - 1)) {
					secondaryDiagnoal += array[i][j];
				}
			}
		}
		return Math.abs(principalDiagonal - secondaryDiagnoal);
	}
}