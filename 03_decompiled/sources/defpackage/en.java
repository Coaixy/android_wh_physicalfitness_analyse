package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class en implements Runnable {
    public final /* synthetic */ ExtraPointActivity OooO00o;
    public final /* synthetic */ ImageUploadItem OooO0O0;

    public /* synthetic */ en(ExtraPointActivity extraPointActivity, ImageUploadItem imageUploadItem) {
        this.OooO00o = extraPointActivity;
        this.OooO0O0 = imageUploadItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExtraPointActivity.upImg$lambda$3(this.OooO00o, this.OooO0O0);
    }
}
