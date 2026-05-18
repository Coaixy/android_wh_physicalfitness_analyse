package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class jl implements Runnable {
    public final /* synthetic */ ExerciseRunActivity OooO00o;
    public final /* synthetic */ long OooO0O0;

    public /* synthetic */ jl(ExerciseRunActivity exerciseRunActivity, long j) {
        this.OooO00o = exerciseRunActivity;
        this.OooO0O0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExerciseRunActivity.changeTime$lambda$3(this.OooO00o, this.OooO0O0);
    }
}
