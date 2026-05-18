package defpackage;

import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import kotlin.jvm.functions.Function0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class jq0 implements Runnable {
    public final /* synthetic */ NestedScrollView OooO00o;
    public final /* synthetic */ FrameLayout OooO0O0;
    public final /* synthetic */ Function0 OooO0OO;

    public /* synthetic */ jq0(NestedScrollView nestedScrollView, FrameLayout frameLayout, Function0 function0) {
        this.OooO00o = nestedScrollView;
        this.OooO0O0 = frameLayout;
        this.OooO0OO = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunHistoryDetailActivity.scrollFlutterContainerIntoViewThen$lambda$16(this.OooO00o, this.OooO0O0, this.OooO0OO);
    }
}
