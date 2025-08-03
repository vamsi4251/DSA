public class palindrome {

    static boolean reverse(int i,String name){
        int n = name.length(); 
        if (i>=n/2) return true;

        
        if(name.charAt(i) != name.charAt(n-i-1)){
            return false;
        }
        return reverse(i+1,name);

    }

    public static void main(String[] args) {
        String name = "madam";
        System.out.println(reverse(0,name));
    }
}
