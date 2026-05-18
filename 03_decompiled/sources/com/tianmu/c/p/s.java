package com.tianmu.c.p;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.ExoPlayer;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.utils.f1;
import com.tianmu.config.ErrorConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s {
    private static s e;

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.j.o f10774a;
    private boolean b;
    private int c;
    private List<com.tianmu.biz.listener.g> d = new ArrayList();

    public class a extends com.tianmu.c.l.g.e {
        final long b;
        final s c;

        /* renamed from: com.tianmu.c.p.s$a$a, reason: collision with other inner class name */
        public class RunnableC1099a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final a f10775a;

            public RunnableC1099a(a aVar) {
                this.f10775a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = this.f10775a;
                aVar.c.b(aVar.b);
            }
        }

        public a(s sVar, long j) {
            this.c = sVar;
            this.b = j;
        }

        @Override // com.tianmu.c.l.g.e
        public void a(TianmuError tianmuError) {
            s.c(this.c);
            if (this.c.c != 1) {
                this.c.a(tianmuError);
                return;
            }
            long j = this.b;
            if (j == 0) {
                this.c.b(j);
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1099a(this), this.b);
            }
        }

        @Override // com.tianmu.c.l.g.e
        public void a(JSONObject jSONObject) {
            s sVar;
            TianmuError tianmuError;
            this.c.g();
            if (jSONObject == null) {
                sVar = this.c;
                tianmuError = new TianmuError(ErrorConfig.KEYS_IS_NULL_ERROR2, ErrorConfig.MSG_KEYS_IS_NULL_ERROR);
            } else {
                s sVar2 = this.c;
                sVar2.f10774a = sVar2.a(jSONObject);
                if (this.c.f10774a == null) {
                    sVar = this.c;
                    tianmuError = new TianmuError(ErrorConfig.KEYS_PARSE_ERROR, ErrorConfig.MSG_KEYS_PARSE_ERROR);
                } else {
                    com.tianmu.biz.utils.p.a(jSONObject, f1.a());
                    sVar = this.c;
                    tianmuError = null;
                }
            }
            sVar.a(tianmuError);
        }
    }

    public static /* synthetic */ int c(s sVar) {
        int i = sVar.c;
        sVar.c = i + 1;
        return i;
    }

    public static s i() {
        if (e == null) {
            synchronized (s.class) {
                try {
                    if (e == null) {
                        e = new s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public String d() {
        com.tianmu.c.j.o oVar = this.f10774a;
        return oVar != null ? oVar.d() : "";
    }

    public boolean e() {
        return this.f10774a == null || o.h().c() / 1000 > this.f10774a.a() + this.f10774a.b();
    }

    public void f() {
        try {
            JSONObject b = com.tianmu.biz.utils.p.b();
            if (b != null) {
                this.f10774a = a(b);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void g() {
        this.c = 0;
    }

    public boolean h() {
        return this.f10774a == null || o.h().c() / 1000 > this.f10774a.a() + 86400;
    }

    public String b() {
        com.tianmu.c.j.o oVar = this.f10774a;
        return oVar != null ? oVar.c() : "";
    }

    public void c() {
        if (h()) {
            b((com.tianmu.biz.listener.g) null);
        }
    }

    public void b(long j) {
        com.tianmu.c.c.b.a(new a(this, j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.tianmu.c.j.o a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new com.tianmu.c.j.o(jSONObject.getString("id"), jSONObject.getString("publicKey"), jSONObject.getLong("expireSeconds"), jSONObject.getLong("createTime"));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void b(com.tianmu.biz.listener.g gVar) {
        List<com.tianmu.biz.listener.g> list = this.d;
        if (list != null && gVar != null) {
            list.add(gVar);
        }
        a(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public void a() {
        this.f10774a = null;
        com.tianmu.biz.utils.p.a();
    }

    public void a(long j) {
        if (this.b) {
            return;
        }
        this.b = true;
        b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TianmuError tianmuError) {
        int i = 0;
        this.b = false;
        if (this.d != null) {
            if (tianmuError == null) {
                while (i < this.d.size()) {
                    com.tianmu.biz.listener.g gVar = this.d.get(i);
                    if (gVar != null) {
                        gVar.b();
                    }
                    i++;
                }
            } else {
                while (i < this.d.size()) {
                    com.tianmu.biz.listener.g gVar2 = this.d.get(i);
                    if (gVar2 != null) {
                        gVar2.a(tianmuError.getCode(), tianmuError.getError());
                    }
                    i++;
                }
            }
            this.d.clear();
        }
    }

    public void a(com.tianmu.biz.listener.g gVar) {
        if (!i().e()) {
            if (gVar != null) {
                gVar.b();
            }
        } else {
            List<com.tianmu.biz.listener.g> list = this.d;
            if (list != null && gVar != null) {
                list.add(gVar);
            }
            a(0L);
        }
    }
}
