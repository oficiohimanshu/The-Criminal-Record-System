import java.sql.*;
import java.util.ArrayList;

public class CriminalDAO {
    private Connection con;

    public CriminalDAO() {
        con = DatabaseConnection.getConnection();
    }

    // Add criminal
    public void addCriminal(Criminal criminal) throws SQLException {
        String sql = "INSERT INTO criminals (name, age, gender, crime_type, crime_description, arrest_date, prison_term) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, criminal.name);
        ps.setInt(2, criminal.age);
        ps.setString(3, criminal.gender);
        ps.setString(4, criminal.crimeType);
        ps.setString(5, criminal.crimeDescription);
        ps.setString(6, criminal.arrestDate);
        ps.setInt(7, criminal.prisonTerm);
        ps.executeUpdate();
        System.out.println("Criminal added successfully!");
    }

    // View all criminals
    public ArrayList<Criminal> getAllCriminals() throws SQLException {
        ArrayList<Criminal> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM criminals");

        while (rs.next()) {
            Criminal c = new Criminal(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("crime_type"),
                    rs.getString("crime_description"),
                    rs.getString("arrest_date"),
                    rs.getInt("prison_term")
            );
            list.add(c);
        }
        return list;
    }

    // Search by ID
    public Criminal searchById(int id) throws SQLException {
        String sql = "SELECT * FROM criminals WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Criminal(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("crime_type"),
                    rs.getString("crime_description"),
                    rs.getString("arrest_date"),
                    rs.getInt("prison_term")
            );
        }
        return null;
    }

    // Search by name
    public ArrayList<Criminal> searchByName(String name) throws SQLException {
        ArrayList<Criminal> list = new ArrayList<>();
        String sql = "SELECT * FROM criminals WHERE name LIKE ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + name + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Criminal c = new Criminal(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("crime_type"),
                    rs.getString("crime_description"),
                    rs.getString("arrest_date"),
                    rs.getInt("prison_term")
            );
            list.add(c);
        }
        return list;
    }

    // Update criminal
    public void updateCriminal(Criminal criminal) throws SQLException {
        String sql = "UPDATE criminals SET name=?, age=?, gender=?, crime_type=?, crime_description=?, arrest_date=?, prison_term=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, criminal.name);
        ps.setInt(2, criminal.age);
        ps.setString(3, criminal.gender);
        ps.setString(4, criminal.crimeType);
        ps.setString(5, criminal.crimeDescription);
        ps.setString(6, criminal.arrestDate);
        ps.setInt(7, criminal.prisonTerm);
        ps.setInt(8, criminal.id);
        ps.executeUpdate();
        System.out.println("Record updated successfully!");
    }

    // Delete criminal
    public void deleteCriminal(int id) throws SQLException {
        String sql = "DELETE FROM criminals WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Record deleted successfully!");
    }

    // Sort by age
    public ArrayList<Criminal> sortByAge(boolean ascending) throws SQLException {
        ArrayList<Criminal> list = new ArrayList<>();
        String order = ascending ? "ASC" : "DESC";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM criminals ORDER BY age " + order);

        while (rs.next()) {
            Criminal c = new Criminal(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("crime_type"),
                    rs.getString("crime_description"),
                    rs.getString("arrest_date"),
                    rs.getInt("prison_term")
            );
            list.add(c);
        }
        return list;
    }

    // Sort by crime type
    public ArrayList<Criminal> sortByCrimeType() throws SQLException {
        ArrayList<Criminal> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM criminals ORDER BY crime_type");

        while (rs.next()) {
            Criminal c = new Criminal(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("crime_type"),
                    rs.getString("crime_description"),
                    rs.getString("arrest_date"),
                    rs.getInt("prison_term")
            );
            list.add(c);
        }
        return list;
    }

    // Sort by arrest date
    public ArrayList<Criminal> sortByArrestDate() throws SQLException {
        ArrayList<Criminal> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM criminals ORDER BY arrest_date DESC");

        while (rs.next()) {
            Criminal c = new Criminal(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("crime_type"),
                    rs.getString("crime_description"),
                    rs.getString("arrest_date"),
                    rs.getInt("prison_term")
            );
            list.add(c);
        }
        return list;
    }
}