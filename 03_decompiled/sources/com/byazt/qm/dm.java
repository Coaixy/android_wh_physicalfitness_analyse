package com.byazt.qm;

import android.content.Context;
import android.util.Pair;
import com.byazt.ya.sl;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

@com.byazt.od.st(st = {0, 1, 1106, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public final re ix;
    public final mi st;

    public dm(mi miVar, re reVar) {
        this.st = miVar;
        this.ix = reVar;
    }

    @WorkerThread
    private com.byazt.ya.re ix(Context context, String str, String str2) {
        mi miVar;
        Pair<l, InputStream> st;
        if (str2 == null || (miVar = this.st) == null || (st = miVar.st(str)) == null) {
            return null;
        }
        l lVar = (l) st.first;
        InputStream inputStream = (InputStream) st.second;
        sl<com.byazt.ya.re> st2 = lVar == l.ZIP ? com.byazt.ya.mi.st(context, new ZipInputStream(inputStream), str2) : com.byazt.ya.mi.ix(inputStream, str2);
        if (st2.st() != null) {
            return st2.st();
        }
        return null;
    }

    @WorkerThread
    private sl<com.byazt.ya.re> l(Context context, String str, String str2) {
        com.byazt.fn.eb.st("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                k st = this.ix.st(str);
                if (!st.st()) {
                    sl<com.byazt.ya.re> slVar = new sl<>(new IllegalArgumentException(st.k()));
                    try {
                        st.close();
                    } catch (IOException e) {
                        com.byazt.fn.eb.st("LottieFetchResult close failed ", e);
                    }
                    return slVar;
                }
                sl<com.byazt.ya.re> st2 = st(context, str, st.ix(), st.l(), str2);
                StringBuilder sb = new StringBuilder("Completed fetch from network. Success: ");
                sb.append(st2.st() != null);
                com.byazt.fn.eb.st(sb.toString());
                try {
                    st.close();
                } catch (IOException e2) {
                    com.byazt.fn.eb.st("LottieFetchResult close failed ", e2);
                }
                return st2;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e3) {
                        com.byazt.fn.eb.st("LottieFetchResult close failed ", e3);
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            sl<com.byazt.ya.re> slVar2 = new sl<>(e4);
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    com.byazt.fn.eb.st("LottieFetchResult close failed ", e5);
                }
            }
            return slVar2;
        }
    }

    @WorkerThread
    public sl<com.byazt.ya.re> st(Context context, String str, String str2) {
        com.byazt.ya.re ix = ix(context, str, str2);
        if (ix != null) {
            return new sl<>(ix);
        }
        com.byazt.fn.eb.st("Animation for " + str + " not found in cache. Fetching from network.");
        return l(context, str, str2);
    }

    private sl<com.byazt.ya.re> st(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        sl<com.byazt.ya.re> st;
        l lVar;
        mi miVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            com.byazt.fn.eb.st("Received json response.");
            lVar = l.JSON;
            st = st(str, inputStream, str3);
        } else {
            com.byazt.fn.eb.st("Handling zip response.");
            l lVar2 = l.ZIP;
            st = st(context, str, inputStream, str3);
            lVar = lVar2;
        }
        if (str3 != null && st.st() != null && (miVar = this.st) != null) {
            miVar.st(str, lVar);
        }
        return st;
    }

    private sl<com.byazt.ya.re> st(Context context, String str, InputStream inputStream, String str2) throws IOException {
        mi miVar;
        if (str2 != null && (miVar = this.st) != null) {
            return com.byazt.ya.mi.st(context, new ZipInputStream(new FileInputStream(miVar.st(str, inputStream, l.ZIP))), str);
        }
        return com.byazt.ya.mi.st(context, new ZipInputStream(inputStream), (String) null);
    }

    private sl<com.byazt.ya.re> st(String str, InputStream inputStream, String str2) throws IOException {
        mi miVar;
        if (str2 != null && (miVar = this.st) != null) {
            return com.byazt.ya.mi.ix(new FileInputStream(miVar.st(str, inputStream, l.JSON).getAbsolutePath()), str);
        }
        return com.byazt.ya.mi.ix(inputStream, (String) null);
    }
}
