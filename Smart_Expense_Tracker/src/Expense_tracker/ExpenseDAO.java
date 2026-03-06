package Expense_tracker;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class ExpenseDAO {

    private Connection con;

    public ExpenseDAO() throws Exception {

        Class.forName("com.mysql.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/expense_db",
                "root",
                "Mysql@1311");
    }

    // Add Expense
    public void addExpense(String title, String category, double amount, String date) throws Exception {

        String query = "INSERT INTO expense(title, category, amount, expense_date) VALUES(?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, title);
            ps.setString(2, category);
            ps.setDouble(3, amount);
            ps.setDate(4, Date.valueOf(date));

            ps.executeUpdate();
            System.out.println("Expense Added Successfully!");
        }
    }

    // Fetch all expenses into ArrayList
    public ArrayList<Expense> getAllExpenses() throws Exception {

        ArrayList<Expense> list = new ArrayList<>();
        String query = "SELECT * FROM expense";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                list.add(new Expense(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getDate("expense_date").toLocalDate()
                ));
            }
        }

        return list;
    }

    // Category-wise total using HashMap
    public void categoryReport() throws Exception {

        ArrayList<Expense> list = getAllExpenses();
        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : list) {
            map.put(e.getCategory(),
                    map.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("Category Wise Report:");
        map.forEach((key, value) ->
                System.out.println(key + " : ₹" + value));
    }

    // Monthly report using TreeMap (sorted)
    public void monthlyReport() throws Exception {

        ArrayList<Expense> list = getAllExpenses();
        TreeMap<String, Double> map = new TreeMap<>();

        for (Expense e : list) {

            String month = e.getDate().getMonth().toString();

            map.put(month,
                    map.getOrDefault(month, 0.0) + e.getAmount());
        }

        System.out.println("Monthly Report:");
        map.forEach((key, value) ->
                System.out.println(key + " : ₹" + value));
    }

    // Close connection (Important)
    public void closeConnection() throws Exception {
        if (con != null)
            con.close();
    }
}