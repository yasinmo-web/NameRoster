package com.example.reload_basic_topics;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button submitButton = findViewById(R.id.submitButton);
        EditText inputField = findViewById(R.id.inputField);

        final Intent navigateToNextPage = new Intent(HomeActivity.this, TeacherListActivity.class);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String teacherName = inputField.getText().toString();
                navigateToNextPage.putExtra("teacherName", teacherName);
                startActivity(navigateToNextPage);
            }
        });

    }
}
