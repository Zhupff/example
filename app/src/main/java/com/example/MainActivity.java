package com.example;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.databinding.MainActivityBinding;

public class MainActivity extends AppCompatActivity {

    private MainActivityBinding viewBinding = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewBinding = MainActivityBinding.inflate(getLayoutInflater());
        setContentView(viewBinding.getRoot());
    }
}