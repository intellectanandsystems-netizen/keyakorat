
package com.example.login_attempts;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText ed1, ed2;
    Button btn1;
    int cnt = 0;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize SharedPreferences
        sp = getSharedPreferences("LoginData", MODE_PRIVATE);

        // Retrieve stored login status
        boolean status = sp.getBoolean("isLoggedIn", false);

        // If already logged in, navigate to HomeActivity
        if (status == true) {
            Intent i = new Intent(MainActivity.this, HomeActivity.class);
            startActivity(i);
            finish();
            return;
        }

        ed1 = findViewById(R.id.ed1);
        ed2 = findViewById(R.id.ed2);
        btn1 = findViewById(R.id.btn1);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String user = ed1.getText().toString();
                String pass = ed2.getText().toString();

                if (user.equals("admin") && pass.equals("admin")) {

                    // Store login status
                    SharedPreferences.Editor editor = sp.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.apply();

                    Toast.makeText(getApplicationContext(),
                            "Welcome", Toast.LENGTH_LONG).show();

                    // Navigate to HomeActivity
                    Intent i = new Intent(MainActivity.this,
                            HomeActivity.class);
                    startActivity(i);
                    finish();

                } else {

                    cnt++;

                    if (cnt >= 3) {

                        Toast.makeText(getApplicationContext(),
                                "All attempts completed",
                                Toast.LENGTH_LONG).show();

                        btn1.setEnabled(false);

                    } else {

                        Toast.makeText(getApplicationContext(),
                                "Invalid Username or Password. Attempts left: "
                                        + (3 - cnt),
                                Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
}
