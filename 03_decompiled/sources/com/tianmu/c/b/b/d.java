package com.tianmu.c.b.b;

import android.content.Context;
import android.os.Handler;
import com.tianmu.ad.base.BaseAdListener;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.bean.VideoAutoPlayType;
import com.tianmu.c.b.b.b;
import com.tianmu.c.d.b;
import com.tianmu.c.j.l;
import com.tianmu.config.ErrorConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class d<T extends BaseAdListener, E extends b, F extends com.tianmu.c.d.b> extends com.tianmu.c.b.b.a<T> {
    protected int n;
    protected boolean o;
    protected List<E> p;
    protected List<E> q;
    protected com.tianmu.c.j.f r;
    protected F s;
    protected int t;
    protected int u;
    protected boolean v;
    protected Runnable w;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final d f10500a;

        public a(d dVar) {
            this.f10500a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10500a.e();
        }
    }

    public d(Context context) {
        super(context);
        this.n = VideoAutoPlayType.AUTO_PLAY;
        this.o = true;
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.w = new a(this);
    }

    private void g() {
        synchronized (this) {
            this.u++;
        }
    }

    private void h() {
        synchronized (this) {
            this.t++;
        }
    }

    private void i() {
        Runnable runnable;
        Handler handler = this.f10493a;
        if (handler == null || (runnable = this.w) == null) {
            return;
        }
        handler.postDelayed(runnable, getTimeout() - 100);
    }

    public abstract void a(l lVar);

    @Override // com.tianmu.c.b.b.a
    public void c() {
        Runnable runnable;
        Handler handler = this.f10493a;
        if (handler == null || (runnable = this.w) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    public boolean d() {
        boolean z;
        synchronized (this) {
            if (this.s != null) {
                z = this.t + this.u >= getCount();
            }
        }
        return z;
    }

    public void e() {
        synchronized (this) {
            try {
                c();
                List<E> list = this.p;
                if (list == null || list.size() <= 0) {
                    onAdFailed(new TianmuError(ErrorConfig.AD_FAILED_AD_IS_EMPTY, "返回的广告数据为空"));
                } else {
                    this.v = false;
                    List<E> list2 = this.q;
                    if (list2 != null) {
                        list2.addAll(this.p);
                    }
                    F f = this.s;
                    if (f != null) {
                        f.onAdReceive(this.p);
                    }
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        i();
        this.t = 0;
        this.u = 0;
        this.v = true;
        this.p = new ArrayList();
    }

    @Override // com.tianmu.c.b.b.a
    public void initAdInfo(l lVar) {
        h();
        a(lVar);
        if (d()) {
            e();
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdFailed(TianmuError tianmuError) {
        synchronized (this) {
            try {
                g();
                if (this.s != null && this.t + this.u >= getCount()) {
                    this.v = false;
                    c();
                    if (this.u == getCount()) {
                        super.onAdFailed(tianmuError);
                    } else {
                        List<E> list = this.p;
                        if (list != null && list.size() > 0) {
                            e();
                        }
                    }
                    b();
                }
            } finally {
            }
        }
    }

    public void onDestroy() {
        Handler handler = this.f10493a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10493a = null;
        }
        List<E> list = this.q;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.q.size(); i++) {
                E e = this.q.get(i);
                if (e != null) {
                    e.release();
                }
            }
            this.q.clear();
            this.q = null;
        }
        List<E> list2 = this.p;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.p.clear();
        this.p = null;
    }

    public void pause() {
        if (this.q != null) {
            for (int i = 0; i < this.q.size(); i++) {
                this.q.get(i).pause();
            }
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void release() {
        super.release();
        c();
        onDestroy();
    }

    @Override // com.tianmu.c.b.b.a
    public void requestAdInfo() {
        if (this.v) {
            onAdFailed(new TianmuError(ErrorConfig.AD_REQUEST_REPEAT_ERROR, ErrorConfig.MSG_AD_REQUEST_REPEAT_ERROR));
            return;
        }
        f();
        for (int i = 0; i < getCount(); i++) {
            super.requestAdInfo();
        }
    }

    public void resume() {
        if (this.q != null) {
            for (int i = 0; i < this.q.size(); i++) {
                this.q.get(i).resume();
            }
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void startLoopLoadAd() {
        F f = this.s;
        if (f != null) {
            f.a(this.r, getCount());
        }
    }
}
