package com.byazt.ij;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.byazt.tmb.wy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1280, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final Vibrator eb;
    public Context ix;
    public List<ix> st;
    public final List<Long> l = new ArrayList();
    public final List<Integer> k = new ArrayList();
    public long re = 0;
    public long mi = 0;

    public st(Context context, wy wyVar) {
        this.ix = context;
        this.eb = l.l(context);
        this.st = wyVar.ix();
        st();
    }

    private static float st(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    public void ix() {
        if (!l.st(this.ix) || this.l.isEmpty() || this.k.isEmpty()) {
            return;
        }
        this.eb.vibrate(VibrationEffect.createWaveform(st(this.l), ix(this.k), -1));
    }

    public void l() {
        this.l.clear();
        this.k.clear();
        this.re = 0L;
        this.mi = 0L;
    }

    public void st() {
        l();
        List<ix> list = this.st;
        if (list == null || list.isEmpty()) {
            return;
        }
        Collections.sort(this.st, new Comparator<ix>() { // from class: com.byazt.ij.st.1
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(ix ixVar, ix ixVar2) {
                return Long.compare(ixVar.st(), ixVar2.st());
            }
        });
        Iterator<ix> it = this.st.iterator();
        while (it.hasNext()) {
            long st = r1.st() + it.next().ix();
            if (st > this.mi) {
                this.mi = st;
            }
        }
        for (ix ixVar : this.st) {
            if (this.re < ixVar.st()) {
                st(ixVar.st() - this.re);
            }
            st(ixVar.ix(), ixVar.l(), ixVar.k());
        }
        long j = this.re;
        long j2 = this.mi;
        if (j < j2) {
            st(j2 - j);
        }
    }

    private int[] ix(List<Integer> list) {
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = list.get(i).intValue();
        }
        return iArr;
    }

    private void st(long j) {
        if (j > 0) {
            this.l.add(Long.valueOf(j));
            this.k.add(0);
            this.re += j;
        }
    }

    private void st(long j, float f, float f2) {
        float st = st(f, 0.0f, 1.0f);
        float st2 = st(f2, 0.0f, 1.0f);
        int pow = (int) (((float) Math.pow(st, 1.5d)) * 255.0f);
        int max = Math.max(1, (int) (st2 * ((int) (j / 22))));
        long j2 = j - (max * 20);
        for (int i = 0; i < max; i++) {
            this.l.add(20L);
            this.k.add(Integer.valueOf(pow));
            int i2 = max - 1;
            if (i < i2) {
                this.l.add(Long.valueOf(Math.max(2L, j2 / i2)));
                this.k.add(0);
            }
        }
        this.re += j;
    }

    private long[] st(List<Long> list) {
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            jArr[i] = list.get(i).longValue();
        }
        return jArr;
    }
}
