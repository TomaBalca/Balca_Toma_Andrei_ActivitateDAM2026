package com.example.seminarul_4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaButoi extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_butoi);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void adauga(View view) {
        EditText et = findViewById(R.id.etCapacitate);
        CheckBox cb = findViewById(R.id.cbEtans);

        Butoi butoi = new Butoi();
        butoi.setCapacitate(Integer.parseInt(et.getText().toString()));
        butoi.setEtans(cb.isChecked());

        ButoiBD db = ButoiBD.getInstance(getApplicationContext());
        long id = db.getButoiDAO().insertButoi(butoi);
        Toast.makeText(getApplicationContext(), "Salvat in BD cu id " + id, Toast.LENGTH_SHORT).show();

        Intent it = new Intent();
        it.putExtra("butoi",butoi);
        setResult(RESULT_OK,it);
        finish();
    }
}