package com.cmic.data.sdk.log;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.cmic.data.sdk.log.v;
import com.google.android.exoplayer2.ExoPlayer;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {
    private static final String b = "com.cmic.data.sdk.log.c";
    private static volatile c c;

    /* renamed from: a, reason: collision with root package name */
    private volatile int f3986a = 5;

    public class a extends v.a {

        /* renamed from: com.cmic.data.sdk.log.c$a$a, reason: collision with other inner class name */
        public class CountDownTimerC0358a extends CountDownTimer {

            /* renamed from: com.cmic.data.sdk.log.c$a$a$a, reason: collision with other inner class name */
            public class C0359a extends v.a {
                final /* synthetic */ b b;

                public C0359a(b bVar) {
                    this.b = bVar;
                }

                @Override // com.cmic.data.sdk.log.v.a
                public void a() {
                    f.a(this.b.c(), this.b.b(), this.b.a());
                }
            }

            public CountDownTimerC0358a(long j, long j2) {
                super(j, j2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                String d = c.c().d();
                o.a(c.b, "从缓存获取到的数据 json：" + d);
                if (TextUtils.isEmpty(d)) {
                    return;
                }
                v.a(new C0359a(new b(d)));
            }
        }

        public a() {
        }

        @Override // com.cmic.data.sdk.log.v.a
        public void a() {
            Looper.prepare();
            o.a(c.b, "开始尝试上传失败缓存");
            if (c.this.b() == 0) {
                return;
            }
            new CountDownTimerC0358a(r0 * 2000, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS).start();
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
            jSONArray = new JSONArray(q.a("youshu_event_cache_file").a("youshu_key_cachedata", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
            o.a(b, "当前缓存大小：" + jSONArray.length());
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
        return jSONArray.length();
    }

    public synchronized String d() {
        try {
            try {
                JSONArray jSONArray = new JSONArray(q.a("youshu_event_cache_file").a("youshu_key_cachedata", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                if (jSONArray.length() > 0) {
                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 1; i < jSONArray.length(); i++) {
                        jSONArray2.put(jSONArray.getJSONObject(i));
                    }
                    q.a("youshu_event_cache_file").a("youshu_key_cachedata", jSONArray2.toString(), true);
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
        o.a(str, "尝试存失败请求");
        if (b() < this.f3986a) {
            try {
                String d = bVar.d();
                JSONArray jSONArray = new JSONArray(q.a("youshu_event_cache_file").a("youshu_key_cachedata", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
                jSONArray.put(new JSONObject(d));
                q.a("youshu_event_cache_file").a("youshu_key_cachedata", jSONArray.toString(), true);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            o.a(str, "缓存已满，丢弃当前数据");
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f3988a;
        private String b;
        private String c;

        public b(String str, String str2, String str3) {
            this.f3988a = str;
            this.b = str2;
            this.c = str3;
        }

        public String a() {
            return this.c;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.f3988a;
        }

        public String d() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ContentProviderManager.PROVIDER_URI, this.f3988a);
                jSONObject.put("traceId", this.b);
                jSONObject.put("content", this.c);
                return jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return "";
            }
        }

        public b(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f3988a = jSONObject.optString(ContentProviderManager.PROVIDER_URI);
                this.b = jSONObject.optString("traceId");
                String optString = jSONObject.optString("content");
                this.c = optString;
                new b(this.f3988a, this.b, optString);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void a(int i) {
        this.f3986a = i;
    }

    public synchronized void a(Context context) {
        v.a(new a());
    }
}
