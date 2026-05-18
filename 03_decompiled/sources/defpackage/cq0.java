package defpackage;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;
import kotlin.jvm.functions.Function1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class cq0 implements IMapSnapshotCallback {
    public final /* synthetic */ RunHistoryDetailActivity OooO00o;
    public final /* synthetic */ Function1 OooO0O0;

    public /* synthetic */ cq0(RunHistoryDetailActivity runHistoryDetailActivity, Function1 function1) {
        this.OooO00o = runHistoryDetailActivity;
        this.OooO0O0 = function1;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback
    public final void onSnapshot(Bitmap bitmap) {
        RunHistoryDetailActivity.preparePosterView$lambda$18(this.OooO00o, this.OooO0O0, bitmap);
    }
}
