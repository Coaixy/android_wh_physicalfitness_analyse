package com.byazt.pm;

import com.byazt.id.v;
import com.byazt.ze.lg;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 688, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Comparable<l>, Runnable {
    public long dm;
    public re k;
    public final Runnable l;
    public static final AtomicInteger st = new AtomicInteger(0);
    public static boolean ix = false;
    public boolean eb = true;
    public boolean re = true;
    public final long mi = System.currentTimeMillis();
    public int lg = 0;
    public int m = 0;

    public l(Runnable runnable) {
        this.l = runnable;
    }

    private void l(boolean z) {
        re reVar = this.k;
        if (reVar != null) {
            reVar.st(this, z);
        }
    }

    public void ix() {
        this.dm = System.currentTimeMillis() - this.mi;
    }

    public int k() {
        return this.lg;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(12:3|4|5|6|7|(1:9)(1:39)|10|(1:14)|15|16|17|(1:19)(2:21|(2:26|(2:28|29)(4:(1:31)(1:35)|32|33|34))(1:25)))(1:44)|43|7|(0)(0)|10|(2:12|14)|15|16|17|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007f, code lost:
    
        com.byazt.hd.ax.ix("BizRunnable", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r19 = this;
            r11 = r19
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            int r2 = r1.getPriority()
            java.lang.Runnable r0 = r11.l
            boolean r3 = r0 instanceof com.byazt.id.lg
            java.lang.String r4 = "BizRunnable"
            if (r3 == 0) goto L2f
            r3 = r0
            com.byazt.id.lg r3 = (com.byazt.id.lg) r3
            int r0 = r3.getPriority()
            r5 = 10
            int r0 = java.lang.Math.min(r0, r5)
            r1.setPriority(r0)     // Catch: java.lang.Throwable -> L24
            r7 = r0
            goto L31
        L24:
            r0 = move-exception
            r5 = r0
            java.lang.Object[] r0 = new java.lang.Object[]{r5}
            com.byazt.hd.ax.ix(r4, r0)
        L2d:
            r7 = r2
            goto L31
        L2f:
            r3 = 0
            goto L2d
        L31:
            com.byazt.id.v r0 = com.byazt.id.v.ix
            boolean r5 = r0.g()
            r6 = 0
            if (r5 == 0) goto L5c
            java.util.concurrent.ThreadPoolExecutor r8 = r0.lg()
            int r8 = r8.getActiveCount()
            java.util.concurrent.ThreadPoolExecutor r0 = r0.m()
            int r0 = r0.getActiveCount()
            long r9 = java.lang.System.currentTimeMillis()
            long r12 = r11.dm
            long r12 = r9 - r12
            long r14 = r11.mi
            long r12 = r12 - r14
            r14 = r0
            r17 = r9
            r9 = r12
            r12 = r17
            goto L61
        L5c:
            r9 = 0
            r8 = r6
            r14 = r8
            r12 = r9
        L61:
            java.lang.Runnable r0 = r11.l
            r0.run()
            long r15 = java.lang.System.currentTimeMillis()
            long r12 = r15 - r12
            boolean r0 = r11.eb
            if (r0 != 0) goto L7a
            int r0 = r11.lg
            r15 = 2
            if (r0 != r15) goto L7a
            java.util.concurrent.atomic.AtomicInteger r0 = com.byazt.pm.l.st
            r0.decrementAndGet()
        L7a:
            r1.setPriority(r2)     // Catch: java.lang.Throwable -> L7e
            goto L87
        L7e:
            r0 = move-exception
            r1 = r0
            java.lang.Object[] r0 = new java.lang.Object[]{r1}
            com.byazt.hd.ax.ix(r4, r0)
        L87:
            r11.l(r6)
            if (r5 != 0) goto L8d
            return
        L8d:
            boolean r0 = r11.st(r9)
            if (r0 != 0) goto L9d
            com.byazt.id.v r0 = com.byazt.id.v.ix
            long r0 = r0.q()
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lc9
        L9d:
            java.lang.String r0 = "event"
            java.lang.Object r0 = com.byazt.zx.l.st(r0)
            com.byazt.ze.lg r0 = (com.byazt.ze.lg) r0
            if (r0 != 0) goto Lad
            java.lang.String r0 = "IEvent service is null"
            com.byazt.hd.ax.ix(r4, r0)
            return
        Lad:
            if (r3 == 0) goto Lb5
            java.lang.String r1 = r3.getName()
        Lb3:
            r6 = r1
            goto Lc0
        Lb5:
            java.lang.Runnable r1 = r11.l
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            goto Lb3
        Lc0:
            r1 = r19
            r2 = r9
            r4 = r12
            r9 = r14
            r10 = r0
            r1.st(r2, r4, r6, r7, r8, r9, r10)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pm.l.run():void");
    }

    public void st(re reVar) {
        this.k = reVar;
    }

    public void ix(boolean z) {
        this.re = z;
    }

    public Runnable st() {
        return this.l;
    }

    private boolean st(long j) {
        return this.m == 1 ? j > v.ix.iy() : j > v.ix.f();
    }

    public boolean l() {
        return this.re;
    }

    private void st(long j, long j2, String str, int i, int i2, int i3, lg lgVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("create_time", this.mi);
            jSONObject.put("is_wrap", this.l instanceof l);
            jSONObject.put("is_oom", ix);
            jSONObject.put("pool_wait_time", j);
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, i);
            jSONObject.put("wait_in_queue", this.dm);
            jSONObject.put("pool_type", this.lg);
            jSONObject.put("origin_pool_type", this.m);
            jSONObject.put("run_cost", j2);
            jSONObject.put("task_name", str);
            jSONObject.put(CrashHianalyticsData.THREAD_NAME, Thread.currentThread().getName());
            v vVar = v.ix;
            jSONObject.put("little_active_count", i2);
            jSONObject.put("big_active_count", i3);
            jSONObject.put("is_crash", vVar.ax());
            jSONObject.put("auto_size", com.byazt.id.mi.eb());
            jSONObject.put("pri_task_in_little", st.get());
            jSONObject.put("core_count", vVar.dm());
            jSONObject.put("max_pool_size", vVar.v());
            jSONObject.put("use_little_pool", vVar.e());
        } catch (Exception unused) {
        }
        lgVar.onStatsEvent("task_run_cost", jSONObject);
    }

    public l(Runnable runnable, re reVar) {
        this.l = runnable;
        this.k = reVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        Class<?> cls = this.l.getClass();
        Class<?> cls2 = lVar.l.getClass();
        if (!cls.isAssignableFrom(cls2) && !cls2.isAssignableFrom(cls)) {
            return 0;
        }
        Runnable runnable = this.l;
        if (!(runnable instanceof Comparable)) {
            return 0;
        }
        Runnable runnable2 = lVar.l;
        if (runnable2 instanceof Comparable) {
            return ((Comparable) runnable).compareTo(runnable2);
        }
        return 0;
    }

    public void st(boolean z) {
        this.eb = z;
    }

    public void st(int i) {
        int i2 = this.lg;
        if (i2 == 0) {
            this.m = i;
        } else {
            this.m = i2;
        }
        this.lg = i;
    }
}
