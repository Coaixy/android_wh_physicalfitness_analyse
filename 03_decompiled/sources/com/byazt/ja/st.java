package com.byazt.ja;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.xe.ax;
import com.byazt.xe.m;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.umeng.analytics.pro.f;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1860, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public JSONObject st;

    public st() {
        this.st = new JSONObject();
    }

    public static st st(long j, Context context, @Nullable Thread thread, @NonNull Throwable th) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        st stVar = new st();
        stVar.st("isJava", (Object) 1);
        stVar.st("event_type", "java_crash");
        stVar.st("timestamp", Long.valueOf(System.currentTimeMillis()));
        stVar.st("data", ax.st(th));
        stVar.st("isOOM", Boolean.valueOf(ax.ix(th)));
        stVar.st("crash_time", Long.valueOf(j));
        stVar.st(ContentProviderManager.PLUGIN_PROCESS_NAME, com.byazt.xe.st.k(context));
        if (!com.byazt.xe.st.ix(context)) {
            stVar.st("remote_process", (Object) 1);
        }
        com.byazt.xe.st.st(context, stVar.st());
        String name = thread == null ? null : thread.getName();
        if (name != null) {
            stVar.st("crash_thread_name", name);
        }
        stVar.st("all_thread_stacks", ax.st(name));
        return stVar;
    }

    public st ix(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer num : map.keySet()) {
                try {
                    jSONObject.put(String.valueOf(num), map.get(num));
                } catch (JSONException e) {
                    m.ix(e);
                }
            }
            try {
                this.st.put("sdk_info", jSONObject);
            } catch (JSONException e2) {
                com.byazt.hd.ax.st(e2);
            }
        }
        return this;
    }

    public st l(Map<? extends String, ? extends String> map) {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (JSONException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
            st("filters", jSONObject);
        }
        return this;
    }

    public st(JSONObject jSONObject) {
        this.st = jSONObject;
    }

    public st ix(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        st("logcat", jSONArray);
        return this;
    }

    public JSONObject st() {
        return this.st;
    }

    public st st(ix ixVar) {
        st("header", ixVar.st());
        return this;
    }

    public st st(long j) {
        try {
            st(f.p, Long.valueOf(j));
            st("app_start_time_readable", new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j)));
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return this;
    }

    public st st(@NonNull String str) {
        if (!TextUtils.isEmpty(str)) {
            st("session_id", str);
        }
        return this;
    }

    public st st(com.byazt.ud.ix ixVar) {
        st("activity_trace", ixVar.st());
        st("running_tasks", ixVar.ix());
        return this;
    }

    public st st(Map<String, Integer> map) {
        JSONArray jSONArray = new JSONArray();
        if (map == null) {
            this.st.put("plugin_info", jSONArray);
            return this;
        }
        for (String str : map.keySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("package_name", str);
            jSONObject.put("version_code", map.get(str));
            jSONArray.put(jSONObject);
        }
        this.st.put("plugin_info", jSONArray);
        return this;
    }

    public st st(int i, String str) {
        try {
            this.st.put("miniapp_id", i);
            this.st.put("miniapp_version", str);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return this;
    }

    public st st(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            st("patch_info", jSONArray);
            return this;
        }
        st("patch_info", jSONArray);
        return this;
    }

    public st st(JSONObject jSONObject) {
        st("storage", jSONObject);
        return this;
    }

    public void st(@NonNull String str, @Nullable Object obj) {
        try {
            this.st.put(str, obj);
        } catch (Exception e) {
            m.ix(e);
        }
    }
}
