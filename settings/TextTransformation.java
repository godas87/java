package com.example.app.settings;

public class TextTransformation {

	public static String titleize(String text) {
		String[] words = text.toLowerCase().split(" ");
		String word = "";
		for(int i = 0; i < words.length; i++) {
			String w = words[i];
			if (w.length() > 2) {
				words[i] = w.substring(0, 1).toUpperCase() + w.substring(1, w.length());
			} else if(w.toLowerCase().equals("de") || w.toLowerCase().equals("da")) {
				words[i] = w.toLowerCase();
			}else {
				words[i] = w.toUpperCase();
			}
			word += words[i] + " ";
		}		
		return word.trim();
	}
}
