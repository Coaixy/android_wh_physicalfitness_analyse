package defpackage;

import android.graphics.Bitmap;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class xp0 implements IMapSnapshotCallback {
    public final /* synthetic */ RunHistoryDetailActivity OooO00o;

    @Override // com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback
    public final void onSnapshot(Bitmap bitmap) {
        RunHistoryDetailActivity.savePoster$lambda$12(this.OooO00o, bitmap);
    }
}
