public class Students {
    private String name;
    private int marks;

    private String checkResult() {
        if (marks >= 40) {
            return name + " is pass";
        } else {
            return name + " is fail";
        }
    }

    public static void main(String[] args) {
        Students s = new Students();
        Students t = new Students();

        s.name = "Ajita Khanal";
        s.marks = 45;

        t.name = "swostika Dhakal";
        t.marks = 35;

        String results = s.checkResult();
        String result = t.checkResult();

        System.out.println(results);
        System.out.println(result);
    }
}