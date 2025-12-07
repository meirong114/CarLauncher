package com.la82iw;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {
    private Context context;
    private List<AppItem> appList;

    public AppAdapter(Context context, List<AppItem> appList) {
        this.context = context;
        this.appList = appList;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_app, parent, false);
        return new AppViewHolder(view);
    }
/*
    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        final AppItem appItem = appList.get(position);
        holder.appName.setText(appItem.getAppName());
        holder.appIcon.setImageDrawable(appItem.getAppIcon());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        context.startActivity(context.getPackageManager().getLaunchIntentForPackage(appItem.getPackageName()));
                    } catch (Exception e) {
                        Toast.makeText(context, "无法打开应用", Toast.LENGTH_SHORT).show();
                    }
                }
            });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    try {
                        Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                        intent.setData(android.net.Uri.parse("package:" + appItem.getPackageName()));
                        context.startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(context, "无法打开应用详情", Toast.LENGTH_SHORT).show();
                    }
                    return true;
                }
            });
    }
*/

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        final AppItem appItem = appList.get(position);
        holder.appName.setText(appItem.getAppName());
        // 使用 Drawable 对象设置图标
        holder.appIcon.setImageDrawable(appItem.getAppIcon());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        context.startActivity(context.getPackageManager().getLaunchIntentForPackage(appItem.getPackageName()));
                    } catch (Exception e) {
                        Toast.makeText(context, "无法打开应用", Toast.LENGTH_SHORT).show();
                    }
                }
            });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    try {
                        Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                        intent.setData(android.net.Uri.parse("package:" + appItem.getPackageName()));
                        context.startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(context, "无法打开应用详情", Toast.LENGTH_SHORT).show();
                    }
                    return true;
                }
            });
    }
    

    @Override
    public int getItemCount() {
        return appList.size();
    }

    static class AppViewHolder extends RecyclerView.ViewHolder {
        ImageView appIcon;
        TextView appName;

        AppViewHolder(View itemView) {
            super(itemView);
            appIcon = itemView.findViewById(R.id.appIcon);
            appName = itemView.findViewById(R.id.appName);
        }
    }
}

