package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.view.View;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import kotlin.jvm.functions.Function1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class yp0 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ Function1 OooO00o;
    public final /* synthetic */ Bitmap OooO0O0;
    public final /* synthetic */ RunHistoryDetailActivity OooO0OO;
    public final /* synthetic */ View OooO0Oo;

    public /* synthetic */ yp0(Function1 function1, Bitmap bitmap, RunHistoryDetailActivity runHistoryDetailActivity, View view) {
        this.OooO00o = function1;
        this.OooO0O0 = bitmap;
        this.OooO0OO = runHistoryDetailActivity;
        this.OooO0Oo = view;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        RunHistoryDetailActivity.captureFlutterChartBitmapPixelCopy$lambda$17(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, i);
    }
}
