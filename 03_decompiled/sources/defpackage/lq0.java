package defpackage;

import android.view.Choreographer;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class lq0 implements Choreographer.FrameCallback {
    public final /* synthetic */ Ref.IntRef OooO00o;
    public final /* synthetic */ Function0 OooO0O0;
    public final /* synthetic */ Choreographer OooO0OO;
    public final /* synthetic */ Ref.ObjectRef OooO0Oo;

    public /* synthetic */ lq0(Ref.IntRef intRef, Function0 function0, Choreographer choreographer, Ref.ObjectRef objectRef) {
        this.OooO00o = intRef;
        this.OooO0O0 = function0;
        this.OooO0OO = choreographer;
        this.OooO0Oo = objectRef;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        RunHistoryDetailActivity.postAfterGpuFrames$lambda$13(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, j);
    }
}
