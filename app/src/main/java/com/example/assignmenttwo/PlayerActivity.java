package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Collects the player's name and avatar after a game.
 */
public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Receive the final score from GameActivity.
        finalScore = getIntent().getIntExtra("finalScore", 0);

        tv_playerscore.setText("Score: " + finalScore);

        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Validates the player information and submits the score.
     */
    public void onclickSubmit(View view) {

        String name = et_playername.getText().toString().trim();

        if (name.isEmpty()) {
            et_playername.setError("Please enter your name");
            return;
        }

        int selectedId = rg_avatar.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this,
                    "Please select an avatar colour",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarRes;

        if (selectedId == R.id.rb_grey) {
            avatarRes = R.drawable.img_grey_mole;
        } else if (selectedId == R.id.rb_blue) {
            avatarRes = R.drawable.img_blue_mole;
        } else if (selectedId == R.id.rb_orange) {
            avatarRes = R.drawable.img_orange_mole;
        } else if (selectedId == R.id.rb_green) {
            avatarRes = R.drawable.img_green_mole;
        } else if (selectedId == R.id.rb_purple) {
            avatarRes = R.drawable.img_purple_mole;
        } else {
            avatarRes = R.drawable.img_pink_mole;
        }

        Drawable avatar = ContextCompat.getDrawable(
                this, avatarRes);

        Player player = new Player(
                name, avatar, finalScore);

        leaderboardInstance.updateLeaderboard(player);

        // Open the leaderboard after submitting the score.
        Intent intent = new Intent(
                this, LeaderboardActivity.class);

        startActivity(intent);
        finish();
    }
}