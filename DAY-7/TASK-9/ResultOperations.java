public interface ResultOperations {
    void insertResult(StudentResult student) throws Exception;
    void retrieveResults(int studentId) throws Exception;
    void updateMarks(int resultId, int marks) throws Exception;
    void displayAbove80() throws Exception;
    void calculateAverageMarks() throws Exception;
    void displayHighestMarks() throws Exception;
}