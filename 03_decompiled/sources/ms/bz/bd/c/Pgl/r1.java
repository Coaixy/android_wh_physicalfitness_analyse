package ms.bz.bd.c.Pgl;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Display;
import com.google.common.base.Ascii;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class r1 {
    private static r1 st;
    private DisplayManager eb;
    private final HandlerThread ix;
    private boolean k = false;
    private Context l;
    private pbll re;

    public class pgla implements Runnable {
        public pgla() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (r1.this.l != null) {
                    r1.this.ix.start();
                    Handler handler = new Handler(r1.this.ix.getLooper());
                    r1 r1Var = r1.this;
                    r1Var.eb = (DisplayManager) r1Var.l.getApplicationContext().getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3572f3", new byte[]{38, 62, 87, 86, 85, 37, 41}));
                    if (r1.this.eb != null) {
                        Display[] displays = r1.this.eb.getDisplays();
                        int length = displays.length;
                        if (length > 1) {
                            q1 st = q1.st();
                            st.getClass();
                            String st2 = q1.st(displays);
                            String ix = q1.ix(displays);
                            st.st(length);
                            st.ix();
                            if (!TextUtils.isEmpty(st2)) {
                                st.st(st2);
                            }
                            if (!TextUtils.isEmpty(ix)) {
                                st.ix(ix);
                            }
                        }
                        r1 r1Var2 = r1.this;
                        r1Var2.re = new pbll(r1Var2.eb);
                        r1.this.eb.registerDisplayListener(r1.this.re, handler);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private r1(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.l = applicationContext;
        if (!(applicationContext instanceof Application)) {
            Context ix = ix();
            this.l = ix == null ? this.l : ix;
        }
        this.ix = new HandlerThread((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d432c3", new byte[]{88, 5, 115, 116}));
    }

    private static Application ix() {
        try {
            return (Application) Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "866d0b", new byte[]{40, 58, 65, 2, 0, 124, Utf8.REPLACEMENT_BYTE, 89, 102, 36, 57, 122, 100, 19, Ascii.ESC, 124, 45, Ascii.RS, 115, 45, Ascii.GS, 60, 87, Ascii.NAK, 14, 113})).getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "38287b", new byte[]{33, 47, 83, 94, 13, 123, 36, 56, 115, 120, 46, 51, 66, 77, Ascii.FS, 124, Utf8.REPLACEMENT_BYTE, Ascii.ETB}), null).invoke(null, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void finalize() throws Throwable {
        pbll pbllVar;
        synchronized (this) {
            try {
                DisplayManager displayManager = this.eb;
                if (displayManager != null && (pbllVar = this.re) != null) {
                    displayManager.unregisterDisplayListener(pbllVar);
                }
            } catch (Throwable unused) {
            }
            HandlerThread handlerThread = this.ix;
            if (handlerThread != null) {
                try {
                    handlerThread.quitSafely();
                } catch (Throwable unused2) {
                }
            }
        }
        super.finalize();
    }

    public static r1 st(Context context) {
        r1 r1Var;
        synchronized (r1.class) {
            try {
                if (st == null) {
                    st = new r1(context);
                }
                r1Var = st;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r1Var;
    }

    public final synchronized void st() {
        if (this.k) {
            return;
        }
        this.k = true;
        new com.byazt.yo.l(new pgla(), "z/bd/c/Pgl/r1").start();
    }
}
