
package com.uottawa.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import adroid.os.Bundle;
import android.widget.TextView;


public classAdminActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        TextView text = findViewById(R.id.adminText);
        text.setText("Welcome,Administrator!")
    }
}