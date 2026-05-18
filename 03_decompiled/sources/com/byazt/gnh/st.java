package com.byazt.gnh;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.byazt.bgw.t;
import com.byazt.hd.ax;
import com.byazt.leu.BaseException;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.huawei.hms.ads.dynamicloader.b;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 1007, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements t {
    private boolean l(DownloadInfo downloadInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(downloadInfo.getSavePath());
        String str = File.separator;
        sb.append(str);
        sb.append(downloadInfo.getName());
        String sb2 = sb.toString();
        File file = new File(sb2);
        String st = com.byazt.yr.eb.st(sl.getContext(), com.byazt.hx.l.st(downloadInfo, file), sb2);
        boolean z = false;
        if (!TextUtils.isEmpty(st)) {
            String str2 = st + b.b;
            if (str2.equals(downloadInfo.getName())) {
                return true;
            }
            try {
                z = file.renameTo(new File(downloadInfo.getSavePath() + str + str2));
                if (z) {
                    downloadInfo.setName(str2);
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return z;
    }

    @Override // com.byazt.bgw.t
    public boolean ix(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return com.byazt.cvx.eb.ix(com.byazt.ytr.st.st(downloadInfo.getId()));
        }
        return false;
    }

    @Override // com.byazt.bgw.t
    public void st(DownloadInfo downloadInfo) throws BaseException {
        if (downloadInfo == null || !l(downloadInfo)) {
            return;
        }
        st(sl.getContext(), downloadInfo);
    }

    private void st(Context context, final DownloadInfo downloadInfo) {
        String str = downloadInfo.getSavePath() + File.separator + downloadInfo.getName();
        Cursor query = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id"}, "_data=? ", new String[]{str}, null);
        if (query != null && query.moveToFirst()) {
            downloadInfo.safePutToDBJsonData("file_content_uri", ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), query.getInt(query.getColumnIndex("_id"))).toString());
        } else {
            MediaScannerConnection.scanFile(context, new String[]{str}, new String[]{AdBaseConstants.MIME_APK}, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.byazt.gnh.st.1
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str2, Uri uri) {
                    if (uri != null) {
                        downloadInfo.safePutToDBJsonData("file_content_uri", uri.toString());
                        com.byazt.juy.l.c().st(downloadInfo);
                    }
                }
            });
        }
        com.byazt.eox.re.st(query);
    }
}
