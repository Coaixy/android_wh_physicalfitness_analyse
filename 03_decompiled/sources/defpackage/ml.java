package defpackage;

import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunActivity;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class ml implements Runnable {
    public final /* synthetic */ ExerciseRunActivity OooO00o;
    public final /* synthetic */ List OooO0O0;
    public final /* synthetic */ int OooO0OO;

    public /* synthetic */ ml(ExerciseRunActivity exerciseRunActivity, List list, int i) {
        this.OooO00o = exerciseRunActivity;
        this.OooO0O0 = list;
        this.OooO0OO = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExerciseRunActivity.showVideoPlayView$lambda$9(this.OooO00o, this.OooO0O0, this.OooO0OO);
    }
}
