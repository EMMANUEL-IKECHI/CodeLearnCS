package com.example.codelearncs.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.codelearncs.R;

public class CourseDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        String courseTitle = getIntent().getStringExtra("courseTitle");

        TextView titleText = new TextView(this);
        titleText.setTextSize(22);
        titleText.setText(courseTitle);
        titleText.setPadding(40, 100, 40, 0);

        setContentView(titleText);
    }
}