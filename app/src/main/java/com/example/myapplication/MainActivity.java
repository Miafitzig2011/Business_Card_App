package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    // מערך התמונות והמיקום הנוכחי בו
    private final int[] images = {R.drawable.minion1, R.drawable.minion4, R.drawable.minion6};
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imgAvatar = findViewById(R.id.imgAvatar);
        ImageButton btnPrev = findViewById(R.id.btnPrev);
        ImageButton btnNext = findViewById(R.id.btnNext);
        Button btnCreate = findViewById(R.id.btnCreate);
        EditText etName = findViewById(R.id.etName);
        EditText etRole = findViewById(R.id.etRole);
        RadioGroup rgStyle = findViewById(R.id.rgStyle);
        SwitchCompat swDark = findViewById(R.id.swDark);

        // רקע עגול אפור לכפתורי החצים
        GradientDrawable btnPrevCircle = new GradientDrawable();
        btnPrevCircle.setShape(GradientDrawable.OVAL);
        btnPrevCircle.setColor(Color.LTGRAY);
        btnPrev.setBackground(btnPrevCircle);
        GradientDrawable btnNextCircle = new GradientDrawable();
        btnNextCircle.setShape(GradientDrawable.OVAL);
        btnNextCircle.setColor(Color.LTGRAY);
        btnNext.setBackground(btnNextCircle);

        btnNext.setOnClickListener(v -> {
            index = (index + 1) % images.length;
            imgAvatar.setImageResource(images[index]);
        });

        btnPrev.setOnClickListener(v -> {
            index = (index - 1 + images.length) % images.length;
            imgAvatar.setImageResource(images[index]);
        });

        btnCreate.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String role = etRole.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError("Enter a name");
                return;
            }

            // מעבירים את הנתונים למסך השני
            Intent intent = new Intent(this, PreviewActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("role", role);
            intent.putExtra("image", images[index]);
            intent.putExtra("style", rgStyle.getCheckedRadioButtonId());
            intent.putExtra("dark", swDark.isChecked());
            startActivity(intent);
        });
    }
}