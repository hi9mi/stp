class StudentCount {

  private int value;

  public StudentCount(int value) {
    this.value = value;
  }

  public int GetValue() {
    return value;
  }

  public void SetValue(int value) {
    this.value = value;
  }
}

class School implements Cloneable {

  private StudentCount students;
  private int teachers;

  public School() {
    this(0, 0);
  }

  public School(int students, int teachers) {
    this.students = new StudentCount(students);
    this.teachers = teachers;
  }

  public void SetStudents(int value) {
    students.SetValue(value);
  }

  public void SetTeachers(int value) {
    teachers = value;
  }

  public int GetStudents() {
    return students.GetValue();
  }

  public int GetTeachers() {
    return teachers;
  }

  public double GetRatio() {
    if (teachers == 0) {
      return 0.0;
    }

    return (double) students.GetValue() / teachers;
  }

  // Поверхностное копирование
  @Override
  public School clone() {
    try {
      return (School) super.clone();
    } catch (CloneNotSupportedException e) {
      throw new AssertionError(e);
    }
  }

  // Глубокое копирование
  public School DeepClone() {
    School copy = clone();

    copy.students = new StudentCount(students.GetValue());

    return copy;
  }

  // Проверка общей ссылки
  public boolean SharesStudentsWith(School other) {
    return students == other.students;
  }

  public void Display() {
    System.out.println("Students: " + GetStudents());
    System.out.println("Teachers: " + teachers);
    System.out.println("Ratio: " + GetRatio());

    System.out.println(
      "Students identity: " + System.identityHashCode(students)
    );
  }
}

public class Main {

  public static void main(String[] args) {
    School original = new School(600, 40);

    // Поверхностное копирование
    School shallow = original.clone();

    // Глубокое копирование
    School deep = original.DeepClone();

    System.out.println("=== Before changes ===");

    System.out.println("\nOriginal:");
    original.Display();

    System.out.println("\nShallow copy:");
    shallow.Display();

    System.out.println("\nDeep copy:");
    deep.Display();

    // Проверка идентичности ссылок
    System.out.println("\n=== Reference comparison ===");

    System.out.println("Original == shallow: " + (original == shallow));

    System.out.println(
      "Original shares students with shallow: " +
        original.SharesStudentsWith(shallow)
    );

    System.out.println(
      "Original shares students with deep: " + original.SharesStudentsWith(deep)
    );

    // Изменяем оригинальный объект
    original.SetStudents(800);
    original.SetTeachers(50);

    System.out.println("\n=== After changes ===");

    System.out.println("\nOriginal:");
    original.Display();

    System.out.println("\nShallow copy:");
    shallow.Display();

    System.out.println("\nDeep copy:");
    deep.Display();
  }
}
