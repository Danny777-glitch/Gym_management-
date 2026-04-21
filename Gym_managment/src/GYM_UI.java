import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class GYM_UI {

    JFrame f;
    JTextArea area;

    public GYM_UI() {

        f = new JFrame("Gym Dashboard");
        f.setSize(550,550);
        f.setLayout(null);
        f.setLocationRelativeTo(null);
        f.getContentPane().setBackground(new Color(20,20,20));

        JLabel title = new JLabel("GYM MANAGEMENT SYSTEM");
        title.setBounds(50,10,400,30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setHorizontalAlignment(JLabel.CENTER);

        JButton add = new JButton("Add Member");
        JButton delete = new JButton("Delete Member");
        JButton update = new JButton("Update Member");
        JButton pay = new JButton("Pay Fee");

        JButton view = new JButton("View Members");
        JButton cardio = new JButton("Cardio");
        JButton strength = new JButton("Strength");
        JButton premium = new JButton("Premium");

        JButton pending = new JButton("Pending Fees");
        JButton stats = new JButton("Stats");

        add.setBounds(30,60,150,30);
        delete.setBounds(200,60,150,30);
        update.setBounds(370,60,150,30);

        pay.setBounds(30,100,150,30);

        view.setBounds(30,150,150,30);
        cardio.setBounds(200,150,150,30);
        strength.setBounds(370,150,150,30);
        premium.setBounds(30,190,150,30);

        pending.setBounds(200,190,150,30);
        stats.setBounds(370,190,150,30);

        area = new JTextArea();
        area.setBounds(30,240,490,250);
        area.setBackground(new Color(40,40,40));
        area.setForeground(Color.WHITE);

        f.add(title);
        f.add(add); f.add(delete); f.add(update); f.add(pay);
        f.add(view); f.add(cardio); f.add(strength);
        f.add(premium); f.add(pending); f.add(stats);
        f.add(area);

        f.setVisible(true);

        // ADD MEMBER
        add.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog("Name:");
                int age = Integer.parseInt(JOptionPane.showInputDialog("Age:"));
                String phone = JOptionPane.showInputDialog("Phone:");
                String plan = JOptionPane.showInputDialog("Plan (Cardio/Strength/Premium):");

                Connection conn = DBconnection.getConnection();

                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO members(name, age, phone, join_date, membership_type) VALUES (?,?,?,?,?)");

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, phone);
                ps.setString(4, java.time.LocalDate.now().toString());
                ps.setString(5, plan);

                ps.executeUpdate();

                int amount = plan.equalsIgnoreCase("Cardio") ? 1000 :
                        plan.equalsIgnoreCase("Strength") ? 2500 : 5000;

                PreparedStatement p2 = conn.prepareStatement(
                        "INSERT INTO payments(member_id, amount, due_date, status) " +
                                "VALUES ((SELECT member_id FROM members WHERE phone=?), ?, ?, 'PENDING')");

                p2.setString(1, phone);
                p2.setInt(2, amount);
                p2.setString(3, java.time.LocalDate.now().plusDays(30).toString());

                p2.executeUpdate();

                JOptionPane.showMessageDialog(f, "Member Added ✅");

                conn.close();

            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        //  DELETE
        delete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Member ID:"));

                Connection conn = DBconnection.getConnection();

                PreparedStatement p1 = conn.prepareStatement(
                        "DELETE FROM payments WHERE member_id=?");
                p1.setInt(1, id);
                p1.executeUpdate();

                PreparedStatement p2 = conn.prepareStatement(
                        "DELETE FROM members WHERE member_id=?");
                p2.setInt(1, id);
                p2.executeUpdate();

                JOptionPane.showMessageDialog(f, "Deleted 🗑");

                conn.close();

            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        //  UPDATE
        update.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Member ID:"));
                String name = JOptionPane.showInputDialog("New Name:");
                int age = Integer.parseInt(JOptionPane.showInputDialog("New Age:"));

                Connection conn = DBconnection.getConnection();

                PreparedStatement ps = conn.prepareStatement(
                        "UPDATE members SET name=?, age=? WHERE member_id=?");

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setInt(3, id);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(f, "Updated ✏");

                conn.close();

            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        //  PAY + RECEIPT (FIXED)
        pay.addActionListener(e -> {
            try {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Member ID:"));

                Connection conn = DBconnection.getConnection();

                PreparedStatement ps1 = conn.prepareStatement(
                        "SELECT membership_type, name FROM members WHERE member_id=?");
                ps1.setInt(1, id);

                ResultSet rs = ps1.executeQuery();

                if(rs.next()) {

                    String type = rs.getString(1).trim();
                    String name = rs.getString(2);

                    int amount = 0;
                    if(type.equalsIgnoreCase("Cardio")) amount = 1000;
                    else if(type.equalsIgnoreCase("Strength")) amount = 2500;
                    else if(type.equalsIgnoreCase("Premium")) amount = 5000;

                    PreparedStatement ps = conn.prepareStatement(
                            "UPDATE payments SET status='PAID', payment_date=CURDATE() " +
                                    "WHERE member_id=? AND status='PENDING'");
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();

                    if(rows > 0) {
                        JOptionPane.showMessageDialog(f,
                                "----- RECEIPT -----\n" +
                                        "Name: " + name + "\n" +
                                        "Plan: " + type + "\n" +
                                        "Amount: ₹" + amount + "\n" +
                                        "Date: " + java.time.LocalDate.now() + "\n" +
                                        "Status: PAID ✅");
                    } else {
                        JOptionPane.showMessageDialog(f, "Already Paid 😏");
                    }

                } else {
                    JOptionPane.showMessageDialog(f, "Member not found 😒");
                }

                conn.close();

            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });

        //  VIEW
        view.addActionListener(e -> show("SELECT * FROM members"));
        cardio.addActionListener(e -> show("SELECT * FROM members WHERE membership_type='Cardio'"));
        strength.addActionListener(e -> show("SELECT * FROM members WHERE membership_type='Strength'"));
        premium.addActionListener(e -> show("SELECT * FROM members WHERE membership_type='Premium'"));

        //  PENDING
        pending.addActionListener(e -> show(
                "SELECT m.name, p.status FROM payments p " +
                        "JOIN members m ON m.member_id=p.member_id " +
                        "WHERE p.status='PENDING'"
        ));

        // STATS
        stats.addActionListener(e -> showStats());
    }

    void show(String q){
        try{
            Connection conn = DBconnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(q);

            area.setText("");

            while(rs.next()){
                area.append(rs.getString(1)+" | "+rs.getString(2)+"\n");
            }

            conn.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    void showStats(){
        try{
            Connection conn = DBconnection.getConnection();

            Statement s1 = conn.createStatement();
            ResultSet t = s1.executeQuery("SELECT COUNT(*) FROM members"); t.next();

            Statement s2 = conn.createStatement();
            ResultSet c = s2.executeQuery("SELECT COUNT(*) FROM members WHERE membership_type='Cardio'"); c.next();

            Statement s3 = conn.createStatement();
            ResultSet s = s3.executeQuery("SELECT COUNT(*) FROM members WHERE membership_type='Strength'"); s.next();

            Statement s4 = conn.createStatement();
            ResultSet p = s4.executeQuery("SELECT COUNT(*) FROM members WHERE membership_type='Premium'"); p.next();

            area.setText("Total: "+t.getInt(1)+
                    "\nCardio: "+c.getInt(1)+
                    "\nStrength: "+s.getInt(1)+
                    "\nPremium: "+p.getInt(1));

            conn.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}