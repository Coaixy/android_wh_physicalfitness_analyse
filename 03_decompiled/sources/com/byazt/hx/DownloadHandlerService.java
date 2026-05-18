package com.byazt.hx;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import com.byazt.bgw.dw;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import java.io.File;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 108, 1476})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloadHandlerService extends Service {
    public static final String st = "DownloadHandlerService";

    @com.byazt.od.st(st = {0, 1, 108, 590})
    /* renamed from: com.byazt.hx.DownloadHandlerService$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(AdBaseConstants.MIME_APK);
                arrayList.add("mime_type_plg");
                Downloader.getInstance(com.byazt.juy.l.zw()).restartAllFailedDownloadTasks(arrayList);
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 108, 589})
    /* renamed from: com.byazt.hx.DownloadHandlerService$2, reason: invalid class name */
    public static class AnonymousClass2 implements Runnable {
        public final /* synthetic */ com.byazt.gxl.eb ix;
        public final /* synthetic */ dw l;
        public final /* synthetic */ DownloadInfo st;

        public AnonymousClass2(DownloadInfo downloadInfo, com.byazt.gxl.eb ebVar, dw dwVar) {
            this.st = downloadInfo;
            this.ix = ebVar;
            this.l = dwVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            PackageInfo st;
            try {
                File file = new File(this.st.getSavePath(), this.st.getName());
                if (file.exists()) {
                    try {
                        String str = (com.byazt.juy.l.zw() == null || (st = l.st(this.st, file)) == null) ? "" : st.packageName;
                        com.byazt.gxl.eb ebVar = this.ix;
                        if (ebVar != null) {
                            ebVar.st(this.st.getId(), 3, str, -3, this.st.getDownloadTime());
                        }
                        dw dwVar = this.l;
                        if (dwVar != null) {
                            dwVar.st(3, this.st, str, "");
                        }
                    } catch (Exception e) {
                        ax.st(e);
                    }
                }
            } catch (Exception e2) {
                ax.st(e2);
            }
        }
    }

    private native void ix(Context context, DownloadInfo downloadInfo, com.byazt.gxl.eb ebVar, dw dwVar);

    private native void l(Context context, DownloadInfo downloadInfo, com.byazt.gxl.eb ebVar, dw dwVar);

    private static native void st(Context context, int i, boolean z);

    private static native void st(Context context, com.byazt.gxl.eb ebVar, DownloadInfo downloadInfo);

    private static native void st(Context context, DownloadInfo downloadInfo);

    public static native void st(Context context, DownloadInfo downloadInfo, com.byazt.gxl.eb ebVar, dw dwVar);

    private native boolean st(Context context, Intent intent);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
