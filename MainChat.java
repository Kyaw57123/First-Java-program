public class MainChat {

    public static void main(String[] args) {
        Student student1 = new Student("Jame ", "HND-46");
        Student student2 =new Student("Mary " , "HND-48");
        Student student3 = new Student("Diana " , "HND-46");

        Lecturer lecturer = new Lecturer("Mr.Jhon", 95151688);

        student1.talkTo(student2);
        student2.talkTo(student3);
        student3.talkTo(lecturer);

    }

}
