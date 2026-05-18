package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class kl implements Runnable {
    public final /* synthetic */ ExerciseRunActivity OooO00o;
    public final /* synthetic */ int OooO0O0;

    public /* synthetic */ kl(ExerciseRunActivity exerciseRunActivity, int i) {
        this.OooO00o = exerciseRunActivity;
        this.OooO0O0 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExerciseRunActivity.changeStep$lambda$2(this.OooO00o, this.OooO0O0);
    }
}
