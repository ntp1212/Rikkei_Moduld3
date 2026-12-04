package Sec7_Ex4;

public class student {
    private String name;
    private int age;
    private String className;
    private Double avgScore;

    public student(String className, int age,  String name,Double avgScore) {
        this.className = className;
        this.age = age;
        this.name = name;
        this.avgScore = avgScore;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age >=0) {
            this.age = age;
        } else {
            System.out.println("Tuoi khong duoc nho hon 0.");
        }
    }

    public String className() {
        return className;
    }

    public void className(String className) {
        this.className = this.className;
    }

    public Double getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(Double avgScore) {
        if(avgScore<0) {
            this.avgScore = avgScore;
        } else {
            System.out.println("Diem trung binh khon duoc nho hon 0.");
        }
    }
    public void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Lớp: " + className);
        System.out.println("Điểm trung bình: " + avgScore);
        System.out.println("--------------------");
    }

}
