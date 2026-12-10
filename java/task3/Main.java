class School {

  private int students;
  private int teachers;

  public School() {
    this(0, 0);
  }

  public School(int students, int teachers) {
    this.students = students;
    this.teachers = teachers;
  }

  public int GetStudents() {
    return students;
  }

  public int GetTeachers() {
    return teachers;
  }

  public double GetRatio() {
    if (teachers == 0) {
      return 0.0;
    }

    return (double) students / teachers;
  }

  public void Display() {
    System.out.println("Students: " + students);
    System.out.println("Teachers: " + teachers);
  }
}

class Gymnasium extends School {

  private int isGymnasium;

  public Gymnasium() {
    super();
    this.isGymnasium = 0;
  }

  public Gymnasium(int students, int teachers, int isGymnasium) {
    super(students, teachers);
    this.isGymnasium = isGymnasium;
  }

  @Override
  public double GetRatio() {
    double ratio = super.GetRatio();

    if (isGymnasium == 1) {
      return ratio * 2;
    }

    return ratio;
  }

  @Override
  public void Display() {
    super.Display();

    System.out.println("Is gymnasium: " + isGymnasium);
  }
}

abstract class EducationDepartment {

  public abstract double GetAverageRatio();

  public abstract void Display();
}

class SchoolDepartment extends EducationDepartment {

  private School school1;
  private School school2;

  public SchoolDepartment(School school1, School school2) {
    this.school1 = school1;
    this.school2 = school2;
  }

  @Override
  public double GetAverageRatio() {
    return (school1.GetRatio() + school2.GetRatio()) / 2.0;
  }

  @Override
  public void Display() {
    System.out.println("=== School department ===");

    school1.Display();
    System.out.println();
    school2.Display();
  }
}

class GymDepartment extends EducationDepartment {

  private Gymnasium gymnasium1;
  private Gymnasium gymnasium2;

  public GymDepartment(Gymnasium gymnasium1, Gymnasium gymnasium2) {
    this.gymnasium1 = gymnasium1;
    this.gymnasium2 = gymnasium2;
  }

  @Override
  public double GetAverageRatio() {
    return (gymnasium1.GetRatio() + gymnasium2.GetRatio()) / 2.0;
  }

  @Override
  public void Display() {
    System.out.println("=== Gymnasium department ===");

    gymnasium1.Display();
    System.out.println();
    gymnasium2.Display();
  }
}

class MixedDepartment extends EducationDepartment {

  private School school;
  private Gymnasium gymnasium;

  public MixedDepartment(School school, Gymnasium gymnasium) {
    this.school = school;
    this.gymnasium = gymnasium;
  }

  @Override
  public double GetAverageRatio() {
    return (school.GetRatio() + gymnasium.GetRatio()) / 2.0;
  }

  @Override
  public void Display() {
    System.out.println("=== Mixed department ===");

    school.Display();
    System.out.println();
    gymnasium.Display();
  }
}

public class Main {

  public static void main(String[] args) {
    School school1 = new School(600, 40);
    School school2 = new School(900, 50);

    Gymnasium gymnasium1 = new Gymnasium(800, 40, 1);

    Gymnasium gymnasium2 = new Gymnasium(600, 30, 1);

    SchoolDepartment schoolDepartment = new SchoolDepartment(school1, school2);

    GymDepartment gymDepartment = new GymDepartment(gymnasium1, gymnasium2);

    MixedDepartment mixedDepartment = new MixedDepartment(school1, gymnasium1);

    // Массив ссылок на объекты производных классов
    EducationDepartment[] departments = {
      schoolDepartment,
      gymDepartment,
      mixedDepartment,
    };

    // Полиморфный вызов методов
    for (EducationDepartment department : departments) {
      department.Display();

      System.out.println(
        "\nAverage students per teacher: " + department.GetAverageRatio() + "\n"
      );
    }
  }
}
