package com.byazt.oa;

import com.byazt.gq.ab;
import com.byazt.gq.jf;
import com.byazt.lx.iy;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 1271, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends iy {
    public ab st;

    public m(ab abVar) {
        this.st = abVar;
    }

    @Override // com.byazt.lx.iy, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ab abVar = this.st;
        if (abVar != null) {
            abVar.close();
        }
    }

    @Override // com.byazt.lx.iy
    public com.byazt.lx.m eb() {
        jf st;
        ab abVar = this.st;
        if (abVar == null || (st = abVar.st()) == null) {
            return null;
        }
        return new com.byazt.lx.m(st.toString(), st.st(), st.ix(), st.l() != null ? st.l().name() : null);
    }

    @Override // com.byazt.lx.iy
    public String ix() {
        try {
            return this.st.re();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.byazt.lx.iy
    public byte[] k() {
        try {
            return this.st.eb();
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.byazt.lx.iy
    public InputStream l() {
        ab abVar = this.st;
        if (abVar != null) {
            return abVar.k();
        }
        return null;
    }

    @Override // com.byazt.lx.iy
    public long st() {
        ab abVar = this.st;
        if (abVar != null) {
            return abVar.ix();
        }
        return -1L;
    }
}
