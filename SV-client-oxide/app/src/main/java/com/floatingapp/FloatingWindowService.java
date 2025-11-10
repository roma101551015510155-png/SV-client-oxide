package com.oxide.cheat;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

public class FloatingWindowService extends Service {
    private WindowManager windowManager;
    private View floatingView;
    private LicenseManager licenseManager;

    @Override
    public void onCreate() {
        super.onCreate();
        licenseManager = new LicenseManager(this);
        createFloatingWindow();
    }

    private void createFloatingWindow() {
        floatingView = LayoutInflater.from(this).inflate(R.layout.floating_window, null);

        final WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 0;
        params.y = 100;

        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        windowManager.addView(floatingView, params);

        setupFloatingWindow();
        setupDragMovement(params);
    }

    private void setupFloatingWindow() {
        Button collapseBtn = floatingView.findViewById(R.id.collapse_btn);
        LinearLayout tabsLayout = floatingView.findViewById(R.id.tabs_layout);
        LinearLayout contentLayout = floatingView.findViewById(R.id.content_layout);

        // Проверяем лицензию
        if (!licenseManager.isLicenseActive()) {
            showLicenseRequired(contentLayout);
            return;
        }

        collapseBtn.setOnClickListener(v -> {
            // Сворачиваем в плавающую кнопку
            floatingView.findViewById(R.id.expanded_view).setVisibility(View.GONE);
            floatingView.findViewById(R.id.collapsed_view).setVisibility(View.VISIBLE);
        });

        setupTabs(tabsLayout, contentLayout);
    }

    private void setupTabs(LinearLayout tabsLayout, LinearLayout contentLayout) {
        String[] tabs = {"AIM", "FARM", "VISION", "TOPIC", "CFG"};
        
        for (String tab : tabs) {
            Button tabBtn = new Button(this);
            tabBtn.setText(tab);
            tabBtn.setLayoutParams(new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
            
            tabBtn.setOnClickListener(v -> switchTab(tab, contentLayout));
            tabsLayout.addView(tabBtn);
        }
        
        switchTab("AIM", contentLayout);
    }

    private void switchTab(String tab, LinearLayout contentLayout) {
        contentLayout.removeAllViews();
        
        int layoutId = 0;
        switch (tab) {
            case "AIM": layoutId = R.layout.tab_aim; break;
            case "FARM": layoutId = R.layout.tab_farm; break;
            case "VISION": layoutId = R.layout.tab_vision; break;
            case "TOPIC": layoutId = R.layout.tab_topic; break;
            case "CFG": layoutId = R.layout.tab_config; break;
        }
        
        View tabView = LayoutInflater.from(this).inflate(layoutId, null);
        contentLayout.addView(tabView);
    }

    private void setupDragMovement(WindowManager.LayoutParams params) {
        floatingView.setOnTouchListener(new View.OnTouchListener() {
            private int initialX, initialY;
            private float initialTouchX, initialTouchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        initialX = params.x;
                        initialY = params.y;
                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        params.x = initialX + (int) (event.getRawX() - initialTouchX);
                        params.y = initialY + (int) (event.getRawY() - initialTouchY);
                        windowManager.updateViewLayout(floatingView, params);
                        return true;
                }
                return false;
            }
        });
    }

    private void showLicenseRequired(LinearLayout contentLayout) {
        contentLayout.removeAllViews();
        View licenseView = LayoutInflater.from(this).inflate(R.layout.tab_license, null);
        contentLayout.addView(licenseView);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (floatingView != null) {
            windowManager.removeView(floatingView);
        }
    }
} package com.oxide.cheat;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

public class FloatingWindowService extends Service {
    private WindowManager windowManager;
    private View floatingView;
    private LicenseManager licenseManager;

    @Override
    public void onCreate() {
        super.onCreate();
        licenseManager = new LicenseManager(this);
        createFloatingWindow();
    }

    private void createFloatingWindow() {
        floatingView = LayoutInflater.from(this).inflate(R.layout.floating_window, null);

        final WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 0;
        params.y = 100;

        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        windowManager.addView(floatingView, params);

        setupFloatingWindow();
        setupDragMovement(params);
    }

    private void setupFloatingWindow() {
        Button collapseBtn = floatingView.findViewById(R.id.collapse_btn);
        LinearLayout tabsLayout = floatingView.findViewById(R.id.tabs_layout);
        LinearLayout contentLayout = floatingView.findViewById(R.id.content_layout);

        // Проверяем лицензию
        if (!licenseManager.isLicenseActive()) {
            showLicenseRequired(contentLayout);
            return;
        }

        collapseBtn.setOnClickListener(v -> {
            // Сворачиваем в плавающую кнопку
            floatingView.findViewById(R.id.expanded_view).setVisibility(View.GONE);
            floatingView.findViewById(R.id.collapsed_view).setVisibility(View.VISIBLE);
        });

        setupTabs(tabsLayout, contentLayout);
    }

    private void setupTabs(LinearLayout tabsLayout, LinearLayout contentLayout) {
        String[] tabs = {"AIM", "FARM", "VISION", "TOPIC", "CFG"};
        
        for (String tab : tabs) {
            Button tabBtn = new Button(this);
            tabBtn.setText(tab);
            tabBtn.setLayoutParams(new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
            
            tabBtn.setOnClickListener(v -> switchTab(tab, contentLayout));
            tabsLayout.addView(tabBtn);
        }
        
        switchTab("AIM", contentLayout);
    }

    private void switchTab(String tab, LinearLayout contentLayout) {
        contentLayout.removeAllViews();
        
        int layoutId = 0;
        switch (tab) {
            case "AIM": layoutId = R.layout.tab_aim; break;
            case "FARM": layoutId = R.layout.tab_farm; break;
            case "VISION": layoutId = R.layout.tab_vision; break;
            case "TOPIC": layoutId = R.layout.tab_topic; break;
            case "CFG": layoutId = R.layout.tab_config; break;
        }
        
        View tabView = LayoutInflater.from(this).inflate(layoutId, null);
        contentLayout.addView(tabView);
    }

    private void setupDragMovement(WindowManager.LayoutParams params) {
        floatingView.setOnTouchListener(new View.OnTouchListener() {
            private int initialX, initialY;
            private float initialTouchX, initialTouchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        initialX = params.x;
                        initialY = params.y;
                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        params.x = initialX + (int) (event.getRawX() - initialTouchX);
                        params.y = initialY + (int) (event.getRawY() - initialTouchY);
                        windowManager.updateViewLayout(floatingView, params);
                        return true;
                }
                return false;
            }
        });
    }

    private void showLicenseRequired(LinearLayout contentLayout) {
        contentLayout.removeAllViews();
        View licenseView = LayoutInflater.from(this).inflate(R.layout.tab_license, null);
        contentLayout.addView(licenseView);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (floatingView != null) {
            windowManager.removeView(floatingView);
        }
    }
}