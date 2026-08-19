public class Student {
    String id;
    String name;
    char sex;
    int yob;
    double score;

    public Student(String id, String name, char sex, int yob, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.yob = yob;
        this.sex = sex;

    }

    public int getAge() {
        int currentYear = 2026;
        return currentYear - yob;

    }

    public String getResult() {
        if (score >= 50) {
            return "Pass";

        } else {
            return "Fail";

        }
    }

    public void display() {
        System.out.printf("%-5s %-12s %-5s %-5d %-7.1f %-6s%n",
                id, name, sex, getAge(), score, getResult());


    }
}
