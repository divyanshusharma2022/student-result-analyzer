public class Student {
    private String name, rollNo, grade;
    private int sub1, sub2, sub3, total;
    private double percentage;

    public Student(String name, String rollNo, int sub1, int sub2, int sub3) {
        this.name = name;
        this.rollNo = rollNo;
        this.sub1 = sub1;
        this.sub2 = sub2;
        this.sub3 = sub3;
        calculateResult();
    }

    private void calculateResult() {
        total = sub1 + sub2 + sub3;
        percentage = total / 3.0;

        if (percentage >= 85) grade = "A";
        else if (percentage >= 70) grade = "B";
        else if (percentage >= 50) grade = "C";
        else grade = "F";
    }

    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public int getSub1() { return sub1; }
    public int getSub2() { return sub2; }
    public int getSub3() { return sub3; }
    public int getTotal() { return total; }
    public double getPercentage() { return percentage; }
    public String getGrade() { return grade; }
}
