package com.example.shared;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import android.app.Activity;

public class MainActivity extends Activity {

    SharedPreferences sharedPreferences;
    EditText name, email;

    public static final String mypreferences = "mypref";
    public static final String Name = "nameKey";
    public static final String Email = "emailKey";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText name = (EditText) findViewById(R.id.editText_PersonName);
        EditText email = (EditText) findViewById(R.id.editText_EmailAddress);
        Button b1 = (Button) findViewById(R.id.button_save);
        Button b2 = (Button) findViewById(R.id.button_clear);
        Button b3 = (Button) findViewById(R.id.button_retrieve);

        sharedPreferences = getSharedPreferences(mypreferences, MODE_PRIVATE);

        // Load saved data if exists
        if (sharedPreferences.contains(Name)) {
            name.setText(sharedPreferences.getString(Name, ""));
        }
        if (sharedPreferences.contains(Email)) {
            email.setText(sharedPreferences.getString(Email, ""));
        }

        // Save button
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = name.getText().toString();
                String e = email.getText().toString();

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(Name, n);
                editor.putString(Email, e);
                editor.apply(); // use apply() instead of commit() (faster)
            }
        });

        // Clear button
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name.setText("");
                email.setText("");
            }
        });

        // Retrieve button
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (sharedPreferences.contains(Name)) {
                    name.setText(sharedPreferences.getString(Name, ""));
                }
                if (sharedPreferences.contains(Email)) {
                    email.setText(sharedPreferences.getString(Email, ""));
                }
            }
        });
    }
}
