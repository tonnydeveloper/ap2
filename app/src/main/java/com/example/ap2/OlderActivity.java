package com.example.ap2;

import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class OlderActivity extends AppCompatActivity {


    private DatabaseHelper databasehelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_older);
        if (getSupportActionBar() != null){
            getSupportActionBar().hide();
        }

        TextView origin = findViewById(R.id.edtOrigin);
        TextView finish = findViewById(R.id.edtFinish);
        Button btnF = findViewById(R.id.btnSearch);
        
        this.databasehelper = new DatabaseHelper(this);
        SQLiteDatabase db = this.databasehelper.getWritableDatabase();

        ContentValues values = new ContentValues();



        SharedPreferences s = getSharedPreferences("refs", MODE_PRIVATE);
        SharedPreferences.Editor edit = s.edit();

        String o = s.getString("origin", "");
        String f = s.getString("finish", "");


        origin.setText(o);
        finish.setText(f);

        btnF.setOnClickListener(v -> {
            values.put("origin", o);
            values.put("destino", f);

            this.databasehelper.insertV(db, values);
        });
    }
}