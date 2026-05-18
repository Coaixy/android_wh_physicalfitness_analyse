package defpackage;

import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiCameraActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class oo0oO0 implements Runnable {
    public final /* synthetic */ AiCameraActivity OooO00o;
    public final /* synthetic */ AiSportEnum OooO0O0;

    public /* synthetic */ oo0oO0(AiCameraActivity aiCameraActivity, AiSportEnum aiSportEnum) {
        this.OooO00o = aiCameraActivity;
        this.OooO0O0 = aiSportEnum;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiCameraActivity.initData$lambda$0(this.OooO00o, this.OooO0O0);
    }
}
