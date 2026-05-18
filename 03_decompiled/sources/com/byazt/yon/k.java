package com.byazt.yon;

import android.text.TextUtils;
import com.byazt.bk.mi;
import com.byazt.eox.re;
import com.google.common.net.HttpHeaders;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 144, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public long eb;
    public final mi ix;
    public long k;
    public final int l;
    public final String st;

    public k(String str, mi miVar) throws IOException {
        this.st = str;
        this.l = miVar.ix();
        this.ix = miVar;
    }

    public long dm() {
        if (this.k <= 0) {
            this.k = re.st(this.ix);
        }
        return this.k;
    }

    public String eb() {
        return re.ix(this.ix, HttpHeaders.CONTENT_RANGE);
    }

    public boolean ix() {
        return re.st(this.l, this.ix.st(HttpHeaders.ACCEPT_RANGES));
    }

    public String k() {
        return this.ix.st("Content-Type");
    }

    public String l() {
        return this.ix.st("Etag");
    }

    public boolean lg() {
        return com.byazt.eox.st.st(8) ? re.l(this.ix) : re.ix(dm());
    }

    public long m() {
        if (this.eb <= 0) {
            if (lg()) {
                this.eb = -1L;
            } else {
                String eb = eb();
                if (!TextUtils.isEmpty(eb)) {
                    this.eb = re.ix(eb);
                }
            }
        }
        return this.eb;
    }

    public String mi() {
        return re.ix(this.ix, "Cache-Control");
    }

    public String re() {
        String ix = re.ix(this.ix, "last-modified");
        return TextUtils.isEmpty(ix) ? re.ix(this.ix, "Last-Modified") : ix;
    }

    public boolean st() {
        return re.l(this.l);
    }

    public long v() {
        return re.lg(mi());
    }
}
