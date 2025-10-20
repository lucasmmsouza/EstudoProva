package com.example.mvvm29092025.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class HomeViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public HomeViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Seja bem-vindo!\n\nUse o menu lateral para navegar pelas disciplinas de cada período.");
    }

    public LiveData<String> getText() {
        return mText;
    }
}