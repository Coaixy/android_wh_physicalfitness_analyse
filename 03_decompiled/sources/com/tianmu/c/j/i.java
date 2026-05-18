package com.tianmu.c.j;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tianmu.ad.model.ITianmuNativeVideoAd;
import com.tianmu.c.p.w;
import java.io.File;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i extends c implements ITianmuNativeVideoAd, com.tianmu.d.a.b {
    private com.tianmu.c.b.c.a Y;
    private boolean Z;
    private Integer a0;
    private boolean b0 = true;
    private com.tianmu.biz.widget.i c0;

    public class a extends com.tianmu.biz.widget.i {
        final i l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar, Context context, String str, String str2, com.tianmu.c.r.a.e.a aVar, int i, int i2, com.tianmu.c.b.c.a aVar2, ViewGroup.LayoutParams layoutParams, Integer num, boolean z) {
            super(context, str, str2, aVar, i, i2, aVar2, layoutParams, num, z);
            this.l = iVar;
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoCompletion(int i) {
            super.onVideoCompletion(i);
            i iVar = this.l;
            com.tianmu.c.q.b bVar = iVar.k;
            if (bVar != null && (bVar instanceof com.tianmu.c.q.d)) {
                ((com.tianmu.c.q.d) bVar).b(iVar.q0(), i);
            }
            if (this.l.Y != null) {
                this.l.Y.onVideoFinish(this.l);
            }
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoError() {
            super.onVideoError();
            i iVar = this.l;
            com.tianmu.c.q.b bVar = iVar.k;
            if (bVar != null && (bVar instanceof com.tianmu.c.q.d)) {
                ((com.tianmu.c.q.d) bVar).c(iVar.w0());
            }
            if (this.l.Y != null) {
                this.l.Y.onVideoError(this.l);
            }
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoPause(int i) {
            i iVar = this.l;
            com.tianmu.c.q.b bVar = iVar.k;
            if (bVar != null && (bVar instanceof com.tianmu.c.q.d)) {
                ((com.tianmu.c.q.d) bVar).b(iVar.v0());
            }
            if (this.l.Y != null) {
                this.l.Y.onVideoPause(this.l);
            }
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoPosition(int i, int i2) {
            i iVar;
            com.tianmu.c.q.b bVar;
            super.onVideoPosition(i, i2);
            if (i <= 0 || i2 <= 0 || (bVar = (iVar = this.l).k) == null || !(bVar instanceof com.tianmu.c.q.d)) {
                return;
            }
            float f = i / i2;
            if (f >= 0.75f) {
                ((com.tianmu.c.q.d) bVar).f(iVar.C0(), i);
            } else if (f >= 0.5f) {
                ((com.tianmu.c.q.d) bVar).c(iVar.r0(), i);
            } else if (f >= 0.25f) {
                ((com.tianmu.c.q.d) bVar).e(iVar.x0(), i);
            }
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoPrepared(long j) {
            super.onVideoPrepared(j);
            i iVar = this.l;
            com.tianmu.c.q.b bVar = iVar.k;
            if (bVar == null || !(bVar instanceof com.tianmu.c.q.d)) {
                return;
            }
            ((com.tianmu.c.q.d) bVar).a(iVar.t0());
            i iVar2 = this.l;
            ((com.tianmu.c.q.d) iVar2.k).f(iVar2.B0());
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoReplay() {
            i iVar = this.l;
            com.tianmu.c.q.b bVar = iVar.k;
            if (bVar == null || !(bVar instanceof com.tianmu.c.q.d)) {
                return;
            }
            ((com.tianmu.c.q.d) bVar).d(iVar.y0());
        }

        @Override // com.tianmu.biz.widget.i, com.tianmu.biz.widget.AdVideoView.a
        public void onVideoStart() {
            super.onVideoStart();
            if (this.l.Y != null) {
                this.l.Y.onVideoStart(this.l);
            }
        }
    }

    private void H0() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null && (bVar instanceof com.tianmu.c.q.d)) {
            ((com.tianmu.c.q.d) bVar).a(t0());
        }
        if (com.tianmu.c.p.p.a().b(E()) != null) {
            com.tianmu.c.p.p.a().b(E()).onVideoCache();
        }
    }

    public List<String> A0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.u();
        }
        return null;
    }

    public List<String> B0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.v();
        }
        return null;
    }

    public List<String> C0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.w();
        }
        return null;
    }

    public List<String> D0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.x();
        }
        return null;
    }

    public int E0() {
        return this.H;
    }

    public void F0() {
        com.tianmu.biz.widget.i iVar = this.c0;
        if (iVar != null) {
            iVar.c();
        }
    }

    public void G0() {
        com.tianmu.biz.widget.i iVar = this.c0;
        if (iVar != null) {
            iVar.e();
        }
    }

    @Override // com.tianmu.c.j.c
    public com.tianmu.c.q.b W() {
        return new com.tianmu.c.q.d();
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public void checkPlayVideo(boolean z) {
        com.tianmu.biz.widget.i iVar = this.c0;
        if (iVar != null) {
            iVar.a(z);
        }
    }

    @Override // com.tianmu.c.j.c, com.tianmu.ad.model.INativeAd
    public void destroy() {
        com.tianmu.biz.widget.i iVar = this.c0;
        if (iVar != null) {
            ViewGroup viewGroup = (ViewGroup) iVar.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.c0);
            }
            this.c0.d();
        }
        w.a().a(this);
        this.Y = null;
        super.destroy();
    }

    public void e(boolean z) {
        this.b0 = z;
    }

    public void f(boolean z) {
        com.tianmu.biz.widget.i iVar = this.c0;
        if (iVar != null) {
            iVar.setMute(z);
        }
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public View getAdView(Context context, com.tianmu.c.r.a.e.a aVar, int i) {
        return getAdView(context, aVar, i, null, 0);
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public String getVideoCacheUrl() {
        return this.E;
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public String getVideoUrl() {
        return !TextUtils.isEmpty(this.E) ? getVideoCacheUrl() : this.D;
    }

    @Override // com.tianmu.c.j.c, com.tianmu.ad.model.INativeAd
    public boolean isVideo() {
        return true;
    }

    public void m0() {
        if (this.E == null) {
            if (w.a().a(getVideoUrl())) {
                H0();
            }
            this.E = w.a().a(getVideoUrl(), this);
        }
    }

    public long n0() {
        return this.F;
    }

    public long o0() {
        return this.G;
    }

    public List<String> p0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.l();
        }
        return null;
    }

    public List<String> q0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.m();
        }
        return null;
    }

    public List<String> r0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.p();
        }
        return null;
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public void registerVideoListener(com.tianmu.c.b.c.a aVar) {
        this.Y = aVar;
    }

    public int s0() {
        return this.I;
    }

    public List<String> t0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.o();
        }
        return null;
    }

    public List<String> u0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.q();
        }
        return null;
    }

    public List<String> v0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.r();
        }
        return null;
    }

    public List<String> w0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.n();
        }
        return null;
    }

    public List<String> x0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.s();
        }
        return null;
    }

    public List<String> y0() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.t();
        }
        return null;
    }

    public com.tianmu.c.q.d z0() {
        return (com.tianmu.c.q.d) this.k;
    }

    @Override // com.tianmu.d.a.b
    public void a(File file, String str, int i) {
        if (i < 100 || str == null || !str.equals(getVideoUrl())) {
            return;
        }
        H0();
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public View getAdView(Context context, com.tianmu.c.r.a.e.a aVar, int i, int i2) {
        return getAdView(context, aVar, i, null, i2);
    }

    public void a(Integer num) {
        this.a0 = num;
    }

    @Override // com.tianmu.ad.model.ITianmuNativeVideoAd
    public View getAdView(Context context, com.tianmu.c.r.a.e.a aVar, int i, ViewGroup.LayoutParams layoutParams, int i2) {
        if (this.c0 == null) {
            m0();
            String imageUrl = getImageUrl();
            String str = this.E;
            if (str == null) {
                str = this.D;
            }
            this.c0 = new a(this, context, imageUrl, str, aVar, i2, i, this.Y, layoutParams, this.a0, this.b0);
        }
        return this.c0;
    }
}
