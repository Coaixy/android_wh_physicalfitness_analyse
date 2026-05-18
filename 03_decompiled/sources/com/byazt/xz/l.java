package com.byazt.xz;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.ze.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> st;

    private static void eb(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = st;
        if (softReference == null || softReference.get() == null || (map = st.get().get(k(str))) == null) {
            return;
        }
        map.clear();
    }

    private static void ix(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = st;
        if (softReference == null || softReference.get() == null) {
            st = new SoftReference<>(new ConcurrentHashMap());
        }
        String k = k(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = st.get();
        if (concurrentHashMap.get(k) == null) {
            concurrentHashMap.put(k, new HashMap());
        }
        concurrentHashMap.get(k).put(str2, obj);
    }

    private static String k(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static SharedPreferences l(String str) {
        return ((v) com.byazt.zx.l.st("kv_store_factory")).get(k(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized <T> void st(String str, String str2, T t) {
        synchronized (l.class) {
            try {
                SharedPreferences l = l(str);
                if (l == null) {
                    return;
                }
                if (t.equals(l(str, str2))) {
                    return;
                }
                SharedPreferences.Editor edit = l.edit();
                if (t instanceof Boolean) {
                    edit.putBoolean(str2, ((Boolean) t).booleanValue());
                }
                if (t instanceof String) {
                    edit.putString(str2, (String) t);
                }
                if (t instanceof Integer) {
                    edit.putInt(str2, ((Integer) t).intValue());
                }
                if (t instanceof Long) {
                    edit.putLong(str2, ((Long) t).longValue());
                }
                if (t instanceof Float) {
                    edit.putFloat(str2, ((Float) t).floatValue());
                }
                edit.apply();
                ix(str, str2, t);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Object l(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = st;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(k(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static String l(String str, String str2, String str3) {
        SharedPreferences l = l(str);
        return l == null ? str3 : l.getString(str2, str3);
    }

    private static Object ix(String str, String str2, String str3) {
        String k = k(str);
        if (!st(k, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return l(k, str2, null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(st(k, str2, false));
        }
        if (str3.equalsIgnoreCase(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL)) {
            return Integer.valueOf(st(k, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(st(k, str2, 0L));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(st(k, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return l(k, str2, null);
        }
        return null;
    }

    public static String st(String str, String str2, String str3) {
        Object l = l(str, str2);
        if (l != null) {
            return String.valueOf(l);
        }
        Object ix = ix(str, str2, str3);
        ix(str, str2, ix);
        return String.valueOf(ix);
    }

    public static void ix(String str, String str2) {
        Map<String, Object> map;
        try {
            SharedPreferences l = l(str);
            if (l == null) {
                return;
            }
            SharedPreferences.Editor edit = l.edit();
            edit.remove(str2);
            edit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = st;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            String k = k(str);
            if (!TextUtils.isEmpty(k) && (map = st.get().get(k)) != null && map.size() != 0) {
                map.remove(str2);
                SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference2 = st;
                if (softReference2 == null || softReference2.get() == null) {
                    return;
                }
                st.get().put(k, map);
            }
        } catch (Throwable unused) {
        }
    }

    private static int st(String str, String str2, int i) {
        SharedPreferences l = l(str);
        return l == null ? i : l.getInt(str2, i);
    }

    private static float st(String str, String str2, float f) {
        SharedPreferences l = l(str);
        return l == null ? f : l.getFloat(str2, f);
    }

    private static boolean st(String str, String str2, boolean z) {
        SharedPreferences l = l(str);
        return l == null ? z : l.getBoolean(str2, z);
    }

    private static long st(String str, String str2, long j) {
        SharedPreferences l = l(str);
        return l == null ? j : l.getLong(str2, j);
    }

    public static boolean st(String str, String str2) {
        SharedPreferences l = l(str);
        return l != null && l.contains(str2);
    }

    public static void st(String str) {
        SharedPreferences.Editor edit = l(str).edit();
        edit.clear();
        edit.apply();
        eb(str);
    }

    public static Map<String, ?> ix(String str) {
        return l(str).getAll();
    }
}
