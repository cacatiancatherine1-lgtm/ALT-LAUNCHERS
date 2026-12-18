package com.altlauncher.afk;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_alt_launcher);

        TextView status = findViewById(R.id.tv_alt_status);
        Button playBtn = findViewById(R.id.btn_alt_play);

        if (playBtn != null && status != null) {
            playBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    status.setText("AFK READY");
                }
            });
        }
    }
}
