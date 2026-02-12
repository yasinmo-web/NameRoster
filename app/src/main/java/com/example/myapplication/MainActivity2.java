package com.example.reload_basic_topics;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class TeacherListActivity extends AppCompatActivity {

    private ArrayList<String> teacherNamesList;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_list);

        ListView teacherListView = findViewById(R.id.teacherListView);
        preferences = getSharedPreferences("teacherData", MODE_PRIVATE);

        // Retrieve saved teacher names from SharedPreferences
        Set<String> savedTeachers = preferences.getStringSet("teacherNamesSet", new HashSet<>());
        teacherNamesList = new ArrayList<>(savedTeachers);

        // Get new teacher name passed from previous activity
        String newTeacherName = getIntent().getStringExtra("teacherName");
        if (newTeacherName != null && !newTeacherName.isEmpty()) {
            teacherNamesList.add(newTeacherName);
        }

        // Save updated teacher names back to SharedPreferences
        preferences.edit().putStringSet("teacherNamesSet", new HashSet<>(teacherNamesList)).apply();

        // Set up ArrayAdapter for ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                teacherNamesList
        );
        teacherListView.setAdapter(adapter);

        teacherListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedTeacher = teacherNamesList.get(position);

                // Save the selected teacher's name
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("selectedTeacher", selectedTeacher);
                editor.apply();

                // Display a Toast message confirming the selection
                Toast.makeText(TeacherListActivity.this, "Saved teacher: " + selectedTeacher, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
