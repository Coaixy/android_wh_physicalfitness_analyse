package com.byazt.eg;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import com.byakv.z.SoftDecTool;
import com.byazt.hd.ax;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 154, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static String st;
    public static mi v;
    public static AtomicBoolean ix = new AtomicBoolean(false);
    public static final AtomicBoolean l = new AtomicBoolean(false);
    public static final AtomicBoolean k = new AtomicBoolean(false);
    public static String eb = "";
    public static long re = 0;
    public static int mi = 0;
    public static ix dm = null;
    public static volatile DisplayManager.DisplayListener lg = null;
    public static volatile boolean m = false;
    public static final AtomicBoolean sl = new AtomicBoolean(false);

    public static int dm() {
        return mi;
    }

    public static String eb() {
        mi miVar = v;
        if (miVar != null) {
            return miVar.ix();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public static void ix(Handler handler) {
        if (!lg.ix() || m || l() == null) {
            return;
        }
        m = true;
        if (lg == null) {
            lg = new DisplayManager.DisplayListener() { // from class: com.byazt.eg.re.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int i) {
                    if (i != 0) {
                        try {
                            re.st(1003, new Object[]{Integer.valueOf(i), re.l()});
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int i) {
                    if (i != 0) {
                        try {
                            re.st(1005, new Object[]{Integer.valueOf(i), re.l()});
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int i) {
                    if (i != 0) {
                        try {
                            re.st(1004, new Object[]{Integer.valueOf(i), re.l()});
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                    }
                }
            };
        }
        ((DisplayManager) l().getSystemService(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL)).registerDisplayListener(lg, handler);
    }

    public static boolean k() {
        mi miVar = v;
        if (miVar != null) {
            return miVar.l();
        }
        return false;
    }

    public static Context l() {
        mi miVar = v;
        if (miVar != null) {
            return miVar.st();
        }
        return null;
    }

    public static long mi() {
        return re;
    }

    public static dm re() {
        mi miVar = v;
        if (miVar != null) {
            return miVar.k();
        }
        return null;
    }

    public static void st(mi miVar) {
        v = miVar;
    }

    public static void st() {
        try {
            Context l2 = l();
            if (!k() || l.getAndSet(true) || l2 == null) {
                return;
            }
            if (dm != null) {
                ix.st((Application) l2).ix((Application) l2);
                dm = null;
            }
            if (lg != null) {
                ((DisplayManager) l2.getSystemService(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL)).unregisterDisplayListener(lg);
                m = false;
                lg = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public static String ix(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stts", 3);
            jSONObject.put("exception:", th.toString());
            jSONObject.put("stacktrace:", Arrays.toString(th.getStackTrace()));
            jSONObject.put("cause:", String.valueOf(th.getCause()));
            eb = Base64.encodeToString(jSONObject.toString().getBytes("UTF-8"), 0);
        } catch (Throwable th2) {
            ax.st(th2);
            eb = "eyJzdHRzIjozfQ==";
        }
        return eb;
    }

    public static String ix() {
        if (st == null) {
            Object st2 = st(1011, new Object[0]);
            if (st2 instanceof String) {
                st = (String) st2;
            }
        }
        String str = st;
        return str != null ? str : "";
    }

    @DungeonFlag
    public static String st(final long j) {
        if (lg.ix() && v != null) {
            final Handler st2 = com.byazt.hd.lg.st();
            final dm re2 = re();
            AtomicBoolean atomicBoolean = sl;
            if (atomicBoolean.get()) {
                if (TextUtils.isEmpty(eb)) {
                    String gc = SoftDecTool.gc();
                    if (!TextUtils.isEmpty(gc)) {
                        eb = gc;
                    }
                }
                return TextUtils.isEmpty(eb) ? "eyJzdHRzIjoxfQ==" : eb;
            }
            atomicBoolean.set(true);
            st2.post(new Runnable() { // from class: com.byazt.eg.re.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject t;
                    try {
                        if (!re.l.get()) {
                            ix unused = re.dm = ix.st((Application) re.v.st());
                            re.ix(st2);
                        }
                        eb.st(re.v.st());
                        if (SoftDecTool.acs == -1.0d) {
                            SoftDecTool.ua();
                        }
                        AtomicLong atomicLong = new AtomicLong(j);
                        if (re2 != null && !re.k.getAndSet(true)) {
                            atomicLong.set(re2.st());
                        }
                        Object st3 = re.st(1001, new Object[]{re.v.st(), Long.valueOf(atomicLong.get())});
                        if (st3 instanceof String) {
                            String unused2 = re.eb = (String) st3;
                        }
                        if (re2 != null && !re.ix.getAndSet(true)) {
                            JSONObject st4 = com.byazt.cx.st.st().st(re.v.st(), re.v.ix());
                            if (st4 != null && st4.length() > 0) {
                                re2.st("detailed_app_info", st4);
                            }
                            re.ix.set(false);
                        }
                        if (re2 != null && (t = SoftDecTool.t()) != null && t.length() > 0) {
                            re2.st("tc_info", t);
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }
        if (TextUtils.isEmpty(eb)) {
            String gc2 = SoftDecTool.gc();
            if (!TextUtils.isEmpty(gc2)) {
                eb = gc2;
            }
        }
        return TextUtils.isEmpty(eb) ? "eyJzdHRzIjoxfQ==" : eb;
    }

    @DungeonFlag
    public static Object st(int i, Object[] objArr) {
        return SoftDecTool.cn(i, objArr);
    }

    @DungeonFlag
    public static void st(final MotionEvent motionEvent) {
        if (motionEvent == null || !lg.ix() || l() == null) {
            return;
        }
        if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.eg.re.3
                @Override // java.lang.Runnable
                public void run() {
                    re.st(1002, new Object[]{Integer.valueOf(motionEvent.getDeviceId()), re.l()});
                }
            });
        }
    }

    @DungeonFlag
    public static void st(long j, int i) {
        re = j;
        mi = i;
    }

    public static String st(String str, long j, int i, boolean z) {
        try {
            ix ixVar = dm;
            if (ixVar != null) {
                return ixVar.st(str, j, i, z);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String st(String str, String str2) {
        Object st2 = st(1010, new String[]{str, str2});
        return st2 instanceof String ? (String) st2 : str2;
    }
}
