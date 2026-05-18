package com.byazt.yyx;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.leu.BaseException;
import com.byazt.lkz.st;
import com.byazt.suh.e;
import com.byazt.suh.f;
import com.byazt.suh.g;
import com.byazt.suh.i;
import com.byazt.suh.iy;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public static e ax;
    public static com.byazt.suh.v dm;
    public static i e;
    public static com.byazt.suh.t eb;
    public static com.byazt.suh.sl ek;
    public static com.byazt.suh.ax f;
    public static com.byazt.cv.st g;
    public static g i;
    public static Context ix;
    public static com.byazt.suh.ek iy;
    public static f jf;
    public static com.byazt.suh.l k;
    public static com.byazt.suh.mi l;
    public static com.byazt.lkz.st lg;
    public static com.byazt.suh.ix m;
    public static com.byazt.suh.lg mi;
    public static com.byazt.suh.m p;
    public static iy q;
    public static com.byazt.suh.dm re;
    public static com.byazt.suh.k sl;
    public static final JSONObject st = new JSONObject();
    public static com.byazt.suh.eb t;
    public static com.byazt.gxl.lg v;

    public static String ax() {
        return "1.7.0";
    }

    @NonNull
    public static iy dm() {
        if (q == null) {
            q = new iy() { // from class: com.byazt.yyx.sl.3
            };
        }
        return q;
    }

    public static com.byazt.suh.eb e() {
        return t;
    }

    @NonNull
    public static com.byazt.suh.lg eb() {
        if (mi == null) {
            mi = new com.byazt.syp.ix();
        }
        return mi;
    }

    public static com.byazt.suh.k ek() {
        return sl;
    }

    @NonNull
    public static f f() {
        return jf;
    }

    @NonNull
    public static com.byazt.cv.st g() {
        if (g == null) {
            g = new com.byazt.cv.st() { // from class: com.byazt.yyx.sl.4
                @Override // com.byazt.cv.st
                public void st(Throwable th, String str) {
                }
            };
        }
        return g;
    }

    public static Context getContext() {
        Context context = ix;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Context is null");
    }

    public static com.byazt.suh.m i() {
        return p;
    }

    public static void ix(Context context) {
        if (ix != null || context == null || context.getApplicationContext() == null) {
            return;
        }
        ix = context.getApplicationContext();
    }

    public static com.byazt.suh.sl iy() {
        return ek;
    }

    @NonNull
    public static g jf() {
        if (i == null) {
            i = new g() { // from class: com.byazt.yyx.sl.5
            };
        }
        return i;
    }

    public static com.byazt.suh.dm k() {
        return re;
    }

    @NonNull
    public static com.byazt.suh.t l() {
        if (eb == null) {
            eb = new com.byazt.syp.st();
        }
        return eb;
    }

    @NonNull
    public static JSONObject lg() {
        com.byazt.suh.v vVar = dm;
        return (vVar == null || vVar.st() == null) ? st : dm.st();
    }

    @NonNull
    public static com.byazt.lkz.st m() {
        if (lg == null) {
            lg = new st.C0207st().st();
        }
        return lg;
    }

    public static e mi() {
        return ax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        if (r0 > 29) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r1 != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        return getContext().getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String p() {
        /*
            android.content.Context r0 = getContext()     // Catch: java.lang.Throwable -> L52
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()     // Catch: java.lang.Throwable -> L52
            int r0 = r0.targetSdkVersion     // Catch: java.lang.Throwable -> L52
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L52
            r2 = 29
            if (r1 < r2) goto L29
            if (r0 != r2) goto L18
            boolean r1 = defpackage.bl0.OooO00o()     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L1a
        L18:
            if (r0 <= r2) goto L29
        L1a:
            android.content.Context r0 = getContext()     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = android.os.Environment.DIRECTORY_DOWNLOADS     // Catch: java.lang.Throwable -> L52
            java.io.File r0 = r0.getExternalFilesDir(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L52
            return r0
        L29:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
            r0.<init>()     // Catch: java.lang.Throwable -> L52
            java.io.File r1 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = r1.getPath()     // Catch: java.lang.Throwable -> L52
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Throwable -> L52
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            org.json.JSONObject r1 = lg()     // Catch: java.lang.Throwable -> L52
            java.lang.String r2 = "default_save_dir_name"
            java.lang.String r3 = "ByteDownload"
            java.lang.String r1 = r1.optString(r2, r3)     // Catch: java.lang.Throwable -> L52
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L52
            return r0
        L52:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yyx.sl.p():java.lang.String");
    }

    public static i q() {
        return e;
    }

    public static com.byazt.gxl.lg re() {
        if (v == null) {
            v = new com.byazt.gxl.lg() { // from class: com.byazt.yyx.sl.2
                @Override // com.byazt.gxl.lg
                public void st(DownloadInfo downloadInfo, BaseException baseException, int i2) {
                }
            };
        }
        return v;
    }

    @Nullable
    public static com.byazt.suh.ix sl() {
        return m;
    }

    public static void st(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            throw new IllegalArgumentException("Context is null");
        }
        ix = context.getApplicationContext();
    }

    @Nullable
    public static com.byazt.suh.ek t() {
        return iy;
    }

    public static com.byazt.suh.ax v() {
        return f;
    }

    public static boolean x() {
        return (l == null || re == null || dm == null || m == null || jf == null) ? false : true;
    }

    @NonNull
    public static com.byazt.suh.l ix() {
        if (k == null) {
            k = new com.byazt.suh.l() { // from class: com.byazt.yyx.sl.1
            };
        }
        return k;
    }

    public static void st(@NonNull com.byazt.suh.mi miVar) {
        l = miVar;
    }

    public static void st(@NonNull com.byazt.suh.t tVar) {
        eb = tVar;
    }

    public static void st(@NonNull com.byazt.suh.dm dmVar) {
        re = dmVar;
    }

    public static void st(@NonNull com.byazt.suh.lg lgVar) {
        mi = lgVar;
    }

    public static void st(@NonNull com.byazt.suh.v vVar) {
        dm = vVar;
    }

    public static void st(@NonNull com.byazt.lkz.st stVar) {
        lg = stVar;
    }

    public static void st(@NonNull com.byazt.suh.ix ixVar) {
        m = ixVar;
    }

    public static com.byazt.suh.mi st() {
        return l;
    }

    public static void st(String str) {
        com.byazt.hx.k.v().st(str);
    }

    public static void st(com.byazt.gxl.l lVar) {
        com.byazt.hx.k.v().st(lVar);
    }

    public static void st(f fVar) {
        jf = fVar;
    }

    public static void st(com.byazt.cv.st stVar) {
        g = stVar;
    }

    public static void st(com.byazt.suh.m mVar) {
        p = mVar;
    }
}
