public class Student {
    public String name;
    public int age;
    public Student(){
        name = " ";
        age = 0;
    }
    public Student(String name, int age){
        this.name = name;
        this.age= age;
    }
    public void printStudentInfo(){
        System.out.println("Student name: " + name);
        System.out.println("Student age: " + age);
    }
}
