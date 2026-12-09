#include <iostream>

class School {
private:
  int students;
  int teachers;

public:
  // Конструктор без параметров
  School() : students(0), teachers(0) {}

  // Конструктор с параметрами
  School(int students, int teachers) : students(students), teachers(teachers) {}

  int GetStudents() const { return students; }

  int GetTeachers() const { return teachers; }

  double GetRatio() const {
    if (teachers == 0) {
      return 0.0;
    }

    return static_cast<double>(students) / teachers;
  }

  void Display() const {
    std::cout << "Students: " << students << '\n';
    std::cout << "Teachers: " << teachers << '\n';
  }
};

class Gymnasium : public School {
private:
  int isGymnasium;

public:
  // Конструктор без параметров
  Gymnasium() : School(), isGymnasium(0) {}

  // Конструктор с параметрами
  Gymnasium(int students, int teachers, int isGymnasium)
      : School(students, teachers), isGymnasium(isGymnasium) {}

  double GetRatio() const {
    double ratio = School::GetRatio();

    if (isGymnasium == 1) {
      return ratio * 2;
    }

    return ratio;
  }

  void Display() const {
    School::Display();

    std::cout << "Is gymnasium: " << isGymnasium << '\n';
  }
};

class EducationDepartment {
private:
  School school;
  Gymnasium gymnasium;

public:
  EducationDepartment(const School &school, const Gymnasium &gymnasium)
      : school(school), gymnasium(gymnasium) {}

  double GetAverageRatio() const {
    return (school.GetRatio() + gymnasium.GetRatio()) / 2.0;
  }

  void Display() const {
    std::cout << "=== School ===\n";
    school.Display();

    std::cout << "\n=== Gymnasium ===\n";
    gymnasium.Display();

    std::cout << "\nAverage students per teacher: " << GetAverageRatio()
              << '\n';
  }
};

int main() {
  // Проверка конструкторов без параметров
  School defaultSchool;
  Gymnasium defaultGymnasium;

  std::cout << "=== Default school ===\n";
  defaultSchool.Display();

  std::cout << "\n=== Default gymnasium ===\n";
  defaultGymnasium.Display();

  // Проверка конструкторов с параметрами
  School school(600, 40);
  Gymnasium gymnasium(800, 40, 1);

  std::cout << "\n=== School test ===\n";
  school.Display();

  std::cout << "Ratio: " << school.GetRatio() << '\n';

  std::cout << "\n=== Gymnasium test ===\n";
  gymnasium.Display();

  std::cout << "Ratio: " << gymnasium.GetRatio() << '\n';

  // Проверка основного класса
  EducationDepartment department(school, gymnasium);

  std::cout << "\n=== Education department ===\n";
  department.Display();

  // Проверка производного класса с признаком 0
  Gymnasium regularSchool(800, 40, 0);

  std::cout << "\n=== Regular school test ===\n";
  regularSchool.Display();

  std::cout << "Ratio: " << regularSchool.GetRatio() << '\n';

  return 0;
}
