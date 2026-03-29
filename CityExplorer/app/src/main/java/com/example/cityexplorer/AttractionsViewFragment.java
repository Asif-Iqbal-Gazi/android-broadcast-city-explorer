package com.example.cityexplorer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class AttractionsViewFragment extends Fragment {

    private WebView webView;
    private SelectionViewModel model;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_attractions_view, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        webView = view.findViewById(R.id.browserView);
        int linkCount = AttractionsActivity.aLinkArray.length;

        model = new ViewModelProvider(requireActivity()).get(SelectionViewModel.class);
        model.getSelectedIndex().observe(getViewLifecycleOwner(), index -> {
            if (index >= 0 && index < linkCount) {
                webView.loadUrl(AttractionsActivity.aLinkArray[index]);
            }
        });
    }
}
