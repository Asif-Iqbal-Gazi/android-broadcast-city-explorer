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

public class RestaurantActivity extends AppCompatActivity {

    static String[] rListArray;
    static String[] rLinkArray;

    private FragmentManager rFragmentManager;
    private FragmentContainerView rListFragLayout;
    private FragmentContainerView rViewFragLayout;
    private final RestaurantViewFragment viewFragment = new RestaurantViewFragment();
    private static final int MATCH_PARENT = LinearLayout.LayoutParams.MATCH_PARENT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rListArray = getResources().getStringArray(R.array.Restaurants_List);
        rLinkArray = getResources().getStringArray(R.array.Restaurant_WebLinks);

        setContentView(R.layout.activity_restaurant);

        rListFragLayout = findViewById(R.id.rtitle_namefragment_container);
        rViewFragLayout = findViewById(R.id.rweb_fragment_container);

        SelectionViewModel model = new ViewModelProvider(this).get(SelectionViewModel.class);
        rFragmentManager = getSupportFragmentManager();

        rFragmentManager.addOnBackStackChangedListener(this::setLayout);

        model.getSelectedIndex().observe(this, index -> {
            if (index >= 0 && index < rLinkArray.length) {
                setLayout();
                if (!viewFragment.isAdded()) {
                    addViewFragment();
                }
            }
        });
    }

    void addViewFragment() {
        FragmentTransaction ft = rFragmentManager.beginTransaction();
        ft.replace(R.id.rweb_fragment_container, viewFragment);
        ft.addToBackStack(null);
        ft.commit();
        rFragmentManager.executePendingTransactions();
    }

    void setLayout() {
        int orientation = getResources().getConfiguration().orientation;
        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
            if (!viewFragment.isAdded()) {
                rListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
                rViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT));
            } else {
                rListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT));
                rViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
            }
        } else {
            if (!viewFragment.isAdded()) {
                rListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT));
                rViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT));
            } else {
                rListFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT, 1f));
                rViewFragLayout.setLayoutParams(new LinearLayout.LayoutParams(0, MATCH_PARENT, 2f));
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
            startActivity(new Intent(this, AttractionsActivity.class));
            return true;
        } else if (id == R.id.restaurants) {
            Toast.makeText(this, "Already here", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
