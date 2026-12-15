package com.example.eurorates_rm;

import android.util.Log;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;

public class DataLoader extends Thread {
    private static final String API_URL =  "https://www.floatrates.com/daily/eur.xml";

    @Override
    public void run() {
        Log.d("DataLoader", "run method called");

        try {
            URL url = new URL(API_URL);
            InputStream data = url.openStream();
            Log.d("DataLoader", "Connection successful");
            Parser parser = new Parser();
            ArrayList<String> currencies = parser.parseData(data);
            Log.d("DataLoader", currencies.toString());
            data.close();


        } catch (Exception e) {
            Log.e("DataLoader", "Error loading data", e);
        }

    }
}
