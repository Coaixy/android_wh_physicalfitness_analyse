package com.byazt.tp;

import android.graphics.Bitmap;
import com.byazt.hd.ax;
import com.byazt.hd.k;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 477, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public Map<String, String> eb;
    public byte[] ix;
    public List<Object> k;
    public Bitmap l;
    public int st;

    public ix(byte[] bArr, int i) {
        this.l = null;
        this.k = null;
        this.eb = null;
        this.ix = bArr;
        this.st = i;
    }

    public boolean eb() {
        byte[] bArr = this.ix;
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    public int ix() {
        return this.st;
    }

    public boolean k() {
        if (this.l != null) {
            return true;
        }
        byte[] bArr = this.ix;
        return bArr != null && bArr.length > 0;
    }

    public byte[] l() {
        try {
            if (this.ix == null) {
                this.ix = k.ix(this.l);
            }
        } catch (OutOfMemoryError e) {
            ax.st(e);
        }
        return this.ix;
    }

    public Bitmap st() {
        return this.l;
    }

    public ix(Bitmap bitmap, int i) {
        this.ix = null;
        this.k = null;
        this.eb = null;
        this.l = bitmap;
        this.st = i;
    }
}
