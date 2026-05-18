package com.cmic.promopush;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Looper;
import android.text.TextUtils;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.m;
import com.cmic.tyrz_android_common.utils.o;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {
    private static final String b = "com.cmic.promopush.c";
    private static volatile c c;

    /* renamed from: a, reason: collision with root package name */
    private int f4016a = 5;

    public class a extends o.a {
        final /* synthetic */ Context c;

        /* renamed from: com.cmic.promopush.c$a$a, reason: collision with other inner class name */
        public class CountDownTimerC0364a extends CountDownTimer {
            public CountDownTimerC0364a(long j, long j2) {
                super(j, j2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                RzLogUtils.d(c.b, Thread.currentThread().getName() + ":CountDownTimer onFinish");
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    RzLogUtils.d(c.b, "looper quit");
                    myLooper.quitSafely();
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                String d = c.c().d();
                RzLogUtils.d(c.b, Thread.currentThread().getName() + ":从缓存获取到的数据 json：" + d);
                if (TextUtils.isEmpty(d)) {
                    return;
                }
                b bVar = new b(d);
                f.a(a.this.c, bVar.a(), bVar.f(), bVar.c(), bVar.b(), bVar.d(), bVar.e());
            }
        }

        public a(Context context) {
            this.c = context;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            if (Looper.myLooper() == null) {
                Looper.prepare();
                Looper.myLooper();
            }
            RzLogUtils.d(c.b, "当前线程名字为" + Thread.currentThread().getName());
            RzLogUtils.d(c.b, "开始尝试上传失败缓存");
            if (c.this.b() == 0) {
                return;
            }
            new CountDownTimerC0364a(r0 * 2000, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS).start();
            Looper.loop();
        }
    }

    public static c c() {
        if (c == null) {
            synchronized (c.class) {
                try {
                    if (c == null) {
                        c = new c();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized int b() {
        JSONArray jSONArray;
        try {
            jSONArray = new JSONArray(m.a("event_cache_file").a("key_cachedata", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            RzLogUtils.d(b, "当前缓存大小：" + jSONArray.length());
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
        return jSONArray.length();
    }

    public synchronized String d() {
        try {
            try {
                JSONArray jSONArray = new JSONArray(m.a("event_cache_file").a("key_cachedata", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                if (jSONArray.length() > 0) {
                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 1; i < jSONArray.length(); i++) {
                        jSONArray2.put(jSONArray.getJSONObject(i));
                    }
                    m.a("event_cache_file").a("key_cachedata", jSONArray2.toString(), true);
                    return jSONObject.toString();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return "";
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(b bVar) {
        String str = b;
        RzLogUtils.d(str, "尝试存失败请求");
        if (b() < this.f4016a) {
            try {
                String g = bVar.g();
                JSONArray jSONArray = new JSONArray(m.a("event_cache_file").a("key_cachedata", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                jSONArray.put(new JSONObject(g));
                m.a("event_cache_file").a("key_cachedata", jSONArray.toString(), true);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            RzLogUtils.d(str, "缓存已满，丢弃当前数据");
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f4018a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;

        public b(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f4018a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
        }

        public String a() {
            return this.f4018a;
        }

        public String b() {
            return this.d;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.e;
        }

        public String e() {
            return this.f;
        }

        public String f() {
            return this.b;
        }

        public String g() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appid", this.f4018a);
                jSONObject.put("tid", this.b);
                jSONObject.put("eventName", this.c);
                jSONObject.put("data", this.d);
                jSONObject.put("rzzzid", this.e);
                jSONObject.put(RemoteMessageConst.SEND_TIME, this.f);
                return jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return "";
            }
        }

        public b(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f4018a = jSONObject.optString("appid");
                this.b = jSONObject.optString("tid");
                this.c = jSONObject.optString("eventName");
                this.d = jSONObject.optString("data");
                this.e = jSONObject.optString("rzzzid");
                String optString = jSONObject.optString(RemoteMessageConst.SEND_TIME);
                this.f = optString;
                new b(this.f4018a, this.b, this.c, this.d, this.e, optString);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void a(Context context) {
        o.a(new a(context));
    }
}
