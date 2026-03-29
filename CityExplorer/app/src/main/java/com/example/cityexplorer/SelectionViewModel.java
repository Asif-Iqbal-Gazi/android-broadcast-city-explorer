package com.example.cityexplorer;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SelectionViewModel extends ViewModel {

    private final MutableLiveData<Integer> selectedIndex = new MutableLiveData<>();

    public void select(int index) {
        selectedIndex.setValue(index);
    }

    public LiveData<Integer> getSelectedIndex() {
        return selectedIndex;
    }
}
