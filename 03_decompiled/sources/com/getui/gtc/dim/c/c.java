package com.getui.gtc.dim.c;

import android.annotation.SuppressLint;
import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {
    private static int a(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            TextUtils.writeToParcel(str, obtain, 0);
            return obtain.dataPosition() - 4;
        } finally {
            obtain.recycle();
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static JSONObject b(Location location) {
        JSONObject jSONObject = new JSONObject();
        try {
            Field declaredField = Location.class.getDeclaredField("mLatitude");
            declaredField.setAccessible(true);
            Field declaredField2 = Location.class.getDeclaredField("mLongitude");
            declaredField2.setAccessible(true);
            Field declaredField3 = Location.class.getDeclaredField("mAltitude");
            declaredField3.setAccessible(true);
            jSONObject.put("latitude", declaredField.getDouble(location));
            jSONObject.put("longitude", declaredField2.getDouble(location));
            jSONObject.put("altitude", declaredField3.getDouble(location));
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a("location getBelow28", th);
        }
        return jSONObject;
    }

    public static String a(Location location) throws JSONException {
        double readDouble;
        double readDouble2;
        boolean hasElapsedRealtimeUncertaintyNanos;
        double d;
        JSONObject jSONObject;
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            jSONObject = b(location);
        } else {
            Parcel obtain = Parcel.obtain();
            try {
                location.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                if (i == 28) {
                    obtain.readString();
                    obtain.readLong();
                    obtain.readLong();
                    obtain.readByte();
                    readDouble = obtain.readDouble();
                    readDouble2 = obtain.readDouble();
                } else {
                    if (i != 29 && i != 30) {
                        if (i < 31 || i > 33) {
                            throw new UnsupportedOperationException("cannot read location,API>33");
                        }
                        if (i != 33) {
                            obtain.readString();
                        } else {
                            obtain.setDataPosition(a(location.getProvider()));
                        }
                        obtain.readInt();
                        obtain.readLong();
                        obtain.readLong();
                        hasElapsedRealtimeUncertaintyNanos = location.hasElapsedRealtimeUncertaintyNanos();
                        if (hasElapsedRealtimeUncertaintyNanos) {
                            obtain.readDouble();
                        }
                        readDouble = obtain.readDouble();
                        readDouble2 = obtain.readDouble();
                        if (!location.hasAltitude()) {
                            d = 0.0d;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("latitude", readDouble);
                            jSONObject2.put("longitude", readDouble2);
                            jSONObject2.put("altitude", d);
                            obtain.recycle();
                            jSONObject = jSONObject2;
                        }
                    }
                    obtain.readString();
                    obtain.readLong();
                    obtain.readLong();
                    obtain.readDouble();
                    obtain.readInt();
                    readDouble = obtain.readDouble();
                    readDouble2 = obtain.readDouble();
                }
                d = obtain.readDouble();
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("latitude", readDouble);
                jSONObject22.put("longitude", readDouble2);
                jSONObject22.put("altitude", d);
                obtain.recycle();
                jSONObject = jSONObject22;
            } catch (Throwable th) {
                obtain.recycle();
                throw th;
            }
        }
        jSONObject.put("hasAccuracy", location.hasAccuracy());
        jSONObject.put(CrashHianalyticsData.TIME, location.getTime());
        jSONObject.put("provider", location.getProvider());
        jSONObject.put("elapsedRealtimeNanos", location.getElapsedRealtimeNanos());
        jSONObject.put("accuracy", String.valueOf(location.getAccuracy()));
        return jSONObject.toString();
    }
}
