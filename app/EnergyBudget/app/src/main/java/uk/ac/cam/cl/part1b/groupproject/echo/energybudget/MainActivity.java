package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;


import android.support.v4.app.Fragment;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_home:
                    changeFragment(new HomeFragment());
                    //DevicesFragment.currentCategory = DevicesFragment.bathroom;
                    return true;
                case R.id.navigation_devices:
                    changeFragment(new DevicesFragment());
                    return true;
                case R.id.navigation_usage:
                    changeFragment(new UsageFragment());
                    //DevicesFragment.currentCategory = DevicesFragment.entertainment;
                    return true;
                case R.id.navigation_badges:
                    changeFragment(new BadgesFragment());
                    //DevicesFragment.currentCategory = DevicesFragment.housekeeping;
                    return true;
                case R.id.navigation_tips:
                    changeFragment(new TipsFragment());
                    //DevicesFragment.currentCategory = DevicesFragment.light;
                    return true;
            }
            return false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getSupportFragmentManager().beginTransaction().add(R.id.fragment_container, new HomeFragment())
                .addToBackStack(null).commit();

        BottomNavigationView navigation = findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
    }

    public void changeFragment (Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }

}
