import java.io.*;
import java.util.*;

public final class Main {
    static final String COLOR_ANSI_RED = "\033[31m";
    static final String COLOR_ANSI_GREEN = "\033[32m";
    static final String COLOR_ANSI_BLUE = "\033[34m";
    static final String COLOR_ANSI_YELLOW = "\033[33m";
    static final String COLOR_ANSI_FIOL = "\033[35m";
    static final String COLOR_ANSI_RESET = "\033[0m";

    public static void main(String[] args) throws IOException {
        ArrayList<Patient> patients = new ArrayList<>();
        patients.add(new Patient("Jack", "Smith", "Denver", "New-York 22, 10", "+1-432-121-2323", 1020, "Covid"));
        patients.add(new Patient("Debra", "Jackson", "Maxwell", "Garden st 16, 122", "+1-523-555-9876", 100, "Diabetes"));
        patients.add(new Patient("Max", "Kick", "Stan", "Big tree 3, 5", "+1-645-003-1233", 105, "Alzheimer"));
        patients.add(new Patient("Stanly", "Rapper", "Dre", "East west 34, 0", "+1-666-999-0000", 1, "Green Leaf"));
        patients.add(new Patient("Amanda", "West", "Ted", "Place 13, 15", "+1-654-777-4321", 50, "Covid"));
        patients.add(new Patient("John", "Doe", "Michael", "Main St 1", "+1-202-555-0101", 10, "Flu"));
        patients.add(new Patient("Jane", "Smith", "Ann", "Broadway 42", "+1-202-555-0102", 15, "Covid"));
        patients.add(new Patient("Robert", "Brown", "James", "Oak Ave 7", "+1-202-555-0103", 22, "Injury"));
        patients.add(new Patient("Emily", "Davis", "Grace", "Pine St 12", "+1-202-555-0104", 31, "Flu"));
        patients.add(new Patient("Michael", "Wilson", "David", "Elm St 88", "+1-202-555-0105", 45, "Allergy"));
        patients.add(new Patient("Sarah", "Miller", "Jane", "Maple Dr 5", "+1-202-555-0106", 58, "Covid"));
        patients.add(new Patient("William", "Taylor", "Robert", "Cedar Ln 19", "+1-202-555-0107", 63, "Injury"));
        patients.add(new Patient("Olivia", "Anderson", "Rose", "View St 3", "+1-202-555-0108", 77, "Gastritis"));
        patients.add(new Patient("James", "Thomas", "Paul", "Park Ave 21", "+1-202-555-0109", 85, "Flu"));
        patients.add(new Patient("Sophia", "White", "Marie", "Lake Dr 55", "+1-202-555-0110", 95, "Allergy"));

        String searchPatientByDiagnosis = "Covid";
        System.out.println("Current amount patients: " + COLOR_ANSI_BLUE + patients.size() + COLOR_ANSI_RESET);
        System.out.println("Selected diagnosis: " + COLOR_ANSI_RED + searchPatientByDiagnosis + COLOR_ANSI_RESET);
        ListIterator<Patient> list = patients.listIterator();
        try {
            while (list.hasNext()) {
                Patient currentP = list.next();
                if (currentP.GetDiagnosis().equalsIgnoreCase(searchPatientByDiagnosis)) System.out.println(currentP.GetInfo());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        int rangeS = 0, rangeE = 50;
        list = patients.listIterator();
        System.out.println("\nSelected range from " + COLOR_ANSI_BLUE + rangeS + COLOR_ANSI_RESET + " to " + COLOR_ANSI_BLUE + rangeE + COLOR_ANSI_RESET);
        try {
            while (list.hasNext()) {
                Patient currentP = list.next();
                if (currentP.GetNumberCard() >= rangeS && currentP.GetNumberCard() <= rangeE) System.out.println(currentP.GetInfo());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Stack<Long> position = new Stack<>();
        RandomAccessFile file = new RandomAccessFile("patients.dat", "rw");
        for (Patient p: patients) {
            long pos = file.getFilePointer();
            position.push(pos);
            file.writeInt(p.GetId());
            file.writeUTF(p.GetName());
            file.writeUTF(p.GetSurname());
            file.writeUTF(p.GetFatherName());
            file.writeUTF(p.GetAddress());
            file.writeUTF(p.GetNumberPhone());
            file.writeInt(p.GetNumberCard());
            file.writeUTF(p.GetDiagnosis());
        }

        int selectP = 6;
        long pos = 0;
        System.out.print("\nIndexes in the Stack: ");
        while (!position.isEmpty()) {
            long tmp = position.pop();
            System.out.print(COLOR_ANSI_YELLOW + tmp + COLOR_ANSI_RESET + " ");
            if (position.size() + 1 == selectP) pos = tmp;
        }
        System.out.println("\n\nSelected patient: " + COLOR_ANSI_BLUE + selectP + COLOR_ANSI_RESET + " is " + COLOR_ANSI_YELLOW + pos + COLOR_ANSI_RESET + " position");
        file.seek(pos);
        Patient p  = new Patient(file);
        System.out.println(p.GetInfo());
        file.close();
    }
}

final class Patient {
    static int amountP = 0;
    private int id;
    private String name;
    private String surname;
    private String fathername;
    private String address;
    private String numberPhone;
    private int numberCard;
    private String diagnosis;

    Patient(String name, String surname, String fathername, String address, String numberPhone, int numberCard, String diagnosis) {
        amountP++;
        this.id = amountP;
        this.name = name;
        this.surname = surname;
        this.fathername = fathername;
        this.address = address;
        this.numberPhone = numberPhone;
        this.numberCard = numberCard;
        this.diagnosis = diagnosis;
    }

    Patient(RandomAccessFile file) throws IOException {
        this.id = file.readInt();
        this.name = file.readUTF();
        this.surname = file.readUTF();
        this.fathername = file.readUTF();
        this.address = file.readUTF();
        this.numberPhone = file.readUTF();
        this.numberCard = file.readInt();
        this.diagnosis = file.readUTF();
    }

    String GetDiagnosis() { return this.diagnosis; }
    int GetNumberCard() { return this.numberCard; }
    int GetId() { return this.id; }
    String GetName() { return this.name; }
    String GetSurname() { return this.surname; }
    String GetFatherName() {return this.fathername; }
    String GetAddress() { return this.address; }
    String GetNumberPhone() { return this.numberPhone; }
    String GetInfo() {
        return "Patient #" + Main.COLOR_ANSI_FIOL + this.id + Main.COLOR_ANSI_GREEN + " " + this.name + " " + this.surname + " " + Main.COLOR_ANSI_RESET +
                "Number of Card: " + Main.COLOR_ANSI_YELLOW + this.numberCard + " " + Main.COLOR_ANSI_RESET + "has diagnosis: " + Main.COLOR_ANSI_RED + this.diagnosis + Main.COLOR_ANSI_RESET;
    }
}
