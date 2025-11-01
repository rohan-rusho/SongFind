package com.newandromo.dev345857.app699865;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    private EditText inputMoodSongFind;
    private Button btnFindSong, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSongName, textArtistName, textSongGenre, textSongCategory;

    // Song data: each mood/type maps to a list of songs.
    private static final Map<String, List<SongData>> SONG_MAP = new HashMap<>();
    static {
        SONG_MAP.put("romantic", Arrays.asList(
                new SongData("Tum Hi Ho", "Arijit Singh", "Bollywood", "Romantic"),
                new SongData("Perfect", "Ed Sheeran", "Hollywood", "Romantic"),
                new SongData("Pehla Nasha", "Udit Narayan", "Bollywood", "Romantic"),
                new SongData("Just The Way You Are", "Bruno Mars", "Hollywood", "Romantic")
        ));
        SONG_MAP.put("rock", Arrays.asList(
                new SongData("Bohemian Rhapsody", "Queen", "Hollywood", "Rock"),
                new SongData("Highway to Hell", "AC/DC", "Hollywood", "Rock"),
                new SongData("Smoke on the Water", "Deep Purple", "Hollywood", "Rock"),
                new SongData("Sweet Child O' Mine", "Guns N' Roses", "Hollywood", "Rock")
        ));
        SONG_MAP.put("sad", Arrays.asList(
                new SongData("Someone Like You", "Adele", "Hollywood", "Sad"),
                new SongData("Channa Mereya", "Arijit Singh", "Bollywood", "Sad"),
                new SongData("Fix You", "Coldplay", "Hollywood", "Sad"),
                new SongData("Tears Dry On Their Own", "Amy Winehouse", "Hollywood", "Sad")
        ));
        SONG_MAP.put("happy", Arrays.asList(
                new SongData("Happy", "Pharrell Williams", "Hollywood", "Happy"),
                new SongData("Uptown Funk", "Mark Ronson ft. Bruno Mars", "Hollywood", "Happy"),
                new SongData("Gallan Goodiyaan", "Yashita Sharma et al.", "Bollywood", "Happy"),
                new SongData("Can't Stop The Feeling!", "Justin Timberlake", "Hollywood", "Happy")
        ));
        SONG_MAP.put("bengali", Arrays.asList(
                new SongData("Paglu", "Dev & Koel", "Bengali", "Dance"),
                new SongData("Tumi Jake Bhalobasho", "Anupam Roy", "Bengali", "Romantic"),
                new SongData("Moner Manush", "Lalon", "Bengali", "Folk"),
                new SongData("Oporadhi", "Arman Alif", "Bengali", "Pop")
        ));
        SONG_MAP.put("party", Arrays.asList(
                new SongData("London Thumakda", "Various", "Bollywood", "Party"),
                new SongData("Kala Chashma", "Badshah, Neha Kakkar", "Bollywood", "Party"),
                new SongData("Lean On", "Major Lazer & DJ Snake", "Hollywood", "Party"),
                new SongData("3 Peg", "Sharry Mann", "Punjabi", "Party")
        ));
        SONG_MAP.put("motivational", Arrays.asList(
                new SongData("Hall of Fame", "The Script", "Hollywood", "Motivational"),
                new SongData("Zinda", "Siddharth Mahadevan", "Bollywood", "Motivational")
        ));
        SONG_MAP.put("pop", Arrays.asList(
                new SongData("Bad Guy", "Billie Eilish", "Hollywood", "Pop"),
                new SongData("Shape of You", "Ed Sheeran", "Hollywood", "Pop"),
                new SongData("Blinding Lights", "The Weeknd", "Hollywood", "Pop")
        ));
        SONG_MAP.put("retro", Arrays.asList(
                new SongData("Dum Maro Dum", "Asha Bhosle", "Bollywood", "Retro"),
                new SongData("Yeh Sham Mastani", "Kishore Kumar", "Bollywood", "Retro")
        ));
        SONG_MAP.put("duet", Arrays.asList(
                new SongData("Senorita", "Shawn Mendes & Camila Cabello", "Hollywood", "Duet"),
                new SongData("Tera Ban Jaunga", "Akhil & Tulsi Kumar", "Bollywood", "Duet")
        ));
        SONG_MAP.put("instrumental", Arrays.asList(
                new SongData("Canon in D", "Pachelbel", "Classical", "Instrumental"),
                new SongData("River Flows In You", "Yiruma", "Instrumental", "Instrumental")
        ));
        SONG_MAP.put("female", Arrays.asList(
                new SongData("Rolling in the Deep", "Adele", "Hollywood", "Female Vocal"),
                new SongData("Lag Ja Gale", "Lata Mangeshkar", "Bollywood", "Female Vocal")
        ));
        SONG_MAP.put("male", Arrays.asList(
                new SongData("Thinking Out Loud", "Ed Sheeran", "Hollywood", "Male Vocal"),
                new SongData("Tum Se Hi", "Mohit Chauhan", "Bollywood", "Male Vocal")
        ));
        SONG_MAP.put("family", Arrays.asList(
                new SongData("Dil Dhadakne Do", "Priyanka Chopra, Farhan Akhtar", "Bollywood", "Family"),
                new SongData("We Are Family", "Sister Sledge", "Hollywood", "Family")
        ));
        SONG_MAP.put("kids", Arrays.asList(
                new SongData("Baby Shark", "Pinkfong", "Kids", "Children"),
                new SongData("Lakdi Ki Kaathi", "Gauri Bapat", "Bollywood", "Children")
        ));
        // Add more moods/types and multiple songs as needed
    }

    private static class SongData {
        String name, artist, genre, category;
        SongData(String name, String artist, String genre, String category) {
            this.name = name; this.artist = artist; this.genre = genre; this.category = category;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inputMoodSongFind = findViewById(R.id.inputMoodSongFind);
        btnFindSong = findViewById(R.id.btnFindSong);
        btnCopy = findViewById(R.id.btnCopySongFind);
        btnShare = findViewById(R.id.btnShareSongFind);
        btnReset = findViewById(R.id.btnResetSongFind);
        resultCard = findViewById(R.id.resultCardSongFind);
        textSongName = findViewById(R.id.textSongName);
        textArtistName = findViewById(R.id.textArtistName);
        textSongGenre = findViewById(R.id.textSongGenre);
        textSongCategory = findViewById(R.id.textSongCategory);

        btnFindSong.setOnClickListener(v -> {
            String mood = inputMoodSongFind.getText().toString().trim().toLowerCase(Locale.ROOT);
            if (TextUtils.isEmpty(mood)) {
                inputMoodSongFind.setError("Please enter a mood or type");
                return;
            }
            List<SongData> songList = SONG_MAP.get(mood);
            if (songList == null || songList.isEmpty()) {
                // For unknown moods, suggest a random song from all available songs
                List<SongData> allSongs = new ArrayList<>();
                for (List<SongData> list : SONG_MAP.values()) {
                    allSongs.addAll(list);
                }
                if (!allSongs.isEmpty()) {
                    SongData song = allSongs.get(new Random().nextInt(allSongs.size()));
                    textSongName.setText("No exact match, but try:\nSong: " + song.name);
                    textArtistName.setText("Artist: " + song.artist);
                    textSongGenre.setText("Genre: " + song.genre);
                    textSongCategory.setText("Category: " + song.category);
                } else {
                    textSongName.setText("No songs found. Try another mood/type!");
                    textArtistName.setText("Artist: --");
                    textSongGenre.setText("Genre: --");
                    textSongCategory.setText("Category: --");
                }
            } else {
                // Pick a random song from the list for this mood/type
                SongData song = songList.get(new Random().nextInt(songList.size()));
                textSongName.setText("Song: " + song.name);
                textArtistName.setText("Artist: " + song.artist);
                textSongGenre.setText("Genre: " + song.genre);
                textSongCategory.setText("Category: " + song.category);
            }
            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnReset.setOnClickListener(v -> {
            inputMoodSongFind.setText("");
            resultCard.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });

        btnCopy.setOnClickListener(v -> {
            String payload = textSongName.getText().toString() + "\n" +
                    textArtistName.getText().toString() + "\n" +
                    textSongGenre.getText().toString() + "\n" +
                    textSongCategory.getText().toString();
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                ClipData clip = ClipData.newPlainText("SongFind Result", payload);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(MainActivity.this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShare.setOnClickListener(v -> {
            String payload = textSongName.getText().toString() + "\n" +
                    textArtistName.getText().toString() + "\n" +
                    textSongGenre.getText().toString() + "\n" +
                    textSongCategory.getText().toString();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, payload);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }
}