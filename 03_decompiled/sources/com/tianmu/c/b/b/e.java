package com.tianmu.c.b.b;

import android.view.View;
import com.tianmu.ad.model.ITianmuNativeVideoAd;
import com.tianmu.c.b.b.a;
import com.tianmu.c.b.b.b;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class e<T extends com.tianmu.c.b.b.a, E extends b> extends com.tianmu.biz.widget.q.a implements com.tianmu.c.k.b, com.tianmu.c.b.c.a {
    protected T m;
    protected E n;
    public com.tianmu.listener.b o;

    public class a extends com.tianmu.listener.b {

        /* renamed from: a, reason: collision with root package name */
        final e f10501a;

        public a(e eVar) {
            this.f10501a = eVar;
        }

        @Override // com.tianmu.listener.b
        public void onError() {
            super.onError();
            E e = this.f10501a.n;
            if (e != null) {
                e.a(ErrorConfig.AD_GIVE_POLISH_IMAGE_ERROR, ErrorConfig.MSG_AD_GIVE_POLISH_IMAGE_ERROR);
            }
        }

        @Override // com.tianmu.listener.b
        public void onSuccess() {
            super.onSuccess();
            E e = this.f10501a.n;
            if (e != null && e.getAdInfoStatus() != null) {
                this.f10501a.n.getAdInfoStatus().c(true);
            }
            this.f10501a.e();
        }
    }

    public e(T t) {
        super(t.getContext());
        this.o = new a(this);
        this.m = t;
    }

    public void c() {
    }

    public boolean d() {
        E e = this.n;
        if (e != null) {
            return e.isExpose(e.getUseKey());
        }
        return false;
    }

    public void e() {
        E e = this.n;
        if (e != null && e.getAdInfoStatus() != null) {
            this.n.getAdInfoStatus().c(true);
        }
        T t = this.m;
        if (t == null || t.getListener() == null || this.n == null || !d() || getClickView() == null) {
            return;
        }
        this.m.onAdExpose(getAdInfo(), this);
    }

    public void f() {
    }

    public abstract void g();

    public T getAd() {
        return this.m;
    }

    public E getAdInfo() {
        return this.n;
    }

    public abstract View getClickView();

    @Override // com.tianmu.c.b.c.a
    public void onVideoCoverLoadError() {
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoCoverLoadSuccess() {
        E e = this.n;
        if (e != null && e.getAdInfoStatus() != null) {
            this.n.getAdInfoStatus().c(true);
        }
        e();
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoError(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        E e = this.n;
        if (e != null && e.b() != null) {
            this.n.b().onVideoError(iTianmuNativeVideoAd);
        }
        E e2 = this.n;
        if (e2 == null || e2.c() == null) {
            return;
        }
        this.n.c().onVideoError(iTianmuNativeVideoAd);
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoFinish(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        E e = this.n;
        if (e != null && e.b() != null) {
            this.n.b().onVideoFinish(iTianmuNativeVideoAd);
        }
        E e2 = this.n;
        if (e2 == null || e2.c() == null) {
            return;
        }
        this.n.c().onVideoFinish(iTianmuNativeVideoAd);
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoPause(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        E e = this.n;
        if (e != null && e.b() != null) {
            this.n.b().onVideoPause(iTianmuNativeVideoAd);
        }
        E e2 = this.n;
        if (e2 == null || e2.c() == null) {
            return;
        }
        this.n.c().onVideoPause(iTianmuNativeVideoAd);
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoStart(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        E e = this.n;
        if (e != null && e.getAdInfoStatus() != null) {
            this.n.getAdInfoStatus().d(true);
        }
        e();
        E e2 = this.n;
        if (e2 != null && e2.b() != null) {
            this.n.b().onVideoStart(iTianmuNativeVideoAd);
        }
        E e3 = this.n;
        if (e3 == null || e3.c() == null) {
            return;
        }
        this.n.c().onVideoStart(iTianmuNativeVideoAd);
    }

    @Override // com.tianmu.c.k.b
    public void onViewExpose() {
        E e = this.n;
        if (e != null && e.getAdInfoStatus() != null) {
            this.n.getAdInfoStatus().e(true);
        }
        e();
    }

    public void setAdInfo(E e) {
        this.n = e;
        if (e == null || e.getAdData() == null) {
            return;
        }
        this.n.getAdData().readyTouch(this);
        if (this.n.getAdData().isVideo() && (e.getAdData() instanceof ITianmuNativeVideoAd)) {
            ((ITianmuNativeVideoAd) e.getAdData()).registerVideoListener(this);
        }
    }
}
