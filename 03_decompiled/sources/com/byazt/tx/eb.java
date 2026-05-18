package com.byazt.tx;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 148, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements View.OnTouchListener {
    public int dm;
    public float eb;
    public float k;
    public boolean lg;
    public com.byazt.fg.dm mi;
    public boolean re;
    public Map<Integer, Float> st = new HashMap();
    public Map<Integer, Float> ix = new HashMap();
    public Map<Integer, Boolean> l = new HashMap();

    public eb(com.byazt.fg.dm dmVar, int i, boolean z) {
        this.mi = dmVar;
        this.dm = i;
        this.lg = z;
    }

    private boolean ix(MotionEvent motionEvent) {
        com.byazt.fg.dm dmVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.k = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.eb = y;
                if (Math.abs(y - this.k) > 10.0f) {
                    this.re = true;
                }
            }
        } else {
            if (!this.re) {
                return false;
            }
            int ix = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), Math.abs(this.eb - this.k));
            if (this.eb - this.k < 0.0f && ix > this.dm && (dmVar = this.mi) != null) {
                dmVar.st();
                this.k = 0.0f;
                this.eb = 0.0f;
                this.re = false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
    
        if (r0 != 6) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean st(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getActionMasked()
            int r1 = r9.getActionIndex()
            int r2 = r9.getPointerId(r1)
            r3 = 1
            if (r0 == 0) goto Ld2
            r4 = 0
            if (r0 == r3) goto L6b
            r5 = 2
            if (r0 == r5) goto L25
            r5 = 3
            if (r0 == r5) goto L20
            r5 = 5
            if (r0 == r5) goto Ld2
            r9 = 6
            if (r0 == r9) goto L6b
            goto Lee
        L20:
            r8.st()
            goto Lee
        L25:
            int r0 = r9.getPointerCount()
            if (r4 >= r0) goto Lee
            int r0 = r9.getPointerId(r4)
            float r1 = r9.getY(r4)
            java.util.Map<java.lang.Integer, java.lang.Float> r2 = r8.st
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r2.get(r5)
            java.lang.Float r2 = (java.lang.Float) r2
            if (r2 == 0) goto L68
            java.util.Map<java.lang.Integer, java.lang.Float> r5 = r8.ix
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Float r7 = java.lang.Float.valueOf(r1)
            r5.put(r6, r7)
            float r2 = r2.floatValue()
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            r2 = 1092616192(0x41200000, float:10.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L68
            java.util.Map<java.lang.Integer, java.lang.Boolean> r1 = r8.l
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.put(r0, r2)
        L68:
            int r4 = r4 + 1
            goto L25
        L6b:
            java.util.Map<java.lang.Integer, java.lang.Boolean> r9 = r8.l
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r9 = r9.get(r0)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            if (r9 == 0) goto Lce
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L80
            goto Lce
        L80:
            java.util.Map<java.lang.Integer, java.lang.Float> r9 = r8.st
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r9 = r9.get(r0)
            java.lang.Float r9 = (java.lang.Float) r9
            java.util.Map<java.lang.Integer, java.lang.Float> r0 = r8.ix
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r9 == 0) goto Lca
            if (r0 == 0) goto Lca
            android.content.Context r1 = com.byazt.xf.k.getContext()
            float r4 = r0.floatValue()
            float r5 = r9.floatValue()
            float r4 = r4 - r5
            float r4 = java.lang.Math.abs(r4)
            int r1 = com.byazt.qh.dm.ix(r1, r4)
            float r0 = r0.floatValue()
            float r9 = r9.floatValue()
            float r0 = r0 - r9
            r9 = 0
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 >= 0) goto Lca
            int r9 = r8.dm
            if (r1 <= r9) goto Lca
            com.byazt.fg.dm r9 = r8.mi
            if (r9 == 0) goto Lca
            r9.st()
        Lca:
            r8.st(r2)
            goto Lee
        Lce:
            r8.st(r2)
            return r4
        Ld2:
            java.util.Map<java.lang.Integer, java.lang.Float> r0 = r8.st
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            float r9 = r9.getY(r1)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r0.put(r4, r9)
            java.util.Map<java.lang.Integer, java.lang.Boolean> r9 = r8.l
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r9.put(r0, r1)
        Lee:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.tx.eb.st(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.lg ? st(motionEvent) : ix(motionEvent);
    }

    private void st(int i) {
        this.st.remove(Integer.valueOf(i));
        this.ix.remove(Integer.valueOf(i));
        this.l.remove(Integer.valueOf(i));
    }

    private void st() {
        this.st.clear();
        this.ix.clear();
        this.l.clear();
    }
}
