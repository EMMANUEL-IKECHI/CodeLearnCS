package com.example.codelearncs.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.codelearncs.R;
import com.example.codelearncs.adapters.CourseAdapter;
import com.example.codelearncs.models.Course;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerCourses);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Course> courseList = new ArrayList<>();

        courseList.add(new Course("Data Structures", "Stacks, Queues, Trees", 60));
        courseList.add(new Course("Algorithms", "Sorting & Searching", 40));
        courseList.add(new Course("Databases", "SQL & Normalization", 80));
        courseList.add(new Course("Operating Systems", "Processes & Threads", 25));

        CourseAdapter adapter = new CourseAdapter(getContext(), courseList);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
