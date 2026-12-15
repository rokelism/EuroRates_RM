package com.example.eurorates_rm;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;


public class MainActivity extends AppCompatActivity {
    private ListView lstCurrencies;
    private EditText edtSearch;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        lstCurrencies = findViewById(R.id.lstCurrencies);
        edtSearch = findViewById(R.id.edtSearch);

        Log.d("MainActivity", "onCreate method called");

        DataLoader dataLoader = new DataLoader(this);
        dataLoader.start();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void showCurrencies(ArrayList<String> currencies) {
        Log.d("MainActivity", "showCurrencies method called");
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, currencies);
        lstCurrencies.setAdapter(adapter);
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Log.d("MainActivity", "beforeTextChanged called");
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Log.d("MainActivity", "onTextChanged called");
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
                Log.d("MainActivity", "afterTextChanged called");
            }
        });
        adapter.getFilter().filter(edtSearch.getText().toString());
        }
    }