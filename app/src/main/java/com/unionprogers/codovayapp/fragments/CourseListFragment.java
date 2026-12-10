package com.unionprogers.codovayapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.unionprogers.codovayapp.R;
import com.unionprogers.codovayapp.SpaceItemDecoration;
import com.unionprogers.codovayapp.adapters.CourseAdapter;
import com.unionprogers.codovayapp.model.Course;

import java.util.ArrayList;

public class CourseListFragment extends Fragment {


    RecyclerView courseList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v =  inflater.inflate(R.layout.course_list_fragment, container, false); // Привязываемся к файлу разметки

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(new Course("Онлай курс", "Python basics",
                "Учимсся писать на Python c нуля", "16 занятий", 25000));
        courses.add(new Course("Онлай курс", "Java basics",
                "Учимсся писать на Java c нуля", "16 занятий", 28000));
        courses.add(new Course("Онлай курс", "PHP basics",
                "Учимсся писать на PHP c нуля", "16 занятий", 23000));
        courses.add(new Course("Онлай курс", "Python basics",
                "Учимсся писать на Python c нуля", "16 занятий", 25000));
        courses.add(new Course("Онлай курс", "Java basics",
                "Учимсся писать на Java c нуля", "16 занятий", 28000));
        courses.add(new Course("Онлай курс", "PHP basics",
                "Учимсся писать на PHP c нуля", "16 занятий", 23000));
        courses.add(new Course("Онлай курс", "Python basics",
                "Учимсся писать на Python c нуля", "16 занятий", 25000));
        courses.add(new Course("Онлай курс", "Java basics",
                "Учимсся писать на Java c нуля", "16 занятий", 28000));
        courses.add(new Course("Онлай курс", "PHP basics",
                "Учимсся писать на PHP c нуля", "16 занятий", 23000));
        courseList = v.findViewById(R.id.rv_course_list);
        CourseAdapter courseAdapter= new CourseAdapter(getActivity(), courses);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        courseList.setLayoutManager(layoutManager);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getActivity(), RecyclerView.VERTICAL);
        courseList.addItemDecoration(new SpaceItemDecoration(15, getActivity()));
        courseList.setAdapter(courseAdapter);
        return v;  // Возвращаем представление


        // Возвращаем представление
    }
}
