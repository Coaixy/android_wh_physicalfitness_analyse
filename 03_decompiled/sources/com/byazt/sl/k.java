package com.byazt.sl;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static st st(Context context, String str, JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (downloadInfo == null || context == null || jSONObject == null) {
            return null;
        }
        String savePath = downloadInfo.getSavePath();
        if (TextUtils.isEmpty(savePath) || TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(savePath);
        com.byazt.ytr.st st = com.byazt.ytr.st.st(downloadInfo);
        if (str.equals("v1")) {
            return new m(context, st, downloadInfo.getTargetFilePath());
        }
        if (str.equals("v2")) {
            return new v(context, st, file.getAbsolutePath());
        }
        if (str.equals("v3")) {
            return new sl(context, st, file.getAbsolutePath());
        }
        if (str.equals("o1")) {
            return new mi(context, st, file.getAbsolutePath());
        }
        if (str.equals("o2")) {
            return new dm(context, st, file.getAbsolutePath());
        }
        if (str.equals("o3")) {
            String dBJsonString = downloadInfo.getDBJsonString("file_content_uri");
            if (TextUtils.isEmpty(dBJsonString)) {
                return null;
            }
            return new lg(context, st, file.getAbsolutePath(), dBJsonString, downloadInfo.getName());
        }
        if (str.equals("custom")) {
            return new l(context, st, file.getAbsolutePath(), jSONObject);
        }
        if (!str.equals("vbi")) {
            return null;
        }
        return new t(context, st, com.byazt.hx.l.st(downloadInfo.getId(), Downloader.getInstance(context).getDownloadFileUriProvider(downloadInfo.getId()), context, com.byazt.hx.k.v().eb(), new File(downloadInfo.getSavePath() + File.separator + downloadInfo.getName())).toString());
    }

    public static boolean st(Context context, String str, JSONObject jSONObject, com.byazt.ytr.st stVar) {
        st tVar;
        if (context != null && str != null) {
            String ix = com.byazt.hx.l.ix();
            if (!TextUtils.isEmpty(ix) && !TextUtils.isEmpty(str)) {
                if (com.byazt.ho.eb.k() && str.equals("v1")) {
                    tVar = new m(context, stVar, ix);
                } else if (com.byazt.ho.eb.k() && str.equals("v2")) {
                    tVar = new v(context, stVar, ix);
                } else if (com.byazt.ho.eb.k() && str.equals("v3")) {
                    tVar = new sl(context, stVar, ix);
                } else if (com.byazt.ho.eb.eb() && str.equals("o1")) {
                    tVar = new mi(context, stVar, ix);
                } else if (com.byazt.ho.eb.eb() && str.equals("o2")) {
                    tVar = new dm(context, stVar, ix);
                } else if (com.byazt.ho.eb.eb() && str.equals("o3")) {
                    tVar = new lg(context, stVar, ix, ix, ix);
                } else if (com.byazt.ho.eb.k() && str.equals("custom")) {
                    tVar = new l(context, stVar, ix, jSONObject);
                } else {
                    tVar = (com.byazt.ho.eb.k() && str.equals("vbi")) ? new t(context, stVar, ix) : null;
                }
                if (tVar != null && tVar.st()) {
                    return true;
                }
            }
        }
        return false;
    }
}
