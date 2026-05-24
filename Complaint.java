public class Complaint {

    private int complaintId;
    private String userName;
    private String complaintText;
    private String status;
    private String assignedTo;

    public Complaint(int complaintId, String userName, String complaintText) {
        this.complaintId = complaintId;
        this.userName = userName;
        this.complaintText = complaintText;
        this.status = "Pending";
        this.assignedTo = "Not Assigned";
    }

    public int getComplaintId() {
        return complaintId;
    }

    public String getUserName() {
        return userName;
    }

    public String getComplaintText() {
        return complaintText;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
}