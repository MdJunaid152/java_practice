package com.Arrays;

public class String_Values {

	public static void main(String[] args) {
		String[] names;
		names = new String[5];
		names[0] = "Mohammed";
		names[1] = "Junaid";
		names[2] = "Adil";
		names[3] = "Armaan";
		names[4] = "Prani";

		for (String name : names) {
			System.out.println(name);
		}

	}

}
