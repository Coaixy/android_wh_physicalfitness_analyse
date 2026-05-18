package com.tianmu.c.b.b;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.base.BaseAdListener;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.listener.g;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.utils.k0;
import com.tianmu.c.j.l;
import com.tianmu.c.p.r;
import com.tianmu.c.p.s;
import com.tianmu.config.ErrorConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a<T extends BaseAdListener> {
    private Context b;
    private String c;
    private int d;
    protected T e;
    private com.tianmu.c.j.f f;
    protected com.tianmu.c.d.e h;
    private List<com.tianmu.biz.listener.e> k;

    /* renamed from: a, reason: collision with root package name */
    protected Handler f10493a = new Handler(Looper.getMainLooper());
    private long g = 10000;
    protected boolean i = false;
    protected int j = 1;
    private Handler l = new Handler(Looper.getMainLooper());
    private Runnable m = new RunnableC1066a(this);

    /* renamed from: com.tianmu.c.b.b.a$a, reason: collision with other inner class name */
    public class RunnableC1066a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10494a;

        public RunnableC1066a(a aVar) {
            this.f10494a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10494a.f();
            this.f10494a.getListener().onAdFailed(new TianmuError(ErrorConfig.AD_WAIT_INIT_TIMEOUT_ERROR, ErrorConfig.MSG_AD_WAIT_INIT_TIMEOUT_ERROR));
            f0.b("等待初始化完成超时：" + this.f10494a.c);
        }
    }

    public class b extends com.tianmu.biz.listener.e {

        /* renamed from: a, reason: collision with root package name */
        final a f10495a;

        public b(a aVar) {
            this.f10495a = aVar;
        }

        @Override // com.tianmu.biz.listener.c
        public void a() {
            this.f10495a.c();
            this.f10495a.getListener().onAdFailed(r.L().i());
        }

        @Override // com.tianmu.biz.listener.c
        public void onInitFinished() {
            this.f10495a.c();
            this.f10495a.d();
        }
    }

    public class c extends com.tianmu.c.l.g.c {
        final a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, String str, String str2, String str3, Handler handler) {
            super(str, str2, str3, handler);
            this.g = aVar;
        }

        @Override // com.tianmu.c.l.g.c
        public void a(l lVar) {
            a aVar;
            TianmuError tianmuError;
            if (lVar == null || lVar.c() == null || lVar.c().size() == 0) {
                aVar = this.g;
                tianmuError = new TianmuError(ErrorConfig.AD_FAILED_AD_IS_EMPTY, "返回的广告数据为空");
            } else if (lVar.a()) {
                this.g.initAdInfo(lVar);
                return;
            } else {
                aVar = this.g;
                tianmuError = new TianmuError(ErrorConfig.AD_RESULT_AD_ID_LIST_FAILED, ErrorConfig.MSG_AD_RESULT_AD_ID_LIST_FAILED);
            }
            aVar.onAdFailed(tianmuError);
        }

        @Override // com.tianmu.c.l.g.c
        public void b(int i, String str) {
            this.g.onAdFailed(new TianmuError(i, str));
        }
    }

    public class d implements com.tianmu.c.h.e.a {

        /* renamed from: a, reason: collision with root package name */
        final a f10496a;

        /* renamed from: com.tianmu.c.b.b.a$d$a, reason: collision with other inner class name */
        public class C1067a implements com.tianmu.c.h.e.a {
            public C1067a(d dVar) {
            }

            @Override // com.tianmu.c.h.e.a
            public void a() {
            }
        }

        public d(a aVar) {
            this.f10496a = aVar;
        }

        @Override // com.tianmu.c.h.e.a
        public void a() {
            com.tianmu.c.p.a.d().b(this.f10496a.getPosId(), this.f10496a.getAdPosId().m(), new C1067a(this));
        }
    }

    public a(Context context) {
        this.b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        TianmuError tianmuError;
        if (this.h == null) {
            this.h = a();
        }
        if (r.L().z()) {
            tianmuError = new TianmuError(ErrorConfig.AD_FAILED_INIT_REQUEST_IS_FAILED_NEED_PREVENT, ErrorConfig.MSG_AD_FAILED_INIT_REQUEST_IS_FAILED_NEED_PREVENT + r.L().i());
        } else if (TextUtils.isEmpty(this.c)) {
            tianmuError = new TianmuError(ErrorConfig.AD_FAILED_POS_ID_IS_EMPTY, ErrorConfig.MSG_AD_FAILED_POS_ID_IS_EMPTY);
        } else if (!r.L().o()) {
            tianmuError = new TianmuError(ErrorConfig.AD_FAILED_INIT_DATA_IS_EMPTY, ErrorConfig.MSG_AD_FAILED_INIT_DATA_IS_EMPTY);
        } else if (b(r.L().k())) {
            tianmuError = new TianmuError(ErrorConfig.AD_FAILED_PACKAGE_NAME_MISMATCH, ErrorConfig.MSG_AD_FAILED_PACKAGE_NAME_MISMATCH);
        } else {
            com.tianmu.c.j.f a2 = r.L().a(this.c);
            if (a2 == null) {
                tianmuError = new TianmuError(ErrorConfig.AD_FAILED_AD_FAILED_PLATFORM_POS_IDS_EMPTY, ErrorConfig.MSG_AD_FAILED_AD_FAILED_PLATFORM_POS_IDS_EMPTY);
            } else {
                setAdPosId(a2);
                String adType = getAdType();
                int renderType = getRenderType();
                String b2 = a2.b();
                int h = a2.h();
                if (adType != null && adType.equals(b2)) {
                    if (!AdType.TYPE_FLOW.equals(adType) || renderType == h) {
                        startLoopLoadAd();
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(2, "自渲染");
                    hashMap.put(1, "模版");
                    onAdFailed(new TianmuError(ErrorConfig.AD_FAILED_POS_ID_RENDER_MISMATCH, "该PosId对应的广告渲染类型不匹配, 当前PosId应是" + ((String) hashMap.get(Integer.valueOf(renderType))) + "广告的PosId"));
                    return;
                }
                tianmuError = new TianmuError(ErrorConfig.AD_FAILED_POS_ID_MISMATCH, "该PosId对应的广告类型不匹配, 当前PosId应是 " + b2 + " 广告的PosId");
            }
        }
        onAdFailed(tianmuError);
    }

    private boolean e() {
        return this.j == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        r.L().a(this.k);
        this.k = null;
    }

    private void g() {
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            eVar.q();
            this.h = null;
        }
        c();
    }

    private void h() {
        a(false);
    }

    private void i() {
        if (this.l == null || this.m == null || com.tianmu.biz.utils.d.b(this)) {
            return;
        }
        this.l.postDelayed(this.m, 5000L);
    }

    public abstract com.tianmu.c.d.e a();

    public void a(int i) {
        if (i > 3) {
            i = 3;
        }
        this.d = i;
    }

    public void c() {
        Runnable runnable;
        Handler handler = this.l;
        if (handler == null || (runnable = this.m) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.m = null;
    }

    public com.tianmu.c.j.f getAdPosId() {
        return this.f;
    }

    public abstract String getAdType();

    public Context getContext() {
        return this.b;
    }

    public int getCount() {
        return this.d;
    }

    public T getListener() {
        return this.e;
    }

    public String getPosId() {
        return this.c;
    }

    public abstract int getRenderType();

    public final long getTimeout() {
        return this.g;
    }

    public abstract void initAdInfo(l lVar);

    public boolean isReleased() {
        return false;
    }

    public void loadAd(String str, int i) {
        T listener;
        TianmuError tianmuError;
        if (k0.e()) {
            if (!com.tianmu.biz.utils.d.b(this)) {
                a(str);
                a(i);
                if (r.L().w()) {
                    d();
                    return;
                }
                if (!r.L().v()) {
                    f0.a("waiting tianmu init complete...");
                    i();
                    b bVar = new b(this);
                    if (this.k == null) {
                        this.k = new ArrayList();
                    }
                    this.k.add(bVar);
                    r.L().a(bVar);
                    return;
                }
                listener = getListener();
                tianmuError = r.L().i();
            } else {
                if (getListener() == null) {
                    return;
                }
                listener = getListener();
                tianmuError = new TianmuError(ErrorConfig.AD_FAILED_SUYI_AD_IS_RELEASED, ErrorConfig.MSG_AD_FAILED_SUYI_AD_IS_RELEASED);
            }
        } else {
            if (!com.tianmu.biz.utils.d.a(this)) {
                return;
            }
            listener = getListener();
            tianmuError = new TianmuError(-2000, ErrorConfig.MSG_AD_FAILED_MUST_LOAD_AD_IN_MAIN_THREAD);
        }
        listener.onAdFailed(tianmuError);
    }

    public void materialClick(com.tianmu.c.b.b.b bVar) {
        if (bVar == null || !bVar.d()) {
            return;
        }
        bVar.reportMultiExpose();
    }

    public void materialSkip(com.tianmu.c.b.b.b bVar) {
        if (bVar == null || !bVar.d()) {
            return;
        }
        bVar.reportMultiExpose();
    }

    public void onAdClick(View view, com.tianmu.c.b.b.b bVar, int i) {
        if (bVar != null && bVar.getAdData() != null && bVar.getAdData().M() != null) {
            if (i == -1) {
                bVar.getAdData().j(1);
            }
            bVar.getAdData().M().a(view, bVar.getAdData(), i, e());
        }
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            if (!eVar.a((com.tianmu.c.d.e) bVar)) {
                this.h.onAdExpose(bVar);
            }
            materialClick(bVar);
            this.h.onAdClick(bVar);
        }
    }

    public void onAdClose(com.tianmu.c.b.b.b bVar) {
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            eVar.onAdClose(bVar);
        }
    }

    public void onAdExpose(com.tianmu.c.b.b.b bVar, View view) {
        if (bVar != null && bVar.getAdData() != null && view != null) {
            bVar.getAdData().a(view.getWidth(), view.getHeight());
        }
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            eVar.onAdExpose(bVar);
        }
        if (bVar != null) {
            if (bVar.d()) {
                bVar.reportMultiExpose();
            } else {
                if (bVar.getAdData() == null || bVar.getAdData().M() == null) {
                    return;
                }
                bVar.getAdData().M().a(bVar.getAdData());
            }
        }
    }

    public void onAdFailed(TianmuError tianmuError) {
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            eVar.onAdFailed(tianmuError);
        }
    }

    public void onAdSlide(View view, com.tianmu.c.b.b.b bVar) {
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            if (!eVar.a((com.tianmu.c.d.e) bVar)) {
                this.h.onAdExpose(bVar);
            }
            this.h.onAdClick(bVar);
        }
        if (bVar == null || bVar.getAdData() == null || bVar.getAdData().M() == null) {
            return;
        }
        bVar.getAdData().M().a(view, bVar.getAdData(), e());
    }

    public void release() {
        f0.a(getAdType() + " ad release adPositionId : " + getPosId());
        f();
        g();
    }

    public void requestAdInfo() {
        if (!s.i().e()) {
            h();
        } else {
            s.i().b((g) null);
            onAdFailed(new TianmuError(ErrorConfig.LOCAL_KEYS_EXPIRE_AD_EMPTY_ERROR, "返回的广告数据为空"));
        }
    }

    public boolean sensorDisable() {
        return this.i;
    }

    public void setAdPosId(com.tianmu.c.j.f fVar) {
        this.f = fVar;
    }

    public void setContext(Context context) {
        this.b = context;
    }

    public void setListener(T t) {
        this.e = t;
    }

    public final void setTimeout(long j) {
        this.g = Math.max(3000L, j);
    }

    public abstract void startLoopLoadAd();

    public void b() {
        if (getAdPosId() == null) {
            return;
        }
        com.tianmu.c.p.a.d().a(getPosId(), getAdPosId().m(), new d(this));
    }

    public void onAdClick(View view, com.tianmu.c.b.b.b bVar, int i, Map<Object, Object> map) {
        if (bVar != null && bVar.getAdData() != null && bVar.getAdData().M() != null) {
            if (i == -1) {
                bVar.getAdData().j(1);
            }
            bVar.getAdData().M().a(view, bVar.getAdData(), i, map, e());
        }
        com.tianmu.c.d.e eVar = this.h;
        if (eVar != null) {
            if (!eVar.a((com.tianmu.c.d.e) bVar)) {
                this.h.onAdExpose(bVar);
            }
            materialClick(bVar);
            this.h.onAdClick(bVar);
        }
    }

    private boolean b(String str) {
        if (str == null) {
            return true;
        }
        return true ^ str.equals(k0.c(TianmuSDK.getInstance().getContext()));
    }

    public void a(String str) {
        this.c = str;
    }

    public void a(boolean z) {
        String a2 = f1.a(32);
        com.tianmu.c.c.a.a(getPosId(), getAdType(), a2, new c(this, getPosId(), getAdType(), a2, this.f10493a), z);
    }
}
