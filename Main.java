import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

class DataStore implements Serializable {

    ArrayList<Donor> donors = new ArrayList<>();
    ArrayList<BloodRequest> requests = new ArrayList<>();
    ArrayList<DonationRecord> records = new ArrayList<>();

    public static DataStore load() {

        try {
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream("bloodbank.dat"));

            DataStore data = (DataStore) in.readObject();
            in.close();

            return data;

        } catch (Exception e) {
            return new DataStore();
        }
    }

    public void save() {

        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream("bloodbank.dat"));

            out.writeObject(this);
            out.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
