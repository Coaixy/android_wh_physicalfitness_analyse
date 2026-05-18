package com.zjwh.sw.map;

import android.content.Context;
import android.content.SharedPreferences;
import com.zjwh.sw.map.entity.SWLatLng;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class LocationUtils {
    private static final String FILE_NAME = "map_location";

    public static SWLatLng getLastLocation(Context context) {
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FILE_NAME, 0);
        return new SWLatLng(Double.parseDouble(sharedPreferences.getString("gLat", "0")), Double.parseDouble(sharedPreferences.getString("gLon", "0")), -1.0d, -1.0d);
    }

    public static void setLastLocation(Context context, double d, double d2) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences(FILE_NAME, 0).edit();
        edit.putString("gLat", String.valueOf(d));
        edit.putString("gLon", String.valueOf(d2));
        edit.apply();
    }
}
