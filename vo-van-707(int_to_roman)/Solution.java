class Solution {
    public static String intToRoman(int num) {
		int[] 	numbers = { 1,   5,  10,  50,  100, 500, 1000};
		String[] romans = {"I", "V", "X", "L", "C", "D", "M"};
        String ans = "";
		
		int idx = 6;
        while(num >= 1){
			if(num == 1){
				ans = ans + "I";
				break;
			}
			
            int a = num / numbers[idx];
			if(a < 1){
				idx -= 2;
				continue;
			}
			if(a == 9){
				ans = ans + romans[idx] + romans[idx+2];
			}
			else if(a == 4){
				ans = ans + romans[idx] + romans[idx+1];
			}
			else{
				if(a >= 5){
					ans = ans + romans[idx+1];
					num %= numbers[idx+1];
					a -= 5;
				}
				for(int i = 0; i < a; i++)
					ans += romans[idx];
			}
			
			num %= numbers[idx];
			
        }
		
		return ans;
        
    }
	
	public static void main(String[] args){
		int num = 4;
		String ans = intToRoman(num);
		
		System.out.println(ans);
	}
	
}