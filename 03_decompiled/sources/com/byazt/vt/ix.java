package com.byazt.vt;

@com.byazt.od.st(st = {0, 1, 901, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg {
    public com.byazt.mr.mi ix;
    public byte[] st;

    public ix(byte[] bArr, com.byazt.mr.mi miVar) {
        this.st = bArr;
        this.ix = miVar;
    }

    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        lg ebVar;
        int eb = lVar.eb();
        lVar.st(this.st.length);
        if (eb == 2) {
            ebVar = com.byazt.mo.st.st(this.st) ? new eb(this.st, this.ix) : this.ix == null ? new v() : new dm(1001, "not image format", null);
        } else if (eb != 3) {
            boolean ix = com.byazt.mo.st.ix(this.st);
            if (ix) {
                byte[] bArr = this.st;
                ebVar = new t(bArr, bArr, this.ix, ix);
            } else if (com.byazt.mo.st.st(this.st)) {
                ebVar = new eb(this.st, this.ix);
            } else {
                byte[] bArr2 = this.st;
                ebVar = new t(bArr2, bArr2, this.ix, ix);
            }
        } else {
            byte[] bArr3 = this.st;
            ebVar = new t(bArr3, bArr3, this.ix, com.byazt.mo.st.ix(bArr3));
        }
        lVar.st(ebVar);
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "image_type";
    }
}
