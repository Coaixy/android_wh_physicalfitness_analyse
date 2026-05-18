package com.byazt.hv;

import android.os.Build;
import android.os.Environment;
import android.os.FileObserver;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 26, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class qj {
    public static ix re;
    public static String st = Environment.DIRECTORY_DCIM;
    public static String ix = Environment.DIRECTORY_PICTURES;
    public static String l = "Screenshots";
    public static volatile boolean k = false;
    public static volatile boolean eb = false;
    public static long mi = 0;

    public interface st {
        void st(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void eb() {
        File re2;
        if (k || (re2 = re()) == null) {
            return;
        }
        re = ix.st(re2, new st() { // from class: com.byazt.hv.qj.2
            @Override // com.byazt.hv.qj.st
            public void st(String str) {
                long unused = qj.mi = System.currentTimeMillis();
            }
        });
        k = true;
        re2.exists();
        ix ixVar = re;
        if (ixVar != null) {
            ixVar.startWatching();
        }
    }

    public static void ix() {
        eb = true;
        if (!k && jf.getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            com.byazt.id.mi.k(new com.byazt.id.lg("sso") { // from class: com.byazt.hv.qj.1
                @Override // java.lang.Runnable
                public void run() {
                    qj.eb();
                }
            });
        }
    }

    public static long l() {
        return mi;
    }

    private static File re() {
        return null;
    }

    @com.byazt.od.st(st = {0, 1, 26, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT})
    public static final class ix extends FileObserver {
        public st st;

        private ix(String str, int i, st stVar) {
            super(str, i);
            this.st = stVar;
        }

        public static ix st(File file, st stVar) {
            if (file == null || stVar == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 29 ? new ix(file, 256, stVar) : new ix(file.getAbsolutePath(), 256, stVar);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            st stVar = this.st;
            if (stVar != null) {
                stVar.st(str);
            }
        }

        private ix(File file, int i, st stVar) {
            super(file, i);
            this.st = stVar;
        }
    }

    public static void st() {
        if (!eb || k) {
            return;
        }
        try {
            ix();
        } catch (Exception e) {
            com.byazt.hd.ax.k("ScreenShotObserver", "权限检查出错时,异常代码：" + e);
        }
    }
}
