package com.example.pojecgittkachenkova;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private Helper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        helper = new Helper();
        tvResult = findViewById(R.id.tvResult);
        Button btnFef = findViewById(R.id.btnFef);

        tvResult.setText(helper.getInfo());

        btnFef.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Fef fef = new Fef();
                tvResult.setText(fef.interact());
            }
        });
    }
}
