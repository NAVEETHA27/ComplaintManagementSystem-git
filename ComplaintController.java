import java.util.ArrayList;
import java.util.Scanner;

public class ComplaintController {

    ArrayList<Complaint> complaints = new ArrayList<>();

    ComplaintView view = new ComplaintView();

    public void registerComplaint(int id, String name, String text) {

        Complaint complaint = new Complaint(id, name, text);

        complaints.add(complaint);

        System.out.println("Complaint Registered Successfully!");
    }

    public void viewComplaints() {

        if (complaints.isEmpty()) {

            System.out.println("No complaints found.");
            return;
        }

        for (Complaint complaint : complaints) {

            view.displayComplaint(complaint);
        }
    }

    public void updateStatus(int id, String status) {

        for (Complaint complaint : complaints) {

            if (complaint.getComplaintId() == id) {

                complaint.setStatus(status);

                System.out.println("Complaint Status Updated!");

                return;
            }
        }

        System.out.println("Complaint ID not found.");
    }

    public void assignComplaint(int id, String assignedTo) {

        for (Complaint complaint : complaints) {

            if (complaint.getComplaintId() == id) {

                complaint.setAssignedTo(assignedTo);

                System.out.println("Complaint Assigned Successfully!");

                return;
            }
        }

        System.out.println("Complaint ID not found.");
    }

    public void startApplication() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            view.displayMenu();

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Complaint ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter User Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Complaint: ");
                    String text = sc.nextLine();

                    registerComplaint(id, name, text);

                    break;

                case 2:

                    viewComplaints();

                    break;

                case 3:

                    System.out.print("Enter Complaint ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();

                    updateStatus(updateId, status);

                    break;

                case 4:

                    System.out.print("Enter Complaint ID: ");
                    int assignId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Assign To: ");
                    String assignedTo = sc.nextLine();

                    assignComplaint(assignId, assignedTo);

                    break;

                case 5:

                    System.out.println("Exiting Application...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}