package com.example.myapplication;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PreviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        TextView tvName = findViewById(R.id.tvName);
        TextView tvRole = findViewById(R.id.tvRole);
        ImageView imgResult = findViewById(R.id.imgResult);

        // קבלת הנתונים מהמסך הראשון
        tvName.setText(getIntent().getStringExtra("name"));
        tvRole.setText(getIntent().getStringExtra("role"));
        imgResult.setImageResource(getIntent().getIntExtra("image", R.drawable.minion1));
        int style = getIntent().getIntExtra("style", R.id.rbModern);
        boolean dark = getIntent().getBooleanExtra("dark", false);

        // רקע המסך לפי Dark Mode
        findViewById(R.id.root).setBackgroundColor(Color.parseColor(dark ? "#1E1F22" : "#F2F2F2"));

        // צבע הכרטיס והגופן לפי הסגנון
        String cardColor = "#2F3940";
        Typeface font = Typeface.create("sans-serif-condensed", Typeface.BOLD_ITALIC);
        if (style == R.id.rbClassic) {
            cardColor = "#5D4037";
            font = Typeface.create(Typeface.SERIF, Typeface.BOLD);
        } else if (style == R.id.rbColorful) {
            cardColor = "#7B3FA0";
            font = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD);
        }
        tvName.setTypeface(font);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.parseColor(cardColor));
        background.setCornerRadius(32);
        findViewById(R.id.card).setBackground(background);

        // לחיצה מחליפה בין פעיל (ירוק) ללא פעיל (אדום)
        Button btnStatus = findViewById(R.id.btnStatus);
        btnStatus.setOnClickListener(v -> {
            boolean wasActive = btnStatus.getText().toString().equals("ACTIVE");
            btnStatus.setText(wasActive ? "NOT ACTIVE" : "ACTIVE");
            int color = Color.parseColor(wasActive ? "#C0392B" : "#4C9A5B");
            btnStatus.setBackgroundTintList(ColorStateList.valueOf(color));
        });

        // חזרה למסך הראשון, הנתונים נשמרים
        findViewById(R.id.btnEdit).setOnClickListener(v -> finish());
    }
}