package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class vn implements Runnable {
    public final /* synthetic */ FaceContractActivity OooO00o;
    public final /* synthetic */ String OooO0O0;

    public /* synthetic */ vn(FaceContractActivity faceContractActivity, String str) {
        this.OooO00o = faceContractActivity;
        this.OooO0O0 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceContractActivity.setGalleryThumbnail$lambda$6$lambda$5(this.OooO00o, this.OooO0O0);
    }
}
