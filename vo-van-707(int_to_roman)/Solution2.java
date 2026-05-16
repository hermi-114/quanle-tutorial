import java.util.Scanner;

class Solution2 {
    public static String intToRoman(int num) {
		int[] 	numbers = {	1,   4,    5,   9,   10,   40,  50,   90,  100, 400,  500, 900, 1000};
		String[] romans = {"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};
        String ans = "";
		
		int idx = numbers.length - 1;
		while(idx >= 0){
			int a = num / numbers[idx];
			for(int i = 0; i < a; i++)
				ans += romans[idx];
			
			num %= numbers[idx];
			idx--;
		}
		
		
		return ans;
        
    }
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		String ans = intToRoman(num);
		
		System.out.println(ans);
	}
	
}