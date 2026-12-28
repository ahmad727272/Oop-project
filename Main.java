import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

class BloodBankService {

    private DataStore data = DataStore.load();

    public ArrayList<Donor> getDonors() {
        return data.donors;
    }

    public ArrayList<BloodRequest> getRequests() {
        return data.requests;
    }

    public ArrayList<DonationRecord> getRecords() {
        return data.records;
    }

    public void addDonor(Donor donor) {
        data.donors.add(donor);
        data.save();
    }

    public void deleteDonor(String id) {

        data.donors.removeIf(
                d -> d.getId().equals(id));

        data.save();
    }

    public ArrayList<Donor> searchDonors(String group) {

        ArrayList<Donor> result = new ArrayList<>();

        for (Donor d : data.donors) {

            if (d.isAvailable() &&
                    (group.equals("All") ||
                            d.getBloodGroup().equals(group))) {

                result.add(d);
            }
        }

        return result;
    }

    public void addRequest(BloodRequest request) {
        data.requests.add(request);
        data.save();
    }

    public void fulfillRequest(String requestId,
                               String donorId) {

        BloodRequest selected = null;
        Donor donor = null;

        for (BloodRequest r : data.requests) {
            if (r.getId().equals(requestId)) {
                selected = r;
                break;
            }
        }

        for (Donor d : data.donors) {
            if (d.getId().equals(donorId)) {
                donor = d;
                break;
            }
        }

        if (selected == null || donor == null)
            throw new IllegalArgumentException("Record not found.");

        if (!selected.getStatus().equals("Pending"))
            throw new IllegalArgumentException("Request already fulfilled.");

        if (!donor.isAvailable())
            throw new IllegalArgumentException("Donor not available.");

        if (!donor.getBloodGroup().equals(selected.getBloodGroup()))
            throw new IllegalArgumentException("Blood group mismatch.");

        selected.setStatus("Fulfilled");
        donor.setAvailable(false);

        data.records.add(
                new DonationRecord(
                        donor.getName(),
                        donor.getBloodGroup(),
                        selected.getReceiver(),
                        selected.getUnits()
                )
        );

        data.save();
    }
}
