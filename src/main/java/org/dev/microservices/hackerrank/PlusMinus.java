package org.dev.microservices.hackerrank;

import org.jetbrains.annotations.NotNull;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

public class PlusMinus {

	public static void main(String[] args) {
		Integer[] intArray = { -4, 3, -9, 0, 4, 1 };
		List<Integer> list = Arrays.asList(intArray);
		plusMinus(list);
	}

	public static void plusMinus(@NotNull List<Integer> arr) {
		double pos = 0, neg = 0, zero = 0;
		double n = arr.size();
		for (int i = 0; i < n; i++) {
			if (arr.get(i) > 0) {
				pos++;
			} else if (arr.get(i) < 0) {
				neg++;
			} else {
				zero++;
			}
		}

		DecimalFormat df = new DecimalFormat("#.000000");

		System.out.println(df.format(pos / n));
		System.out.println(df.format(neg / n));
		System.out.println(df.format(zero / n));
	}
}
