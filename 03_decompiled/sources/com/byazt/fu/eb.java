package com.byazt.fu;

import android.graphics.PointF;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 2349, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements t<PointF, PointF> {
    public final List<com.byazt.zja.st<PointF>> st;

    public eb(List<com.byazt.zja.st<PointF>> list) {
        this.st = list;
    }

    @Override // com.byazt.fu.t
    public boolean ix() {
        return this.st.size() == 1 && this.st.get(0).eb();
    }

    @Override // com.byazt.fu.t
    public List<com.byazt.zja.st<PointF>> l() {
        return this.st;
    }

    @Override // com.byazt.fu.t
    public com.byazt.pva.st<PointF, PointF> st() {
        return this.st.get(0).eb() ? new com.byazt.pva.v(this.st) : new com.byazt.pva.m(this.st);
    }
}
