
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;

public class SongDAO {

    // READ: ambil semua lagu
    public ArrayList<Song> getAll() throws Exception {
        ArrayList<Song> list = new ArrayList<>();

        String sql = "SELECT s.id, s.title, s.artist_id, s.genre_id, s.duration_seconds, "
                   + "a.name AS artist, g.name AS genre "
                   + "FROM songs s "
                   + "JOIN artists a ON a.id = s.artist_id "
                   + "LEFT JOIN genres g ON g.id = s.genre_id "
                   + "ORDER BY s.id";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            int genreId = rs.getInt("genre_id");

            // Mengecek apakah genre_id bernilai NULL
            if (rs.wasNull()) {
                Song song = new Song(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getInt("artist_id"),
                    null,
                    rs.getInt("duration_seconds")
                );

                song.setArtistName(rs.getString("artist"));
                song.setGenreName(rs.getString("genre"));
                list.add(song);
            } else {
                Song song = new Song(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getInt("artist_id"),
                    genreId,
                    rs.getInt("duration_seconds")
                );

                song.setArtistName(rs.getString("artist"));
                song.setGenreName(rs.getString("genre"));
                list.add(song);
            }
        }

        rs.close();
        ps.close();
        conn.close();

        return list;
    }

    // CREATE: menambahkan lagu
    public void insert(Song song) throws Exception {
        String sql = "INSERT INTO songs (title, artist_id, genre_id, duration_seconds) "
                   + "VALUES (?, ?, ?, ?)";

        Connection conn = DBConnection.getConnection();

        try {
            conn.setAutoCommit(false);

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, song.getTitle());
            ps.setInt(2, song.getArtistId());

            if (song.getGenreId() == null) {
                ps.setNull(3, Types.INTEGER);
            } else {
                ps.setInt(3, song.getGenreId());
            }

            ps.setInt(4, song.getDuration());
            ps.executeUpdate();
            ps.close();

            conn.commit();
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }

    // UPDATE: mengubah data lagu
    public void update(Song song) throws Exception {
        String sql = "UPDATE songs SET title = ?, artist_id = ?, genre_id = ?, "
                   + "duration_seconds = ? WHERE id = ?";

        Connection conn = DBConnection.getConnection();

        try {
            conn.setAutoCommit(false);

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, song.getTitle());
            ps.setInt(2, song.getArtistId());

            if (song.getGenreId() == null) {
                ps.setNull(3, Types.INTEGER);
            } else {
                ps.setInt(3, song.getGenreId());
            }

            ps.setInt(4, song.getDuration());
            ps.setInt(5, song.getId());
            ps.executeUpdate();
            ps.close();

            conn.commit();
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }

    // DELETE: menghapus lagu
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM songs WHERE id = ?";

        Connection conn = DBConnection.getConnection();

        try {
            conn.setAutoCommit(false);

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();

            conn.commit();
        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.close();
        }
    }
}
