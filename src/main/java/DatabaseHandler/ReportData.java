package DatabaseHandler;

public class ReportData {

    private int reportId;
    private String studentName;
    private String location;
    private String compNum;
    private String status;
    private String dateReported;
    private String probDesc;

    public ReportData(int reportId, String studentName,
                  String compNum, String location, String dateReported, String status, String probDesc) {
        
        this.reportId = reportId;
        this.studentName = studentName;
        this.compNum = compNum;
        this.location = location;
        this.dateReported = dateReported;
        this.status = status;
        this.probDesc = probDesc;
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
    
    public String getProbDesc() {
        return probDesc;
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