package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class sn0 implements Runnable {
    public final /* synthetic */ ReductionApplyActivity OooO00o;
    public final /* synthetic */ ImageUploadItem OooO0O0;

    public /* synthetic */ sn0(ReductionApplyActivity reductionApplyActivity, ImageUploadItem imageUploadItem) {
        this.OooO00o = reductionApplyActivity;
        this.OooO0O0 = imageUploadItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReductionApplyActivity.upImg$lambda$9(this.OooO00o, this.OooO0O0);
    }
}
