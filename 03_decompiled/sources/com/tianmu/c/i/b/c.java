package com.tianmu.c.i.b;

import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tianmu.biz.utils.y0;
import com.tianmu.c.j.k;
import com.tianmu.http.listener.SimpleHttpListener;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.biz.web.c f10651a = com.tianmu.c.l.d.d().a();
    private String b;
    private List<String> c;
    private List<String> d;
    private List<String> e;
    private List<String> f;
    private k g;

    public class a extends SimpleHttpListener {

        /* renamed from: a, reason: collision with root package name */
        final c f10652a;

        public a(c cVar) {
            this.f10652a = cVar;
        }

        @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
        public void onRequestFailed(int i, String str, String str2) {
            if (i != -2001 || TextUtils.isEmpty(str2) || this.f10652a.f10651a == null) {
                return;
            }
            this.f10652a.f10651a.a(str2, null, null);
        }
    }

    public c(String str) {
        try {
            com.tianmu.c.i.a.b b = com.tianmu.c.i.d.a.b().b(str);
            if (b != null) {
                this.b = b.a();
                b.d();
                this.c = b.f();
                this.d = b.c();
                this.f = b.e();
                this.e = b.g();
                this.g = b.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b() {
        try {
            List<String> list = this.f;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.f.size(); i++) {
                a(this.f.get(i));
            }
            this.f.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c() {
        try {
            List<String> list = this.e;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.e.size(); i++) {
                a(this.e.get(i));
            }
            this.e.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d() {
        List<String> list = this.d;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.d.size(); i++) {
            try {
                a(this.d.get(i));
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.d.clear();
    }

    public void e() {
        try {
            List<String> list = this.c;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.c.size(); i++) {
                a(this.c.get(i));
            }
            this.c.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a() {
        com.tianmu.biz.web.c cVar = this.f10651a;
        if (cVar != null) {
            cVar.a();
            this.f10651a = null;
        }
    }

    private void a(String str) {
        if (str == null || this.f10651a == null) {
            return;
        }
        String str2 = this.b;
        if (str2 != null) {
            str = str.replace("__CLICK_ID__", str2);
        }
        this.f10651a.a(y0.a(str, this.g).replace(PPSLabelView.Code, ""), null, new a(this));
    }
}
