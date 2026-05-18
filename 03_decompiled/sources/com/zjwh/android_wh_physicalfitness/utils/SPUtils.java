package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SPUtils {
    private static final String FILE_NAME = "share_date";

    public static void applyParam(String key, Object object) {
        String simpleName = object.getClass().getSimpleName();
        SharedPreferences.Editor edit = MyApplication.getMInstance().getSharedPreferences(FILE_NAME, 0).edit();
        if ("String".equals(simpleName)) {
            edit.putString(key, (String) object);
        } else if ("Integer".equals(simpleName)) {
            edit.putInt(key, ((Integer) object).intValue());
        } else if ("Boolean".equals(simpleName)) {
            edit.putBoolean(key, ((Boolean) object).booleanValue());
        } else if ("Float".equals(simpleName)) {
            edit.putFloat(key, ((Float) object).floatValue());
        } else if ("Long".equals(simpleName)) {
            edit.putLong(key, ((Long) object).longValue());
        }
        edit.apply();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0042, code lost:
    
        if (r0.equals("Integer") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object getParam(java.lang.String r7, java.lang.Object r8) {
        /*
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.zjwh.android_wh_physicalfitness.application.MyApplication r1 = com.zjwh.android_wh_physicalfitness.application.MyApplication.getMInstance()
            java.lang.String r2 = "share_date"
            r3 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            int r2 = r0.hashCode()
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r2) {
                case -1808118735: goto L45;
                case -672261858: goto L3c;
                case 2374300: goto L32;
                case 67973692: goto L28;
                case 1729365000: goto L1e;
                default: goto L1d;
            }
        L1d:
            goto L4f
        L1e:
            java.lang.String r2 = "Boolean"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4f
            r3 = r6
            goto L50
        L28:
            java.lang.String r2 = "Float"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4f
            r3 = r5
            goto L50
        L32:
            java.lang.String r2 = "Long"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4f
            r3 = r4
            goto L50
        L3c:
            java.lang.String r2 = "Integer"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4f
            goto L50
        L45:
            java.lang.String r2 = "String"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L4f
            r3 = 4
            goto L50
        L4f:
            r3 = -1
        L50:
            if (r3 == 0) goto L8c
            if (r3 == r6) goto L7d
            if (r3 == r5) goto L6e
            if (r3 == r4) goto L5f
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r7 = r1.getString(r7, r8)
            return r7
        L5f:
            java.lang.Long r8 = (java.lang.Long) r8
            long r2 = r8.longValue()
            long r7 = r1.getLong(r7, r2)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            return r7
        L6e:
            java.lang.Float r8 = (java.lang.Float) r8
            float r8 = r8.floatValue()
            float r7 = r1.getFloat(r7, r8)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            return r7
        L7d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            boolean r7 = r1.getBoolean(r7, r8)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L8c:
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            int r7 = r1.getInt(r7, r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.SPUtils.getParam(java.lang.String, java.lang.Object):java.lang.Object");
    }

    public static void removeParam(Context context, String key) {
        removeParam(key);
    }

    public static void setParam(String key, Object object) {
        String simpleName = object.getClass().getSimpleName();
        SharedPreferences.Editor edit = MyApplication.getMInstance().getSharedPreferences(FILE_NAME, 0).edit();
        if ("String".equals(simpleName)) {
            edit.putString(key, (String) object);
        } else if ("Integer".equals(simpleName)) {
            edit.putInt(key, ((Integer) object).intValue());
        } else if ("Boolean".equals(simpleName)) {
            edit.putBoolean(key, ((Boolean) object).booleanValue());
        } else if ("Float".equals(simpleName)) {
            edit.putFloat(key, ((Float) object).floatValue());
        } else if ("Long".equals(simpleName)) {
            edit.putLong(key, ((Long) object).longValue());
        }
        edit.apply();
    }

    public static void removeParam(String key) {
        SharedPreferences.Editor edit = MyApplication.getMInstance().getSharedPreferences(FILE_NAME, 0).edit();
        edit.remove(key);
        edit.commit();
    }

    public static Object getParam(Context context, String key, Object defaultObject) {
        String simpleName = defaultObject.getClass().getSimpleName();
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_NAME, 0);
        if ("String".equals(simpleName)) {
            return sharedPreferences.getString(key, (String) defaultObject);
        }
        if ("Integer".equals(simpleName)) {
            return Integer.valueOf(sharedPreferences.getInt(key, ((Integer) defaultObject).intValue()));
        }
        if ("Boolean".equals(simpleName)) {
            return Boolean.valueOf(sharedPreferences.getBoolean(key, ((Boolean) defaultObject).booleanValue()));
        }
        if ("Float".equals(simpleName)) {
            return Float.valueOf(sharedPreferences.getFloat(key, ((Float) defaultObject).floatValue()));
        }
        if ("Long".equals(simpleName)) {
            return Long.valueOf(sharedPreferences.getLong(key, ((Long) defaultObject).longValue()));
        }
        return null;
    }
}
