public interface ResultOperations {

    void insertResult(StudentResult result);

    void getResultByStudentId(int studentId);

    void updateMarks(int resultId, int marks);
}
