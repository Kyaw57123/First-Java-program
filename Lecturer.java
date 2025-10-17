public class Lecturer {

        String name;
        int officeNo;

        Lecturer (String name , int officeNo){
            this.name = name;
            this.officeNo =officeNo;
        }


        String getName() {
            return name;
        }

        void reply(Student student) {
            System.out.println(name + " says : Sure "+ student.getName() + " my number is "+ officeNo);
        }

}
