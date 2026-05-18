package com.byazt.vr;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.byazt.bgu.re;
import com.byazt.cvx.t;
import com.byazt.cvx.v;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.lkz.ix;
import com.byazt.mk.m;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 188, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static st ix = null;
    public static final String st = "st";
    public String eb;
    public boolean k = false;

    @NonNull
    public CopyOnWriteArrayList<com.byazt.bgu.st> l;
    public ix re;

    /* renamed from: com.byazt.vr.st$st, reason: collision with other inner class name */
    public interface InterfaceC0298st {
        void st();
    }

    private st() {
        ix ixVar = new ix();
        this.re = ixVar;
        this.l = ixVar.st("sp_ad_install_back_dialog", "key_uninstalled_list");
    }

    public static st st() {
        if (ix == null) {
            ix = new st();
        }
        return ix;
    }

    public void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            this.eb = "";
        } else if (TextUtils.equals(this.eb, str)) {
            this.eb = "";
        }
    }

    private boolean st(Activity activity, DownloadInfo downloadInfo, boolean z, InterfaceC0298st interfaceC0298st) {
        if (downloadInfo == null) {
            try {
                if (this.l.isEmpty()) {
                    return false;
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        if (activity != null && !activity.isFinishing()) {
            boolean z2 = true;
            if (downloadInfo != null && this.l.isEmpty()) {
                st(activity, new com.byazt.bgu.st(downloadInfo.getId(), 0L, 0L, downloadInfo.getPackageName(), downloadInfo.getTitle(), null, downloadInfo.getTargetFilePath()), z, interfaceC0298st);
                return true;
            }
            long lastModified = downloadInfo != null ? new File(downloadInfo.getTargetFilePath()).lastModified() : 0L;
            CopyOnWriteArrayList<com.byazt.bgu.st> copyOnWriteArrayList = this.l;
            ListIterator<com.byazt.bgu.st> listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    z2 = false;
                    break;
                }
                com.byazt.bgu.st previous = listIterator.previous();
                if (previous != null && !t.eb(sl.getContext(), previous.k) && t.st(previous.mi)) {
                    if (new File(previous.mi).lastModified() >= lastModified) {
                        st(activity, previous, z, interfaceC0298st);
                    } else {
                        st(activity, new com.byazt.bgu.st(downloadInfo.getId(), 0L, 0L, downloadInfo.getPackageName(), downloadInfo.getTitle(), null, downloadInfo.getTargetFilePath()), z, interfaceC0298st);
                    }
                }
            }
            v.st(st, "tryShowInstallDialog isShow:".concat(String.valueOf(z2)), null);
            return z2;
        }
        return false;
    }

    @MainThread
    public boolean st(Activity activity, boolean z, InterfaceC0298st interfaceC0298st) {
        if (sl.lg().optInt("disable_install_app_dialog") == 1 || this.k) {
            return false;
        }
        return st(activity, st(activity), z, interfaceC0298st);
    }

    public void st(Context context, com.byazt.bgu.st stVar, boolean z, InterfaceC0298st interfaceC0298st) {
        this.l.clear();
        st(context, stVar, interfaceC0298st, z);
        this.k = true;
        m.st(context).l();
        this.re.ix("sp_ad_install_back_dialog", "key_uninstalled_list");
        v.st(st, "tryShowInstallDialog isShow:true", null);
    }

    public DownloadInfo st(Context context) {
        long ix2;
        List<DownloadInfo> successedDownloadInfosWithMimeType;
        DownloadInfo downloadInfo = null;
        try {
            ix2 = m.st(context).ix();
        } catch (Exception e) {
            ax.st(e);
        }
        if (sl.lg().optInt("enable_miniapp_dialog", 0) != 0 && (successedDownloadInfosWithMimeType = Downloader.getInstance(context).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK)) != null && !successedDownloadInfosWithMimeType.isEmpty()) {
            long j = 0;
            for (DownloadInfo downloadInfo2 : successedDownloadInfosWithMimeType) {
                if (downloadInfo2 != null && !t.eb(context, downloadInfo2.getPackageName()) && t.st(downloadInfo2.getTargetFilePath())) {
                    long lastModified = new File(downloadInfo2.getTargetFilePath()).lastModified();
                    if (lastModified >= ix2 && downloadInfo2.getExtra() != null) {
                        try {
                            if (new JSONObject(downloadInfo2.getExtra()).has("isMiniApp") && (j == 0 || lastModified > j)) {
                                downloadInfo = downloadInfo2;
                                j = lastModified;
                            }
                        } catch (Exception e2) {
                            ax.st(e2);
                        }
                    }
                }
            }
            return downloadInfo;
        }
        return null;
    }

    public void st(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        for (int i = 0; i < this.l.size(); i++) {
            com.byazt.bgu.st stVar = this.l.get(i);
            if (stVar != null && stVar.ix == j2) {
                this.l.set(i, new com.byazt.bgu.st(j, j2, j3, str, str2, str3, str4));
                this.re.st("sp_ad_install_back_dialog", "key_uninstalled_list", this.l);
                return;
            }
        }
        this.l.add(new com.byazt.bgu.st(j, j2, j3, str, str2, str3, str4));
        this.re.st("sp_ad_install_back_dialog", "key_uninstalled_list", this.l);
    }

    private void st(final Context context, final com.byazt.bgu.st stVar, final InterfaceC0298st interfaceC0298st, boolean z) {
        final com.byazt.js.ix k = re.st().k(stVar.ix);
        if (k == null) {
            com.byazt.uzz.l.st().st("showBackInstallDialog nativeModel null");
            return;
        }
        sl.l().ix(new ix.st(context).st(z ? "应用安装确认" : "退出确认").ix(String.format("%1$s下载完成，是否立即安装？", TextUtils.isEmpty(stVar.eb) ? "刚刚下载的应用" : stVar.eb)).l("立即安装").k(z ? "暂不安装" : String.format("退出%1$s", context.getResources().getString(context.getApplicationContext().getApplicationInfo().labelRes))).st(false).st(t.st(context, stVar.mi)).st(new ix.InterfaceC0206ix() { // from class: com.byazt.vr.st.1
            @Override // com.byazt.lkz.ix.InterfaceC0206ix
            public void ix(DialogInterface dialogInterface) {
                com.byazt.lt.st.st().ix("backdialog_exit", k);
                InterfaceC0298st interfaceC0298st2 = interfaceC0298st;
                if (interfaceC0298st2 != null) {
                    interfaceC0298st2.st();
                }
                st.this.ix("");
                dialogInterface.dismiss();
            }

            @Override // com.byazt.lkz.ix.InterfaceC0206ix
            public void l(DialogInterface dialogInterface) {
                st.this.ix("");
            }

            @Override // com.byazt.lkz.ix.InterfaceC0206ix
            public void st(DialogInterface dialogInterface) {
                com.byazt.lt.st.st().ix("backdialog_install", k);
                com.byazt.hx.k.st(context, (int) stVar.st);
                dialogInterface.dismiss();
            }
        }).st(1).st());
        com.byazt.lt.st.st().ix("backdialog_show", k);
        this.eb = stVar.k;
    }

    public boolean st(String str) {
        return TextUtils.equals(this.eb, str);
    }

    public void st(com.byazt.js.ix ixVar) {
        if (sl.lg().optInt("enable_open_app_dialog", 0) == 1 && !ixVar.sp() && ixVar.iy() && Build.VERSION.SDK_INT < 34) {
            ixVar.v(true);
            TTDelegateActivity.st(ixVar);
        }
    }
}
