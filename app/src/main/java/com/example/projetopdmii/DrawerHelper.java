package com.example.projetopdmii;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class DrawerHelper {

    public static void setupDrawer(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, NavigationView navigationView, int currentItemId) {
        if (drawerLayout == null || navigationView == null) return;

        if (toolbar != null) {
            ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                    activity,
                    drawerLayout,
                    toolbar,
                    R.string.open,
                    R.string.close
            );
            drawerLayout.addDrawerListener(toggle);
            toggle.syncState();
        }

        navigationView.setCheckedItem(currentItemId);

        navigationView.setNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == currentItemId) {
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }

            Intent intent = null;

            if (itemId == R.id.idhome) {
                intent = new Intent(activity, TelaHome.class);
            } else if (itemId == R.id.idtela02) {
                intent = new Intent(activity, Tela02.class);
            } else if (itemId == R.id.idtela03) {
                intent = new Intent(activity, Tela03.class);
            } else if (itemId == R.id.idquiz) {
                intent = new Intent(activity, TelaQuiz.class);
            } else if (itemId == R.id.idsobre) {
                intent = new Intent(activity, TelaSobre.class);
            }

            if (intent != null) {
                activity.startActivity(intent);
                activity.finish();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }
}
