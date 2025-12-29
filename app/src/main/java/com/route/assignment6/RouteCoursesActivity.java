package com.route.assignment6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class RouteCoursesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_courses);

    }

    public void clickContentView(View v) {

        String courseTag = v.getTag().toString();

        Intent intent = new Intent(this, CourseContentActivity.class);

        if (courseTag.equals("android")) {
            intent.putExtra(
                    CourseContentActivity.EXTRA_TEXT,
                    getString(R.string.android_content)
            );
            intent.putExtra(
                    CourseContentActivity.EXTRA_IMAGE,
                    R.drawable.android
            );
        } else if (courseTag.equals("ios")) {
            intent.putExtra(
                    CourseContentActivity.EXTRA_TEXT,
                    getString(R.string.ios_content)
            );
            intent.putExtra(
                    CourseContentActivity.EXTRA_IMAGE,
                    R.drawable.ios
            );
        } else if (courseTag.equals("fullstack")){
            intent.putExtra(
                    CourseContentActivity.EXTRA_TEXT,
                    getString(R.string.fullstack_content)
            );
            intent.putExtra(
                    CourseContentActivity.EXTRA_IMAGE,
                    R.drawable.fullstack
            );
        }

        startActivity(intent);
    }

}
