package com.byazt.sv;

import android.os.Looper;
import com.byazt.hv.q;
import com.byazt.id.lg;

@com.byazt.od.st(st = {0, 1, 1048, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends lg {
    public String eb;
    public com.byazt.sv.st ix;
    public long k;
    public long l;
    public String re;
    public String st;

    @com.byazt.od.st(st = {0, 1, 1048, 29})
    public static class st {
        public String eb;
        public long ix;
        public String k;
        public long l;
        public com.byazt.sv.st re;
        public String st;

        public st ix(long j) {
            this.l = j;
            return this;
        }

        public st l(String str) {
            this.eb = str;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public st ix(String str) {
            this.k = str;
            return this;
        }

        public st st(com.byazt.sv.st stVar) {
            this.re = stVar;
            return this;
        }

        public st st(long j) {
            this.ix = j;
            return this;
        }

        public void st() {
            ix ixVar = new ix("tt_csj_download_thread");
            ixVar.re = this.eb;
            ixVar.eb = this.k;
            ixVar.k = this.l;
            ixVar.l = this.ix;
            ixVar.st = this.st;
            ixVar.ix = this.re;
            ix.ix(ixVar);
        }
    }

    public ix(String str) {
        super(str);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.ix == null) {
        }
        String str = this.st;
        str.hashCode();
        switch (str) {
            case "onIdle":
                this.ix.st();
                break;
            case "onInstalled":
                this.ix.st(this.eb, this.re);
                break;
            case "onDownloadActive":
                this.ix.st(this.l, this.k, this.eb, this.re);
                break;
            case "onDownloadFailed":
                this.ix.l(this.l, this.k, this.eb, this.re);
                break;
            case "onDownloadPaused":
                this.ix.ix(this.l, this.k, this.eb, this.re);
                break;
            case "onDownloadFinished":
                this.ix.st(this.l, this.eb, this.re);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            q.re().post(runnable);
        } else {
            runnable.run();
        }
    }
}
