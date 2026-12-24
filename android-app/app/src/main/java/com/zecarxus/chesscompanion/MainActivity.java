package com.zecarxus.chesscompanion;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String START_FEN = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1";
    private EditText fenInput;
    private EditText pgnInput;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xff10151d);
        getWindow().setNavigationBarColor(0xff10151d);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(22), dp(20), dp(24));
        page.setBackgroundColor(0xff10151d);

        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(content);

        TextView title = label("ChessCompanion", 27, 0xfff4f7fb);
        content.addView(title);
        TextView subtitle = label("Android test build · manual study workspace", 13, 0xffaab6c5);
        content.addView(subtitle);

        status = label("Paste a position or game from your PC app to test Android-side workflows.", 14, 0xffdbe4ef);
        status.setPadding(0, dp(16), 0, dp(10));
        content.addView(status);

        content.addView(section("POSITION (FEN)"));
        fenInput = editor(START_FEN, 3);
        content.addView(fenInput);
        content.addView(button("Validate FEN", v -> validateFen()));
        content.addView(button("Copy FEN", v -> copy("FEN", fenInput.getText().toString())));
        content.addView(button("Open position in Lichess analysis", v -> openAnalysis()));

        content.addView(section("GAME (PGN)"));
        pgnInput = editor("", 6);
        pgnInput.setHint("Paste a PGN game here…");
        content.addView(pgnInput);
        content.addView(button("Copy PGN", v -> {
            String pgn = pgnInput.getText().toString().trim();
            if (pgn.isEmpty()) { message("Paste a PGN first."); return; }
            copy("PGN", pgn);
        }));

        content.addView(section("FLOATING PANEL"));
        content.addView(button("Enable floating panel", v -> enableOverlay()));
        content.addView(button("Stop floating panel", v -> {
            stopService(new Intent(this, OverlayService.class));
            message("Floating panel stopped.");
        }));

        TextView note = label("This test workspace supports manually supplied FEN/PGN and external study links. The original desktop source remains preserved in the repository. The Android build does not read live chess websites or provide move recommendations during active online games.", 12, 0xff91a0b2);
        note.setPadding(0, dp(18), 0, dp(8));
        content.addView(note);

        page.addView(scroll, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        setContentView(page);
        restoreInputs();
    }

    private TextView label(String text, int size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    private TextView section(String text) {
        TextView view = label(text, 12, 0xff8ea7c4);
        view.setPadding(0, dp(20), 0, dp(8));
        return view;
    }

    private EditText editor(String value, int lines) {
        EditText edit = new EditText(this);
        edit.setText(value);
        edit.setTextColor(0xfff1f5f9);
        edit.setHintTextColor(0xff78879a);
        edit.setTextSize(13);
        edit.setPadding(dp(12), dp(10), dp(12), dp(10));
        edit.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xff60748c));
        edit.setGravity(android.view.Gravity.TOP | android.view.Gravity.START);
        edit.setMinLines(lines);
        edit.setMaxLines(lines + 2);
        edit.setInputType(android.text.InputType.TYPE_CLASS_TEXT |
            android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE |
            android.text.InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        edit.setSaveEnabled(true);
        return edit;
    }

    private Button button(String text, android.view.View.OnClickListener click) {
        Button b = new Button(this);
        b.setText(text);
        b.setAllCaps(false);
        b.setTextColor(0xfff4f7fb);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xff26374c));
        b.setOnClickListener(click);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(6);
        returnButtonPadding(b);
        return b;
    }

    private void returnButtonPadding(Button b) { b.setPadding(dp(12), dp(8), dp(12), dp(8)); }

    private void validateFen() {
        String fen = fenInput.getText().toString().trim();
        String[] fields = fen.split("\\s+");
        if (fields.length < 4) { message("FEN needs piece placement, active color, castling rights and en-passant fields."); return; }
        String[] ranks = fields[0].split("/");
        if (ranks.length != 8 || !(fields[1].equals("w") || fields[1].equals("b"))) {
            message("FEN structure is invalid."); return;
        }
        int whiteKings = 0, blackKings = 0;
        for (String rank : ranks) {
            int squares = 0;
            for (int i = 0; i < rank.length(); i++) {
                char c = rank.charAt(i);
                if (c >= '1' && c <= '8') squares += c - '0';
                else if ("prnbqkPRNBQK".indexOf(c) >= 0) {
                    squares++;
                    if (c == 'K') whiteKings++;
                    if (c == 'k') blackKings++;
                } else { message("FEN contains an invalid piece-placement character."); return; }
            }
            if (squares != 8) { message("Each FEN rank must describe exactly eight squares."); return; }
        }
        if (whiteKings != 1 || blackKings != 1) { message("FEN must contain exactly one king of each color."); return; }
        message("FEN structure looks valid. This checks notation structure, not full chess legality.");
    }

    private void openAnalysis() {
        String fen = fenInput.getText().toString().trim();
        if (fen.isEmpty()) { message("Enter a FEN position first."); return; }
        validateFen();
        String[] fields = fen.split("\\s+");
        if (fields.length < 4 || fields[0].split("/").length != 8) return;
        String target = "https://lichess.org/analysis/standard/" + Uri.encode(fen.replace(" ", "_"));
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(target))); }
        catch (Exception e) { message("No browser is available to open the analysis link."); }
    }

    private void copy(String label, String value) {
        if (value.trim().isEmpty()) { message("Nothing to copy."); return; }
        ClipboardManager clipboard = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText(label, value));
        message(label + " copied.");
    }

    private void enableOverlay() {
        if (Settings.canDrawOverlays(this)) startService(new Intent(this, OverlayService.class));
        else startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:" + getPackageName())));
    }

    private void restoreInputs() {
        android.content.SharedPreferences p = getSharedPreferences("study", MODE_PRIVATE);
        fenInput.setText(p.getString("fen", START_FEN));
        pgnInput.setText(p.getString("pgn", ""));
    }

    @Override protected void onPause() {
        super.onPause();
        if (fenInput != null && pgnInput != null) {
            getSharedPreferences("study", MODE_PRIVATE).edit()
                .putString("fen", fenInput.getText().toString())
                .putString("pgn", pgnInput.getText().toString()).apply();
        }
    }

    private void message(String text) {
        status.setText(text);
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }

    private int dp(int value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }
}
