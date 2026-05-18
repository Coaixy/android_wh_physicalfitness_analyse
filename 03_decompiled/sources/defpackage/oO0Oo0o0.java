package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.appeal.AppealActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class oO0Oo0o0 implements Runnable {
    public final /* synthetic */ AppealActivity OooO00o;
    public final /* synthetic */ ImageUploadItem OooO0O0;

    public /* synthetic */ oO0Oo0o0(AppealActivity appealActivity, ImageUploadItem imageUploadItem) {
        this.OooO00o = appealActivity;
        this.OooO0O0 = imageUploadItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppealActivity.upImg$lambda$0(this.OooO00o, this.OooO0O0);
    }
}
