import java.util.Scanner;
import java.util.ArrayList;

class Student {
    private static int nextId = 260510;

    private int id;
    private String name;
    private int age;
    private String gender;
    private String contact;
    private double[] grade;

    Student(String input_name) {
        this.name = input_name;
        this.id = nextId++;
        this.age = 0;
        this.gender = "미입력";
        this.contact = "미입력";
        this.grade = new double[4];
    }

    void setAge(int input_age) { this.age = input_age; }
    void setGender(String input_gender) { this.gender = input_gender; }
    void setContact(String input_contact) { this.contact = input_contact; }
    void setGrade(int input_semester, double input_grade) {
        if (input_semester > 0 && input_semester <= 4) {
            this.grade[input_semester - 1] = input_grade;
        }
    }

    public int getId() { return this.id; }

    public void showInfo() {
        System.out.println("_________________________");
        System.out.println("학번 : " + this.id);
        System.out.println("이름 : " + this.name);
        System.out.println("성별 : " + this.gender);
        System.out.println("연락처 : " + this.contact);
        System.out.println("나이 : " + this.age);
        System.out.println("학기별 성적 : ");
        for (int i = 0; i < 4; i++) {
            System.out.println("  " + (i + 1) + "학기 [" + this.grade[i] + "]");
        }
        System.out.println("_________________________");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();

        while (true) {
            System.out.println("\n=== 폴리텍 학생 관리 시스템 ===");
            System.out.println("1. 학생 등록 | 2. 정보 수정 | 3. 전체 명단 출력 | 4. 종료");
            System.out.print("메뉴 선택 : ");
            String menu = sc.nextLine();

            // =====================
            // 메뉴 1: 학생 등록
            // =====================
            if (menu.equals("1")) {
                System.out.print("이름 입력 : ");
                String name = sc.nextLine();
                Student newStudent = new Student(name);

                System.out.print("나이 입력 : ");
                newStudent.setAge(Integer.parseInt(sc.nextLine()));

                System.out.print("성별 입력 : ");
                newStudent.setGender(sc.nextLine());

                System.out.print("연락처 입력 : ");
                newStudent.setContact(sc.nextLine());

                for (int i = 0; i < 4; i++) {
                    System.out.print((i + 1) + "학기 성적 입력 : ");
                    newStudent.setGrade(i + 1, Double.parseDouble(sc.nextLine()));
                }

                studentList.add(newStudent);
                System.out.println("✅ 학생이 등록되었습니다. (학번: " + newStudent.getId() + ")");

            // =====================
            // 메뉴 2: 정보 수정
            // =====================
            } else if (menu.equals("2")) {
                if (studentList.isEmpty()) {
                    System.out.println("등록된 학생이 없습니다.");
                } else {
                    System.out.print("수정할 학생의 학번을 입력 : ");
                    int targetId = Integer.parseInt(sc.nextLine());

                    Student target = null;
                    for (Student s : studentList) {
                        if (s.getId() == targetId) {
                            target = s;
                            break;
                        }
                    }

                    if (target == null) {
                        System.out.println("해당 학번의 학생이 없습니다.");
                    } else {
                        // 현재 정보 출력
                        System.out.println("\n[현재 정보]");
                        target.showInfo();

                        // 수정할 항목 선택
                        System.out.println("1. 나이 | 2. 성별 | 3. 연락처 | 4. 성적");
                        System.out.print("수정할 항목 선택 : ");
                        String subMenu = sc.nextLine();

                        if (subMenu.equals("1")) {
                            System.out.print("새 나이 입력 : ");
                            target.setAge(Integer.parseInt(sc.nextLine()));
                            System.out.println("✅ 나이가 수정되었습니다.");

                        } else if (subMenu.equals("2")) {
                            System.out.print("새 성별 입력 : ");
                            target.setGender(sc.nextLine());
                            System.out.println("✅ 성별이 수정되었습니다.");

                        } else if (subMenu.equals("3")) {
                            System.out.print("새 연락처 입력 : ");
                            target.setContact(sc.nextLine());
                            System.out.println("✅ 연락처가 수정되었습니다.");

                        } else if (subMenu.equals("4")) {
                            System.out.print("수정할 학기 입력 (1~4) : ");
                            int semester = Integer.parseInt(sc.nextLine());
                            if (semester >= 1 && semester <= 4) {
                                System.out.print(semester + "학기 새 성적 입력 : ");
                                target.setGrade(semester, Double.parseDouble(sc.nextLine()));
                                System.out.println("✅ " + semester + "학기 성적이 수정되었습니다.");
                            } else {
                                System.out.println("1~4 사이의 학기만 입력 가능합니다.");
                            }

                        } else {
                            System.out.println("잘못 입력하셨습니다.");
                        }
                    }
                }

            // =====================
            // 메뉴 3: 전체 명단 출력
            // =====================
            } else if (menu.equals("3")) {
                if (studentList.isEmpty()) {
                    System.out.println("등록된 학생이 없습니다.");
                } else {
                    System.out.println("\n[전체 학생 명단]");
                    for (Student s : studentList) {
                        s.showInfo();
                    }
                }

            // =====================
            // 메뉴 4: 종료
            // =====================
            } else if (menu.equals("4")) {
                System.out.println("프로그램을 종료합니다.");
                break;

            } else {
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
            }
        }

        sc.close();
    }
}