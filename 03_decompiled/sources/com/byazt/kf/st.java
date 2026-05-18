package com.byazt.kf;

import android.content.Context;
import android.os.Bundle;
import com.byazt.fa.l;
import com.byazt.hd.q;
import com.byazt.jt.mi;
import com.byazt.jt.re;
import com.byazt.lx.lg;
import com.byazt.lx.sl;
import com.byazt.rf.eb;
import com.byazt.rf.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 692, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public re ix;
    public int l;
    public sl st;

    @com.byazt.od.st(st = {0, 1, 692, 230})
    /* renamed from: com.byazt.kf.st$st, reason: collision with other inner class name */
    public static final class C0201st {
        public com.byazt.oa.st dm;
        public Bundle mi;
        public Set<String> re;
        public boolean k = true;
        public final List<lg> eb = new ArrayList();
        public int st = 10000;
        public int ix = 10000;
        public int l = 10000;

        public C0201st ix(long j, TimeUnit timeUnit) {
            this.ix = st("timeout", j, timeUnit);
            return this;
        }

        public C0201st l(long j, TimeUnit timeUnit) {
            this.l = st("timeout", j, timeUnit);
            return this;
        }

        public C0201st st(long j, TimeUnit timeUnit) {
            this.st = st("timeout", j, timeUnit);
            return this;
        }

        public C0201st st(boolean z) {
            this.k = z;
            return this;
        }

        public C0201st st(lg lgVar) {
            this.eb.add(lgVar);
            return this;
        }

        public C0201st st(Set<String> set) {
            this.re = set;
            return this;
        }

        private static int st(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(str + " too small.");
            }
            throw new NullPointerException("unit == null");
        }

        public st st() {
            return new st(this);
        }
    }

    public com.byazt.rf.st eb() {
        return new com.byazt.rf.st(this.st);
    }

    public eb ix() {
        return new eb(this.st);
    }

    public com.byazt.rf.ix k() {
        return new com.byazt.rf.ix(this.st);
    }

    public l l() {
        return new l(this.st);
    }

    public sl re() {
        return this.st;
    }

    public void st(Context context, boolean z, com.byazt.jt.ix ixVar) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (ixVar == null) {
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        int st = ixVar.st();
        this.l = st;
        re reVar = this.ix;
        if (reVar != null) {
            reVar.st(st);
        }
        mi.st().st(this.l).st(z);
        mi.st().st(this.l).st(ixVar);
        mi.st().st(this.l).st(context, q.st(context));
    }

    private st(C0201st c0201st) {
        sl.st stVar = new sl.st();
        long j = c0201st.st;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        sl.st ix = stVar.st(j, timeUnit).l(c0201st.l, timeUnit).ix(c0201st.ix, timeUnit);
        if (c0201st.k) {
            re reVar = new re();
            this.ix = reVar;
            ix.st(reVar);
        }
        List<lg> list = c0201st.eb;
        if (list != null && list.size() > 0) {
            Iterator<lg> it = c0201st.eb.iterator();
            while (it.hasNext()) {
                ix.st(it.next());
            }
        }
        if (c0201st.mi != null) {
            ix.st(c0201st.mi);
        }
        ix.st(c0201st.re);
        if (c0201st.dm == null) {
            ix.st(new com.byazt.oa.ix());
        } else {
            ix.st(c0201st.dm);
        }
        this.st = ix.st();
    }

    public void st(Context context, boolean z) {
        com.byazt.jt.st.ix(true);
        if (st(context) || (!q.st(context) && z)) {
            mi.st().st(this.l, context).k();
            mi.st().st(this.l, context).st();
        }
        if (q.st(context)) {
            mi.st().st(this.l, context).k();
            mi.st().st(this.l, context).st();
        }
    }

    public static void st() {
        com.byazt.fa.l.st(l.st.DEBUG);
    }

    public com.byazt.rf.ix st(String str, String str2, String str3) {
        return new com.byazt.rf.ix(this.st, str, str2, str3);
    }

    private static boolean st(Context context) {
        String ix = q.ix(context);
        if (ix != null) {
            return ix.endsWith(":push") || ix.endsWith(":pushservice");
        }
        return false;
    }
}
