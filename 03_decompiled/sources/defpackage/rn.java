package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class rn implements Runnable {
    public final /* synthetic */ FaceActivity OooO00o;
    public final /* synthetic */ String OooO0O0;

    public /* synthetic */ rn(FaceActivity faceActivity, String str) {
        this.OooO00o = faceActivity;
        this.OooO0O0 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceActivity.setGalleryThumbnail$lambda$8$lambda$7(this.OooO00o, this.OooO0O0);
    }
}
