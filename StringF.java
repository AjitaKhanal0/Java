public class StringF {
    public static void main(String[] args) {
        String z = "Beautiful";

        int originalLength = z.length();
        int lengthAfterAddition = originalLength + 1;
        System.out.println("The original length of " + z + " is " + originalLength);
        System.out.println(lengthAfterAddition);

        System.out.println("the character at position 5 in " + z + " is " + z.charAt(5));
        System.out.println(z.toUpperCase());
        System.out.println(z.toLowerCase());
        System.out.println(z.substring(1, 6));
        System.out.println(z.replace("a", "A"));

        String s = "Sita";
        String e = "Rama";
        if(s.equals(e)){
            System.out.println("both Strings are equal");
        }
        else{
            System.out.println("both Strings are not equal");
        }
    }
}