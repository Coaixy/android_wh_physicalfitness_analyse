package com.byazt.si;

import com.byazt.bk.lg;
import com.byazt.hd.ax;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 468, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements lg {
    public long eb;
    public final List<com.byazt.yon.l> ix;
    public boolean k;
    public lg l;
    public InputStream re;
    public final Object st;

    public boolean dm() {
        return System.currentTimeMillis() - this.eb < ix.st;
    }

    public void eb() throws InterruptedException {
        synchronized (this.st) {
            try {
                if (this.k && this.l == null) {
                    this.st.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.bk.mi
    public int ix() throws IOException {
        lg lgVar = this.l;
        if (lgVar != null) {
            return lgVar.ix();
        }
        return 0;
    }

    @Override // com.byazt.bk.lg
    public void k() {
        lg lgVar = this.l;
        if (lgVar != null) {
            lgVar.k();
        }
    }

    @Override // com.byazt.bk.mi
    public void l() {
        lg lgVar = this.l;
        if (lgVar != null) {
            lgVar.l();
        }
    }

    public boolean mi() {
        try {
            lg lgVar = this.l;
            if (lgVar != null) {
                if (st(lgVar.ix())) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            ax.st(e);
            return false;
        }
    }

    public List<com.byazt.yon.l> re() {
        return this.ix;
    }

    public boolean st(int i) {
        return i >= 200 && i < 300;
    }

    @Override // com.byazt.bk.lg
    public InputStream st() throws IOException {
        InputStream inputStream = this.re;
        if (inputStream != null) {
            return inputStream;
        }
        return null;
    }

    @Override // com.byazt.bk.mi
    public String st(String str) {
        lg lgVar = this.l;
        if (lgVar != null) {
            return lgVar.st(str);
        }
        return null;
    }
}
