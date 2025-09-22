package constructorPackage;

public class Student {
//attributes
    private String name;
    private int studentId;
    private String major;
    private double gpa;

    //parametrized constructor
    public Student(String name,int studentId,String major){
        this.name=name;
        this.studentId=studentId;
        this.major=major;
        this.gpa=0.0; //default value
    }

    //methods
    public void displayStudentInfo() {
        System.out.println("name:" + this.name);
        System.out.println("studentId:" + this.studentId);
        System.out.println("major:" + this.major);
        System.out.println("gpa:" + this.gpa);
    }
    //update gpa
        public void updateGpa(double gpa){
            System.out.println("Current Gpa:"+ this.gpa);
            this.gpa=gpa;
            System.out.println("updated Gpa:"+ this.gpa);
        }



}
