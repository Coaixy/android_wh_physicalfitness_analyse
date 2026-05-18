package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class dq0 implements Runnable {
    public final /* synthetic */ RunHistoryDetailActivity OooO00o;
    public final /* synthetic */ int OooO0O0;
    public final /* synthetic */ int OooO0OO;

    public /* synthetic */ dq0(RunHistoryDetailActivity runHistoryDetailActivity, int i, int i2) {
        this.OooO00o = runHistoryDetailActivity;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunHistoryDetailActivity.showUploadError$lambda$33(this.OooO00o, this.OooO0O0, this.OooO0OO);
    }
}
