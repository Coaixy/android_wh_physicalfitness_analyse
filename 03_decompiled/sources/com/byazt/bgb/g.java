package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 10, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g {
    public static SparseArray<WeakReference<Interpolator>> ix;
    public static final Interpolator st = new LinearInterpolator();

    /* JADX WARN: Removed duplicated region for block: B:142:0x02b2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> com.byazt.zja.st<T> ix(com.byazt.ya.re r26, android.util.JsonReader r27, float r28, com.byazt.bgb.tp<T> r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.g.ix(com.byazt.ya.re, android.util.JsonReader, float, com.byazt.bgb.tp):com.byazt.zja.st");
    }

    private static SparseArray<WeakReference<Interpolator>> st() {
        if (ix == null) {
            ix = new SparseArray<>();
        }
        return ix;
    }

    private static WeakReference<Interpolator> st(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (g.class) {
            weakReference = st().get(i);
        }
        return weakReference;
    }

    private static void st(int i, WeakReference<Interpolator> weakReference) {
        synchronized (g.class) {
            ix.put(i, weakReference);
        }
    }

    public static <T> com.byazt.zja.st<T> st(JsonReader jsonReader, com.byazt.ya.re reVar, float f, tp<T> tpVar, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return ix(reVar, jsonReader, f, tpVar);
        }
        if (z) {
            return st(reVar, jsonReader, f, tpVar);
        }
        return st(jsonReader, f, tpVar);
    }

    private static <T> com.byazt.zja.st<T> st(com.byazt.ya.re reVar, JsonReader jsonReader, float f, tp<T> tpVar) throws IOException {
        Interpolator st2;
        jsonReader.beginObject();
        PointF pointF = null;
        T t = null;
        T t2 = null;
        PointF pointF2 = null;
        PointF pointF3 = null;
        float f2 = 0.0f;
        boolean z = false;
        PointF pointF4 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "e":
                    t = tpVar.ix(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case "i":
                    pointF4 = q.ix(jsonReader, 1.0f);
                    break;
                case "o":
                    pointF = q.ix(jsonReader, 1.0f);
                    break;
                case "s":
                    t2 = tpVar.ix(jsonReader, f);
                    break;
                case "t":
                    f2 = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointF3 = q.ix(jsonReader, f);
                    break;
                case "to":
                    pointF2 = q.ix(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            t = t2;
        } else if (pointF != null && pointF4 != null) {
            st2 = st(pointF, pointF4);
            com.byazt.zja.st<T> stVar = new com.byazt.zja.st<>(reVar, t2, t, st2, f2, null);
            stVar.dm = pointF2;
            stVar.lg = pointF3;
            return stVar;
        }
        st2 = st;
        com.byazt.zja.st<T> stVar2 = new com.byazt.zja.st<>(reVar, t2, t, st2, f2, null);
        stVar2.dm = pointF2;
        stVar2.lg = pointF3;
        return stVar2;
    }

    private static Interpolator st(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.byazt.fn.dm.ix(pointF.x, -1.0f, 1.0f);
        pointF.y = com.byazt.fn.dm.ix(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.byazt.fn.dm.ix(pointF2.x, -1.0f, 1.0f);
        float ix2 = com.byazt.fn.dm.ix(pointF2.y, -100.0f, 100.0f);
        pointF2.y = ix2;
        int st2 = com.byazt.fn.lg.st(pointF.x, pointF.y, pointF2.x, ix2);
        WeakReference<Interpolator> st3 = com.byazt.ya.eb.st() ? null : st(st2);
        Interpolator interpolator = st3 != null ? st3.get() : null;
        if (st3 == null || interpolator == null) {
            try {
                linearInterpolator = com.byazt.ya.iy.st(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = com.byazt.ya.iy.st(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.byazt.ya.eb.st()) {
                try {
                    st(st2, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.byazt.zja.st<T> st(JsonReader jsonReader, float f, tp<T> tpVar) throws IOException {
        return new com.byazt.zja.st<>(tpVar.ix(jsonReader, f));
    }
}
