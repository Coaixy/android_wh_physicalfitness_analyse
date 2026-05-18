package com.byazt.zq;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import com.byazt.ea.MultiWebview;
import com.byazt.hd.ax;
import com.byazt.hd.q;
import com.byazt.id.lg;
import com.byazt.nf.mi;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileLock;
import java.util.Arrays;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 859, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static void l(Context context) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        String st = st();
        File file = new File(com.byazt.nt.ix.st(context, TextUtils.isEmpty(st) ? "webview" : "webview_".concat(String.valueOf(st)), 0).getPath(), "webview_data.lock");
        ax.st("TTMultiInitHelper", file.getAbsolutePath());
        if (file.exists()) {
            RandomAccessFile randomAccessFile2 = null;
            try {
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                randomAccessFile = randomAccessFile2;
                th = th2;
            }
            try {
                FileLock tryLock = randomAccessFile.getChannel().tryLock();
                if (tryLock != null) {
                    tryLock.close();
                } else {
                    st(file, file.delete());
                }
                com.byazt.mo.ix.st(randomAccessFile);
            } catch (Exception unused2) {
                randomAccessFile2 = randomAccessFile;
                st(file, file.exists() ? file.delete() : false);
                com.byazt.mo.ix.st(randomAccessFile2);
            } catch (Throwable th3) {
                th = th3;
                com.byazt.mo.ix.st(randomAccessFile);
                throw th;
            }
        }
    }

    public static void st(final Context context) {
        if (context == null) {
            return;
        }
        MultiWebview.k = new com.byazt.qc.st() { // from class: com.byazt.zq.k.1
            @Override // com.byazt.qc.st
            public void st(String str, Throwable th) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("threadName", str);
                    jSONObject.put("record", Arrays.toString(th.getStackTrace()));
                } catch (Exception unused) {
                }
                com.byazt.vl.ax.st().st("webview_init_failed", jSONObject, th);
            }
        };
        com.byazt.xs.l.st(context.getApplicationContext());
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                if (q.st(context)) {
                    mi.st(new lg("tt_webview_file_path") { // from class: com.byazt.zq.k.2
                        @Override // java.lang.Runnable
                        public void run() {
                            k.l(context);
                        }
                    });
                    return;
                }
                String ix = q.ix(context);
                try {
                    if (TextUtils.isEmpty(ix)) {
                        ix = context.getPackageName() + Process.myPid();
                    }
                    WebView.setDataDirectorySuffix(ix);
                } catch (IllegalStateException unused) {
                    st(ix);
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable th) {
            ax.l(th.getMessage());
        }
    }

    private static void st(String str) {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            Field field = (Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix");
            field.setAccessible(true);
            if (TextUtils.isEmpty((String) field.get(cls))) {
                field.set(cls, str);
            }
        } catch (Throwable unused) {
        }
    }

    private static void st(File file, boolean z) {
        if (!z || file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            ax.st(e);
        }
    }

    private static String st() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "android.webkit.WebViewFactory");
            return (String) ((Field) declaredMethod2.invoke(cls, "sDataDirectorySuffix")).get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }
}
