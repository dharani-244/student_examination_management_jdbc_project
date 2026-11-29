public class Main {

    public static void main(String[] args) {

        ResultDAO dao = new ResultDAO();

        StudentResult s1 =
                new StudentResult(
                        1,
                        101,
                        "Dharani",
                        "Java",
                        85,
                        "Pass");

        StudentResult s2 =
                new StudentResult(
                        2,
                        102,
                        "Pranay",
                        "Java",
                        95,
                        "Pass");

        StudentResult s3 =
                new StudentResult(
                        3,
                        103,
                        "Kiran",
                        "Java",
                        70,
                        "Pass");

        dao.insertResult(s1);
        dao.insertResult(s2);
        dao.insertResult(s3);

        System.out.println(
                "\nStudent Results");
        dao.getResultByStudentId(101);

        dao.updateMarks(1, 90);

        System.out.println(
                "\nAfter Update");
        dao.getResultByStudentId(101);

        dao.displayAbove80();

        dao.averageMarks();

        dao.highestMarks();
    }
}