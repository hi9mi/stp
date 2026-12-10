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

class EducationDepartment {

  private School school;
  private Gymnasium gymnasium;

  public EducationDepartment(School school, Gymnasium gymnasium) {
    this.school = school;
    this.gymnasium = gymnasium;
  }

  public double GetAverageRatio() {
    return (school.GetRatio() + gymnasium.GetRatio()) / 2.0;
  }

  public void Display() {
    System.out.println("=== School ===");
    school.Display();

    System.out.println("\n=== Gymnasium ===");
    gymnasium.Display();

    System.out.println("\nAverage students per teacher: " + GetAverageRatio());
  }
}

public class Main {

  public static void main(String[] args) {
    // Конструкторы без параметров
    School defaultSchool = new School();
    Gymnasium defaultGymnasium = new Gymnasium();

    System.out.println("=== Default school ===");
    defaultSchool.Display();

    System.out.println("\n=== Default gymnasium ===");
    defaultGymnasium.Display();

    // Конструкторы с параметрами
    School school = new School(600, 40);
    Gymnasium gymnasium = new Gymnasium(800, 40, 1);

    System.out.println("\n=== School test ===");
    school.Display();

    System.out.println("Ratio: " + school.GetRatio());

    System.out.println("\n=== Gymnasium test ===");
    gymnasium.Display();

    System.out.println("Ratio: " + gymnasium.GetRatio());

    // Проверка основного класса
    EducationDepartment department = new EducationDepartment(school, gymnasium);

    System.out.println("\n=== Education department ===");

    department.Display();

    // Проверка производного класса с признаком 0
    Gymnasium regularSchool = new Gymnasium(800, 40, 0);

    System.out.println("\n=== Regular school test ===");
    regularSchool.Display();

    System.out.println("Ratio: " + regularSchool.GetRatio());
  }
}
