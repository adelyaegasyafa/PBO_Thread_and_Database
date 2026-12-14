
public class Song {
    private int id;
    private String title;
    private int artistId;
    private Integer genreId;
    private int duration;       // dalam detik
    private String artistName;
    private String genreName;

    public Song(int id, String title, int artistId, Integer genreId, int duration) {
        this.id = id;
        this.title = title;
        this.artistId = artistId;
        this.genreId = genreId;
        this.duration = duration;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getArtistId() {
        return artistId;
    }

    public Integer getGenreId() {
        return genreId;
    }

    public int getDuration() {
        return duration;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getGenreName() {
        return genreName;
    }

    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }
}
