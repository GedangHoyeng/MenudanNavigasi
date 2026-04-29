package com.example.menudannavigasi;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.open, R.string.close);

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navView = findViewById(R.id.nav_view);
        navView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                Toast.makeText(this, "Home dipilih", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_search) {
                Toast.makeText(this, "Search dipilih", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_time) {
                showTimePicker();

            } else if (id == R.id.nav_date) {
                showDatePicker();

            } else if (id == R.id.nav_account) {
                showAlert();

            } else if (id == R.id.nav_favorite) {
                Toast.makeText(this, "Favorite dipilih", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));

            } else if (id == R.id.nav_logout) {
                Toast.makeText(this, "Logout dipilih", Toast.LENGTH_SHORT).show();
            }

            drawerLayout.closeDrawers();
            return true;
        });
    }

    // ===== ALERT DIALOG =====
    private void showAlert() {
        new AlertDialog.Builder(this)
                .setTitle("Informasi")
                .setMessage("Ini adalah AlertDialog")
                .setPositiveButton("OK", (dialog, which) ->
                        Toast.makeText(this, "Klik OK", Toast.LENGTH_SHORT).show())
                .setNegativeButton("Batal", null)
                .show();
    }

    // ===== DATE PICKER =====
    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, day) -> {
                    Toast.makeText(this,
                            "Tanggal: " + day + "/" + (month + 1) + "/" + year,
                            Toast.LENGTH_SHORT).show();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));

        dialog.show();
    }

    // ===== TIME PICKER =====
    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();

        TimePickerDialog dialog = new TimePickerDialog(this,
                (view, hour, minute) -> {
                    Toast.makeText(this,
                            "Waktu: " + hour + ":" + minute,
                            Toast.LENGTH_SHORT).show();
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true);

        dialog.show();
    }

    // ===== MENU KANAN ATAS =====
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (toggle.onOptionsItemSelected(item)) return true;

        int id = item.getItemId();

        if (id == R.id.action_note) {
            Toast.makeText(this, "Klik Catatan", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.action_info) {
            Toast.makeText(this, "Klik Info", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Klik Settings", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.action_favorite) {
            Toast.makeText(this, "Klik Favorite", Toast.LENGTH_SHORT).show();
        }

        return super.onOptionsItemSelected(item);
    }
}