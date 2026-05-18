package com.byazt.xz;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.push.core.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static Context getContext() {
        return com.byazt.xs.l.getContext();
    }

    private static ContentResolver ix() {
        try {
            if (st()) {
                return com.byazt.xs.l.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String l() {
        return eb.ix + "/t_sp/";
    }

    public static boolean st() {
        return com.byazt.xs.l.getContext() != null;
    }

    private static String l(String str) {
        return TextUtils.isEmpty(str) ? "" : "?sp_file_name=".concat(String.valueOf(str));
    }

    public static synchronized void st(String str, String str2, Boolean bool) {
        synchronized (ix.class) {
            if (st()) {
                try {
                    ContentResolver ix = ix();
                    if (ix != null) {
                        Uri parse = Uri.parse(l("boolean", str2, str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", bool);
                        ix.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static String ix(String str, String str2, String str3) {
        String type;
        if (!st()) {
            return str3;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null && (type = ix.getType(Uri.parse(l("string", str2, str)))) != null && !type.equals(b.m)) {
                if (!TextUtils.isEmpty(type)) {
                    return type;
                }
            }
        } catch (Throwable unused) {
        }
        return str3;
    }

    private static String l(String str, String str2, String str3) {
        return l() + str + "/" + str2 + l(str3);
    }

    @TargetApi(11)
    public static Set<String> ix(String str, String str2, Set<String> set) {
        String type;
        if (!st()) {
            return set;
        }
        try {
            ContentResolver ix = ix();
            if (ix == null || (type = ix.getType(Uri.parse(l("string_set", str2, str)))) == null || type.equals(b.m) || TextUtils.isEmpty(type) || !type.matches("\\[.*\\]")) {
                return set;
            }
            String substring = type.substring(1, type.length() - 1);
            String[] split = substring.split(", ");
            HashSet hashSet = new HashSet();
            if (!TextUtils.isEmpty(substring)) {
                for (String str3 : split) {
                    hashSet.add(str3.replace("__COMMA__", ", "));
                }
            }
            return hashSet;
        } catch (Throwable unused) {
        }
        return set;
    }

    public static synchronized void st(String str, String str2, String str3) {
        synchronized (ix.class) {
            if (st()) {
                try {
                    ContentResolver ix = ix();
                    if (ix != null) {
                        Uri parse = Uri.parse(l("string", str2, str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", str3);
                        ix.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void ix(String str, String str2) {
        if (st()) {
            try {
                ContentResolver ix = ix();
                if (ix != null) {
                    ix.delete(Uri.parse(l("long", str2, str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void st(String str, String str2, Integer num) {
        synchronized (ix.class) {
            if (st()) {
                try {
                    ContentResolver ix = ix();
                    if (ix != null) {
                        Uri parse = Uri.parse(l(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL, str2, str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", num);
                        ix.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.HashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Long] */
    public static Map<String, ?> ix(String str) {
        Cursor cursor;
        String str2;
        if (!st()) {
            return null;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null) {
                cursor = ix.query(Uri.parse(l() + "get_all" + l(str)), null, null, null, null);
                try {
                    HashMap hashMap = new HashMap();
                    if (cursor != null && cursor.moveToFirst()) {
                        int columnIndex = cursor.getColumnIndex("cursor_name");
                        int columnIndex2 = cursor.getColumnIndex("cursor_type");
                        int columnIndex3 = cursor.getColumnIndex("cursor_value");
                        do {
                            String string = cursor.getString(columnIndex);
                            String string2 = cursor.getString(columnIndex2);
                            if (string2.equalsIgnoreCase("string")) {
                                String string3 = cursor.getString(columnIndex3);
                                boolean contains = string3.contains("__COMMA__");
                                str2 = string3;
                                if (contains) {
                                    boolean matches = string3.matches("\\[.*\\]");
                                    str2 = string3;
                                    if (matches) {
                                        String substring = string3.substring(1, string3.length() - 1);
                                        String[] split = substring.split(", ");
                                        ?? hashSet = new HashSet();
                                        if (!TextUtils.isEmpty(substring)) {
                                            for (String str3 : split) {
                                                hashSet.add(str3.replace("__COMMA__", ", "));
                                            }
                                        }
                                        str2 = hashSet;
                                    }
                                }
                            } else if (string2.equalsIgnoreCase("boolean")) {
                                str2 = cursor.getString(columnIndex3);
                            } else if (string2.equalsIgnoreCase(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL)) {
                                str2 = Integer.valueOf(cursor.getInt(columnIndex3));
                            } else if (string2.equalsIgnoreCase("long")) {
                                str2 = Long.valueOf(cursor.getLong(columnIndex3));
                            } else if (string2.equalsIgnoreCase("float")) {
                                str2 = Float.valueOf(cursor.getFloat(columnIndex3));
                            } else {
                                str2 = string2.equalsIgnoreCase("string_set") ? cursor.getString(columnIndex3) : null;
                            }
                            hashMap.put(string, str2);
                        } while (cursor.moveToNext());
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return hashMap;
                } catch (Throwable unused) {
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        return null;
    }

    public static synchronized void st(String str, String str2, Long l) {
        synchronized (ix.class) {
            if (st()) {
                try {
                    ContentResolver ix = ix();
                    if (ix != null) {
                        Uri parse = Uri.parse(l("long", str2, str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", l);
                        ix.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void st(String str, String str2, Float f) {
        synchronized (ix.class) {
            if (st()) {
                try {
                    ContentResolver ix = ix();
                    if (ix != null) {
                        Uri parse = Uri.parse(l("float", str2, str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", f);
                        ix.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void st(String str, String str2, Set<String> set) {
        synchronized (ix.class) {
            if (st()) {
                try {
                    ContentResolver ix = ix();
                    if (ix != null) {
                        Uri parse = Uri.parse(l("string_set", str2, str));
                        ContentValues contentValues = new ContentValues();
                        HashSet hashSet = new HashSet();
                        Iterator<String> it = set.iterator();
                        while (it.hasNext()) {
                            hashSet.add(it.next().replace(",", "__COMMA__"));
                        }
                        contentValues.put("value", hashSet.toString());
                        ix.update(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static int st(String str, String str2, int i) {
        String type;
        if (!st()) {
            return i;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null && (type = ix.getType(Uri.parse(l(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL, str2, str)))) != null && !type.equals(b.m) && !TextUtils.isEmpty(type)) {
                return Integer.parseInt(type);
            }
        } catch (Throwable unused) {
        }
        return i;
    }

    public static float st(String str, String str2, float f) {
        String type;
        if (!st()) {
            return f;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null && (type = ix.getType(Uri.parse(l("float", str2, str)))) != null && !type.equals(b.m) && !TextUtils.isEmpty(type)) {
                return Float.parseFloat(type);
            }
        } catch (Throwable unused) {
        }
        return f;
    }

    public static boolean st(String str, String str2, boolean z) {
        String type;
        if (!st()) {
            return z;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null && (type = ix.getType(Uri.parse(l("boolean", str2, str)))) != null && !type.equals(b.m) && !TextUtils.isEmpty(type)) {
                return Boolean.parseBoolean(type);
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public static long st(String str, String str2, long j) {
        String type;
        if (!st()) {
            return j;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null && (type = ix.getType(Uri.parse(l("long", str2, str)))) != null && !type.equals(b.m) && !TextUtils.isEmpty(type)) {
                return Long.parseLong(type);
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    public static boolean st(String str, String str2) {
        String type;
        if (!st()) {
            return false;
        }
        try {
            ContentResolver ix = ix();
            if (ix != null && (type = ix.getType(Uri.parse(l("contain", str2, str)))) != null && !type.equals(b.m) && !TextUtils.isEmpty(type)) {
                return Boolean.parseBoolean(type);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void st(String str) {
        if (st()) {
            try {
                ContentResolver ix = ix();
                if (ix != null) {
                    ix.delete(Uri.parse(l() + "clean" + l(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
