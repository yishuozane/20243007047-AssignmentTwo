package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

/**
 * Displays the five highest scores stored in the leaderboard.
 */
public class LeaderboardActivity extends AppCompatActivity {

    private Leaderboard leaderboardInstance;

    private ImageView[] avatarViews;
    private TextView[] nameViews;
    private TextView[] scoreViews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leaderboard);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        leaderboardInstance = Leaderboard.getInstance();

        // Connect the five avatar image views.
        avatarViews = new ImageView[]{
                findViewById(R.id.iv_leaderboard_avatar1),
                findViewById(R.id.iv_leaderboard_avatar2),
                findViewById(R.id.iv_leaderboard_avatar3),
                findViewById(R.id.iv_leaderboard_avatar4),
                findViewById(R.id.iv_leaderboard_avatar5)
        };

        // Connect the five player name text views.
        nameViews = new TextView[]{
                findViewById(R.id.tv_leaderboard_name1),
                findViewById(R.id.tv_leaderboard_name2),
                findViewById(R.id.tv_leaderboard_name3),
                findViewById(R.id.tv_leaderboard_name4),
                findViewById(R.id.tv_leaderboard_name5)
        };

        // Connect the five score text views.
        scoreViews = new TextView[]{
                findViewById(R.id.tv_leaderboard_score1),
                findViewById(R.id.tv_leaderboard_score2),
                findViewById(R.id.tv_leaderboard_score3),
                findViewById(R.id.tv_leaderboard_score4),
                findViewById(R.id.tv_leaderboard_score5)
        };

        displayLeaderboard();
    }

    /**
     * Displays player information in descending score order.
     * Unused leaderboard rows remain empty.
     */
    private void displayLeaderboard() {

        ArrayList<Player> players =
                leaderboardInstance.getLeaderboard();

        for (int i = 0; i < avatarViews.length; i++) {

            if (i < players.size()) {

                Player player = players.get(i);

                avatarViews[i].setImageDrawable(
                        player.getPlayerAvatar());

                nameViews[i].setText(
                        player.getPlayerName() + " scored:");

                scoreViews[i].setText(
                        String.valueOf(player.getPlayerScore()));

            } else {

                avatarViews[i].setImageDrawable(null);
                nameViews[i].setText("");
                scoreViews[i].setText("");
            }
        }
    }
}