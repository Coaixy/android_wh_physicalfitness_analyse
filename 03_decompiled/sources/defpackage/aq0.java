package defpackage;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.android_wh_physicalfitness.utils.umeng.Platform;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class aq0 implements IMapSnapshotCallback {
    public final /* synthetic */ RunHistoryDetailActivity OooO00o;
    public final /* synthetic */ Platform OooO0O0;

    public /* synthetic */ aq0(RunHistoryDetailActivity runHistoryDetailActivity, Platform platform) {
        this.OooO00o = runHistoryDetailActivity;
        this.OooO0O0 = platform;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback
    public final void onSnapshot(Bitmap bitmap) {
        RunHistoryDetailActivity.sharePosterToPlatform$lambda$19(this.OooO00o, this.OooO0O0, bitmap);
    }
}
