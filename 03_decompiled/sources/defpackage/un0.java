package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class un0 implements Runnable {
    public final /* synthetic */ ReductionApplyTiceActivity OooO00o;
    public final /* synthetic */ ImageUploadItem OooO0O0;

    public /* synthetic */ un0(ReductionApplyTiceActivity reductionApplyTiceActivity, ImageUploadItem imageUploadItem) {
        this.OooO00o = reductionApplyTiceActivity;
        this.OooO0O0 = imageUploadItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReductionApplyTiceActivity.upImg$lambda$9(this.OooO00o, this.OooO0O0);
    }
}
