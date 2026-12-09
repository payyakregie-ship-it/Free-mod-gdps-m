package com.urclaim.gdps;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private LinearLayout root;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    private TextView label(String value, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextColor(Color.WHITE);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(170, 12, 24)));
        return b;
    }

    private void addButton(String title, Runnable action) {
        Button b = button(title);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(10);
        root.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(9,9,9));
        getWindow().setNavigationBarColor(Color.rgb(9,9,9));
        showHome();
    }

    private void base(String heading, String subheading) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(34), dp(22), dp(24));
        root.setBackgroundColor(Color.rgb(9,9,9));
        TextView title = label(heading, 28, true);
        title.setTextColor(Color.rgb(235,25,40));
        root.addView(title);
        TextView sub = label(subheading, 14, false);
        sub.setPadding(0, dp(6), 0, dp(22));
        root.addView(sub);
        setContentView(root);
    }

    private void showHome() {
        base("URCLAIM GDPS", "FREE MOD GDPS • ANDROID PROJECT");
        addButton("MAIN LEVELS", () -> showLevels());
        addButton("MODERATOR APPLICATION", () -> showModeratorInfo());
        // Hidden easter egg: the lounge entry is intentionally not shown as a normal menu item.
        TextView secret = label("URCLAIM", 1, false);
        secret.setOnClickListener(v -> showLounge());
        root.addView(secret, new LinearLayout.LayoutParams(dp(2), dp(2)));
        secret.setContentDescription("Secret lounge");
        secret.setLongClickable(true);
        secret.setOnLongClickListener(v -> { showLounge(); return true; });
    }

    private void showLevels() {
        base("MAIN LEVELS", "URCLAIM community levels will appear here once the GDPS backend is connected.");
        TextView empty = label("No levels have been synced yet.\n\nServer connection: not configured.", 16, false);
        root.addView(empty);
        addButton("BACK", () -> showHome());
    }

    private void showModeratorInfo() {
        base("MODERATOR APPLICATION", "Applications will be submitted to the URCLAIM server when the backend is connected.");
        root.addView(label("Your application can be reviewed by the owner. Moderator permissions are granted only after server-side approval.", 16, false));
        addButton("BACK", () -> showHome());
    }

    private void showLounge() {
        base("URCLAIM LOUNGE", "Choose one option.");
        addButton("NOPE", () -> Toast.makeText(this, "Nope selected.", Toast.LENGTH_SHORT).show());
        addButton("???", () -> Toast.makeText(this, "The mystery option is locked for now.", Toast.LENGTH_SHORT).show());
        addButton("POO", () -> new AlertDialog.Builder(this)
            .setTitle("Elder Moderator")
            .setMessage("You've found the Elder Moderator easter egg! This submits an Elder Moderator application only. It does not grant real permissions; the server owner must approve the role.")
            .setPositiveButton("OK", (d, w) -> showHome())
            .show());
        addButton("CLOSE LOUNGE", () -> showHome());
    }
}
