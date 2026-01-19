package coreJava;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "Selenium";
        String reversed = "";
        System.out.println(input.length() -1);
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        System.out.println(reversed);
    

	}

}
