package com.unionprogers.codovayapp.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.unionprogers.codovayapp.R;
import com.unionprogers.codovayapp.fragments.CourseListFragment;

public class MainActivity extends AppCompatActivity {


    private Fragment fragment;           // Класс для фрагмента
    private FragmentManager fragmentManager; // Класс для управлнием фрагментов
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fragmentManager = getSupportFragmentManager();  // Привязываемся к менеджеру фрагментов для активити

        if (fragment == null) {                         // Проверяем есть ли фрагментЮ если нет, идем в if
            fragment = new CourseListFragment();             // Загружаю приветсвенный фрагмент в первый экран
            fragmentManager.beginTransaction()          // Отображаю его на экране
                    .add(R.id.main_host, fragment)      // Показываю где его отобразить
                    .commit();                          // Провожу транзакцию
        }



    }
//
//    public void onClick(View view) {
//        int id = view.getId();
//        if(id == R.id.btn_login){
//            fragment = new LoginFragment();
//            fragmentManager.beginTransaction()
//                    .replace(R.id.main_host, fragment)
//                    .commit();
//        }
//        else if (id == R.id.btn_register) {
//            fragment = new RegisterFragment();
//            fragmentManager.beginTransaction()
//                    .replace(R.id.main_host, fragment)
//                    .commit();
//        }
//    }

}