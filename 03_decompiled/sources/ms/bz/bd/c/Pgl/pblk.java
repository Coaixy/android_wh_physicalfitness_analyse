package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblk {
    private final pblb st;

    public interface pblb {
        void st(String str);
    }

    public class pgla implements Runnable {
        final /* synthetic */ Context st;

        public pgla(Context context) {
            this.st = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            pblt pbltVar;
            e1 e1Var;
            try {
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "479b8e", new byte[]{4, 6, Byte.MAX_VALUE, 37})).equals(pblk.st(pblk.this).toUpperCase())) {
                    new ms.bz.bd.c.Pgl.pgla(this.st).st(pblk.this.st);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b88cb8", new byte[]{91, 15, 106, 32, 120, 6})).equals(pblk.st(pblk.this).toUpperCase())) {
                    new pblp(this.st).st(pblk.this.st);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "583e7a", new byte[]{11, 10, 112, 62})).equals(pblk.st(pblk.this).toUpperCase())) {
                    e1Var = new e1(this.st);
                } else {
                    if (!((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "7cb84f", new byte[]{9, 79, 52, 124, 39, 68, 7})).equals(pblk.st(pblk.this).toUpperCase())) {
                        if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e9ad9a", new byte[]{78, 15, 55})).equals(pblk.st(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fadcbc", new byte[]{81, 70, 37, 37, 112, 81, 74, 115})).equals(pblk.st(pblk.this).toUpperCase())) {
                            return;
                        }
                        pblk.this.getClass();
                        if (pblk.st() || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e581bb", new byte[]{71, 4, 126, 108})).equals(pblk.st(pblk.this).toUpperCase())) {
                            return;
                        }
                        pblk.this.getClass();
                        if (pblk.ix() || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a9510b", new byte[]{67, 26, 107, 118, 58, 91, 69})).equals(pblk.st(pblk.this).toUpperCase())) {
                            return;
                        }
                        if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f62680", new byte[]{91, 17, 111, 109, 49, 8})).equals(pblk.st(pblk.this).toUpperCase())) {
                            pbltVar = new pblt(this.st);
                        } else if (!((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "36c235", new byte[]{15, Ascii.ESC, 36, 105, 32, 13, 2, 54})).equals(pblk.st(pblk.this).toUpperCase())) {
                            return;
                        } else {
                            pbltVar = new pblt(this.st);
                        }
                        pbltVar.st(pblk.this.st);
                        return;
                    }
                    e1Var = new e1(this.st);
                }
                e1Var.st(pblk.this.st);
            } catch (Throwable unused) {
            }
        }
    }

    public pblk(pblb pblbVar) {
        this.st = pblbVar;
    }

    private static String st(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6f53ff", new byte[]{38, 106, 66, 85, 86, 120, 49, 9, 107, 112, 105, 87, 95, 84, 77, 116, 56, 119, 118, 108, 55, 97, 84, 83, 80, 116, 38}));
            return (String) cls.getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "058b47", new byte[]{38, 50, 95}), String.class, String.class).invoke(cls, str, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e71f7f", new byte[]{97, 59, 73, Ascii.FS, 7, 102, 104}));
        } catch (Exception unused) {
            return null;
        }
    }

    private void ix(Context context) {
        new com.byazt.yo.l(new pgla(context), "bd/c/Pgl/pblk").start();
    }

    public static boolean st() {
        String st = st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3fca99", new byte[]{48, 107, 94, Ascii.ETB, 19, 39, 60, 67, 124, 55, 48, 97, Ascii.NAK, Ascii.CAN, 3, 96, 60, 70, 48, 52, 46}));
        return !TextUtils.isEmpty(st) && st.equalsIgnoreCase((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "dff479", new byte[]{83, 86, 48, 101, 37, 11, 72, 116}));
    }

    public static boolean ix() {
        String st = st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3cea58", new byte[]{48, 110, 88, 6, Ascii.EM, 58, 57, 12, 36, 35, 45, 101, 3, Ascii.SYN, Ascii.RS}));
        return (TextUtils.isEmpty(st) || st.equalsIgnoreCase((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "cc8470", new byte[]{103, 111, SignedBytes.MAX_POWER_OF_TWO, 78, 7, 48, 110}))) ? false : true;
    }

    public static String st(pblk pblkVar) {
        pblkVar.getClass();
        return Build.MANUFACTURER.toUpperCase();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x023c, code lost:
    
        if (ix() == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void st(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pblk.st(android.content.Context):void");
    }
}
