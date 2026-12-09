package com.urclaim.gdps;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private LinearLayout root;
    private final int sky = Color.rgb(20, 105, 174);
    private final int deep = Color.rgb(8, 48, 91);
    private final int lime = Color.rgb(119, 220, 48);
    private final int gold = Color.rgb(255, 205, 40);

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    private GradientDrawable shape(int color, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(8));
        d.setStroke(dp(3), stroke);
        return d;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setTextSize(15);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setAllCaps(true);
        b.setBackground(shape(Color.rgb(36, 155, 220), Color.rgb(8, 53, 100)));
        return b;
    }

    private void addButton(String title, Runnable action) {
        Button b = button(title);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(54));
        p.topMargin = dp(10);
        root.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    private void addLevel(String name, String creator, String difficulty, int color) {
        LinearLayout card = new LinearLayout(this);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(12), dp(10), dp(12), dp(10));
        card.setBackground(shape(Color.rgb(13, 66, 116), Color.rgb(5, 37, 75)));
        TextView icon = label("◆", 27, color, true);
        card.addView(icon, new LinearLayout.LayoutParams(dp(44), -2));
        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.addView(label(name, 17, Color.WHITE, true));
        info.addView(label(creator + "  •  " + difficulty, 12, gold, true));
        card.addView(info, new LinearLayout.LayoutParams(0, -2, 1));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(68));
        p.topMargin = dp(9);
        root.addView(card, p);
        card.setOnClickListener(v -> Toast.makeText(this, "This level will be available after the URCLAIM server is connected.", Toast.LENGTH_SHORT).show());
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(deep);
        getWindow().setNavigationBarColor(deep);
        showHome();
    }

    private void base(String heading, String subheading) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(24), dp(18), dp(24));
        root.setBackgroundColor(sky);
        scroll.addView(root);
        TextView cube = label("◆", 42, lime, true);
        cube.setGravity(Gravity.CENTER);
        root.addView(cube);
        TextView title = label(heading, 27, Color.WHITE, true);
        title.setGravity(Gravity.CENTER);
        title.setShadowLayer(3, 2, 3, Color.BLACK);
        root.addView(title);
        TextView sub = label(subheading, 12, gold, true);
        sub.setGravity(Gravity.CENTER);
        sub.setPadding(0, dp(5), 0, dp(18));
        root.addView(sub);
        setContentView(scroll);
    }

    private void showHome() {
        base("URCLAIM GDPS", "JUMP • FLY • PLAY  |  COMMUNITY SERVER");
        addButton("PLAY / MAIN LEVELS", () -> showLevels());
        addButton("MODERATOR APPLICATION", () -> showModeratorInfo());

        // The cube is a visible secret button. Tap or long-press it to open the lounge.
        TextView secret = label("◆", 30, lime, true);
        secret.setGravity(Gravity.CENTER);
        secret.setBackground(shape(deep, lime));
        secret.setContentDescription("Open secret URCLAIM lounge");
        LinearLayout.LayoutParams secretParams = new LinearLayout.LayoutParams(dp(58), dp(58));
        secretParams.gravity = Gravity.CENTER_HORIZONTAL;
        secretParams.topMargin = dp(26);
        root.addView(secret, secretParams);
        secret.setOnClickListener(v -> showLounge());
        secret.setOnLongClickListener(v -> { showLounge(); return true; });

        TextView hint = label("SECRET LOUNGE", 10, Color.WHITE, true);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(0, dp(5), 0, 0);
        root.addView(hint);
    }

    private void showLevels() {
        base("MAIN LEVELS", "OFFICIAL MAIN-LEVEL TITLES  •  URCLAIM STYLE");
        String[][] levels = {
            {"Stereo Madness", "EASY", "1"}, {"Back on Track", "EASY", "2"},
            {"Polargeist", "NORMAL", "3"}, {"Dry Out", "NORMAL", "4"},
            {"Base After Base", "HARD", "5"}, {"Can't Let Go", "HARD", "6"},
            {"Jumper", "HARDER", "7"}, {"Time Machine", "HARDER", "8"},
            {"Cycles", "HARDER", "9"}, {"xStep", "INSANE", "10"},
            {"Clutterfunk", "INSANE", "11"}, {"Theory of Everything", "INSANE", "12"},
            {"Electroman Adventures", "INSANE", "13"}, {"Clubstep", "DEMON", "14"},
            {"Electrodynamix", "INSANE", "15"}, {"Hexagon Force", "INSANE", "16"},
            {"Blast Processing", "HARDER", "17"}, {"Theory of Everything 2", "DEMON", "18"},
            {"Geometrical Dominator", "HARDER", "19"}, {"Deadlocked", "DEMON", "20"},
            {"Fingerdash", "INSANE", "21"}, {"Dash", "INSANE", "22"}
        };
        int[] colors = {lime, gold, Color.CYAN, Color.MAGENTA};
        for (int i = 0; i < levels.length; i++) {
            addLevel(levels[i][0], "MAIN LEVEL " + levels[i][2], levels[i][1], colors[i % colors.length]);
        }
        TextView note = label("All 22 main-level titles are listed here. These are URCLAIM-styled menu entries, not playable level files; gameplay needs a compatible game client and authorized level data/server.", 13, Color.WHITE, false);
        note.setPadding(dp(4), dp(14), dp(4), dp(8));
        root.addView(note);
        addButton("BACK", () -> showHome());
    }

    private void showModeratorInfo() {
        base("MODERATOR APPLICATION", "HELP THE URCLAIM COMMUNITY");
        TextView info = label("Applications are stored on this device for now. They cannot reach the owner until the URCLAIM server/backend is connected. The owner must approve moderator permissions.", 16, Color.WHITE, false);
        root.addView(info);
        addButton("BACK", () -> showHome());
    }

    private void showLounge() {
        base("URCLAIM LOUNGE", "SECRET ROOM  •  CHOOSE ONE");
        addButton("NOPE", () -> Toast.makeText(this, "Nope selected.", Toast.LENGTH_SHORT).show());
        addButton("???", () -> Toast.makeText(this, "The mystery option is locked for now.", Toast.LENGTH_SHORT).show());
        addButton("POO", () -> {
            // Local demo role only. Real server-side permissions must be granted by the owner.
            getSharedPreferences("urclaim_gdps", MODE_PRIVATE)
                .edit().putBoolean("creator_moderator_demo", true).apply();
            showCreatorModerator();
        });
        if (getSharedPreferences("urclaim_gdps", MODE_PRIVATE)
                .getBoolean("creator_moderator_demo", false)) {
            TextView status = label("CREATOR MODERATOR MODE: ACTIVE ON THIS DEVICE (DEMO)", 13, gold, true);
            status.setPadding(0, dp(14), 0, 0);
            root.addView(status);
        }
        addButton("CLOSE LOUNGE", () -> showHome());

    private void showCreatorModerator() {
        base("CREATOR MODERATOR", "URCLAIM LOUNGE  •  DEMO ROLE");
        TextView status = label("◆ CREATOR MODERATOR MODE ACTIVATED ◆", 19, lime, true);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, dp(18), 0, dp(12));
        root.addView(status);
        TextView note = label("POO selected! This device now displays the Creator Moderator role. Real moderator powers (such as managing players or levels) are not enabled by this local demo; they must be granted securely by the URCLAIM server owner.", 15, Color.WHITE, false);
        root.addView(note);
        addButton("BACK TO LOUNGE", () -> showLounge());
        addButton("HOME", () -> showHome());
    }
    }
}
