package DatabaseHandler;

public class ReportData {

    private int reportId;
    private String studentName;
    private String location;
    private String compNum;
    private String status;
    private String dateReported;

    public ReportData(int reportId, String studentName,
                  String location, String compNum, String dateReported, String status) {
        this.reportId = reportId;
        this.studentName = studentName;
        this.location = location;
        this.dateReported = dateReported;
        this.compNum = compNum;
        this.status = status;
    }

    public int getReportId() {
        return reportId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getLocation() {
        return location;
    }

    public String getCompNum() {
        return compNum;
    }
    
    public String getDateReported() {
        return dateReported;
    }
    public String getStatus() {
        return status;
    }

    public String getFormattedReportId() {
        return String.format("Report ", reportId);
    }
}