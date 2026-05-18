package com.byazt.yz;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1783, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public byte[] eb;
    public String ix;
    public boolean k;
    public boolean l;
    public String st;

    @com.byazt.od.st(st = {0, 1, 1783, 163})
    public static class st {
        public byte[] eb;
        public String ix;
        public boolean k;
        public boolean l;
        public String st;

        public st st(String str) {
            this.st = str;
            return this;
        }

        public st st(boolean z) {
            this.k = z;
            return this;
        }

        public st st(byte[] bArr) {
            this.eb = bArr;
            return this;
        }

        public eb st() {
            eb ebVar = new eb();
            ebVar.st = this.st;
            ebVar.ix = this.ix;
            ebVar.l = this.l;
            ebVar.k = this.k;
            ebVar.eb = this.eb;
            return ebVar;
        }
    }

    public byte[] l() {
        return this.eb;
    }

    public boolean ix() {
        return this.k;
    }

    public String st() {
        return this.st;
    }
}
