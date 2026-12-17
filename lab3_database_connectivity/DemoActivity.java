package com.example.android_lab_class;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DemoActivity extends AppCompatActivity {

    private EditText etFirstName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.demo);

        TextView tvHeader = findViewById(R.id.tv_header_fullname);
        etFirstName = findViewById(R.id.input_fname_text);
        Button btnSave = findViewById(R.id.btn_save_fname);

        if (tvHeader != null) {
            tvHeader.setText("Enter Your Name");
        }

        btnSave.setOnClickListener(v -> {
            String inputName = etFirstName.getText().toString().trim();
            if (!inputName.isEmpty()) {
                Toast.makeText(DemoActivity.this, "Saved: " + inputName, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(DemoActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
