package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.xiaomi.push.ag;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dc {

    /* renamed from: a, reason: collision with root package name */
    private static volatile dc f12130a;

    /* renamed from: a, reason: collision with other field name */
    private Context f276a;

    /* renamed from: a, reason: collision with other field name */
    private final ConcurrentLinkedQueue<b> f277a;

    public class a extends b {
        public a() {
            super();
        }

        @Override // com.xiaomi.push.dc.b, com.xiaomi.push.ag.b
        public void b() {
            dc.this.b();
        }
    }

    public class b extends ag.b {

        /* renamed from: a, reason: collision with root package name */
        long f12134a = System.currentTimeMillis();

        public b() {
        }

        public boolean a() {
            return true;
        }

        @Override // com.xiaomi.push.ag.b
        public void b() {
        }

        /* renamed from: b, reason: collision with other method in class */
        public final boolean m347b() {
            return System.currentTimeMillis() - this.f12134a > com.baidu.mobads.sdk.internal.bn.e;
        }
    }

    public class c extends b {

        /* renamed from: a, reason: collision with root package name */
        int f12135a;

        /* renamed from: a, reason: collision with other field name */
        File f286a;

        /* renamed from: a, reason: collision with other field name */
        String f287a;

        /* renamed from: a, reason: collision with other field name */
        boolean f288a;
        String b;

        /* renamed from: b, reason: collision with other field name */
        boolean f289b;

        public c(String str, String str2, File file, boolean z) {
            super();
            this.f287a = str;
            this.b = str2;
            this.f286a = file;
            this.f289b = z;
        }

        @Override // com.xiaomi.push.dc.b
        public boolean a() {
            if (av.d(dc.this.f276a)) {
                return true;
            }
            return this.f289b && av.m234a(dc.this.f276a);
        }

        @Override // com.xiaomi.push.dc.b, com.xiaomi.push.ag.b
        public void b() {
            try {
                if (c()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("uid", com.xiaomi.push.service.ax.m789a());
                    hashMap.put("token", this.b);
                    hashMap.put("net", av.m230a(dc.this.f276a));
                    av.a(this.f287a, hashMap, this.f286a, "file");
                }
                this.f288a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.ag.b
        /* renamed from: c, reason: collision with other method in class */
        public void mo348c() {
            if (!this.f288a) {
                int i = this.f12135a + 1;
                this.f12135a = i;
                if (i < 3) {
                    dc.this.f277a.add(this);
                }
            }
            if (this.f288a || this.f12135a >= 3) {
                this.f286a.delete();
            }
            dc.this.a((1 << this.f12135a) * 1000);
        }

        private boolean c() {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = dc.this.f276a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long currentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                currentTimeMillis = jSONObject.getLong(CrashHianalyticsData.TIME);
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - currentTimeMillis >= 86400000) {
                currentTimeMillis = System.currentTimeMillis();
            } else {
                if (i > 10) {
                    return false;
                }
                i2 = i;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(CrashHianalyticsData.TIME, currentTimeMillis);
                jSONObject2.put("times", i2 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.c("JSONException on put " + e.getMessage());
            }
            return true;
        }
    }

    private dc(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f277a = concurrentLinkedQueue;
        this.f276a = context;
        concurrentLinkedQueue.add(new a());
        b(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            File file = new File(this.f276a.getFilesDir() + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    private void c() {
        while (!this.f277a.isEmpty()) {
            b peek = this.f277a.peek();
            if (peek != null) {
                if (!peek.m347b() && this.f277a.size() <= 6) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.c("remove Expired task");
                this.f277a.remove(peek);
            }
        }
    }

    public static dc a(Context context) {
        if (f12130a == null) {
            synchronized (dc.class) {
                try {
                    if (f12130a == null) {
                        f12130a = new dc(context);
                    }
                } finally {
                }
            }
        }
        f12130a.f276a = context;
        return f12130a;
    }

    private void b(long j) {
        if (this.f277a.isEmpty()) {
            return;
        }
        fz.a(new ag.b() { // from class: com.xiaomi.push.dc.2

            /* renamed from: a, reason: collision with root package name */
            ag.b f12132a;

            @Override // com.xiaomi.push.ag.b
            public void b() {
                b bVar = (b) dc.this.f277a.peek();
                if (bVar == null || !bVar.a()) {
                    return;
                }
                if (dc.this.f277a.remove(bVar)) {
                    this.f12132a = bVar;
                }
                ag.b bVar2 = this.f12132a;
                if (bVar2 != null) {
                    bVar2.b();
                }
            }

            @Override // com.xiaomi.push.ag.b
            /* renamed from: c */
            public void mo348c() {
                ag.b bVar = this.f12132a;
                if (bVar != null) {
                    bVar.mo348c();
                }
            }
        }, j);
    }

    public void a() {
        c();
        a(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b peek = this.f277a.peek();
        if (peek == null || !peek.a()) {
            return;
        }
        b(j);
    }

    public void a(final String str, final String str2, final Date date, final Date date2, final int i, final boolean z) {
        this.f277a.add(new b() { // from class: com.xiaomi.push.dc.1

            /* renamed from: a, reason: collision with other field name */
            File f279a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.xiaomi.push.dc.b, com.xiaomi.push.ag.b
            public void b() {
                try {
                    File file = new File(dc.this.f276a.getFilesDir() + "/.logcache");
                    if (w.m848a(file)) {
                        file.mkdirs();
                        if (file.isDirectory()) {
                            db dbVar = new db();
                            dbVar.a(i);
                            this.f279a = dbVar.a(dc.this.f276a, date, date2, file);
                        }
                    }
                } catch (NullPointerException unused) {
                }
            }

            @Override // com.xiaomi.push.ag.b
            /* renamed from: c */
            public void mo348c() {
                File file = this.f279a;
                if (file != null && file.exists()) {
                    dc.this.f277a.add(dc.this.new c(str, str2, this.f279a, z));
                }
                dc.this.a(0L);
            }
        });
        b(0L);
    }
}
