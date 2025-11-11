package com.xanghang.encryption;

import java.util.Arrays;

public class Coder {

	public static void main(String[] args) {
	
	String msg = "Hello World! Encrypt This!!";

	int[] ms2 = convertToAscii(msg);
	
	for (int x : ms2) {
		System.out.println(x);
	}
	
	System.out.println(convertToString(ms2));
	
	System.out.println(encrypt(msg));
	System.out.println(decrypt(encrypt(msg)));

	}
	
	private static final int KEY = 10;
	
	
	private static int[] convertToAscii(String input) {		
		
		int[] asciiArray = new int[input.length()];
		char[] characters = input.toCharArray();
		
		for(int x = 0; x < characters.length; x++) {
			asciiArray[x] = (int)characters[x];
		}
		return asciiArray;
	}
	
	private static String convertToString(int[] decrypt) {

		char[] newChar = new char[decrypt.length];

		for(int x = 0; x < newChar.length; x++) {
			newChar[x] = (char)decrypt[x];  
		}
		return String.valueOf(newChar);
	}
	
	
	
	public static String encrypt(String message) {
		
		int[] asciiArray = convertToAscii(message);
		
		for(int x = 0; x < asciiArray.length; x++) {
			asciiArray[x] += KEY;
		}
		return convertToString(asciiArray);
	}

	public static String decrypt(String undo) {
		
		int[] asciiArray = convertToAscii(undo);
		
		for(int x = 0; x < asciiArray.length; x++) {
			asciiArray[x] -= KEY;
		}
		return convertToString(asciiArray);		
	}
	
}