#include <iostream>

class School {
private:
  int students;
  int teachers;

public:
  School() : students(0), teachers(0) {}

  School(int students, int teachers) : students(students), teachers(teachers) {}

  virtual ~School() = default;

  int GetStudents() const { return students; }

  int GetTeachers() const { return teachers; }

  virtual double GetRatio() const {
    if (teachers == 0) {
      return 0.0;
    }

    return static_cast<double>(students) / teachers;
  }

  virtual void Display() const {
    std::cout << "Students: " << students << '\n';
    std::cout << "Teachers: " << teachers << '\n';
  }
};

class Gymnasium : public School {
private:
  int isGymnasium;

public:
  Gymnasium() : School(), isGymnasium(0) {}

  Gymnasium(int students, int teachers, int isGymnasium)
      : School(students, teachers), isGymnasium(isGymnasium) {}

  double GetRatio() const override {
    double ratio = School::GetRatio();

    if (isGymnasium == 1) {
      return ratio * 2;
    }

    return ratio;
  }

  void Display() const override {
    School::Display();

    std::cout << "Is gymnasium: " << isGymnasium << '\n';
  }
};

class EducationDepartment {
public:
  virtual ~EducationDepartment() = default;

  virtual double GetAverageRatio() const = 0;

  virtual void Display() const = 0;
};

class SchoolDepartment : public EducationDepartment {
private:
  School school1;
  School school2;

public:
  SchoolDepartment(const School &school1, const School &school2)
      : school1(school1), school2(school2) {}

  double GetAverageRatio() const override {
    return (school1.GetRatio() + school2.GetRatio()) / 2.0;
  }

  void Display() const override {
    std::cout << "=== School department ===\n";

    school1.Display();
    std::cout << '\n';
    school2.Display();
  }
};

class GymDepartment : public EducationDepartment {
private:
  Gymnasium gymnasium1;
  Gymnasium gymnasium2;

public:
  GymDepartment(const Gymnasium &gymnasium1, const Gymnasium &gymnasium2)
      : gymnasium1(gymnasium1), gymnasium2(gymnasium2) {}

  double GetAverageRatio() const override {
    return (gymnasium1.GetRatio() + gymnasium2.GetRatio()) / 2.0;
  }

  void Display() const override {
    std::cout << "=== Gymnasium department ===\n";

    gymnasium1.Display();
    std::cout << '\n';
    gymnasium2.Display();
  }
};

class MixedDepartment : public EducationDepartment {
private:
  School school;
  Gymnasium gymnasium;

public:
  MixedDepartment(const School &school, const Gymnasium &gymnasium)
      : school(school), gymnasium(gymnasium) {}

  double GetAverageRatio() const override {
    return (school.GetRatio() + gymnasium.GetRatio()) / 2.0;
  }

  void Display() const override {
    std::cout << "=== Mixed department ===\n";

    school.Display();
    std::cout << '\n';
    gymnasium.Display();
  }
};

int main() {
  School school1(600, 40);
  School school2(900, 50);

  Gymnasium gymnasium1(800, 40, 1);
  Gymnasium gymnasium2(600, 30, 1);

  SchoolDepartment schoolDepartment(school1, school2);

  GymDepartment gymDepartment(gymnasium1, gymnasium2);

  MixedDepartment mixedDepartment(school1, gymnasium1);

  // Массив указателей на абстрактный класс
  const EducationDepartment *departments[] = {&schoolDepartment, &gymDepartment,
                                              &mixedDepartment};

  // Полиморфный вызов методов
  for (const EducationDepartment *department : departments) {
    department->Display();

    std::cout << "\nAverage students per teacher: "
              << department->GetAverageRatio() << "\n\n";
  }

  return 0;
}
