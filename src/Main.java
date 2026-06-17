import javax.swing.*;
import java.util.ArrayList;

public class Main {

    static ArrayList<Volunteer> volunteers = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            String[] options = {
                    "Add Volunteer",
                    "Search Volunteer",
                    "View All",
                    "Generate Report",
                    "Exit"
            };

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "NayePankh Foundation Volunteer Management System",
                    "Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (choice) {

                case 0:
                    addVolunteer();
                    break;

                case 1:
                    searchVolunteer();
                    break;

                case 2:
                    viewAllVolunteers();
                    break;

                case 3:
                    generateReport();
                    break;

                default:
                    System.exit(0);
            }
        }
    }

    static void addVolunteer() {

        int id = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Volunteer ID"));

        String name =
                JOptionPane.showInputDialog("Enter Name");

        int age = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Age"));

        String email =
                JOptionPane.showInputDialog("Enter Email");

        String phone =
                JOptionPane.showInputDialog("Enter Phone");

        String interest =
                JOptionPane.showInputDialog("Enter Area of Interest");

        volunteers.add(
                new Volunteer(
                        id,
                        name,
                        age,
                        email,
                        phone,
                        interest
                )
        );

        JOptionPane.showMessageDialog(
                null,
                "Volunteer Added Successfully!"
        );
    }

    static void searchVolunteer() {

        int searchId = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Enter Volunteer ID to Search"));

        for (Volunteer v : volunteers) {

            if (v.id == searchId) {

                JOptionPane.showMessageDialog(
                        null,
                        v.toString()
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "Volunteer Not Found"
        );
    }

    static void viewAllVolunteers() {

        if (volunteers.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "No Volunteers Available"
            );
            return;
        }

        StringBuilder data = new StringBuilder();

        for (Volunteer v : volunteers) {
            data.append(v.toString()).append("\n");
        }

        JTextArea area = new JTextArea(data.toString());

        JScrollPane pane =
                new JScrollPane(area);

        pane.setPreferredSize(
                new java.awt.Dimension(400,300));

        JOptionPane.showMessageDialog(
                null,
                pane
        );
    }

    static void generateReport() {

        JOptionPane.showMessageDialog(
                null,
                "Total Volunteers Registered: "
                        + volunteers.size()
        );
    }
}