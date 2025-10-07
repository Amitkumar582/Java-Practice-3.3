import java.sql.*;
import java.util.*;

class Student {
    int id;
    String name;
    String dept;
    int marks;
    Student(int id, String name, String dept, int marks) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }
}

class StudentDAO {
    Connection conn;
    StudentDAO() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "password");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void addStudent(Student s) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO Student VALUES(?,?,?,?)");
            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setString(3, s.dept);
            ps.setInt(4, s.marks);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void viewStudents() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Student");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4));
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void updateStudent(int id, int marks) {
        try {
            PreparedStatement ps = conn.prepareStatement("UPDATE Student SET Marks=? WHERE StudentID=?");
            ps.setInt(1, marks);
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void deleteStudent(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM Student WHERE StudentID=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        while (true) {
            System.out.println("1.Add 2.View 3.Update 4.Delete 5.Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Enter ID, Name, Dept, Marks: ");
                int id = sc.nextInt();
                String name = sc.next();
                String dept = sc.next();
                int marks = sc.nextInt();
                dao.addStudent(new Student(id, name, dept, marks));
            } else if (ch == 2) {
                dao.viewStudents();
            } else if (ch == 3) {
                System.out.print("Enter ID and new Marks: ");
                int id = sc.nextInt();
                int marks = sc.nextInt();
                dao.updateStudent(id, marks);
            } else if (ch == 4) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                dao.deleteStudent(id);
            } else if (ch == 5) {
                break;
            }
        }
        sc.close();
    }
}
