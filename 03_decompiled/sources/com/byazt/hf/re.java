package com.byazt.hf;

import android.os.Handler;
import com.byazt.hd.ax;
import com.byazt.ul.m;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 794, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class re {
    public final com.byazt.ul.eb eb;
    public l l;
    public final com.byazt.qp.ix re;
    public volatile long k = 0;
    public final AtomicInteger st = new AtomicInteger(0);
    public final AtomicInteger ix = new AtomicInteger(0);

    public re(com.byazt.ul.eb ebVar, com.byazt.qp.ix ixVar) {
        this.eb = ebVar;
        this.re = ixVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(List<com.byazt.ul.ix> list, long j, int i, Object obj) {
        ix st;
        try {
            com.byazt.ul.ix ixVar = list.get(0);
            com.byazt.bw.ix.st(com.byazt.qp.ix.st.g(), 1, this.eb);
            if (ixVar.k() == 0) {
                st = com.byazt.go.ix.eb().st(list);
                st(st, list);
                if (st != null) {
                    com.byazt.bw.st.st(list, st.k, this.eb);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<com.byazt.ul.ix> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().mi());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    com.byazt.bw.l.l("_error", "json exception:" + e.getMessage(), this.eb);
                }
                st = com.byazt.go.ix.eb().st(jSONObject);
            }
            ix ixVar2 = st;
            this.ix.decrementAndGet();
            st(ixVar2, list, j, obj, i);
        } catch (Throwable th) {
            com.byazt.bw.l.l("_error", "inner exception:" + th.getMessage(), this.eb);
            com.byazt.bw.ix.st(com.byazt.qp.ix.st.l(), 1, this.eb);
            this.ix.decrementAndGet();
        }
    }

    public void st(List<com.byazt.ul.ix> list, String str, int i, Object obj) {
        this.l = this.re.k();
        long currentTimeMillis = System.currentTimeMillis();
        com.byazt.bw.st.st(list, i, str, this.eb);
        if (this.eb.m() != null) {
            st(list, currentTimeMillis, obj, i);
        } else {
            com.byazt.bw.st.st(list, str);
            st(list, currentTimeMillis, i, obj);
        }
    }

    private void st(final List<com.byazt.ul.ix> list, final long j, final int i, final Object obj) {
        com.byazt.ul.k k = this.eb.k();
        if (k != null) {
            Executor lg = k.lg();
            if (list.get(0).eb() == 1) {
                lg = k.dm();
            }
            if (lg == null) {
                return;
            }
            this.ix.incrementAndGet();
            lg.execute(new com.byazt.bz.ix("csj_log_upload") { // from class: com.byazt.hf.re.1
                @Override // java.lang.Runnable
                public void run() {
                    re.this.ix(list, j, i, obj);
                }
            });
        }
    }

    private void st(ix ixVar, List<com.byazt.ul.ix> list) {
        if (ixVar == null || !ixVar.st) {
            return;
        }
        List<com.byazt.ul.l> st = com.byazt.go.st.st();
        if (list == null || st == null || st.size() == 0) {
            return;
        }
        for (com.byazt.ul.ix ixVar2 : list) {
            if (ixVar2.eb() == 1) {
                String st2 = com.byazt.bw.st.st(ixVar2, this.eb);
                String re = com.byazt.bw.st.re(ixVar2, this.eb);
                for (com.byazt.ul.l lVar : st) {
                    if (lVar != null) {
                        lVar.st(st2, re);
                    }
                }
            }
        }
    }

    private void st(List<com.byazt.ul.ix> list, final long j, final Object obj, final int i) {
        this.ix.incrementAndGet();
        com.byazt.bw.ix.st(com.byazt.qp.ix.st.g(), 1, this.eb);
        try {
            this.eb.m().st(list, new m() { // from class: com.byazt.hf.re.2
                @Override // com.byazt.ul.m
                public void st(List<st> list2) {
                    try {
                        re.this.ix.decrementAndGet();
                        if (list2 == null || list2.size() == 0) {
                            return;
                        }
                        int size = list2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            st stVar = list2.get(i2);
                            if (stVar != null) {
                                re.this.st(stVar.st(), stVar.ix(), j, obj, i);
                            }
                        }
                    } catch (Exception e) {
                        ax.st(e);
                    }
                }
            });
        } catch (Exception e) {
            com.byazt.bw.l.l("_error", "outer exception：" + e.getMessage(), this.eb);
            com.byazt.bw.ix.st(com.byazt.qp.ix.st.l(), 1, this.eb);
            this.ix.decrementAndGet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(ix ixVar, List<com.byazt.ul.ix> list, long j, Object obj, int i) {
        if (i == 78) {
            return;
        }
        if (ixVar != null) {
            int i2 = ixVar.ix;
            if (ixVar.eb) {
                i2 = -1;
            } else if (i2 < 0) {
                i2 = -2;
            }
            if (i2 == 510 || i2 == 511) {
                i2 = -2;
            }
            int i3 = (ixVar.st || ((i2 < 500 || i2 >= 509) && i2 <= 513)) ? i2 : -2;
            if (list != null) {
                list.size();
                this.ix.get();
            }
            st(i3, list, j, obj, i, ixVar);
            return;
        }
        st(-1, list, j, obj, i, (ix) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c9, code lost:
    
        r18.notify();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(int r14, java.util.List<com.byazt.ul.ix> r15, long r16, java.lang.Object r18, int r19, com.byazt.hf.ix r20) {
        /*
            r13 = this;
            r1 = r13
            r0 = r14
            r9 = r15
            r10 = r19
            com.byazt.hf.l r11 = r1.l
            monitor-enter(r18)
            if (r9 == 0) goto Lce
            if (r11 != 0) goto Le
            goto Lce
        Le:
            android.os.Handler r12 = r11.ix()     // Catch: java.lang.Throwable -> L31
            com.byazt.vv.eb r2 = r11.st()     // Catch: java.lang.Throwable -> L31
            com.byazt.vv.ix r8 = r2.st(r14, r15, r10)     // Catch: java.lang.Throwable -> L31
            com.byazt.ul.eb r6 = r1.eb     // Catch: java.lang.Throwable -> L31
            r2 = r14
            r3 = r15
            r4 = r16
            r7 = r20
            com.byazt.bw.st.st(r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L31
            com.byazt.ul.eb r2 = r1.eb     // Catch: java.lang.Throwable -> L31
            com.byazt.ul.k r2 = r2.k()     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L34
            r2.sl()     // Catch: java.lang.Throwable -> L31
            goto L34
        L31:
            r0 = move-exception
            goto Ld0
        L34:
            r3 = -2
            r4 = 72
            if (r0 == r3) goto L95
            r3 = -1
            if (r0 == r3) goto L74
            if (r0 == 0) goto L95
            r2 = 200(0xc8, float:2.8E-43)
            if (r0 == r2) goto L74
            r2 = 509(0x1fd, float:7.13E-43)
            if (r0 == r2) goto L48
            goto Lc7
        L48:
            com.byazt.ul.eb r0 = r1.eb     // Catch: java.lang.Throwable -> L31
            boolean r0 = com.byazt.bw.st.ix(r15, r0)     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto Lc7
            com.byazt.qp.ix r0 = r1.re     // Catch: java.lang.Throwable -> L31
            r2 = 1
            r0.st(r2)     // Catch: java.lang.Throwable -> L31
            r0 = 3
            boolean r2 = r12.hasMessages(r0)     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto Lc7
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31
            long r5 = r1.k     // Catch: java.lang.Throwable -> L31
            long r2 = r2 - r5
            r5 = 15000(0x3a98, double:7.411E-320)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto Lc7
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31
            r1.k = r2     // Catch: java.lang.Throwable -> L31
            r13.st(r0, r5, r12)     // Catch: java.lang.Throwable -> L31
            goto Lc7
        L74:
            com.byazt.qp.ix r0 = r1.re     // Catch: java.lang.Throwable -> L31
            boolean r0 = r0.l()     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L8b
            java.lang.String r0 = "_flush"
            java.lang.String r2 = "send reset error"
            com.byazt.ul.eb r3 = r1.eb     // Catch: java.lang.Throwable -> L31
            com.byazt.bw.l.l(r0, r2, r3)     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = "handle_result"
            r11.st(r4, r0)     // Catch: java.lang.Throwable -> L31
            goto Lc7
        L8b:
            com.byazt.qp.ix r0 = r1.re     // Catch: java.lang.Throwable -> L31
            r2 = 0
            r0.st(r2)     // Catch: java.lang.Throwable -> L31
            r13.st(r12, r15, r11)     // Catch: java.lang.Throwable -> L31
            goto Lc7
        L95:
            if (r2 == 0) goto Lbe
            java.lang.String r3 = "_error"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = "net is available:"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L31
            com.byazt.ul.eb r6 = r1.eb     // Catch: java.lang.Throwable -> L31
            android.content.Context r6 = r6.getContext()     // Catch: java.lang.Throwable -> L31
            boolean r2 = r2.st(r6)     // Catch: java.lang.Throwable -> L31
            r5.append(r2)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = " code:"
            r5.append(r2)     // Catch: java.lang.Throwable -> L31
            r5.append(r14)     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L31
            com.byazt.ul.eb r2 = r1.eb     // Catch: java.lang.Throwable -> L31
            com.byazt.bw.l.l(r3, r0, r2)     // Catch: java.lang.Throwable -> L31
        Lbe:
            com.byazt.qp.ix r0 = r1.re     // Catch: java.lang.Throwable -> L31
            r2 = 2
            r0.st(r2)     // Catch: java.lang.Throwable -> L31
            r13.st(r12, r15, r11)     // Catch: java.lang.Throwable -> L31
        Lc7:
            if (r10 != r4) goto Lcc
            r18.notify()     // Catch: java.lang.Throwable -> L31
        Lcc:
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L31
            return
        Lce:
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L31
            return
        Ld0:
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L31
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hf.re.st(int, java.util.List, long, java.lang.Object, int, com.byazt.hf.ix):void");
    }

    private void st(Handler handler, List<com.byazt.ul.ix> list, l lVar) {
        boolean k = lVar.k();
        boolean ix = com.byazt.bw.st.ix(list, this.eb);
        if (k && ix) {
            if (handler.hasMessages(3)) {
                handler.removeMessages(3);
            }
            this.st.set(0);
            this.k = 0L;
            com.byazt.bw.l.l("_flush", "send reset busy", this.eb);
            com.byazt.bw.ix.st(com.byazt.qp.ix.st.k(), 1, this.eb);
            lVar.st(72, "handle_result");
        }
    }

    public void st(int i, long j, Handler handler) {
        if (handler == null) {
            com.byazt.bw.l.l("_error", "mHandler == null", this.eb);
            return;
        }
        if (i != 3) {
            com.byazt.bw.l.l("_error", "sendBusyMsg error state", this.eb);
            return;
        }
        if (handler.hasMessages(i)) {
            handler.removeMessages(i);
        }
        long j2 = (((r1 - 1) % 4) + 1) * j;
        com.byazt.bw.l.l("_error", "sendBusyMsg:" + i + "  retryCount:" + this.st.incrementAndGet() + " delayTime:" + (j2 / 1000), this.eb);
        handler.sendEmptyMessageDelayed(i, j2);
    }
}
