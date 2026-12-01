package you2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class UpdateEmp extends JFrame implements ActionListener {
    private JTextField empIdField, telephoneField, nameField, yearsField;
    private JTextArea textArea;
    private JButton getButton, updateButton, displayButton, saveButton;

    private ArrayList<Record> records = new ArrayList<>();
    private BufferedReader reader;
    private String currentLine;

    public UpdateEmp() {
        super("Employee Updater");
        setLayout(new FlowLayout());

        empIdField = new JTextField(5); empIdField.setEditable(false);
        telephoneField = new JTextField(15);
        nameField = new JTextField(15);
        yearsField = new JTextField(5);

        getButton = new JButton("Get Record");
        updateButton = new JButton("Update");
        displayButton = new JButton("Display All Records");
        saveButton = new JButton("Save Records");

        textArea = new JTextArea(10, 40); textArea.setEditable(false);

        add(new JLabel("Emp ID")); add(empIdField);
        add(new JLabel("Telephone")); add(telephoneField);
        add(new JLabel("Name")); add(nameField);
        add(new JLabel("Years")); add(yearsField);

        add(getButton); add(updateButton); add(displayButton); add(saveButton);
        add(new JScrollPane(textArea));

        getButton.addActionListener(this);
        updateButton.addActionListener(this);
        displayButton.addActionListener(this);
        saveButton.addActionListener(this);
        try {
            reader = new BufferedReader(new FileReader("Emp.txt"));
           // reader = new BufferedReader(new FileReader("src/you2/Emp.txt"));
            //reader = new BufferedReader(new FileReader("you2/Emp.txt"));
            System.out.println("Emp.txt successfully opened.");
        } catch (IOException e) {
            System.err.println("Failed to open Emp.txt: " + e.getMessage());
            e.printStackTrace();
        }

        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == getButton) {
            try {
                if ((currentLine = reader.readLine()) != null) {
                    String[] parts = currentLine.split(" ");
                    empIdField.setText(parts[0]);
                    telephoneField.setText(parts[1]);
                    nameField.setText(parts[2]);
                    yearsField.setText(parts[3]);
                } else {
                    textArea.setText("No more records in Emp.txt");
                }
            } catch (IOException ex) {
                textArea.setText("Error reading Emp.txt");
            }
        }

        else if (e.getSource() == updateButton) {
            try {
                int empId = Integer.parseInt(empIdField.getText());
                String tel = telephoneField.getText();
                String name = nameField.getText();
                int years = Integer.parseInt(yearsField.getText());

                Record rec = new Record(empId, tel, name, years);
                records.add(rec);

                telephoneField.setText(""); nameField.setText(""); yearsField.setText("");
            } catch (Exception ex) {
                textArea.setText("Error adding record");
            }
        }

        else if (e.getSource() == displayButton) {
            bubbleSort();
            textArea.setText("");
            for (Record r : records) {
                textArea.append(r.toString() + "\n");
            }
        }

        else if (e.getSource() == saveButton) {
            try (RandomAccessFile raf = new RandomAccessFile("Emp.dat", "rw")) {
                int RECORD_SIZE = 38;
                for (Record r : records) {
                    int pos = (r.getEmpId() - 1) * RECORD_SIZE;
                    raf.seek(pos);
                    r.write(raf);
                }
                textArea.setText("Records saved to Emp.dat");
            } catch (IOException ex) {
                textArea.setText("Error saving to Emp.dat");
            }
        }
    }

    private void bubbleSort() {
        for (int i = 0; i < records.size(); i++) {
            for (int j = 0; j < records.size() - i - 1; j++) {
                if (records.get(j).getYears() > records.get(j + 1).getYears()) {
                    Collections.swap(records, j, j + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        new UpdateEmp();
    }
}

class Record {

    private String name, telephone;
    private int empId, years;
    public Record() { empId=0; telephone=null; name=null; years=0; }
    public Record(int e, String ph, String n, int y) {
        empId=e; telephone=ph; name=n; years=y;
    }

    public void setEmpId(int e) { empId=e; }
    public void setName(String n) { name=n; }
    public void setTelephone(String ph) { telephone=ph; }
    public void setYears(int y) { years=y; }
    public int getEmpId() { return empId; }
    public int getYears() { return years; }
    public String getName() { return name; }
    public String getTelephone() { return telephone; }

    public String toString() {
        return name + " "+telephone+" EmpId="+empId+" Years="+years;
    }

    public void write( RandomAccessFile file ) throws IOException   {
        file.writeInt( empId );
        byte b1[] = new byte[ 15 ];
        if ( telephone != null )
            telephone.getBytes( 0, telephone.length(), b1, 0 );
        file.write( b1 );
        byte b2[] = new byte[ 15 ];
        if ( name != null )
            name.getBytes( 0, name.length(), b2, 0 );
        file.write( b2 );
        file.writeInt( years );
    }
}
