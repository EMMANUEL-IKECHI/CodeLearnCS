package com.example.codelearncs.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.codelearncs.R;
import com.example.codelearncs.activities.CourseDetailActivity;
import com.example.codelearncs.models.Course;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private List<Course> courseList;
    private Context context;

    public CourseAdapter(Context context, List<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {

        TextView title;
        TextView description;
        ProgressBar progressBar;

        public CourseViewHolder(View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.courseTitle);
            description = itemView.findViewById(R.id.courseDesc);
            progressBar = itemView.findViewById(R.id.courseProgress);
        }
    }

    @Override
    public CourseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);

        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CourseViewHolder holder, int position) {

        Course course = courseList.get(position);

        holder.title.setText(course.getTitle());
        holder.description.setText(course.getDescription());
        holder.progressBar.setProgress(course.getProgress());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, CourseDetailActivity.class);
            intent.putExtra("courseTitle", course.getTitle());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }
}