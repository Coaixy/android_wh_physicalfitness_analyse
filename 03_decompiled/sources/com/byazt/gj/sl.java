package com.byazt.gj;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.byazt.kx.e;
import com.byazt.ni.ix;
import com.byazt.pva.ek;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 28, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl extends l {
    public final List<st> ax;
    public com.byazt.pva.st<Float, Float> c;
    public final RectF dm;
    public com.byazt.pva.st<Float, Float> dw;
    public final com.byazt.ya.dm e;
    public final ek ek;
    public com.byazt.pva.st<Integer, Integer> f;
    public com.byazt.pva.st<Integer, Integer> g;
    public com.byazt.pva.st<Typeface, Typeface> gi;
    public com.byazt.pva.st<Float, Float> i;
    public final com.byazt.ya.re iy;
    public com.byazt.pva.st<Integer, Integer> jf;
    public final Matrix lg;
    public final Paint m;
    public final StringBuilder mi;
    public com.byazt.pva.st<Float, Float> p;
    public com.byazt.pva.st<Integer, Integer> q;
    public final Map<com.byazt.ni.k, List<com.byazt.tj.k>> sl;
    public final LongSparseArray<String> t;
    public final Paint v;
    public com.byazt.pva.st<Float, Float> x;

    @com.byazt.od.st(st = {0, 1, 28, 1334})
    /* renamed from: com.byazt.gj.sl$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ix.st.values().length];
            st = iArr;
            try {
                iArr[ix.st.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[ix.st.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[ix.st.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 28, 1132})
    public static class st {
        public float ix;
        public String st;

        private st() {
            this.st = "";
            this.ix = 0.0f;
        }

        public void st(String str, float f) {
            this.st = str;
            this.ix = f;
        }
    }

    public sl(com.byazt.ya.dm dmVar, dm dmVar2) {
        super(dmVar, dmVar2);
        com.byazt.fu.ix ixVar;
        com.byazt.fu.ix ixVar2;
        com.byazt.fu.st stVar;
        com.byazt.fu.st stVar2;
        this.mi = new StringBuilder(2);
        this.dm = new RectF();
        this.lg = new Matrix();
        int i = 1;
        this.m = new Paint(i) { // from class: com.byazt.gj.sl.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.v = new Paint(i) { // from class: com.byazt.gj.sl.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.sl = new HashMap();
        this.t = new LongSparseArray<>();
        this.ax = new ArrayList();
        this.e = dmVar;
        this.iy = dmVar2.st();
        ek st2 = dmVar2.q().st();
        this.ek = st2;
        st2.st(this);
        st(st2);
        com.byazt.fu.v g = dmVar2.g();
        if (g != null && (stVar2 = g.st) != null) {
            com.byazt.pva.st<Integer, Integer> st3 = stVar2.st();
            this.f = st3;
            st3.st(this);
            st(this.f);
        }
        if (g != null && (stVar = g.ix) != null) {
            com.byazt.pva.st<Integer, Integer> st4 = stVar.st();
            this.g = st4;
            st4.st(this);
            st(this.g);
        }
        if (g != null && (ixVar2 = g.l) != null) {
            com.byazt.pva.st<Float, Float> st5 = ixVar2.st();
            this.i = st5;
            st5.st(this);
            st(this.i);
        }
        if (g == null || (ixVar = g.k) == null) {
            return;
        }
        com.byazt.pva.st<Float, Float> st6 = ixVar.st();
        this.x = st6;
        st6.st(this);
        st(this.x);
    }

    private boolean l(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    @Override // com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        super.ix(canvas, matrix, i);
        com.byazt.ni.ix mi = this.ek.mi();
        com.byazt.ni.l lVar = this.iy.e().get(mi.ix);
        if (lVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        st(mi, matrix);
        if (this.e.dw()) {
            st(mi, matrix, lVar, canvas);
        } else {
            st(mi, lVar, canvas);
        }
        canvas.restore();
    }

    @Override // com.byazt.gj.l, com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        super.st(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.iy.k().width(), this.iy.k().height());
    }

    private void st(com.byazt.ni.ix ixVar, Matrix matrix) {
        com.byazt.pva.st<Integer, Integer> stVar = this.q;
        if (stVar != null) {
            this.m.setColor(stVar.mi().intValue());
        } else {
            com.byazt.pva.st<Integer, Integer> stVar2 = this.f;
            if (stVar2 != null) {
                this.m.setColor(stVar2.mi().intValue());
            } else {
                this.m.setColor(ixVar.dm);
            }
        }
        com.byazt.pva.st<Integer, Integer> stVar3 = this.jf;
        if (stVar3 != null) {
            this.v.setColor(stVar3.mi().intValue());
        } else {
            com.byazt.pva.st<Integer, Integer> stVar4 = this.g;
            if (stVar4 != null) {
                this.v.setColor(stVar4.mi().intValue());
            } else {
                this.v.setColor(ixVar.lg);
            }
        }
        int intValue = ((this.k.st() == null ? 100 : this.k.st().mi().intValue()) * 255) / 100;
        this.m.setAlpha(intValue);
        this.v.setAlpha(intValue);
        com.byazt.pva.st<Float, Float> stVar5 = this.p;
        if (stVar5 != null) {
            this.v.setStrokeWidth(stVar5.mi().floatValue());
            return;
        }
        com.byazt.pva.st<Float, Float> stVar6 = this.i;
        if (stVar6 != null) {
            this.v.setStrokeWidth(stVar6.mi().floatValue());
        } else {
            this.v.setStrokeWidth(ixVar.m * com.byazt.fn.lg.st());
        }
    }

    private st ix(int i) {
        for (int size = this.ax.size(); size < i; size++) {
            this.ax.add(new st());
        }
        return this.ax.get(i - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(com.byazt.ni.ix r21, android.graphics.Matrix r22, com.byazt.ni.l r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            com.byazt.pva.st<java.lang.Float, java.lang.Float> r0 = r8.dw
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.mi()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L15
        L13:
            float r0 = r9.l
        L15:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = com.byazt.fn.lg.st(r22)
            java.lang.String r0 = r9.st
            java.util.List r12 = r8.st(r0)
            int r13 = r12.size()
            int r0 = r9.eb
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            com.byazt.pva.st<java.lang.Float, java.lang.Float> r1 = r8.c
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r1.mi()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L3b:
            float r0 = r0 + r1
        L3c:
            r14 = r0
            goto L4d
        L3e:
            com.byazt.pva.st<java.lang.Float, java.lang.Float> r1 = r8.x
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r1.mi()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L3b
        L4d:
            r15 = 0
            r0 = -1
            r7 = r0
            r6 = r15
        L51:
            if (r6 >= r13) goto Lb2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.t
            if (r0 != 0) goto L61
            r0 = 0
        L5f:
            r2 = r0
            goto L64
        L61:
            float r0 = r0.x
            goto L5f
        L64:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.st(r1, r2, r3, r4, r5, r6)
            r5 = r15
        L75:
            int r0 = r6.size()
            if (r5 >= r0) goto Laf
            java.lang.Object r0 = r6.get(r5)
            com.byazt.gj.sl$st r0 = (com.byazt.gj.sl.st) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = com.byazt.gj.sl.st.st(r0)
            r4 = r24
            r8.st(r4, r9, r7, r1)
            java.lang.String r1 = com.byazt.gj.sl.st.ix(r0)
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.st(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L75
        Laf:
            int r6 = r17 + 1
            goto L51
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gj.sl.st(com.byazt.ni.ix, android.graphics.Matrix, com.byazt.ni.l, android.graphics.Canvas):void");
    }

    private void st(String str, com.byazt.ni.ix ixVar, com.byazt.ni.l lVar, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.byazt.ni.k kVar = this.iy.ek().get(com.byazt.ni.k.st(str.charAt(i), lVar.st(), lVar.l()));
            if (kVar != null) {
                st(kVar, f2, ixVar, canvas);
                canvas.translate((((float) kVar.ix()) * f2 * com.byazt.fn.lg.st()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(com.byazt.ni.ix r19, com.byazt.ni.l r20, android.graphics.Canvas r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.graphics.Typeface r0 = r7.st(r9)
            if (r0 != 0) goto Lf
            return
        Lf:
            java.lang.String r1 = r8.st
            com.byazt.ya.dm r2 = r7.e
            com.byazt.ya.g r2 = r2.c()
            if (r2 == 0) goto L21
            java.lang.String r3 = r18.v()
            java.lang.String r1 = r2.l(r3, r1)
        L21:
            android.graphics.Paint r2 = r7.m
            r2.setTypeface(r0)
            com.byazt.pva.st<java.lang.Float, java.lang.Float> r0 = r7.dw
            if (r0 == 0) goto L35
            java.lang.Object r0 = r0.mi()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L37
        L35:
            float r0 = r8.l
        L37:
            android.graphics.Paint r2 = r7.m
            float r3 = com.byazt.fn.lg.st()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r7.v
            android.graphics.Paint r3 = r7.m
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r7.v
            android.graphics.Paint r3 = r7.m
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r8.eb
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            com.byazt.pva.st<java.lang.Float, java.lang.Float> r3 = r7.c
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r3.mi()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L6b:
            float r2 = r2 + r3
            goto L7c
        L6d:
            com.byazt.pva.st<java.lang.Float, java.lang.Float> r3 = r7.x
            if (r3 == 0) goto L7c
            java.lang.Object r3 = r3.mi()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L6b
        L7c:
            float r3 = com.byazt.fn.lg.st()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r2 / r0
            java.util.List r12 = r7.st(r1)
            int r13 = r12.size()
            r14 = 0
            r0 = -1
            r15 = r0
            r6 = r14
        L92:
            if (r6 >= r13) goto Lde
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r8.t
            if (r0 != 0) goto La2
            r0 = 0
        La0:
            r2 = r0
            goto La5
        La2:
            float r0 = r0.x
            goto La0
        La5:
            r4 = 0
            r16 = 0
            r0 = r18
            r3 = r20
            r5 = r11
            r17 = r6
            r6 = r16
            java.util.List r0 = r0.st(r1, r2, r3, r4, r5, r6)
            r1 = r14
        Lb6:
            int r2 = r0.size()
            if (r1 >= r2) goto Ldb
            java.lang.Object r2 = r0.get(r1)
            com.byazt.gj.sl$st r2 = (com.byazt.gj.sl.st) r2
            int r15 = r15 + 1
            r21.save()
            float r3 = com.byazt.gj.sl.st.st(r2)
            r7.st(r10, r8, r15, r3)
            java.lang.String r2 = com.byazt.gj.sl.st.ix(r2)
            r7.st(r2, r8, r10, r11)
            r21.restore()
            int r1 = r1 + 1
            goto Lb6
        Ldb:
            int r6 = r17 + 1
            goto L92
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gj.sl.st(com.byazt.ni.ix, com.byazt.ni.l, android.graphics.Canvas):void");
    }

    private void st(Canvas canvas, com.byazt.ni.ix ixVar, int i, float f) {
        PointF pointF = ixVar.sl;
        PointF pointF2 = ixVar.t;
        float st2 = com.byazt.fn.lg.st();
        float f2 = (i * ixVar.re * st2) + (pointF == null ? 0.0f : (ixVar.re * 0.6f * st2) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.st[ixVar.k.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface st(com.byazt.ni.l lVar) {
        Typeface mi;
        com.byazt.pva.st<Typeface, Typeface> stVar = this.gi;
        if (stVar != null && (mi = stVar.mi()) != null) {
            return mi;
        }
        Typeface st2 = this.e.st(lVar);
        return st2 != null ? st2 : lVar.k();
    }

    private List<String> st(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void st(String str, com.byazt.ni.ix ixVar, Canvas canvas, float f) {
        int i = 0;
        while (i < str.length()) {
            String st2 = st(str, i);
            i += st2.length();
            st(st2, ixVar, canvas);
            canvas.translate(this.m.measureText(st2) + f, 0.0f);
        }
    }

    private List<st> st(String str, float f, com.byazt.ni.l lVar, float f2, float f3, boolean z) {
        float measureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (z) {
                com.byazt.ni.k kVar = this.iy.ek().get(com.byazt.ni.k.st(charAt, lVar.st(), lVar.l()));
                if (kVar != null) {
                    measureText = ((float) kVar.ix()) * f2 * com.byazt.fn.lg.st();
                }
            } else {
                measureText = this.m.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = measureText + f3;
            if (charAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && charAt != ' ') {
                i++;
                st ix = ix(i);
                if (i3 == i2) {
                    ix.st(str.substring(i2, i4).trim(), (f4 - f7) - ((r9.length() - r7.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    ix.st(str.substring(i2, i3 - 1).trim(), ((f4 - f5) - ((r7.length() - r13.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            ix(i).st(str.substring(i2), f4);
        }
        return this.ax.subList(0, i);
    }

    private void st(com.byazt.ni.k kVar, float f, com.byazt.ni.ix ixVar, Canvas canvas) {
        List<com.byazt.tj.k> st2 = st(kVar);
        for (int i = 0; i < st2.size(); i++) {
            Path k = st2.get(i).k();
            k.computeBounds(this.dm, false);
            this.lg.reset();
            this.lg.preTranslate(0.0f, (-ixVar.mi) * com.byazt.fn.lg.st());
            this.lg.preScale(f, f);
            k.transform(this.lg);
            if (ixVar.v) {
                st(k, this.m, canvas);
                st(k, this.v, canvas);
            } else {
                st(k, this.v, canvas);
                st(k, this.m, canvas);
            }
        }
    }

    private void st(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void st(String str, com.byazt.ni.ix ixVar, Canvas canvas) {
        if (ixVar.v) {
            st(str, this.m, canvas);
            st(str, this.v, canvas);
        } else {
            st(str, this.v, canvas);
            st(str, this.m, canvas);
        }
    }

    private void st(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.byazt.tj.k> st(com.byazt.ni.k kVar) {
        if (this.sl.containsKey(kVar)) {
            return this.sl.get(kVar);
        }
        List<e> st2 = kVar.st();
        int size = st2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.byazt.tj.k(this.e, this, st2.get(i), this.iy));
        }
        this.sl.put(kVar, arrayList);
        return arrayList;
    }

    private String st(String str, int i) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!l(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = codePointAt;
        if (this.t.indexOfKey(j) >= 0) {
            return this.t.get(j);
        }
        this.mi.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            this.mi.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb = this.mi.toString();
        this.t.put(j, sb);
        return sb;
    }
}
