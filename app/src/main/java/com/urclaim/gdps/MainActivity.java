package com.urclaim.gdps;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private LinearLayout root;
    private final int sky = Color.rgb(22, 133, 190);
    private final int navy = Color.rgb(8, 58, 105);
    private final int green = Color.rgb(130, 230, 48);
    private final int yellow = Color.rgb(255, 218, 52);
    private final int white = Color.WHITE;

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable panel(int color, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(12));
        d.setStroke(dp(3), stroke);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button makeButton(String value, int color) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(white);
        b.setTextSize(15);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setAllCaps(true);
        b.setBackground(panel(color, navy));
        return b;
    }

    private void addButton(String value, int color, Runnable action) {
        Button b = makeButton(value, color);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(58));
        p.topMargin = dp(9);
        root.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);
        showHome();
    }

    private void base(String heading, String subtitle) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(18), dp(22), dp(18), dp(24));
        root.setBackgroundColor(sky);
        scroll.addView(root);
        setContentView(scroll);

        TextView cube = text("◆", 48, green, true);
        cube.setGravity(Gravity.CENTER);
        root.addView(cube);
        TextView title = text(heading, 27, white, true);
        title.setGravity(Gravity.CENTER);
        title.setShadowLayer(3, 2, 3, Color.BLACK);
        root.addView(title);
        TextView sub = text(subtitle, 11, yellow, true);
        sub.setGravity(Gravity.CENTER);
        sub.setPadding(0, dp(5), 0, dp(18));
        root.addView(sub);
    }

    private void addInfo(String value) {
        TextView t = text(value, 14, white, false);
        t.setPadding(dp(8), dp(12), dp(8), dp(12));
        t.setBackground(panel(navy, green));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(12);
        root.addView(t, p);
    }

    private void showHome() {
        base("FREE MOD GDPS", "JUMP • CREATE • SHARE  |  URCLAIM COMMUNITY");
        addButton("PLAY", green, () -> showLevels());
        addButton("CREATE", Color.rgb(235, 145, 35), () -> showInfo("LEVEL CREATOR",
            "The creator screen is ready for integration. A real GDPS editor and server API still need to be connected."));
        addButton("ONLINE LEVELS", Color.rgb(35, 95, 220), () -> showInfo("ONLINE LEVELS",
            "Online browsing needs the GDPS server address and API. No fake online connection is shown."));
        addButton("PROFILE", Color.rgb(150, 70, 190), () -> showInfo("PLAYER PROFILE",
            "Local profile preview. Account registration and cloud saves need a backend."));
        addButton("SETTINGS", Color.rgb(35, 105, 145), () -> showInfo("SETTINGS",
            "FREE MOD GDPS • Mobile build • Android 23+ • 32-bit and 64-bit compatible Java interface."));
        TextView secret = text("◆", 27, yellow, true);
        secret.setGravity(Gravity.CENTER);
        secret.setBackground(panel(navy, yellow));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(dp(62), dp(62));
        sp.topMargin = dp(22);
        root.addView(secret, sp);
        secret.setOnClickListener(v -> showLounge());
        TextView hint = text("SECRET URCLAIM LOUNGE", 10, white, true);
        hint.setPadding(0, dp(5), 0, 0);
        root.addView(hint);
        addInfo("Original URCLAIM-inspired interface. This is not a copy of Geometry Dash's proprietary game code or artwork.");
    }

    private void showLevels() {
        base("LEVEL SELECT", "CHOOSE A COMMUNITY LEVEL");
        String[] names = {"First Steps", "Neon Run", "Skyline", "Pulse Factory", "Final Sprint"};
        String[] ratings = {"EASY", "NORMAL", "HARD", "HARDER", "INSANE"};
        for (int i = 0; i < names.length; i++) {
            final String name = names[i];
            LinearLayout card = new LinearLayout(this);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setPadding(dp(12), dp(8), dp(12), dp(8));
            card.setBackground(panel(navy, i % 2 == 0 ? green : yellow));
            TextView cube = text("◆", 27, i % 2 == 0 ? green : yellow, true);
            card.addView(cube, new LinearLayout.LayoutParams(dp(45), -2));
            LinearLayout info = new LinearLayout(this);
            info.setOrientation(LinearLayout.VERTICAL);
            info.addView(text(name, 17, white, true));
            info.addView(text(ratings[i] + "  •  COMMUNITY", 11, yellow, true));
            card.addView(info);
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(68));
            p.topMargin = dp(9);
            root.addView(card, p);
            card.setOnClickListener(v -> Toast.makeText(this,
                name + " needs a playable level file/server connection.", Toast.LENGTH_SHORT).show());
        }
        addButton("BACK", Color.rgb(35, 105, 145), () -> showHome());
    }

    private void showInfo(String heading, String message) {
        base(heading, "FREE MOD GDPS");
        addInfo(message);
        addButton("BACK", Color.rgb(35, 105, 145), () -> showHome());
    }

    private void showLounge() {
        base("URCLAIM LOUNGE", "SECRET ROOM • CHOOSE ONE");
        addButton("NOPE", Color.rgb(35, 105, 145),
            () -> Toast.makeText(this, "Nope selected.", Toast.LENGTH_SHORT).show());
        addButton("???", Color.rgb(150, 70, 190),
            () -> Toast.makeText(this, "Mystery option selected.", Toast.LENGTH_SHORT).show());
        addButton("POO", Color.rgb(125, 90, 45), () -> showCreatorModerator());
        addButton("CLOSE LOUNGE", Color.rgb(35, 105, 145), () -> showHome());
    }

    private void showCreatorModerator() {
        base("CREATOR MODERATOR", "URCLAIM LOUNGE • LOCAL DEMO");
        addInfo("POO selected. This screen is only a local visual demo. It does not grant real moderator permissions on a server.");
        addButton("BACK TO LOUNGE", Color.rgb(35, 105, 145), () -> showLounge());
        addButton("HOME", green, () -> showHome());
    }
}
