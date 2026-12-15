package com.example.eurorates_rm;

import android.util.Log;
import java.io.InputStream;
import java.net.URL;

public class DataLoader extends Thread {
    private static final String API_URL = "https://www.ecb.europa.eu/stats/eurofxref/eurofxref-daily.xml";

    @Override
    public void run() {
        Log.d("DataLoader", "run method called");

        try {
            URL url = new URL(API_URL);
            InputStream data = url.openStream();
            Log.d("DataLoader", "Connection successful");
            data.close();


        } catch (Exception e) {
            Log.e("DataLoader", "Error loading data", e);
        }

    }
}
