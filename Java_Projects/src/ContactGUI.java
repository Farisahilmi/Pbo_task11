import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class ContactGUI extends JFrame {

    JTextField txtName, txtPhone;

    JButton btnAdd, btnEdit, btnDelete;

    DefaultListModel<Contact> model;

    JList<Contact> contactList;

    ArrayList<Contact> contacts = new ArrayList<>();

    public ContactGUI() {

        setTitle("Phone Contact");
        setSize(400,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtName = new JTextField(20);
        txtPhone = new JTextField(20);

        btnAdd = new JButton("Add");
        btnEdit = new JButton("Edit");
        btnDelete = new JButton("Delete");

        model = new DefaultListModel<>();
        contactList = new JList<>(model);

        JPanel panel = new JPanel(new GridLayout(3,2));

        panel.add(new JLabel("Name"));
        panel.add(txtName);

        panel.add(new JLabel("Phone"));
        panel.add(txtPhone);

        panel.add(btnAdd);
        panel.add(btnEdit);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(contactList), BorderLayout.CENTER);
        add(btnDelete, BorderLayout.SOUTH);

        // ADD
        btnAdd.addActionListener(e -> {

            String name = txtName.getText();
            String phone = txtPhone.getText();

            if(name.isEmpty() || phone.isEmpty()){
                JOptionPane.showMessageDialog(this,"Fill all fields");
                return;
            }

            Contact c = new Contact(name, phone);

            contacts.add(c);
            model.addElement(c);

            txtName.setText("");
            txtPhone.setText("");
        });

        // SELECT
        contactList.addListSelectionListener(e -> {

            Contact c = contactList.getSelectedValue();

            if(c != null){
                txtName.setText(c.getName());
                txtPhone.setText(c.getPhone());
            }

        });

        // EDIT
        btnEdit.addActionListener(e -> {

            int index = contactList.getSelectedIndex();

            if(index == -1){
                JOptionPane.showMessageDialog(this,"Select Contact");
                return;
            }

            Contact c = contacts.get(index);

            c.setName(txtName.getText());
            c.setPhone(txtPhone.getText());

            model.set(index,c);

        });

        // DELETE
        btnDelete.addActionListener(e -> {

            int index = contactList.getSelectedIndex();

            if(index == -1){
                JOptionPane.showMessageDialog(this,"Select Contact");
                return;
            }

            contacts.remove(index);
            model.remove(index);

            txtName.setText("");
            txtPhone.setText("");

        });

    }
}