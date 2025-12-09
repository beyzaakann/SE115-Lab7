public class StudentDemo {
    public static void main(String[] args) {
        //Before writing any constructor name = null, age = 0 because Java automatically provides a default constructor
        //I do not get any error
        Student std = new Student();
        std.printStudentInfo();
        //Now the printed values are " " and 0, because our explicit default constructor sets these values.

        Student std1 = new Student("Beyza", 19);
        std1.printStudentInfo(); //overloading
// we do not get any error.

    }
}
