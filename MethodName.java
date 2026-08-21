public class MethodName {
    public static String name(String firstname, String lastname) {
        firstname = firstname.toLowerCase();
        lastname = lastname.toLowerCase();

        String nname = Character.toUpperCase(firstname.charAt(0)) + firstname.substring(1)
                + " " + Character.toUpperCase(lastname.charAt(0)) + lastname.substring(1);
        return nname;
    }

    public static void main(String[] args) {
        String result = name("ajIta", "khaNal");
        System.out.println(result);
    }
}