package com.tianmu.biz.bean;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.model.IAzListener;
import com.tianmu.ad.model.IInteractionListener;
import com.tianmu.biz.listener.IAzCallbacks;
import com.tianmu.biz.listener.IAzViewLifecycleCallbacks;
import com.tianmu.biz.utils.f0;
import com.tianmu.c.j.c;
import com.tianmu.c.p.a;
import com.tianmu.c.p.q;
import com.tianmu.c.p.v;
import com.tianmu.listener.b;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdOptBean {

    /* renamed from: a, reason: collision with root package name */
    private int f10363a;
    private int b;
    private IAzCallbacks c;
    private IAzViewLifecycleCallbacks d;
    private c e;
    private Map<String, Integer> f;
    private Map<String, Integer> g;
    private boolean h;
    private String i;
    private String j;
    private int k;
    private boolean l;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0154 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AdOptBean(java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, com.tianmu.c.j.l r15) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.biz.bean.AdOptBean.<init>(java.lang.String, java.lang.String, java.lang.String, int, com.tianmu.c.j.l):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.e == null) {
            return;
        }
        f0.e("az素材预加载");
        TianmuSDK.getInstance().getImageLoader().preloadImage(this.e.getImageUrl(), new b(this) { // from class: com.tianmu.biz.bean.AdOptBean.3

            /* renamed from: a, reason: collision with root package name */
            final AdOptBean f10366a;

            {
                this.f10366a = this;
            }

            @Override // com.tianmu.listener.b
            public void onSuccess() {
                f0.e("az素材预加载成功");
                this.f10366a.d();
                if (this.f10366a.d != null) {
                    if (this.f10366a.h) {
                        this.f10366a.d.onImmediately();
                    } else {
                        this.f10366a.d.onRefreshed();
                    }
                }
            }
        });
    }

    private void b() {
        c cVar;
        if (this.f == null || this.g == null || (cVar = this.e) == null) {
            return;
        }
        if ("FORCE".equals(cVar.R())) {
            this.d = v.a().a(this.i, this.e.E(), this.j, this.k, this.e.h0(), this.e.K(), this.e.R(), this.e.S(), this.f, this.g, new IInteractionListener(this) { // from class: com.tianmu.biz.bean.AdOptBean.2

                /* renamed from: a, reason: collision with root package name */
                final AdOptBean f10365a;

                {
                    this.f10365a = this;
                }

                @Override // com.tianmu.ad.model.IInteractionListener
                public void onInteract(int i, Map<Object, Object> map) {
                    this.f10365a.a(i, map);
                }
            });
        } else {
            f0.e("当前非强拉，不初始化az优化点击功能");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        String str;
        if (this.l) {
            return;
        }
        this.l = true;
        if (this.e != null) {
            a.d().a(this.e.e());
            this.e.a(true);
            this.e.a(this.f10363a, this.b);
            if (!TextUtils.isEmpty(this.e.V())) {
                int o = this.e.o();
                this.e.d(o);
                c cVar = this.e;
                cVar.a(o, "", String.valueOf(cVar.m()), this.e.l());
                f0.e("az上报竞赢");
            }
            f0.e("az上报展示");
            this.e.M().a(this.e);
            if (TextUtils.isEmpty(this.e.getDeepLinkUrl())) {
                str = "deeplink url is null";
            } else {
                str = "deeplink url : " + this.e.getDeepLinkUrl();
            }
            f0.e(str);
        }
    }

    public void dOpt() {
        IAzCallbacks iAzCallbacks = this.c;
        if (iAzCallbacks != null) {
            iAzCallbacks.onRefreshed();
        }
    }

    public void iDOpt() {
        this.h = true;
        IAzCallbacks iAzCallbacks = this.c;
        if (iAzCallbacks != null) {
            iAzCallbacks.onImmediately();
        }
    }

    public void pOpt() {
        IAzCallbacks iAzCallbacks = this.c;
        if (iAzCallbacks != null) {
            iAzCallbacks.onPaused();
        }
        IAzViewLifecycleCallbacks iAzViewLifecycleCallbacks = this.d;
        if (iAzViewLifecycleCallbacks != null) {
            iAzViewLifecycleCallbacks.onPaused();
        }
    }

    public void release() {
        IAzCallbacks iAzCallbacks = this.c;
        if (iAzCallbacks != null) {
            iAzCallbacks.release();
        }
        IAzViewLifecycleCallbacks iAzViewLifecycleCallbacks = this.d;
        if (iAzViewLifecycleCallbacks != null) {
            iAzViewLifecycleCallbacks.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Map<Object, Object> map) {
        c cVar = this.e;
        if (cVar == null) {
            return;
        }
        cVar.j(2);
        f0.e("clickType : " + i);
        f0.e(" downX : " + map.get(1) + "  downY : " + map.get(3));
        f0.e("   upX : " + map.get(5) + "    upY : " + map.get(7));
        f0.e("downSX : " + map.get(2) + " downSY : " + map.get(4));
        f0.e("  upSX : " + map.get(6) + "   upSY : " + map.get(8));
        this.e.M().a(this.e, true, i, map, false);
        if (TextUtils.isEmpty(this.e.getDeepLinkUrl())) {
            return;
        }
        this.e.k0();
        f0.e("deeplink try report");
        this.e.j0();
        f0.e("deeplink jump report");
        f0.e(q.b().a(TianmuSDK.getInstance().getContext(), this.e.getDeepLinkUrl()) ? "deeplink jump success" : "deeplink jump failed");
    }

    private void c() {
        if (this.e == null) {
            return;
        }
        this.c = v.a().a(this.i, this.e.E(), this.j, this.k, new IAzListener(this) { // from class: com.tianmu.biz.bean.AdOptBean.1

            /* renamed from: a, reason: collision with root package name */
            final AdOptBean f10364a;

            {
                this.f10364a = this;
            }

            @Override // com.tianmu.ad.model.IAzListener
            public void onInteract(Map<Object, Object> map) {
                this.f10364a.a();
            }
        });
    }
}
