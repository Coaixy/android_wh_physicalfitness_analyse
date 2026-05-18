package ms.bz.bd.c.Pgl;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblh {
    private static final String st = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "5c2f99", new byte[]{Ascii.DC4, 115, 78, 17, 3, Base64.padSymbol, 37, 77, 113});
    private static final String ix = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "5da33d", new byte[]{12, 103, 0, 67, Ascii.ESC, 114, 36, SignedBytes.MAX_POWER_OF_TWO});
    private static final String l = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "210bd9", new byte[]{5, 54, 66, 2, 78, 60, 52, 3});
    private static final String k = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "5b688c", new byte[]{52, 99});
    private static final String eb = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "a52d56", new byte[]{120, 32});
    private static final String re = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "d8bb5d", new byte[]{115, 46});
    private static final String mi = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "f58dd1", new byte[]{122, 54, 83});
    private static final String dm = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "462f1a", new byte[]{40, Base64.padSymbol, 79});
    private static final String lg = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "5905b0", new byte[]{39, 52, 81, 68});
    private static final FileFilter m = new pgla();

    public class pgla implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f1d2ff", new byte[]{116, 35, 2, 125, 9, 60, 60, 45}), file.getName());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (r4 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.HashMap<java.lang.String, java.lang.String> ix() {
        /*
            r0 = 0
            r1 = 1
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = 0
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L68
            java.lang.String r9 = "b59ea2"
            r5 = 13
            byte[] r10 = new byte[r5]     // Catch: java.lang.Throwable -> L68
            r10 = {x0072: FILL_ARRAY_DATA , data: [60, 39, 88, 30, 93, 106, 98, 4, 125, 60, 125, 49, 69} // fill-array     // Catch: java.lang.Throwable -> L68
            r5 = 16777217(0x1000001, float:2.350989E-38)
            r6 = 0
            r7 = 0
            java.lang.Object r5 = com.volcengine.mobsecBiz.matrix.pgla.a(r5, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L68
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L68
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L69
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L69
        L27:
            java.lang.String r3 = r5.readLine()     // Catch: java.lang.Throwable -> L66
            if (r3 != 0) goto L34
            r5.close()     // Catch: java.lang.Throwable -> L30
        L30:
            r4.close()     // Catch: java.lang.Throwable -> L71
            goto L71
        L34:
            java.lang.String r10 = "8eddc5"
            byte[] r11 = new byte[r1]     // Catch: java.lang.Throwable -> L66
            r6 = 115(0x73, float:1.61E-43)
            r11[r0] = r6     // Catch: java.lang.Throwable -> L66
            r6 = 16777217(0x1000001, float:2.350989E-38)
            r7 = 0
            r8 = 0
            java.lang.Object r6 = com.volcengine.mobsecBiz.matrix.pgla.a(r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L66
            r7 = 2
            java.lang.String[] r3 = r3.split(r6, r7)     // Catch: java.lang.Throwable -> L66
            int r6 = r3.length     // Catch: java.lang.Throwable -> L66
            if (r6 < r7) goto L27
            r6 = r3[r0]     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Throwable -> L66
            r3 = r3[r1]     // Catch: java.lang.Throwable -> L66
            java.lang.String r3 = r3.trim()     // Catch: java.lang.Throwable -> L66
            java.lang.Object r7 = r2.get(r6)     // Catch: java.lang.Throwable -> L66
            if (r7 != 0) goto L27
            r2.put(r6, r3)     // Catch: java.lang.Throwable -> L66
            goto L27
        L66:
            r3 = r5
            goto L69
        L68:
            r4 = r3
        L69:
            if (r3 == 0) goto L6e
            r3.close()     // Catch: java.lang.Throwable -> L6e
        L6e:
            if (r4 == 0) goto L71
            goto L30
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pblh.ix():java.util.HashMap");
    }

    private static int l() {
        try {
            return new File((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "5e9c25", new byte[]{107, 116, 83, 4, 66, 38, 51, 82, 97, 48, 33, 116, 5, 4, Ascii.DC4, 49, 34, 65, 101, 124, 39, 119, 95, 88})).listFiles(m).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0041, code lost:
    
        if (r10 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String st(java.lang.String r10) {
        /*
            r0 = 0
            r1 = 1
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L3a
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L3a
            boolean r10 = r3.exists()     // Catch: java.lang.Throwable -> L3a
            if (r10 != 0) goto L23
            java.lang.String r8 = "aa1e0a"
            byte[] r9 = new byte[r1]     // Catch: java.lang.Throwable -> L3a
            r10 = 32
            r9[r0] = r10     // Catch: java.lang.Throwable -> L3a
            r4 = 16777217(0x1000001, float:2.350989E-38)
            r5 = 0
            r6 = 0
            java.lang.Object r10 = com.volcengine.mobsecBiz.matrix.pgla.a(r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L3a
            return r10
        L23:
            java.io.FileReader r10 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3a
            r10.<init>(r3)     // Catch: java.lang.Throwable -> L3a
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L38
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L3c
            r3.close()     // Catch: java.lang.Throwable -> L34
        L34:
            r10.close()     // Catch: java.lang.Throwable -> L44
            goto L44
        L38:
            r3 = r2
            goto L3c
        L3a:
            r10 = r2
            r3 = r10
        L3c:
            if (r3 == 0) goto L41
            r3.close()     // Catch: java.lang.Throwable -> L41
        L41:
            if (r10 == 0) goto L44
            goto L34
        L44:
            if (r2 != 0) goto L5b
            byte[] r8 = new byte[r1]
            r10 = 37
            r8[r0] = r10
            r5 = 0
            java.lang.String r7 = "d36e6e"
            r3 = 16777217(0x1000001, float:2.350989E-38)
            r4 = 0
            java.lang.Object r10 = com.volcengine.mobsecBiz.matrix.pgla.a(r3, r4, r5, r7, r8)
            java.lang.String r10 = (java.lang.String) r10
            return r10
        L5b:
            java.lang.String r10 = r2.trim()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pblh.st(java.lang.String):java.lang.String");
    }

    public static String st() {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> ix2 = ix();
            jSONObject.put(lg, l());
            String str3 = null;
            try {
                str = ix2.get(st);
            } catch (Throwable unused) {
                str = null;
            }
            jSONObject.put(k, str == null ? "" : str.trim());
            try {
                str2 = ix2.get(ix);
            } catch (Throwable unused2) {
                str2 = null;
            }
            jSONObject.put(eb, str2 == null ? "" : str2.trim());
            jSONObject.put(mi, st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "bec69e", new byte[]{60, 116, 9, 81, 73, 118, 100, 82, 59, 101, 118, 116, 95, 81, Ascii.US, 97, 117, 65, Utf8.REPLACEMENT_BYTE, 41, 112, 119, 5, 13, 5, 98, 116, Ascii.DC4, 125, 101, 99, 114, Ascii.SYN, 80, 3, 99, 46, 71, 34, 115, 122, 105, Ascii.SYN, 77, 57, Byte.MAX_VALUE, 96, 92, 13, 96, 97, 98, 1})));
            jSONObject.put(dm, st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fe3d9d", new byte[]{56, 116, 89, 3, 73, 119, 96, 82, 107, 55, 114, 116, 15, 3, Ascii.US, 96, 113, 65, 111, 123, 116, 119, 85, 95, 5, 99, 112, Ascii.DC4, 45, 55, 103, 114, 70, 2, 3, 98, 42, 71, 114, 33, 126, 105, 70, Ascii.US, 57, 126, 108, 74, 93, 50, 101, 98, 81})));
            try {
                str3 = ix2.get(l);
            } catch (Throwable unused3) {
            }
            jSONObject.put(re, str3 != null ? str3.trim() : "");
        } catch (Throwable unused4) {
        }
        String jSONObject2 = jSONObject.toString();
        return TextUtils.isEmpty(jSONObject2) ? (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "06979c", new byte[]{58, 41}) : jSONObject2.trim();
    }
}
