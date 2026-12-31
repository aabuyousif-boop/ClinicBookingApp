
package com.alaa.description.doctor;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.alaa.description.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class DoctorMainActivity extends AppCompatActivity {
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    BottomNavigationView bottomNavigation;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_main);
        drawerLayout = findViewById(R.id.doctorDrawer);
        navigationView = findViewById(R.id.doctorNavigationView);
        bottomNavigation = findViewById(R.id.doctorBottomNavigation);
        toolbar = findViewById(R.id.doctorToolbar);
        // Open Drawer
        toolbar.setNavigationOnClickListener(v -> drawerLayout.openDrawer(navigationView)
        );
        // First Screen
        if (savedInstanceState == null) {
            openFragment(new DoctorDashboardFragment());
        }
        // Bottom Navigation
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_doctor_home) {
                openFragment(new DoctorDashboardFragment());
                return true;
            } else if (id == R.id.nav_doctor_requests) {
                openFragment(new DoctorRequestsFragment());
                return true;
            } else if (id == R.id.nav_doctor_profile) {
                openFragment(new DoctorProfileFragmen());
                return true;
            }
            return false;
        });
        // Drawer Navigation
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.drawer_dashboard) {
                openFragment(new DoctorDashboardFragment());
            } else if (id == R.id.drawer_schedule) {
                openFragment(new fragment_working_schedule());
            } else if (id == R.id.drawer_history) {
                openFragment(new AppointmentHistoryFragment());
            } else if (id == R.id.drawer_days_off) {
                Toast.makeText(this, "Days Off will be added next", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.drawer_notifications) {
                Toast.makeText(this,
                        "Notifications will be added next",
                        Toast.LENGTH_SHORT).show();
            } else if (id == R.id.drawer_settings) {
                Toast.makeText(this, "Settings will be added next", Toast.LENGTH_SHORT).show();
            }
            drawerLayout.closeDrawers();
            return true;
        });
    }// Open Fragment
    private void openFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.doctorFragmentContainer, fragment)
                .commit();
    }
}
