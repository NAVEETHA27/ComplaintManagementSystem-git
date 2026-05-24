public class ComplaintView {

    public void displayMenu() {

        System.out.println("\n===== Complaint Management System =====");
        System.out.println("1. Register Complaint");
        System.out.println("2. View All Complaints");
        System.out.println("3. Update Complaint Status");
        System.out.println("4. Assign Complaint");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");
    }

    public void displayComplaint(Complaint complaint) {

        System.out.println("--------------------------------");
        System.out.println("Complaint ID : " + complaint.getComplaintId());
        System.out.println("User Name    : " + complaint.getUserName());
        System.out.println("Complaint    : " + complaint.getComplaintText());
        System.out.println("Status       : " + complaint.getStatus());
        System.out.println("Assigned To  : " + complaint.getAssignedTo());
    }
}