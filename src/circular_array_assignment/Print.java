
package circular_array_assignment;

public class Print {


    private String jobId;
    private String studentName;
    private String documentName;
    private int pages;


    public Print(String jobId, String studentName,
                 String documentName, int pages) {

        if (jobId == null || jobId.trim().isEmpty()) {
            throw new IllegalArgumentException("Job ID cannot be empty.");
        }

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        if (documentName == null || documentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Document name cannot be empty.");
        }

        if (pages <= 0) {
            throw new IllegalArgumentException("Pages must be positive.");
        }

        this.jobId = jobId;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }


    public String getJobId() {
        return jobId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public int getPages() {
        return pages;
    }

    // Display job information
    @Override
    public String toString() {
        return "Job ID: " + jobId +"\n"+
                "Student: " + studentName +"\n"+
                "DocumentName: " + documentName +"\n"+
                "Pages: " + pages;
    }
}
