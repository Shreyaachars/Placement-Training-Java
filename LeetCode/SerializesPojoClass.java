import java.io.*;
import java.util.*;

class Feedback implements Serializable {
    String trainerName;
    String batchId;
    String studentUsn;
    double rating;
    String comments;

    Feedback(String trainerName, String batchId,
             String studentUsn, double rating,
             String comments) {
        this.trainerName = trainerName;
        this.batchId = batchId;
        this.studentUsn = studentUsn;
        this.rating = rating;
        this.comments = comments;
    }

    public String getStudentUsn() {
        return studentUsn;
    }

    public String toString() {
        return "\nTrainer Name: " + trainerName +
               "\nBatch ID: " + batchId +
               "\nStudent USN: " + studentUsn +
               "\nRating: " + rating +
               "\nComments: " + comments;
    }
}

public class SerializesPojoClass {

    public static void main(String[] args) {

        ArrayList<Feedback> list = new ArrayList<>();

        list.add(new Feedback("Anil", "B101",
                "NNM24CC001", 4.5, "Excellent"));

        list.add(new Feedback("Sneha", "B102",
                "NNM24CC002", 4.0, "Good"));

        list.add(new Feedback("Anil", "B101",
                "NNM24CC001", 5.0, "Very Helpful"));

        // Store objects into file
        try {
            ObjectOutputStream oos =
                    new ObjectOutputStream(
                            new FileOutputStream("feedback.dat"));

            oos.writeObject(list);
            oos.close();

            System.out.println("Feedbacks stored successfully.");
        } catch (Exception e) {
            System.out.println(e);
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        // Read feedbacks by USN
        try {
            ObjectInputStream ois =
                    new ObjectInputStream(
                            new FileInputStream("feedback.dat"));

            ArrayList<Feedback> feedbacks =
                    (ArrayList<Feedback>) ois.readObject();

            boolean found = false;

            for (Feedback f : feedbacks) {
                if (f.getStudentUsn().equals(usn)) {
                    System.out.println(f);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No feedback found.");
            }

            ois.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}