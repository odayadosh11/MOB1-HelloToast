
package com.example.hellotoast;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hellotoast.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private int count = 0;

    public static ActivityMainBinding mainBinding;

    Button zeroButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(mainBinding.getRoot());

        zeroButton = findViewById(R.id.button_zero);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);

            return insets;
        });
    }

    public void show_toast(View view) {

        Toast.makeText(this,
                "Hello Toast",
                Toast.LENGTH_SHORT).show();
    }

    public void increase_count(View view) {

        count++;

        mainBinding.textDisplayCount.setText(String.valueOf(count));

        Button countButton = findViewById(R.id.button_count);

        if (count % 2 == 0) {

            countButton.setBackgroundColor(
                    getColor(android.R.color.holo_blue_dark));

        } else {

            countButton.setBackgroundColor(
                    getColor(android.R.color.holo_green_dark));
        }

        zeroButton.setBackgroundColor(
                getColor(android.R.color.holo_orange_dark));
    }

    public void show_zero(View view) {

        count = 0;

        mainBinding.textDisplayCount.setText(String.valueOf(count));

        zeroButton.setBackgroundColor(
                getColor(android.R.color.darker_gray));
    }
}