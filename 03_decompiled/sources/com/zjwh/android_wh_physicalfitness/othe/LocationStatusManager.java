package com.zjwh.android_wh_physicalfitness.othe;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LocationStatusManager {
    private static final long DEF_PRIOR_TIME_VAL = -1;
    private static final long MINIMAL_EXPIRE_TIME = 1800000;
    private static final String PREFER_NAME = "LocationStatusManager";
    private boolean mPriorSuccLocated = false;
    private boolean mPirorLocatableOnScreen = false;
    private String IS_LOCABLE_KEY = "is_locable_key";
    private String LOCALBLE_KEY_EXPIRE_TIME_KEY = "localble_key_expire_time_key";

    public static class Holder {
        public static LocationStatusManager instance = new LocationStatusManager();
    }

    public static LocationStatusManager getInstance() {
        return Holder.instance;
    }

    public void initStateFromPreference(Context context) {
        if (isLocableOnScreenOn(context)) {
            this.mPriorSuccLocated = true;
            this.mPirorLocatableOnScreen = true;
        }
    }

    public boolean isFailOnScreenOff(Context context, int errorCode, boolean isScreenOn, boolean isWifiable) {
        return !isWifiable && errorCode == 4 && this.mPriorSuccLocated && this.mPirorLocatableOnScreen && !isScreenOn;
    }

    public boolean isLocableOnScreenOn(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFER_NAME, 0);
        boolean z = sharedPreferences.getBoolean(this.IS_LOCABLE_KEY, false);
        if (System.currentTimeMillis() - sharedPreferences.getLong(this.LOCALBLE_KEY_EXPIRE_TIME_KEY, -1L) <= 1800000) {
            return z;
        }
        saveStateInner(context, false);
        return false;
    }

    public void onLocationSuccess(Context context, boolean isScreenOn, boolean isMobileable) {
        if (isMobileable) {
            return;
        }
        this.mPriorSuccLocated = true;
        if (isScreenOn) {
            this.mPirorLocatableOnScreen = true;
            saveStateInner(context, true);
        }
    }

    public void resetToInit(Context context) {
        this.mPirorLocatableOnScreen = false;
        this.mPriorSuccLocated = false;
        saveStateInner(context, false);
    }

    public void saveStateInner(Context context, boolean isLocable) {
        SharedPreferences.Editor edit = context.getSharedPreferences(PREFER_NAME, 0).edit();
        edit.putBoolean(this.IS_LOCABLE_KEY, isLocable);
        edit.putLong(this.LOCALBLE_KEY_EXPIRE_TIME_KEY, isLocable ? System.currentTimeMillis() : -1L);
        edit.commit();
    }
}
