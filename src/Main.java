import model.*;
import interfaces.*;

public class Main {

  public static void main(String[] args) {

    Student s = new Student(17, "Anelya", "nazgul@mail.com", "354471");
    Human h = new Employee(25, "Ilyas", "ali@mail.com", 2800, "Developer");

    IStudy study = new Student(18, "Aruzhan", "aru@mail.com", "352702");
    IWork work = new Employee(30, "Dias", "dias@mail.com", 3000, "Manager");

    s.printName();
    System.out.println(s.getStatus());
    s.study();
    s.showStudentId();

    System.out.println("------");

    h.printName();
    System.out.println(h.getStatus());

    System.out.println("------");

    study.study();
    System.out.println(study.getStudentId());

    work.work();
    System.out.println(work.getSalary());
  }
}


