package com.byazt.iv;

import android.net.Uri;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class z {
    public static AtomicBoolean ix = new AtomicBoolean(true);
    public static volatile Map<String, Boolean> st = new ConcurrentHashMap();

    @com.byazt.od.st(st = {0, 1, 111, 978})
    public static final class st {
        public static final com.byazt.yk.l st = com.byazt.zx.k.st("tt_scheme_check_list_cache");
    }

    private z() {
    }

    public static Map<String, Boolean> ix(long j) {
        HashMap hashMap = new HashMap();
        try {
            Map all = st.st.getAll();
            if (all != null && !all.isEmpty()) {
                for (Map.Entry entry : all.entrySet()) {
                    JSONObject jSONObject = new JSONObject(entry.getValue().toString());
                    long currentTimeMillis = System.currentTimeMillis() - jSONObject.getLong(CrashHianalyticsData.TIME);
                    String str = (String) entry.getKey();
                    if (currentTimeMillis > 259200000) {
                        st(str);
                    } else if (currentTimeMillis <= j) {
                        hashMap.put(str, Boolean.valueOf(Boolean.parseBoolean(jSONObject.get("value").toString())));
                    }
                }
                if (st == null) {
                    st = new ConcurrentHashMap();
                } else {
                    st.clear();
                }
                st.putAll(hashMap);
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    public static void st(String str, Boolean bool) {
        String bool2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (bool == null) {
            bool2 = "";
        } else {
            try {
                bool2 = bool.toString();
            } catch (Throwable unused) {
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", bool2);
        jSONObject.put(CrashHianalyticsData.TIME, System.currentTimeMillis());
        st.st.put(str, jSONObject.toString());
        ix.set(true);
    }

    public static Map<String, Boolean> st(long j) {
        try {
            if (ix.get()) {
                synchronized (z.class) {
                    try {
                        if (ix.get()) {
                            Map<String, Boolean> ix2 = ix(j);
                            ix.set(false);
                            return ix2;
                        }
                    } finally {
                    }
                }
            }
            return new HashMap(st);
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    private static JSONObject ix(String str) {
        String str2 = st.st.get(str, "");
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return new JSONObject(str2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Boolean st(String str, long j) {
        JSONObject ix2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ix2 = ix(str);
        } catch (Throwable unused) {
        }
        if (ix2 == null) {
            return null;
        }
        if (System.currentTimeMillis() - ix2.getLong(CrashHianalyticsData.TIME) <= j) {
            return Boolean.valueOf(Boolean.parseBoolean(ix2.getString("value")));
        }
        return null;
    }

    private static void st(String str) {
        st.st.remove(str);
    }

    public static String st(Uri uri) {
        if (uri == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getScheme());
        sb.append("://");
        sb.append(uri.getHost());
        int port = uri.getPort();
        if (port > 0) {
            sb.append(":");
            sb.append(port);
        }
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            sb.append(path);
        }
        return sb.toString();
    }
}
