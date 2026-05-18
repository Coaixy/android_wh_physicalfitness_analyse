package com.byazt.odn;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 482, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class dm extends l {
    public int m;
    public boolean sl;
    public int v;

    public dm(com.byazt.mn.ix ixVar, Function<SparseArray<Object>, Object> function) {
        super(ixVar, function);
        this.m = 0;
        this.v = 0;
        this.sl = false;
    }

    public final void ix(st stVar) {
        if (!this.sl) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter show方法回调必须由GroMore触发show时才会生效");
            return;
        }
        int i = this.m;
        if (i >= 2) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter show方法回调次数需要小于2次");
            return;
        }
        this.m = i + 1;
        if (stVar != null) {
            stVar.st();
        }
    }

    public abstract void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.tuv.m mVar);

    public final void st(st stVar) {
        int i = this.v;
        if (i >= 60) {
            com.byazt.orw.ix.k("TTMediationSDK", "自定义Adapter click方法回调次数需要小于60次");
            return;
        }
        this.v = i + 1;
        if (stVar != null) {
            stVar.st();
        }
    }

    @Override // com.byazt.esl.l
    public void v() {
        try {
            this.sl = true;
            if (((l) this).lg != null) {
                ((l) this).lg.apply(com.byazt.kz.k.st().st(6083).st(Void.class).ix());
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.esl.l
    public void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.tuv.m mVar, List<View> list4) {
        super.st(activity, viewGroup, list, list2, list3, mVar, list4);
        try {
            this.sl = true;
            st(activity, viewGroup, list, list2, list3, mVar);
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
