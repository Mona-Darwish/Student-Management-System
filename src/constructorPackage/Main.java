package constructorPackage;

public class Main {
    public static void main (String[] args){
        Student s1= new Student("Mona",201,"Sw Testing");
        Student s2=new Student("mai",205,"Developer");

        s1.displayStudentInfo();
        System.out.println("----------------------------------------------------");
        s2.displayStudentInfo();
        s2.updateGpa(5);
    }
}
