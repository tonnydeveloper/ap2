package com.example.ap2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SearchActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        if (getSupportActionBar() != null){
            getSupportActionBar().hide();
        }

        EditText origin = findViewById(R.id.edtOrigin);
        EditText finish = findViewById(R.id.edtFinish);
        Button btnF = findViewById(R.id.btnSearch);



        SharedPreferences s = getSharedPreferences("refs", MODE_PRIVATE);
        SharedPreferences.Editor edit = s.edit();
        String o = s.getString("origin", "");
        String f = s.getString("finish", "");

        btnF.setOnClickListener(v -> {
            try {
                if (o.isEmpty() || f.isEmpty()){
                    edit.putString("origin", origin.getText().toString());
                    edit.putString("finish", finish.getText().toString());

                    Intent intent = new Intent(this, OlderActivity.class);
                    startActivity(intent);
                }
            }catch (Exception ignore){
                Toast.makeText(SearchActivity.this, "ERRO", Toast.LENGTH_SHORT).show();
            }
        });
    }
}