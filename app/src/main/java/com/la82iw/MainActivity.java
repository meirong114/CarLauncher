package com.la82iw;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    
    private long firstBackTime;
    @Override
    public void onBackPressed() {
        if (System.currentTimeMillis() - firstBackTime > 00) {
            firstBackTime = System.currentTimeMillis();
            return;
        }

        super.onBackPressed();
    }
    private RecyclerView recyclerView;
    private AppAdapter appAdapter;
    private List<AppItem> appList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        appList = new ArrayList<>();
        loadApps();

        appAdapter = new AppAdapter(this, appList);
        recyclerView.setAdapter(appAdapter);
    }

    private void loadApps() {
        List<String> requiredPackages = new ArrayList<>();
        requiredPackages.add("android");
        requiredPackages.add("com.android.settings");
        requiredPackages.add("com.minesms.calculator2");
        requiredPackages.add("com.hypergryph.arknights");
        requiredPackages.add("com.autonavi.amapautolite");
        requiredPackages.add("com.autonavi.amapauto");
        requiredPackages.add("com.netease.cloudmusic");
        PackageManager packageManager = getPackageManager();
        List<ApplicationInfo> apps = packageManager.getInstalledApplications(PackageManager.GET_META_DATA);

        for (ApplicationInfo app : apps) {
            String packageName = app.packageName;
            if (requiredPackages.contains(packageName)) {
                String appName = packageManager.getApplicationLabel(app).toString();
                Drawable appIcon = getIconDrawable(packageName);
                appList.add(new AppItem(packageName, appName, appIcon));
            }
        }
    }
    

    private int getIconResId(String packageName) {
        // 尝试从 raw 文件夹中获取图标
        String resourceName = packageName.replace('.', '_') + ".png";
        int resId = getResources().getIdentifier(resourceName, "raw", getPackageName());
        if (resId != 0) {
            // 如果找到了自定义图标，返回其资源 ID
            return resId;
        } else {
            // 如果没有找到自定义图标，尝试获取应用的图标
            try {
                Drawable appIcon = getPackageManager().getApplicationIcon(packageName);
                // 将 Drawable 对象转换为 Bitmap，然后保存到本地（如果需要）
                // 这里我们直接使用系统默认图标的资源 ID 作为回退
                return android.R.drawable.ic_menu_gallery;
            } catch (Exception e) {
                // 如果获取应用图标失败，使用系统默认图标
                return android.R.drawable.ic_menu_gallery;
            }
        }
    }
    
    
    private Drawable getIconDrawable(String packageName) {
        try {
            Drawable appIcon = getPackageManager().getApplicationIcon(packageName);
            return appIcon;
        } catch (Exception e) {
            // 如果获取图标失败，使用系统默认图标
            return getPackageManager().getDefaultActivityIcon();
        }
    }
    
}

