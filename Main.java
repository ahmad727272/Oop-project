import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

class BloodRequest implements Serializable {
    private String id;
    private String receiver;
    private String bloodGroup;
    private int units;
    private String hospital;
    private String phone;
    private String status;
    public BloodRequest(String id, String receiver,
                        String bloodGroup, int units,
                        String hospital, String phone) {
        this.id = id;
        this.receiver = receiver;
        this.bloodGroup = bloodGroup;
        this.units = units;
        this.hospital = hospital;
        this.phone = phone;
        this.status = "Pending";
    }
    public String getId() {
        return id;
    }
    public String getReceiver() {
        return receiver;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public int getUnits() {
        return units;
    }
    public String getHospital() {
        return hospital;
    }
    public String getPhone() {
        return phone;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
