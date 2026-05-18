package com.byazt.jk;

import com.byazt.gq.dw;
import com.byazt.gq.f;
import com.byazt.gq.z;
import com.google.common.net.HttpHeaders;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 241, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l {
    public final z ix;
    public final dw st;

    public l(dw dwVar, z zVar) {
        this.st = dwVar;
        this.ix = zVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.sl().k() == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean st(com.byazt.gq.z r3, com.byazt.gq.dw r4) {
        /*
            int r0 = r3.l()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L59
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L59
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L59
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L59
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L59
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L59
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L59
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L59
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L59
            switch(r0) {
                case 300: goto L59;
                case 301: goto L59;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L58
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.st(r0)
            if (r0 != 0) goto L59
            com.byazt.gq.k r0 = r3.sl()
            int r0 = r0.l()
            r1 = -1
            if (r0 != r1) goto L59
            com.byazt.gq.k r0 = r3.sl()
            boolean r0 = r0.eb()
            if (r0 != 0) goto L59
            com.byazt.gq.k r0 = r3.sl()
            boolean r0 = r0.k()
            if (r0 != 0) goto L59
        L58:
            return r2
        L59:
            com.byazt.gq.k r3 = r3.sl()
            boolean r3 = r3.ix()
            if (r3 != 0) goto L6f
            com.byazt.gq.k r3 = r4.mi()
            boolean r3 = r3.ix()
            if (r3 != 0) goto L6f
            r3 = 1
            return r3
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jk.l.st(com.byazt.gq.z, com.byazt.gq.dw):boolean");
    }

    @com.byazt.od.st(st = {0, 1, 241, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public Date dm;
        public String eb;
        public final dw ix;
        public Date k;
        public final z l;
        public long lg;
        public long m;
        public String mi;
        public Date re;
        public int sl;
        public final long st;
        public String v;

        public st(long j, dw dwVar, z zVar) {
            this.sl = -1;
            this.st = j;
            this.ix = dwVar;
            this.l = zVar;
            if (zVar != null) {
                this.lg = zVar.t();
                this.m = zVar.ax();
                f mi = zVar.mi();
                int st = mi.st();
                for (int i = 0; i < st; i++) {
                    String st2 = mi.st(i);
                    String ix = mi.ix(i);
                    if ("Date".equalsIgnoreCase(st2)) {
                        this.k = com.byazt.dt.k.st(ix);
                        this.eb = ix;
                    } else if ("Expires".equalsIgnoreCase(st2)) {
                        this.dm = com.byazt.dt.k.st(ix);
                    } else if ("Last-Modified".equalsIgnoreCase(st2)) {
                        this.re = com.byazt.dt.k.st(ix);
                        this.mi = ix;
                    } else if ("ETag".equalsIgnoreCase(st2)) {
                        this.v = ix;
                    } else if (HttpHeaders.AGE.equalsIgnoreCase(st2)) {
                        this.sl = com.byazt.dt.eb.ix(ix, -1);
                    }
                }
            }
        }

        private boolean eb() {
            return this.l.sl().l() == -1 && this.dm == null;
        }

        private l ix() {
            String str;
            if (this.l == null) {
                return new l(this.ix, null);
            }
            if ((!this.ix.dm() || this.l.re() != null) && l.st(this.l, this.ix)) {
                com.byazt.gq.k mi = this.ix.mi();
                if (mi.st() || st(this.ix)) {
                    return new l(this.ix, null);
                }
                com.byazt.gq.k sl = this.l.sl();
                if (sl.m()) {
                    return new l(null, this.l);
                }
                long k = k();
                long l = l();
                if (mi.l() != -1) {
                    l = Math.min(l, TimeUnit.SECONDS.toMillis(mi.l()));
                }
                long j = 0;
                long millis = mi.dm() != -1 ? TimeUnit.SECONDS.toMillis(mi.dm()) : 0L;
                if (!sl.re() && mi.mi() != -1) {
                    j = TimeUnit.SECONDS.toMillis(mi.mi());
                }
                if (!sl.st()) {
                    long j2 = millis + k;
                    if (j2 < j + l) {
                        z.st lg = this.l.lg();
                        if (j2 >= l) {
                            lg.st(HttpHeaders.WARNING, "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (k > 86400000 && eb()) {
                            lg.st(HttpHeaders.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new l(null, lg.st());
                    }
                }
                String str2 = this.v;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.re != null) {
                        str2 = this.mi;
                    } else {
                        if (this.k == null) {
                            return new l(this.ix, null);
                        }
                        str2 = this.eb;
                    }
                    str = "If-Modified-Since";
                }
                f.st ix = this.ix.l().ix();
                com.byazt.jj.st.st.st(ix, str, str2);
                return new l(this.ix.re().st(ix.st()).st(), this.l);
            }
            return new l(this.ix, null);
        }

        private long k() {
            Date date = this.k;
            long max = date != null ? Math.max(0L, this.m - date.getTime()) : 0L;
            int i = this.sl;
            if (i != -1) {
                max = Math.max(max, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.m;
            return max + (j - this.lg) + (this.st - j);
        }

        private long l() {
            if (this.l.sl().l() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.l());
            }
            if (this.dm != null) {
                Date date = this.k;
                long time = this.dm.getTime() - (date != null ? date.getTime() : this.m);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.re != null && this.l.st().st().query() == null) {
                Date date2 = this.k;
                long time2 = (date2 != null ? date2.getTime() : this.lg) - this.re.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        public l st() {
            l ix = ix();
            return (ix.st == null || !this.ix.mi().lg()) ? ix : new l(null, null);
        }

        private static boolean st(dw dwVar) {
            return (dwVar.st("If-Modified-Since") == null && dwVar.st("If-None-Match") == null) ? false : true;
        }
    }
}
