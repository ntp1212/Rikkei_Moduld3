package Sec10_Ex4.attendance;

public class Student {
    private int id;
    private String name;

    public Student(String addName) {
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void displayData() {
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
    }

}
