package com.byazt.bj;

import android.app.Activity;
import android.view.View;
import com.amap.api.services.core.AMapException;
import com.byazt.iv.tp;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, AMapException.CODE_AMAP_CLIENT_ERROR_PROTOCOL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public boolean k;
    public boolean st;
    public long ix = 0;
    public long l = 0;

    public ix(String str) {
        this.k = "rewarded_video".equalsIgnoreCase(str) || "fullscreen_interstitial_ad".equalsIgnoreCase(str);
    }

    public boolean ix(Activity activity, zw zwVar) {
        boolean z = false;
        if (activity != null && zwVar != null) {
            boolean z2 = this.st;
            this.st = false;
            if (!zwVar.sl() || !z2) {
                return false;
            }
            if (st.st(activity) || ix()) {
                return true;
            }
            try {
                if (!this.k) {
                    z = st(activity);
                } else if (!st.st()) {
                    z = st(activity);
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public void st(final Activity activity, zw zwVar) {
        if (activity == null || zwVar == null || !zwVar.sl()) {
            return;
        }
        tp.l(activity);
        try {
            final View decorView = activity.getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.byazt.bj.ix.1
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    if (i == 0) {
                        ix.this.st();
                        try {
                            if (activity.isFinishing()) {
                                return;
                            }
                            decorView.postDelayed(new Runnable() { // from class: com.byazt.bj.ix.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    tp.l(activity);
                                }
                            }, 5000L);
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void st(int i) {
        boolean z = i == 4;
        this.st = z;
        if (z) {
            this.ix = System.currentTimeMillis();
        }
    }

    public void st() {
        this.l = System.currentTimeMillis();
    }

    private boolean st(Activity activity) {
        return (activity.getWindow().getDecorView().getSystemUiVisibility() & 2) == 2;
    }

    private boolean ix() {
        long j = this.ix;
        long abs = j > 0 ? Math.abs(j - this.l) : -1L;
        return abs >= 0 && abs < 300;
    }
}
