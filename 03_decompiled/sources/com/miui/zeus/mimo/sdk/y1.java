package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.ad.reward.RewardVideoAdActivityNewPE;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewMeasureHelper;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class y1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f6992a;
    public final /* synthetic */ RewardVideoAdActivityNewPE b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6993a;

        public a(View view) {
            this.f6993a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            MimoAdInfo mimoAdInfo = y1.this.b.c;
            if (mimoAdInfo != null) {
                mimoAdInfo.V = true;
                this.f6993a.setTag(Boolean.TRUE);
                AdEvent adEvent = AdEvent.VIEW;
                RewardVideoAdActivityNewPE rewardVideoAdActivityNewPE = y1.this.b;
                MimoAdInfo mimoAdInfo2 = rewardVideoAdActivityNewPE.c;
                String str = rewardVideoAdActivityNewPE.b;
                j6 j6Var = rewardVideoAdActivityNewPE.d.f6668a;
                String valueOf = String.valueOf(mimoAdInfo2.p());
                f6 f6Var = new f6();
                f6Var.f = str;
                f6Var.b = j6Var;
                f6Var.c = valueOf;
                b.a(adEvent, mimoAdInfo2, (i6) null, f6Var);
                x1 x1Var = y1.this.b.e;
                if (x1Var != null) {
                    x1Var.onAdPresent();
                }
            }
        }
    }

    public y1(RewardVideoAdActivityNewPE rewardVideoAdActivityNewPE, v1 v1Var) {
        this.b = rewardVideoAdActivityNewPE;
        this.f6992a = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        RewardVideoAdActivityNewPE rewardVideoAdActivityNewPE = this.b;
        v1 v1Var = this.f6992a;
        rewardVideoAdActivityNewPE.f6568a = v1Var;
        View rootView = v1Var.getRootView();
        this.b.setContentView(rootView);
        RewardVideoAdActivityNewPE rewardVideoAdActivityNewPE2 = this.b;
        rewardVideoAdActivityNewPE2.d = new ViewMeasureHelper(rewardVideoAdActivityNewPE2.f6568a.getRootView(), null, null, null, false, false, true);
        this.b.d.a(new a(rootView));
    }
}
