package com.byazt.iv;

import android.view.View;
import android.view.ViewGroup;
import com.hihonor.adsdk.base.g.j.e.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 420})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class by {
    public static final int st = com.byazt.hd.i.re(com.byazt.hv.jf.getContext(), "tt_shake_tag_key");
    public static final ConcurrentHashMap<ViewGroup, Object> ix = new ConcurrentHashMap<>();
    public static final Object l = new Object();
    public static volatile boolean k = false;

    private by() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
    
        if (r0.top < r1.top) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6 A[LOOP:1: B:33:0x0090->B:41:0x00d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.by.k():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r0.top < r1.top) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void l() {
        /*
            java.util.concurrent.ConcurrentHashMap<android.view.ViewGroup, java.lang.Object> r0 = com.byazt.iv.by.ix
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L9
            return
        L9:
            android.content.Context r1 = com.byazt.hv.jf.getContext()
            int r1 = com.byazt.iv.tp.eb(r1)
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r4 = r2
            r5 = r3
            r6 = r5
        L20:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L70
            java.lang.Object r7 = r0.next()
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            if (r7 == 0) goto L20
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            boolean r9 = r7.getGlobalVisibleRect(r8)
            if (r9 != 0) goto L3f
            java.util.concurrent.ConcurrentHashMap<android.view.ViewGroup, java.lang.Object> r8 = com.byazt.iv.by.ix
            r8.remove(r7)
            goto L20
        L3f:
            boolean r9 = com.byazt.hv.vr.st(r7)
            if (r9 != 0) goto L4b
            java.util.concurrent.ConcurrentHashMap<android.view.ViewGroup, java.lang.Object> r8 = com.byazt.iv.by.ix
            r8.remove(r7)
            goto L20
        L4b:
            int r9 = r1 / 2
            int r10 = r8.bottom
            if (r10 > r9) goto L54
            int r11 = r9 - r10
            goto L55
        L54:
            r11 = r2
        L55:
            int r8 = r8.top
            if (r8 < r9) goto L5c
            int r12 = r8 - r9
            goto L5d
        L5c:
            r12 = r2
        L5d:
            if (r10 <= r9) goto L63
            if (r8 >= r9) goto L63
            r5 = r7
            goto L70
        L63:
            int r8 = java.lang.Math.min(r12, r11)
            if (r8 >= r4) goto L6c
            r5 = r7
            r4 = r8
            goto L20
        L6c:
            if (r8 != r4) goto L20
            r6 = r7
            goto L20
        L70:
            if (r5 != 0) goto L73
            return
        L73:
            if (r6 == 0) goto L8c
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r5.getGlobalVisibleRect(r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r6.getGlobalVisibleRect(r1)
            int r0 = r0.top
            int r1 = r1.top
            if (r0 >= r1) goto L8c
            goto L8d
        L8c:
            r6 = r5
        L8d:
            java.util.concurrent.ConcurrentHashMap<android.view.ViewGroup, java.lang.Object> r0 = com.byazt.iv.by.ix
            java.lang.Object r1 = r0.get(r6)
            boolean r1 = r1 instanceof com.byazt.rv.l
            if (r1 == 0) goto L9e
            java.lang.Object r1 = r0.get(r6)
            r3 = r1
            com.byazt.rv.l r3 = (com.byazt.rv.l) r3
        L9e:
            r1 = 1
            st(r6, r1)
            r0.clear()
            r0 = 0
            com.byazt.iv.by.k = r0
            if (r3 == 0) goto Lad
            r3.st()
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.by.l():void");
    }

    public static void st(WeakReference<ViewGroup> weakReference, com.byazt.rv.l lVar) {
        if (weakReference == null || lVar == null) {
            return;
        }
        ViewGroup viewGroup = weakReference.get();
        if (!com.byazt.hv.vr.st(viewGroup)) {
            st(viewGroup, false);
            return;
        }
        ix.put(viewGroup, lVar);
        if (k) {
            st(viewGroup, false);
            return;
        }
        synchronized (by.class) {
            try {
                if (k) {
                    st(viewGroup, false);
                } else {
                    k = true;
                    com.byazt.hv.q.re().postDelayed(new Runnable() { // from class: com.byazt.iv.by.1
                        @Override // java.lang.Runnable
                        public void run() {
                            by.l();
                        }
                    }, 50L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean st(View view) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag(st);
        if (tag instanceof Map) {
            Object obj = ((Map) tag).get("is_shake_efficient");
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return false;
    }

    private static void st(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("is_shake_efficient", Boolean.valueOf(z));
        int i = st;
        Object tag = viewGroup.getTag(i);
        if (tag != null) {
            try {
                if (!(tag instanceof HashMap)) {
                    return;
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.k("TTShakeChecker", th.getMessage());
                st(st, th.getMessage());
                return;
            }
        }
        viewGroup.setTag(i, hashMap);
    }

    public static void st(final int i, final String str) {
        com.byazt.vl.ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.iv.by.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("shake_tag", i);
                    jSONObject.put(a.hnadst, str);
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("stats_shake_tag_key").ix(jSONObject.toString());
            }
        }, "stats_shake_tag_key", false);
    }

    public static void st(WeakReference<ViewGroup> weakReference, float f, float f2, long j) {
        if (weakReference == null) {
            return;
        }
        ViewGroup viewGroup = weakReference.get();
        if (com.byazt.hv.vr.st(viewGroup) && st(f, f2, j)) {
            ix.put(viewGroup, l);
            if (k) {
                return;
            }
            synchronized (by.class) {
                try {
                    if (k) {
                        return;
                    }
                    k = true;
                    com.byazt.hv.q.re().postDelayed(new Runnable() { // from class: com.byazt.iv.by.3
                        @Override // java.lang.Runnable
                        public void run() {
                            by.k();
                        }
                    }, 50L);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static boolean st(float f, float f2, long j) {
        if (f == -1.0f) {
            return true;
        }
        if (f < 0.0f) {
            return false;
        }
        if (f == 0.0f && f2 == 2.1474836E9f) {
            return true;
        }
        if (f2 <= f) {
            return false;
        }
        float currentTimeMillis = (System.currentTimeMillis() - j) / 1000.0f;
        return currentTimeMillis >= f && currentTimeMillis <= f2;
    }
}
