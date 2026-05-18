package com.tianmu.c.r.a;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.biz.widget.AdVideoView;
import com.tianmu.c.g.y0;
import com.tianmu.c.r.a.d.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.tianmu.c.r.b.a.a {
    private boolean q;
    private AdVideoView.a r;
    private boolean s;

    public c(@NonNull Context context) {
        this(context, null);
    }

    private void f(int i) {
        AdVideoView.a aVar = this.r;
        if (aVar == null) {
            return;
        }
        if (i == -1) {
            aVar.onVideoError();
            k();
            return;
        }
        if (i == 2) {
            aVar.onVideoPrepared(getDuration());
            a(getDuration());
            return;
        }
        if (i == 3) {
            if (this.s) {
                aVar.onVideoReplay();
                l();
            }
            this.r.onVideoStart();
            m();
            return;
        }
        if (i == 4) {
            aVar.onVideoPause(getCurrentPosition());
            e(getCurrentPosition());
        } else {
            if (i != 5) {
                return;
            }
            aVar.onVideoCompletion(getCurrentPosition());
            d(getCurrentPosition());
        }
    }

    private int getCurrentPosition() {
        return (int) this.f10803a.getCurrentPosition();
    }

    private int getDuration() {
        return (int) this.f10803a.getDuration();
    }

    @Override // com.tianmu.c.r.b.a.a
    public void a(int i, int i2) {
        AdVideoView.a aVar = this.r;
        if (aVar != null) {
            aVar.onVideoPosition(i2, i);
        }
        b(i2, i);
    }

    @Override // com.tianmu.c.r.b.a.a
    public void b(int i) {
        super.b(i);
        switch (i) {
            case -1:
            case 2:
            case 4:
            case 7:
                if (i == 7) {
                    this.q = false;
                    break;
                }
                break;
            case 1:
            case 6:
                if (i == 6) {
                    this.q = true;
                }
                this.f10803a.e();
                break;
            case 3:
                this.f10803a.b();
                break;
            case 5:
                this.s = true;
                break;
        }
        f(i);
    }

    @Override // com.tianmu.c.r.b.a.a
    public void c(int i) {
        super.c(i);
        if (i == 10) {
            setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.b != null) {
            a();
        }
    }

    @Override // com.tianmu.c.r.b.a.a
    public void d() {
        super.d();
    }

    public void e(int i) {
    }

    @Override // com.tianmu.c.r.b.a.a
    public int getLayoutId() {
        return y0.f10630a;
    }

    public boolean i() {
        return true;
    }

    public boolean j() {
        return true;
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }

    public void setOnVideoListener(AdVideoView.a aVar) {
        this.r = aVar;
    }

    public c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(long j) {
    }

    public void b(int i, int i2) {
    }

    public void d(int i) {
    }

    public c(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    public void a(String str) {
        if (i()) {
            a(new com.tianmu.c.r.a.d.a(getContext()));
        }
        a(new com.tianmu.c.r.a.d.b(getContext()));
        d dVar = new d(getContext());
        a(dVar);
        dVar.setCoverUrl(str);
        if (j()) {
            a(new com.tianmu.c.r.a.d.c(getContext()));
        }
    }

    @Override // com.tianmu.c.r.b.a.a
    public void a(boolean z, Animation animation) {
    }
}
