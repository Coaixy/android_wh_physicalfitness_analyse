package com.tianmu.c.p;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tianmu.http.listener.SimpleHttpListener;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n {
    private static n c;

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.biz.web.c f10761a;
    private Handler b = new Handler(Looper.getMainLooper());

    public class a extends SimpleHttpListener {

        /* renamed from: a, reason: collision with root package name */
        final n f10762a;

        public a(n nVar) {
            this.f10762a = nVar;
        }

        @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
        public void onRequestFailed(int i, String str, String str2) {
            if (i != -2001 || TextUtils.isEmpty(str2) || this.f10762a.f10761a == null) {
                return;
            }
            this.f10762a.f10761a.a(str2, null, null);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final List f10763a;

        public b(n nVar, List list) {
            this.f10763a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.b().a(this.f10763a, null, true);
        }
    }

    private n() {
        com.tianmu.c.l.d.d().a(f.c().b());
        this.f10761a = com.tianmu.c.l.d.d().a();
    }

    public static n b() {
        if (c == null) {
            synchronized (n.class) {
                try {
                    if (c == null) {
                        c = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public com.tianmu.biz.web.c a() {
        return this.f10761a;
    }

    public void a(String str, boolean z) {
        if (this.f10761a == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z && str.contains("{play_time}")) {
            return;
        }
        this.f10761a.a(str, null, new a(this));
    }

    public void a(List<String> list) {
        if (this.b == null || list == null || list.size() == 0) {
            return;
        }
        this.b.postDelayed(new b(this, list), 1000L);
    }

    public void a(List<String> list, HashMap<String, String> hashMap, boolean z) {
        if (list == null || list.size() == 0 || this.f10761a == null) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            try {
                String str = list.get(i);
                if (str != null) {
                    String replace = str.replace("[", "%5b").replace("]", "%5d").replace(PPSLabelView.Code, "");
                    if (hashMap != null) {
                        for (String str2 : hashMap.keySet()) {
                            if (replace.contains(str2)) {
                                replace = replace.replace(str2, hashMap.get(str2));
                            }
                        }
                    }
                    a(replace, z);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }
}
