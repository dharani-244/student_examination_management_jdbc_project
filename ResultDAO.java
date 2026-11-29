import java.sql.*;

public class ResultDAO
        implements ResultOperations {

    // INSERT
    @Override
    public void insertResult(
            StudentResult result) {

        String sql =
        "INSERT INTO exam_results VALUES(?,?,?,?,?,?)";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, result.getResultId());
            ps.setInt(2, result.getStudentId());
            ps.setString(3,
                    result.getStudentName());
            ps.setString(4,
                    result.getSubject());
            ps.setInt(5, result.getMarks());
            ps.setString(6,
                    result.getResult());

            ps.executeUpdate();

            System.out.println(
                    "Result Inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // RETRIEVE
    @Override
    public void getResultByStudentId(
            int studentId) {

        String sql =
        "SELECT * FROM exam_results WHERE studentId=?";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                    rs.getInt("resultId")
                    + " "
                    + rs.getString("studentName")
                    + " "
                    + rs.getString("subject")
                    + " "
                    + rs.getInt("marks")
                    + " "
                    + rs.getString("result"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    @Override
    public void updateMarks(
            int resultId,
            int marks) {

        String sql =
        "UPDATE exam_results SET marks=? WHERE resultId=?";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, marks);
            ps.setInt(2, resultId);

            ps.executeUpdate();

            System.out.println(
                    "Marks Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Above 80 Marks
    public void displayAbove80() {

        String sql =
        "SELECT * FROM exam_results WHERE marks > 80";

        try (Connection con =
                     DBConnection.getConnection();

             Statement st =
                     con.createStatement();

             ResultSet rs =
                     st.executeQuery(sql)) {

            System.out.println(
                    "\nStudents Scored Above 80");

            while (rs.next()) {

                System.out.println(
                        rs.getString("studentName")
                        + " - "
                        + rs.getInt("marks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Average Marks
    public void averageMarks() {

        String sql =
        "SELECT AVG(marks) avgMarks FROM exam_results";

        try (Connection con =
                     DBConnection.getConnection();

             Statement st =
                     con.createStatement();

             ResultSet rs =
                     st.executeQuery(sql)) {

            if (rs.next()) {

                System.out.println(
                        "\nAverage Marks : "
                        + rs.getDouble("avgMarks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Highest Marks
    public void highestMarks() {

        String sql =
        "SELECT MAX(marks) highest FROM exam_results";

        try (Connection con =
                     DBConnection.getConnection();

             Statement st =
                     con.createStatement();

             ResultSet rs =
                     st.executeQuery(sql)) {

            if (rs.next()) {

                System.out.println(
                        "Highest Marks : "
                        + rs.getInt("highest"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
