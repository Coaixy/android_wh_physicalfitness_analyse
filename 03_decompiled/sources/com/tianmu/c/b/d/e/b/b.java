package com.tianmu.c.b.d.e.b;

import android.os.CountDownTimer;
import androidx.annotation.NonNull;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b extends com.tianmu.c.b.d.e.b.a {
    private CountDownTimer u;
    private int v;
    protected int w;
    private int x;
    private boolean y;

    public class a extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        final b f10510a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, long j, long j2) {
            super(j, j2);
            this.f10510a = bVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            b bVar = this.f10510a;
            bVar.w = 0;
            bVar.setCountDownText(0);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            b bVar = this.f10510a;
            int i = bVar.w - 1;
            bVar.w = i;
            bVar.setCountDownText(i);
        }
    }

    public b(@NonNull InterstitialAd interstitialAd, @NonNull InterstitialAdInfo interstitialAdInfo) {
        super(interstitialAd, interstitialAdInfo);
        this.x = 1000;
    }

    private void l() {
        if (h()) {
            setCountDownText(this.v);
            this.u = new a(this, this.w * 1000, this.x);
        }
    }

    @Override // com.tianmu.c.b.d.e.b.a, com.tianmu.c.d.g
    public void e() {
        super.e();
        k();
        this.u = null;
    }

    public void g() {
        l();
    }

    public boolean h() {
        return this.v > 0;
    }

    public void i() {
        j();
    }

    public void j() {
        CountDownTimer countDownTimer;
        if (this.y || !h() || (countDownTimer = this.u) == null) {
            return;
        }
        this.y = true;
        countDownTimer.start();
    }

    public void k() {
        CountDownTimer countDownTimer;
        if (this.y && (countDownTimer = this.u) != null) {
            this.y = false;
            countDownTimer.cancel();
        }
    }

    public abstract void setCountDownText(int i);

    public void setCountdownSecond(int i) {
        this.v = i;
        this.w = i;
    }
}
