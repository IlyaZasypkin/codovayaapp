package com.unionprogers.codovayapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.unionprogers.codovayapp.R;

public class LoginFragment extends Fragment {

    /**
     * Метод для отображения верстки на экран
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v =  inflater.inflate(R.layout.login_fragment, container, false); // Привязываемся к файлу разметки

        return v;  // Возвращаем представление
    }
}
