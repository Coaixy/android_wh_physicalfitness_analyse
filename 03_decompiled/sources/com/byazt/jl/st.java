package com.byazt.jl;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.byazt.hd.ax;
import com.byazt.hx.eb;
import com.byazt.leu.BaseException;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.nmb.st {
    public String eb;
    public final Context ix;
    public String k;
    public final Resources l;
    public String re;

    public st(Context context, int i, String str, String str2, String str3, String str4) {
        super(i, str);
        this.eb = str2;
        this.k = str3;
        this.re = str4;
        Context applicationContext = context.getApplicationContext();
        this.ix = applicationContext;
        this.l = applicationContext.getResources();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0236  */
    /* JADX WARN: Type inference failed for: r13v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.app.Notification ix(com.byazt.leu.BaseException r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 1411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jl.st.ix(com.byazt.leu.BaseException, boolean):android.app.Notification");
    }

    private RemoteViews lg() {
        RemoteViews remoteViews = new RemoteViews(this.ix.getPackageName(), eb.st());
        try {
            if (com.byazt.hx.l.st(this.ix)) {
                remoteViews.setInt(eb.re(), "setBackgroundColor", this.ix.getResources().getColor(eb.f()));
            }
        } catch (Throwable unused) {
        }
        return remoteViews;
    }

    private NotificationCompat.Builder m() {
        String m = com.byazt.hx.k.v().m();
        if (TextUtils.isEmpty(m)) {
            m = com.byazt.hx.l.ix(this.ix);
        }
        try {
            return com.byazt.hx.k.v().ax() != null ? com.byazt.hx.k.v().ax().st(this.ix, m) : new NotificationCompat.Builder(this.ix, m);
        } catch (NoSuchMethodError unused) {
            return new NotificationCompat.Builder(this.ix);
        }
    }

    @Override // com.byazt.nmb.st
    public void st(DownloadInfo downloadInfo) {
        super.st(downloadInfo);
        this.eb = downloadInfo.getSavePath();
        this.k = downloadInfo.getName();
        this.re = downloadInfo.getExtra();
    }

    @Override // com.byazt.nmb.st
    public void st(BaseException baseException, boolean z) {
        if (this.ix == null) {
            return;
        }
        try {
            com.byazt.gxl.l st = com.byazt.hx.k.v().st();
            if (st != null) {
                this.st = st(st, baseException, z);
            } else {
                this.st = ix(baseException, z);
            }
            st(this.st);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.app.Notification st(com.byazt.gxl.l r25, com.byazt.leu.BaseException r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jl.st.st(com.byazt.gxl.l, com.byazt.leu.BaseException, boolean):android.app.Notification");
    }

    private boolean st(BaseException baseException, com.byazt.ytr.st stVar, DownloadInfo downloadInfo) {
        return baseException != null && (baseException.getErrorCode() == 1013 || baseException.getErrorCode() == 1049) && downloadInfo != null && AdBaseConstants.MIME_APK.contains(downloadInfo.getMimeType()) && stVar.st("notification_text_opt", 0) == 1;
    }

    private int st(int i, int i2) {
        if (com.byazt.ytr.st.st(i2).ix("notification_opt_2") == 1) {
            return eb.i();
        }
        if (i == 1 || i == 4) {
            return eb.g();
        }
        if (i == 2) {
            return eb.jf();
        }
        if (i == 3) {
            return eb.i();
        }
        return 0;
    }

    private PendingIntent st(String str, int i, int i2) {
        Pair<Intent, Boolean> ix = com.byazt.hx.k.ix(this.ix, i2);
        Intent intent = (Intent) ix.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        return com.byazt.hx.k.st(this.ix, ix, i2);
    }

    private int st(int i) {
        if (com.byazt.ytr.st.st(i).ix("enable_notification_ui") > 0) {
            return eb.dm();
        }
        return eb.mi();
    }
}
