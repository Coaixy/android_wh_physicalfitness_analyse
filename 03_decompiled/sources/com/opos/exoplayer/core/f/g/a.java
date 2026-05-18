package com.opos.exoplayer.core.f.g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import com.opos.exoplayer.core.f.c;
import com.opos.exoplayer.core.f.d;
import com.opos.exoplayer.core.f.f;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import java.nio.charset.Charset;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private static final int f7779a = y.f("styl");
    private static final int b = y.f("tbox");
    private final p c;
    private boolean d;
    private int e;
    private int f;
    private String g;
    private float h;
    private int i;

    public a(List<byte[]> list) {
        super("Tx3gDecoder");
        this.c = new p();
        a(list);
    }

    private static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    @Override // com.opos.exoplayer.core.f.c
    public d a(byte[] bArr, int i, boolean z) {
        this.c.a(bArr, i);
        String a2 = a(this.c);
        if (a2.isEmpty()) {
            return b.f7780a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a2);
        a(spannableStringBuilder, this.e, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.f, -1, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.g, C.SANS_SERIF_NAME, 0, spannableStringBuilder.length(), 16711680);
        float f = this.h;
        while (this.c.b() >= 8) {
            int d = this.c.d();
            int o = this.c.o();
            int o2 = this.c.o();
            if (o2 == f7779a) {
                a(this.c.b() >= 2);
                int h = this.c.h();
                for (int i2 = 0; i2 < h; i2++) {
                    a(this.c, spannableStringBuilder);
                }
            } else if (o2 == b && this.d) {
                a(this.c.b() >= 2);
                f = y.a(this.c.h() / this.i, 0.0f, 0.95f);
            }
            this.c.c(d + o);
        }
        return new b(new com.opos.exoplayer.core.f.b(spannableStringBuilder, null, f, 0, 0, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
    }

    private static String a(p pVar) {
        char f;
        a(pVar.b() >= 2);
        int h = pVar.h();
        if (h == 0) {
            return "";
        }
        return pVar.a(h, Charset.forName((pVar.b() < 2 || !((f = pVar.f()) == 65279 || f == 65534)) ? "UTF-8" : "UTF-16"));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(android.text.SpannableStringBuilder r5, int r6, int r7, int r8, int r9, int r10) {
        /*
            if (r6 == r7) goto L4d
            r7 = r10 | 33
            r10 = r6 & 1
            r0 = 0
            r1 = 1
            if (r10 == 0) goto Lc
            r10 = r1
            goto Ld
        Lc:
            r10 = r0
        Ld:
            r2 = r6 & 2
            if (r2 == 0) goto L13
            r2 = r1
            goto L14
        L13:
            r2 = r0
        L14:
            if (r10 == 0) goto L26
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            if (r2 == 0) goto L22
            r4 = 3
            r3.<init>(r4)
        L1e:
            r5.setSpan(r3, r8, r9, r7)
            goto L2f
        L22:
            r3.<init>(r1)
            goto L1e
        L26:
            if (r2 == 0) goto L2f
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r4 = 2
            r3.<init>(r4)
            goto L1e
        L2f:
            r6 = r6 & 4
            if (r6 == 0) goto L34
            goto L35
        L34:
            r1 = r0
        L35:
            if (r1 == 0) goto L3f
            android.text.style.UnderlineSpan r6 = new android.text.style.UnderlineSpan
            r6.<init>()
            r5.setSpan(r6, r8, r9, r7)
        L3f:
            if (r1 != 0) goto L4d
            if (r10 != 0) goto L4d
            if (r2 != 0) goto L4d
            android.text.style.StyleSpan r6 = new android.text.style.StyleSpan
            r6.<init>(r0)
            r5.setSpan(r6, r8, r9, r7)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.f.g.a.a(android.text.SpannableStringBuilder, int, int, int, int, int):void");
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    private void a(p pVar, SpannableStringBuilder spannableStringBuilder) {
        a(pVar.b() >= 12);
        int h = pVar.h();
        int h2 = pVar.h();
        pVar.d(2);
        int g = pVar.g();
        pVar.d(1);
        int o = pVar.o();
        a(spannableStringBuilder, g, this.e, h, h2, 0);
        b(spannableStringBuilder, o, this.f, h, h2, 0);
    }

    private void a(List<byte[]> list) {
        String str = C.SANS_SERIF_NAME;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.e = bArr[24];
            this.f = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            if ("Serif".equals(new String(bArr, 43, bArr.length - 43))) {
                str = C.SERIF_NAME;
            }
            this.g = str;
            int i = bArr[25] * Ascii.DC4;
            this.i = i;
            boolean z = (bArr[0] & 32) != 0;
            this.d = z;
            if (z) {
                float f = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i;
                this.h = f;
                this.h = y.a(f, 0.0f, 0.95f);
                return;
            }
        } else {
            this.e = 0;
            this.f = -1;
            this.g = C.SANS_SERIF_NAME;
            this.d = false;
        }
        this.h = 0.85f;
    }

    private static void a(boolean z) {
        if (!z) {
            throw new f("Unexpected subtitle format.");
        }
    }
}
