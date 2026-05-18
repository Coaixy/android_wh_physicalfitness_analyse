package com.byazt.gg;

import android.content.Context;
import com.byazt.mr.dw;
import com.byazt.mr.f;
import com.byazt.mr.gi;
import com.byazt.mr.q;
import com.byazt.mr.qj;
import com.byazt.mr.wy;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.ExecutorService;

@com.byazt.od.st(st = {0, 1, 1014, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements q {
    public com.byazt.mr.ix dm;
    public qj eb;
    public ExecutorService ix;
    public gi k;
    public com.byazt.mr.eb l;
    public wy lg;
    public dw mi;
    public com.byazt.mr.k re;
    public f st;

    @com.byazt.od.st(st = {0, 1, 1014, 163})
    public static class st {
        public com.byazt.mr.ix dm;
        public qj eb;
        public ExecutorService ix;
        public gi k;
        public com.byazt.mr.eb l;
        public wy lg;
        public dw mi;
        public com.byazt.mr.k re;
        public f st;

        public st st(com.byazt.mr.ix ixVar) {
            this.dm = ixVar;
            return this;
        }

        public st st(ExecutorService executorService) {
            this.ix = executorService;
            return this;
        }

        public st st(com.byazt.mr.eb ebVar) {
            this.l = ebVar;
            return this;
        }

        public eb st() {
            return new eb(this);
        }
    }

    @Override // com.byazt.mr.q
    public dw dm() {
        return this.mi;
    }

    @Override // com.byazt.mr.q
    public gi eb() {
        return this.k;
    }

    @Override // com.byazt.mr.q
    public ExecutorService ix() {
        return this.ix;
    }

    @Override // com.byazt.mr.q
    public com.byazt.mr.eb k() {
        return this.l;
    }

    @Override // com.byazt.mr.q
    public wy l() {
        return this.lg;
    }

    @Override // com.byazt.mr.q
    public com.byazt.mr.ix lg() {
        return this.dm;
    }

    @Override // com.byazt.mr.q
    public com.byazt.mr.k mi() {
        return this.re;
    }

    @Override // com.byazt.mr.q
    public qj re() {
        return this.eb;
    }

    @Override // com.byazt.mr.q
    public f st() {
        return this.st;
    }

    private eb(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.dm = stVar.dm;
        this.mi = stVar.mi;
        this.lg = stVar.lg;
    }

    public static eb st(Context context) {
        return new st().st();
    }
}
