import java.util.Scanner;

class Student {
  String usn, name;
  int[] credits;
  int[] marks;
  int n;

  void acceptDetails() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter name:");
    name = sc.nextLine();
    System.out.println("Enter USN:");
    usn = sc.nextLine();
    System.out.println("Enter number of subjects:");
    n = sc.nextInt();

    credits = new int[n];
    marks = new int[n];

    System.out.println("Enter marks for each subject:");
    for (int i = 0; i < n; i++) {
      System.out.print("Marks for subject " + (i + 1) + ": ");
      marks[i] = sc.nextInt();
    }

    System.out.println("Enter credits for each subject:");
    for (int i = 0; i < n; i++) {
      System.out.print("Credits for subject " + (i + 1) + ": ");
      credits[i] = sc.nextInt();
    }

    sc.close();
  }

  void displayDetails() {
    System.out.println("\nStudent Details:");
    System.out.println("Name: " + name);
    System.out.println("USN: " + usn);
    System.out.printf("SGPA: %.2f\n", calculateSGPA());
  }

  double calculateSGPA() {
    double totalpoints = 0;
    int totalCredits = 0;

    for (int i = 0; i < n; i++) {
      int gradepoint = marks[i] / 10;
      totalpoints += gradepoint * credits[i];
      totalCredits += credits[i];
    }

    return totalpoints / totalCredits;
  }

  public static void main(String args[]) {
    Student s = new Student();
    s.acceptDetails();
    s.displayDetails();
  }
}
