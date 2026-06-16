class Teacher {
}

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Demo {

    public Student s1(Teacher t1) {
        return new Student(1, "Jay");
    }

    public static void main(String[] args) {

        Demo obj = new Demo();
        Teacher tobj = new Teacher();

        Student mystudent = obj.s1(tobj);

     //   System.out.println("Id: " + mystudent.id);
        System.out.println("Name: " + mystudent.name);
    }
}