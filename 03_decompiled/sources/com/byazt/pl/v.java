package com.byazt.pl;

import android.text.TextUtils;
import android.widget.TextView;
import com.byazt.hd.ax;
import com.byazt.pl.ix;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 265, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public static String ix;
    public static final Set<String> st = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));

    public static double ix(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(3:179|(1:182)|183)(2:208|(1:210)(5:211|185|(5:195|196|197|(3:199|(1:205)(1:202)|203)|206)|193|194))|184|185|(3:187|189|191)|195|196|197|(0)|206) */
    /* JADX WARN: Removed duplicated region for block: B:199:0x046a A[Catch: Exception -> 0x047b, TryCatch #2 {Exception -> 0x047b, blocks: (B:197:0x0460, B:199:0x046a, B:203:0x0474), top: B:196:0x0460 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.byazt.pl.ix.l st(java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, boolean r27, int r28, com.byazt.ft.dm r29, double r30, int r32, double r33, java.lang.String r35, com.byazt.ty.t r36) {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pl.v.st(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.byazt.ft.dm, double, int, double, java.lang.String, com.byazt.ty.t):com.byazt.pl.ix$l");
    }

    public static int[] ix(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.byazt.xf.k.getContext());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean ix() {
        return !TextUtils.isEmpty(ix);
    }

    public static String st(String str) {
        String[] split;
        return (TextUtils.isEmpty(str) || (split = str.split("adx:")) == null || split.length < 2) ? "" : split[1];
    }

    private static ix.l st(ix.l lVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            lVar.st = 0.0f;
            lVar.ix = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = st(str);
            }
            if (TextUtils.isEmpty(str3)) {
                lVar.st = 0.0f;
                lVar.ix = 0.0f;
            } else {
                return st(str3, str2);
            }
        }
        return lVar;
    }

    public static ix.l st(String str, String str2) {
        return st(str, str2, false);
    }

    public static ix.l st(String str, String str2, boolean z) {
        ix.l lVar = new ix.l();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] st2 = st(str, (float) ix(str2), z);
            lVar.st = st2[0];
            lVar.ix = st2[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                lVar.ix = 0.0f;
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return lVar;
    }

    public static int[] st(String str, float f, boolean z) {
        int[] ix2 = ix(str, f, z);
        return new int[]{com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), ix2[0]), com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), ix2[1])};
    }

    public static String st() {
        return ix;
    }
}
