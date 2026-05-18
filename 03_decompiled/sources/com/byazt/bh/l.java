package com.byazt.bh;

import com.byazt.mr.qj;

@com.byazt.od.st(st = {0, 1, 1553, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements qj {
    public int ix;
    public com.byazt.ki.l<String, byte[]> l;
    public int st;

    public l(int i, int i2) {
        this.ix = i;
        this.st = i2;
        this.l = new com.byazt.ki.l<String, byte[]>(i) { // from class: com.byazt.bh.l.1
            @Override // com.byazt.ki.l
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int ix(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.byazt.mr.st
    public boolean ix(String str) {
        return this.l.st((com.byazt.ki.l<String, byte[]>) str) != null;
    }

    @Override // com.byazt.mr.st
    public boolean st(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.l.st(str, bArr);
        return true;
    }

    @Override // com.byazt.mr.st
    public byte[] st(String str) {
        return this.l.st((com.byazt.ki.l<String, byte[]>) str);
    }

    @Override // com.byazt.mr.st
    public void st(double d) {
        this.l.st((int) (this.ix * d));
    }
}
