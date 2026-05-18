package defpackage;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class kq0 implements IMapSnapshotCallback {
    public final /* synthetic */ int OooO00o;
    public final /* synthetic */ RunHistoryDetailActivity OooO0O0;

    public /* synthetic */ kq0(int i, RunHistoryDetailActivity runHistoryDetailActivity) {
        this.OooO00o = i;
        this.OooO0O0 = runHistoryDetailActivity;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback
    public final void onSnapshot(Bitmap bitmap) {
        RunHistoryDetailActivity.getScreenShot$lambda$20(this.OooO00o, this.OooO0O0, bitmap);
    }
}
