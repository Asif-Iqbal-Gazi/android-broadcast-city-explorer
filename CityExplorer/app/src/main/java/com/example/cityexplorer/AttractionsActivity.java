package com.example.cityexplorer;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

public class AttractionsActivity extends AppCompatActivity {

    static String[] aListArray;
    static String[] aLinkArray;

    private FragmentManager aFragmentManager;
    private FragmentContainerView aListFragLayout;
    private FragmentContainerView aViewFragLayout;
    private final AttractionsViewFragment viewFragment = new AttractionsViewFragment();
    private static final int MATCH_PARENT = LinearLayout.LayoutParams.MATCH_PARENT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        aListArray = getResources().getStringArray(R.array.Attractions_List);
        aLinkArray = getResources().getStringArray(R.array.Attractions_WebLinks);

        setContentView(R.layout.activity_attractions);

        aListFragLayout = findViewById(R.id.attraction_fragment_container);
        aViewFragLayout = findViewById(R.id.view_fragment_container);

        SelectionViewModel model = new ViewModelProvider(this).get(SelectionViewModel.class);
        aFragmentManager = getSupportFragmentManager();

        FragmentTransaction ft = aFragmentManager.beginTransaction();
        ft.replace(R.id.attraction_fragment_container, new AttractionsListFragment());
        ft.commit();

        aFragmentManager.addOnBackStackChangedListener(this::setLayout);

        model.getSelectedIndex().observe(this, index -> {
            if (index >= 0 && index < aLinkArray.length && !viewFragment.isAdded()) {
                addViewFragment();
            }
        });
    }

    void addViewFragment() {
        FragmentTransaction ft = aFragmentManager.beginTransaction();
        ft.replace(R.id.view_fragment_container, viewFragment);
        ft.addToBackStack(null);
        ft.commit();
        aFragmentManager.executePendingTransactions();
    }

    void setLayout() {
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
            if (!viewFragment.isAdded()) {
                aListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
                aViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT));
            } else {
                aListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT));
                aViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
            }
        } else {
            if (!viewFragment.isAdded()) {
                aListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
                aViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT));
            } else {
                aListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT, 1f));
                aViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT, 2f));
            }
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        new MenuInflater(this).inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.attractions) {
            Toast.makeText(this, "Already here", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.restaurants) {
            startActivity(new Intent(this, RestaurantActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
