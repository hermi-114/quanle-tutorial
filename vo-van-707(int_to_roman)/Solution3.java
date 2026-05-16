class Solution3 {
    public static String intToRoman(int num) {
		int[] 	numbers = {	1,   4,    5,   9,   10,   40,  50,   90,  100, 400,  500, 900, 1000};
		String[] romans = {"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};
        StringBuilder ans = new StringBuilder(20);

		for(int i = 12; i > -1; i--){
			while(num >= numbers[i]){
				num -= numbers[i];
				ans.append(romans[i]);
			}
			if(num == 0) break;
		}
		
		
		return ans.toString();
        
    }
	
	public static void main(String[] args){
		int num = 11;
		String ans = intToRoman(num);
		
		System.out.println(ans);
	}
	
}