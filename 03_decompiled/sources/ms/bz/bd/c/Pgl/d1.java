package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.os.Build;
import ms.bz.bd.c.Pgl.pblk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class d1 {
    public static String ix = null;
    private static volatile d1 l = null;
    public static volatile boolean st = true;
    private String eb = null;
    private pblk k;

    public class pgla implements pblk.pblb {
        public pgla() {
        }

        @Override // ms.bz.bd.c.Pgl.pblk.pblb
        public final void st(String str) {
            d1.this.eb = str;
        }
    }

    private d1(Context context) {
        try {
            this.k = new pblk(new pgla());
            if (!st || Build.VERSION.SDK_INT > 32) {
                return;
            }
            this.k.st(context);
        } catch (Throwable unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "60714a", new byte[]{40, 39, 71});
        }
    }

    public final String st() {
        String str = ix;
        return str != null ? str : this.eb;
    }

    public static d1 st(Context context) {
        if (l == null) {
            synchronized (d1.class) {
                try {
                    if (l == null) {
                        l = new d1(context);
                    }
                } finally {
                }
            }
        }
        return l;
    }
}
