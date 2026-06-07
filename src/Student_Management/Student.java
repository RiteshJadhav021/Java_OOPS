package Student_Management;

public class Student {
    //initialize the attributes.....
    String name;
    int Roll_no;
    double Marks;

    //created constructor of class Student......
    public Student(String name,int Roll_no,double Marks){
        //this keyword refers the current object....
        this.name=name;
        this.Roll_no=Roll_no;
        this.Marks=Marks;

    }

    public void DisplayInfo(){
        //if you want to see the output of a particular student. that's why we create method...
        System.out.println("Student Name = "+this.name);
        System.out.println("Studdent RollNo ="+this.Roll_no);
        System.out.println("Student Marks ="+this.Marks);
        isPaased(); //called another method inside method...

        System.out.println();
    }

    public void isPaased(){
        //if curr obj marks > than 40 then only passed else failed....
        if(this.Marks > 40){
            System.out.println("Student grade = Passed");
        }
        else{
            System.out.println("Student grade = Failed");
        }

    }

    public void updatedMarks(double newMarks){
        //if u change particular student marks then objname.method name use...
        this.Marks=newMarks;
    }
    public static void main(String[] args){
        Student s1=new Student("Ritesh",21,98);
        Student s2=new Student("Raju",31,35);
        Student s3=new Student("RushiKesh",55,90);
        Student s4=new Student("pravin",23,76);

        s1.DisplayInfo();
        s2.DisplayInfo();
        s3.DisplayInfo();
        s4.DisplayInfo();

        System.out.println("before update marks");
        s4.DisplayInfo();

        System.out.println("after update marks");
        s4.updatedMarks(30);
        s4.DisplayInfo();
    }
}
