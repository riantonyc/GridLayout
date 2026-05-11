package com.ryan.gridlayout;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan file Java dengan activity_main.xml
        setContentView(R.layout.activity_main);

        // Sembunyikan ActionBar jika ingin tampilan full seperti di GIF
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
}