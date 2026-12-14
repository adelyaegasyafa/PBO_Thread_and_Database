import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestKoneksi {
    public static void main(String[] args) {
        String sql = "SELECT id, title, artist FROM v_song_detail LIMIT 5";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Koneksi berhasil!");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                    + rs.getString("title") + " | " + rs.getString("artist"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}