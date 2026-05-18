package ms.bz.bd.c.Pgl;

import com.google.common.base.Ascii;
import java.io.BufferedInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pbln {
    private static final String st;

    static {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "8f00b5", new byte[]{Ascii.DC2, 56, 2, 26, 96});
        st = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fb6ca6", new byte[]{99, 116, 122, Ascii.EM, 90});
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00f6 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:23:0x00f6, B:28:0x00ff, B:36:0x00e1, B:4:0x000c, B:6:0x0045, B:8:0x004b, B:13:0x0053, B:14:0x0068, B:16:0x006f, B:18:0x0073, B:20:0x00ad, B:30:0x00b3), top: B:3:0x000c, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String st(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pbln.st(android.content.Context):java.lang.String");
    }

    private static String st(BufferedInputStream bufferedInputStream) {
        int read;
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                }
            } catch (Exception unused) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "af79b2", new byte[]{117, 109, 71});
            }
        } while (read >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
    
        if (r3 == null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String st(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pbln.st(java.lang.String):java.lang.String");
    }
}
