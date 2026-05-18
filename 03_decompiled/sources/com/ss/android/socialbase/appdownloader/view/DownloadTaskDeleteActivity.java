package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.byazt.bgw.dw;
import com.byazt.eox.re;
import com.byazt.frg.st;
import com.byazt.gxl.eb;
import com.byazt.gxl.k;
import com.byazt.gxl.sl;
import com.byazt.gxl.t;
import com.byazt.hd.ax;
import com.byazt.hx.lg;
import com.byazt.juy.Downloader;
import com.byazt.juy.l;
import com.byazt.yon.DownloadInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DownloadTaskDeleteActivity extends Activity {
    private Intent ix;
    private sl st;

    private void ix() {
        Intent intent;
        if (this.st != null || (intent = this.ix) == null) {
            return;
        }
        try {
            final boolean z = false;
            final int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
            final DownloadInfo downloadInfo = Downloader.getInstance(getApplicationContext()).getDownloadInfo(intExtra);
            if (downloadInfo == null) {
                return;
            }
            String title = downloadInfo.getTitle();
            if (TextUtils.isEmpty(title)) {
                ax.ix("DeleteActivity", "Missing appName; skipping handle");
                return;
            }
            String format = String.format(getString(lg.st(this, "tt_appdownloader_notification_download_delete")), title);
            k ix = com.byazt.hx.k.v().ix();
            t st = ix != null ? ix.st(this) : null;
            if (st == null) {
                st = new st(this);
            }
            int st2 = lg.st(this, "tt_appdownloader_tip");
            int st3 = lg.st(this, "tt_appdownloader_label_ok");
            int st4 = lg.st(this, "tt_appdownloader_label_cancel");
            if (com.byazt.ytr.st.st(downloadInfo.getId()).st("cancel_with_net_opt", 0) == 1 && re.dm() && downloadInfo.getCurBytes() != downloadInfo.getTotalBytes()) {
                z = true;
            }
            if (z) {
                st3 = lg.st(this, "tt_appdownloader_label_reserve_wifi");
                st4 = lg.st(this, "tt_appdownloader_label_cancel_directly");
                format = getResources().getString(lg.st(this, "tt_appdownloader_resume_in_wifi"));
            }
            st.st(st2).st(format).st(st3, new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (z) {
                        downloadInfo.setOnlyWifi(true);
                        Downloader.getInstance(DownloadTaskDeleteActivity.this).pause(downloadInfo.getId());
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Downloader.getInstance(DownloadTaskDeleteActivity.this).resume(downloadInfo.getId());
                            }
                        }, 100L);
                    } else {
                        DownloadTaskDeleteActivity.this.st(downloadInfo, intExtra);
                    }
                    DownloadTaskDeleteActivity.this.finish();
                }
            }).ix(st4, new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (z) {
                        DownloadTaskDeleteActivity.this.st(downloadInfo, intExtra);
                    }
                    DownloadTaskDeleteActivity.this.finish();
                }
            }).st(new DialogInterface.OnCancelListener() { // from class: com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    DownloadTaskDeleteActivity.this.finish();
                }
            });
            this.st = st.st();
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        st();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.ix = getIntent();
        ix();
        sl slVar = this.st;
        if (slVar != null && !slVar.ix()) {
            this.st.st();
        } else if (this.st == null) {
            finish();
        }
    }

    private void st() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(DownloadInfo downloadInfo, int i) {
        eb l = com.byazt.hx.k.v().l();
        if (l != null) {
            l.st(downloadInfo);
        }
        dw downloadNotificationEventListener = Downloader.getInstance(l.zw()).getDownloadNotificationEventListener(i);
        if (downloadNotificationEventListener != null) {
            downloadNotificationEventListener.st(10, downloadInfo, "", "");
        }
        if (l.zw() != null) {
            Downloader.getInstance(l.zw()).cancel(i);
        }
    }
}
