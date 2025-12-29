package com.route.assignment6;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class CourseContentActivity extends AppCompatActivity {

    TextView courseDescription;
    ImageView courseImage;
    final static String EXTRA_TEXT = "extraText";
    final static String EXTRA_IMAGE = "extraImage";


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_content);

        courseDescription = findViewById(R.id.courseDescription);
        courseImage = findViewById(R.id.courseImage);

        String extraText = getIntent().getStringExtra(EXTRA_TEXT);
        int extraImage = getIntent().getIntExtra(EXTRA_IMAGE, 0);

        courseDescription.setText(extraText);
        courseImage.setImageResource(extraImage);

    }
}
