public class Student {

    String name;
    String classCode;

    public Student(String name, String classCode) {
        this.name = name;
        this.classCode = classCode;
    }

    String getName(){
        return name;
    }
    void talkTo(Student student) {
        System.out.println("===== Student : "+name + "meets Student : " + student.getName()+ "======");
        System.out.println(name + " says: I am "+ name + " from "+ classCode+", can we be friends? ");
        student.reply(this);

    }

    void talkTo (Lecturer lecturer){
        System.out.println("====== Student ; "+name + "meets lecturer :"+lecturer.getName()+"======" );
        System.out.println(name + "says : "+ lecturer.getName() + " may I have your office number ? ");
        lecturer.reply(this);

    }
    void reply(Student student) {
        System.out.println(name+ "says: Hi ,"+ student.getName() + "my name is "+name + " I am from " + classCode);
        System.out.println();
    }

}
