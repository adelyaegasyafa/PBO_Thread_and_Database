-- =====================================================
-- Database : Euphonia (Aplikasi Pemutar Musik)
-- Engine   : MySQL / MariaDB (XAMPP, Laragon)
-- Cara pakai: phpMyAdmin > Import > pilih file ini > Go
--
-- Catatan: nama artis, album, dan lagu berasal dari karya nyata.
-- Durasi (duration_seconds) dan play_count hanya data contoh
-- untuk keperluan tugas (durasi bersifat perkiraan).
-- =====================================================

DROP DATABASE IF EXISTS Euphonia;
CREATE DATABASE Euphonia
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE Euphonia;

-- =====================================================
-- 1. TABEL
-- =====================================================

CREATE TABLE users (
  id            INT AUTO_INCREMENT PRIMARY KEY,
  username      VARCHAR(50)  NOT NULL UNIQUE,
  email         VARCHAR(100) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE artists (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  name       VARCHAR(100) NOT NULL,
  country    VARCHAR(50),
  bio        TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE genres (
  id   INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE albums (
  id           INT AUTO_INCREMENT PRIMARY KEY,
  title        VARCHAR(200) NOT NULL,
  artist_id    INT NOT NULL,
  release_year YEAR,
  cover_url    VARCHAR(255),
  CONSTRAINT fk_album_artist FOREIGN KEY (artist_id)
    REFERENCES artists(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE songs (
  id               INT AUTO_INCREMENT PRIMARY KEY,
  title            VARCHAR(200) NOT NULL,
  artist_id        INT NOT NULL,
  album_id         INT NULL,
  genre_id         INT NULL,
  duration_seconds INT NOT NULL DEFAULT 0,
  file_path        VARCHAR(255),
  play_count       INT NOT NULL DEFAULT 0,
  created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_song_artist FOREIGN KEY (artist_id)
    REFERENCES artists(id) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_song_album FOREIGN KEY (album_id)
    REFERENCES albums(id) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT fk_song_genre FOREIGN KEY (genre_id)
    REFERENCES genres(id) ON DELETE SET NULL ON UPDATE CASCADE,
  INDEX idx_song_title (title)
) ENGINE=InnoDB;

CREATE TABLE playlists (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  user_id     INT NOT NULL,
  name        VARCHAR(100) NOT NULL,
  description VARCHAR(255),
  created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_playlist_user FOREIGN KEY (user_id)
    REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE playlist_songs (
  playlist_id INT NOT NULL,
  song_id     INT NOT NULL,
  position    INT NOT NULL DEFAULT 1,
  added_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (playlist_id, song_id),
  CONSTRAINT fk_ps_playlist FOREIGN KEY (playlist_id)
    REFERENCES playlists(id) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_ps_song FOREIGN KEY (song_id)
    REFERENCES songs(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE favorites (
  user_id  INT NOT NULL,
  song_id  INT NOT NULL,
  liked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (user_id, song_id),
  CONSTRAINT fk_fav_user FOREIGN KEY (user_id)
    REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_fav_song FOREIGN KEY (song_id)
    REFERENCES songs(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE play_history (
  id        INT AUTO_INCREMENT PRIMARY KEY,
  user_id   INT NOT NULL,
  song_id   INT NOT NULL,
  played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_ph_user FOREIGN KEY (user_id)
    REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_ph_song FOREIGN KEY (song_id)
    REFERENCES songs(id) ON DELETE CASCADE ON UPDATE CASCADE,
  INDEX idx_ph_user_time (user_id, played_at)
) ENGINE=InnoDB;

-- =====================================================
-- 2. DATA
-- =====================================================

-- Users
INSERT INTO users (username, email, password_hash) VALUES
('budisantoso', 'budisantoso@gmail.com', 'hash_budisantoso_123'),
('saridewi', 'saridewi@gmail.com', 'hash_saridewi_123'),
('andipratama', 'andipratama@gmail.com', 'hash_andipratama_123');

-- Genres
INSERT INTO genres (name) VALUES
('Pop'),
('R&B'),
('Soul'),
('Neo Soul'),
('Jazz'),
('Rock'),
('Pop Rock'),
('Britpop'),
('Alternative Rock'),
('Indie Rock'),
('Indie Pop'),
('Indie Folk'),
('Dream Pop'),
('Synth-pop');

-- Artists (id urut sesuai daftar)
INSERT INTO artists (name, country, bio) VALUES
('Raisa', 'Indonesia', 'Penyanyi dan penulis lagu pop/R&B asal Jakarta, dikenal lewat lagu Serba Salah.'),
('Tulus', 'Indonesia', 'Penyanyi solo asal Bukittinggi dengan sentuhan jazz dan pop yang khas.'),
('HIVI!', 'Indonesia', 'Grup musik pop asal Jakarta yang populer lewat lagu-lagu bertema cinta remaja.'),
('Dewa 19', 'Indonesia', 'Band rock legendaris asal Surabaya yang dibentuk pada 1986.'),
('MALIQ & D''Essentials', 'Indonesia', 'Grup asal Jakarta dengan perpaduan jazz, soul, funk, dan pop.'),
('Payung Teduh', 'Indonesia', 'Grup indie asal Jakarta dengan nuansa folk, jazz, dan keroncong.'),
('Ten2Five', 'Indonesia', 'Band pop asal Jakarta yang dikenal lewat lagu I Will Fly.'),
('Kahitna', 'Indonesia', 'Grup musik asal Bandung yang dibentuk pada 1986, dikenal lewat lagu-lagu cinta.'),
('Arctic Monkeys', 'United Kingdom', 'Band indie rock asal Sheffield, Inggris.'),
('Taylor Swift', 'United States', 'Penyanyi dan penulis lagu asal Amerika Serikat dengan karya pop dan folk.'),
('The 1975', 'United Kingdom', 'Band asal Manchester dengan gaya pop alternatif dan synth-pop.'),
('Cigarettes After Sex', 'United States', 'Band dream pop asal Brooklyn dengan nuansa ambient yang tenang.'),
('Oasis', 'United Kingdom', 'Band Britpop asal Manchester yang populer pada era 1990-an.'),
('Daniel Caesar', 'Canada', 'Penyanyi R&B dan soul asal Toronto, peraih Grammy.'),
('wave to earth', 'South Korea', 'Trio indie asal Seoul dengan nuansa jazzy, dream pop, dan lo-fi.'),
('Ariana Grande', 'United States', 'Penyanyi pop dan R&B asal Amerika Serikat.');

-- Albums
INSERT INTO albums (title, artist_id, release_year, cover_url) VALUES
('Raisa', 1, 2011, 'covers/raisa.jpg'),
('Heart to Heart', 1, 2013, 'covers/heart_to_heart.jpg'),
('Handmade', 1, 2016, 'covers/handmade.jpg'),
('Gajah', 2, 2014, 'covers/gajah.jpg'),
('Monokrom', 2, 2016, 'covers/monokrom.jpg'),
('Manusia', 2, 2022, 'covers/manusia.jpg'),
('Say Hi to HIVI!', 3, 2012, 'covers/say_hi_to_hivi.jpg'),
('Kereta Kencan', 3, 2017, 'covers/kereta_kencan.jpg'),
('Dewa 19', 4, 1992, 'covers/dewa_19.jpg'),
('Bintang Lima', 4, 2000, 'covers/bintang_lima.jpg'),
('Cintailah Cinta', 4, 2002, 'covers/cintailah_cinta.jpg'),
('1st', 5, 2005, 'covers/1st.jpg'),
('Free Your Mind', 5, 2007, 'covers/free_your_mind.jpg'),
('Musik Pop', 5, 2014, 'covers/musik_pop.jpg'),
('Dunia Batas', 6, 2012, 'covers/dunia_batas.jpg'),
('Ruang Tunggu', 6, 2017, 'covers/ruang_tunggu.jpg'),
('I Will Fly', 7, 2004, 'covers/i_will_fly.jpg'),
('3', 7, 2007, 'covers/3.jpg'),
('Cerita Cinta', 8, 1994, 'covers/cerita_cinta.jpg'),
('Cantik', 8, 1996, 'covers/cantik.jpg'),
('Lebih Dari Sekedar Cantik', 8, 2010, 'covers/lebih_dari_sekedar_cantik.jpg'),
('Favourite Worst Nightmare', 9, 2007, 'covers/favourite_worst_nightmare.jpg'),
('AM', 9, 2013, 'covers/am.jpg'),
('1989', 10, 2014, 'covers/1989.jpg'),
('folklore', 10, 2020, 'covers/folklore.jpg'),
('Midnights', 10, 2022, 'covers/midnights.jpg'),
('The 1975', 11, 2013, 'covers/the_1975.jpg'),
('I like it when you sleep, for you are so beautiful yet so unaware of it', 11, 2016, 'covers/i_like_it_when_you_sleep_for_you_are_so_beautiful_yet_so_una.jpg'),
('Cigarettes After Sex', 12, 2017, 'covers/cigarettes_after_sex.jpg'),
('Definitely Maybe', 13, 1994, 'covers/definitely_maybe.jpg'),
('(What''s the Story) Morning Glory?', 13, 1995, 'covers/what_s_the_story_morning_glory.jpg'),
('Freudian', 14, 2017, 'covers/freudian.jpg'),
('Case Study 01', 14, 2019, 'covers/case_study_01.jpg'),
('summer flows 0.02', 15, 2020, 'covers/summer_flows_0_02.jpg'),
('0.1 flaws and all.', 15, 2023, 'covers/0_1_flaws_and_all.jpg'),
('thank u, next', 16, 2019, 'covers/thank_u_next.jpg'),
('Positions', 16, 2020, 'covers/positions.jpg');

-- Songs
INSERT INTO songs (title, artist_id, album_id, genre_id, duration_seconds, file_path, play_count) VALUES
('Serba Salah', 1, 1, 1, 252, 'music/serba_salah.mp3', 98000),
('LDR', 1, 2, 2, 262, 'music/ldr.mp3', 52000),
('Jatuh Hati', 1, 3, 1, 243, 'music/jatuh_hati.mp3', 73000),
('Teman Hidup', 2, 4, 1, 262, 'music/teman_hidup.mp3', 70000),
('Pamit', 2, 5, 1, 279, 'music/pamit.mp3', 80000),
('Hati-Hati di Jalan', 2, 6, 1, 246, 'music/hati_hati_di_jalan.mp3', 120000),
('Orang Ke-3', 3, 7, 1, 222, 'music/orang_ke_3.mp3', 88000),
('Siapkah Kau ''Tuk Jatuh Cinta Lagi', 3, 8, 7, 251, 'music/siapkah_kau_tuk_jatuh_cinta_lagi.mp3', 95000),
('Pelangi', 3, 8, 1, 236, 'music/pelangi.mp3', 60000),
('Kangen', 4, 9, 7, 262, 'music/kangen.mp3', 90000),
('Roman Picisan', 4, 10, 6, 293, 'music/roman_picisan.mp3', 85000),
('Pupus', 4, 11, 7, 309, 'music/pupus.mp3', 99000),
('Untitled', 5, 12, 4, 290, 'music/untitled.mp3', 70000),
('Heaven', 5, 13, 3, 216, 'music/heaven.mp3', 52000),
('Ananda', 5, 14, 5, 270, 'music/ananda.mp3', 18000),
('Berdua Saja', 6, 15, 12, 269, 'music/berdua_saja.mp3', 75000),
('Menuju Senja', 6, 15, 5, 308, 'music/menuju_senja.mp3', 68000),
('Akad', 6, 16, 12, 250, 'music/akad.mp3', 110000),
('I Will Fly', 7, 17, 1, 246, 'music/i_will_fly.mp3', 40000),
('Jingga', 7, 17, 1, 241, 'music/jingga.mp3', 21000),
('Hanya Untukmu', 7, 18, 1, 258, 'music/hanya_untukmu.mp3', 69000),
('Cerita Cinta', 8, 19, 1, 265, 'music/cerita_cinta.mp3', 87000),
('Cantik', 8, 20, 1, 240, 'music/cantik.mp3', 94000),
('Mantan Terindah', 8, 21, 1, 260, 'music/mantan_terindah.mp3', 85000),
('505', 9, 22, 10, 253, 'music/505.mp3', 210000),
('Do I Wanna Know?', 9, 23, 9, 272, 'music/do_i_wanna_know.mp3', 320000),
('R U Mine?', 9, 23, 9, 201, 'music/r_u_mine.mp3', 180000),
('Blank Space', 10, 24, 14, 231, 'music/blank_space.mp3', 400000),
('cardigan', 10, 25, 12, 239, 'music/cardigan.mp3', 260000),
('Anti-Hero', 10, 26, 14, 200, 'music/anti_hero.mp3', 420000),
('Chocolate', 11, 27, 11, 224, 'music/chocolate.mp3', 140000),
('Somebody Else', 11, 28, 14, 347, 'music/somebody_else.mp3', 150000),
('The Sound', 11, 28, 7, 200, 'music/the_sound.mp3', 130000),
('Apocalypse', 12, 29, 13, 290, 'music/apocalypse.mp3', 300000),
('K.', 12, 29, 13, 323, 'music/k.mp3', 170000),
('Sunsetz', 12, 29, 13, 291, 'music/sunsetz.mp3', 190000),
('Live Forever', 13, 30, 8, 276, 'music/live_forever.mp3', 180000),
('Wonderwall', 13, 31, 8, 258, 'music/wonderwall.mp3', 500000),
('Don''t Look Back in Anger', 13, 31, 8, 288, 'music/don_t_look_back_in_anger.mp3', 420000),
('Get You', 14, 32, 2, 278, 'music/get_you.mp3', 330000),
('Best Part', 14, 32, 2, 209, 'music/best_part.mp3', 450000),
('Love Again', 14, 33, 2, 215, 'music/love_again.mp3', 120000),
('seasons', 15, 34, 11, 256, 'music/seasons.mp3', 280000),
('love.', 15, 35, 11, 308, 'music/love.mp3', 260000),
('bad', 15, 35, 11, 263, 'music/bad.mp3', 240000),
('7 rings', 16, 36, 1, 178, 'music/7_rings.mp3', 390000),
('thank u, next', 16, 36, 1, 207, 'music/thank_u_next.mp3', 410000),
('positions', 16, 37, 2, 172, 'music/positions.mp3', 220000);

-- Playlists
INSERT INTO playlists (user_id, name, description) VALUES
(1, 'Santai Sore', 'Lagu untuk menemani sore hari'),
(2, 'Fokus Belajar', 'Musik tenang untuk belajar'),
(3, 'Britpop & Indie', 'Britpop dan indie favorit');

-- Isi playlist
INSERT INTO playlist_songs (playlist_id, song_id, position) VALUES
(1, 6, 1),
(1, 18, 2),
(1, 17, 3),
(1, 41, 4),
(1, 36, 5),
(2, 34, 1),
(2, 35, 2),
(2, 45, 3),
(2, 44, 4),
(2, 40, 5),
(3, 38, 1),
(3, 39, 2),
(3, 25, 3),
(3, 26, 4);

-- Favorit
INSERT INTO favorites (user_id, song_id) VALUES
(1, 6),
(1, 18),
(1, 10),
(2, 34),
(2, 28),
(2, 3),
(3, 26),
(3, 25),
(3, 38);

-- Riwayat pemutaran
INSERT INTO play_history (user_id, song_id) VALUES
(1, 6),
(1, 18),
(1, 6),
(1, 10),
(2, 34),
(2, 35),
(2, 46),
(2, 1),
(3, 26),
(3, 25),
(3, 38),
(3, 26);

-- =====================================================
-- 3. VIEW (memudahkan query di Java)
-- =====================================================

CREATE OR REPLACE VIEW v_song_detail AS
SELECT
  s.id,
  s.title,
  ar.name  AS artist,
  al.title AS album,
  al.release_year,
  g.name   AS genre,
  s.duration_seconds,
  SEC_TO_TIME(s.duration_seconds) AS duration,
  s.play_count
FROM songs s
JOIN artists ar     ON ar.id = s.artist_id
LEFT JOIN albums al ON al.id = s.album_id
LEFT JOIN genres g  ON g.id  = s.genre_id;

CREATE OR REPLACE VIEW v_playlist_detail AS
SELECT
  p.id   AS playlist_id,
  p.name AS playlist_name,
  u.username AS owner,
  s.title AS song_title,
  ar.name AS artist,
  ps.position
FROM playlists p
JOIN users u           ON u.id = p.user_id
JOIN playlist_songs ps ON ps.playlist_id = p.id
JOIN songs s           ON s.id = ps.song_id
JOIN artists ar        ON ar.id = s.artist_id
ORDER BY p.id, ps.position;

-- =====================================================
-- 4. CONTOH QUERY
-- =====================================================
-- SELECT * FROM v_song_detail;
-- SELECT * FROM v_song_detail WHERE artist = 'Oasis';
-- SELECT * FROM v_song_detail WHERE title LIKE '%Senja%';
-- SELECT * FROM v_song_detail ORDER BY play_count DESC LIMIT 10;
-- SELECT * FROM v_playlist_detail WHERE playlist_id = 1;
--
-- INSERT INTO songs (title, artist_id, album_id, genre_id, duration_seconds)
-- VALUES ('Lagu Baru', 1, 1, 1, 200);
-- UPDATE songs SET title = 'Judul Baru' WHERE id = 1;
-- DELETE FROM songs WHERE id = 1;
