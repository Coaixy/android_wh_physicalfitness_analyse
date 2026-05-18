package com.byazt.bk;

import android.os.Handler;
import java.net.InetAddress;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 182, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public final Handler ix;
    public final Handler l;
    public final com.byazt.eox.dm<String, ix> st;

    @com.byazt.od.st(st = {0, 1, 182, 877})
    public static class ix {
        public long ix;
        public List<InetAddress> st;

        private ix() {
        }
    }

    @com.byazt.od.st(st = {0, 1, 182, 117})
    /* renamed from: com.byazt.bk.l$l, reason: collision with other inner class name */
    public static class C0127l {
        public static final l st = new l();
    }

    public interface st {
        void st(String str, List<InetAddress> list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(14:1|2|a|(2:8|(1:(2:11|12)(1:14)))|15|(6:19|20|(3:36|37|38)|(3:28|29|(2:31|32)(1:33))|29|(0)(0))|45|(1:22)|36|37|38|(4:25|28|29|(0)(0))|29|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        r10 = r2.st;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0076, code lost:
    
        com.byazt.hd.ax.st(r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #2 {all -> 0x003a, blocks: (B:2:0x0000, B:3:0x000a, B:8:0x0016, B:11:0x0034, B:15:0x003d, B:17:0x0054, B:22:0x0066, B:25:0x007b, B:28:0x0082, B:29:0x008a, B:31:0x0091, B:35:0x0088, B:36:0x006c, B:41:0x0076, B:44:0x0060, B:49:0x0097, B:38:0x0070, B:5:0x000b, B:6:0x0013, B:20:0x005a), top: B:1:0x0000, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix(final java.lang.String r8, final com.byazt.bk.l.st r9, long r10) {
        /*
            r7 = this;
            android.net.Uri r0 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = r0.getHost()     // Catch: java.lang.Throwable -> L3a
            com.byazt.eox.dm<java.lang.String, com.byazt.bk.l$ix> r1 = r7.st     // Catch: java.lang.Throwable -> L3a
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3a
            com.byazt.eox.dm<java.lang.String, com.byazt.bk.l$ix> r2 = r7.st     // Catch: java.lang.Throwable -> L95
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L95
            com.byazt.bk.l$ix r2 = (com.byazt.bk.l.ix) r2     // Catch: java.lang.Throwable -> L95
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L3d
            com.byazt.ytr.st r1 = com.byazt.ytr.st.l()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = "dns_expire_min"
            r4 = 10
            int r1 = r1.st(r3, r4)     // Catch: java.lang.Throwable -> L3a
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3a
            long r5 = r2.ix     // Catch: java.lang.Throwable -> L3a
            long r3 = r3 - r5
            r5 = 60000(0xea60, float:8.4078E-41)
            int r1 = r1 * r5
            long r5 = (long) r1     // Catch: java.lang.Throwable -> L3a
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L3d
            if (r9 == 0) goto L3c
            java.util.List<java.net.InetAddress> r10 = r2.st     // Catch: java.lang.Throwable -> L3a
            r9.st(r8, r10)     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L3a:
            r8 = move-exception
            goto L98
        L3c:
            return
        L3d:
            com.byazt.bk.l$2 r1 = new com.byazt.bk.l$2     // Catch: java.lang.Throwable -> L3a
            r1.<init>()     // Catch: java.lang.Throwable -> L3a
            android.os.Handler r3 = r7.l     // Catch: java.lang.Throwable -> L3a
            r3.postDelayed(r1, r10)     // Catch: java.lang.Throwable -> L3a
            com.byazt.ytr.st r10 = com.byazt.ytr.st.l()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r11 = "use_host_dns"
            r3 = 1
            int r10 = r10.st(r11, r3)     // Catch: java.lang.Throwable -> L3a
            if (r10 != r3) goto L63
            com.byazt.bk.re r10 = com.byazt.juy.l.i()     // Catch: java.lang.Throwable -> L3a
            if (r10 == 0) goto L63
            java.util.List r10 = r10.st(r0)     // Catch: java.lang.Throwable -> L5f
            goto L64
        L5f:
            r10 = move-exception
            com.byazt.hd.ax.st(r10)     // Catch: java.lang.Throwable -> L3a
        L63:
            r10 = 0
        L64:
            if (r10 == 0) goto L6c
            boolean r11 = r10.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r11 == 0) goto L79
        L6c:
            com.byazt.bk.re r11 = com.byazt.juy.l.p()     // Catch: java.lang.Throwable -> L3a
            java.util.List r10 = r11.st(r0)     // Catch: java.lang.Throwable -> L75
            goto L79
        L75:
            r11 = move-exception
            com.byazt.hd.ax.st(r11)     // Catch: java.lang.Throwable -> L3a
        L79:
            if (r10 == 0) goto L86
            boolean r11 = r10.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r11 == 0) goto L82
            goto L86
        L82:
            r7.st(r0, r10)     // Catch: java.lang.Throwable -> L3a
            goto L8a
        L86:
            if (r2 == 0) goto L8a
            java.util.List<java.net.InetAddress> r10 = r2.st     // Catch: java.lang.Throwable -> L3a
        L8a:
            android.os.Handler r11 = r7.l     // Catch: java.lang.Throwable -> L3a
            r11.removeCallbacks(r1)     // Catch: java.lang.Throwable -> L3a
            if (r9 == 0) goto L94
            r9.st(r8, r10)     // Catch: java.lang.Throwable -> L3a
        L94:
            return
        L95:
            r8 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L95
            throw r8     // Catch: java.lang.Throwable -> L3a
        L98:
            com.byazt.hd.ax.st(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bk.l.ix(java.lang.String, com.byazt.bk.l$st, long):void");
    }

    private l() {
        this.st = new com.byazt.eox.dm<>(4, 16, false);
        this.ix = new Handler(com.byazt.si.ix.st());
        this.l = new Handler(com.byazt.zrc.eb.st());
    }

    public static l st() {
        return C0127l.st;
    }

    public void st(final String str, final st stVar, final long j) {
        this.ix.post(new Runnable() { // from class: com.byazt.bk.l.1
            @Override // java.lang.Runnable
            public void run() {
                l.this.ix(str, stVar, j);
            }
        });
    }

    private void st(String str, List<InetAddress> list) {
        synchronized (this.st) {
            try {
                ix ixVar = this.st.get(str);
                if (ixVar == null) {
                    ixVar = new ix();
                    this.st.put(str, ixVar);
                }
                ixVar.st = list;
                ixVar.ix = System.currentTimeMillis();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
