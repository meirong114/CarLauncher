package com.la82iw;
import android.graphics.drawable.Drawable;

public class AppItem {
    private String packageName;
    private String appName;
    private Drawable appIcon;

    public AppItem(String packageName, String appName, Drawable appIcon) {
        this.packageName = packageName;
        this.appName = appName;
        this.appIcon = appIcon;
    }

    public String getPackageName() {
        return packageName;
    }

    public String getAppName() {
        return appName;
    }

    public Drawable getAppIcon() {
        return appIcon;
    }
}

