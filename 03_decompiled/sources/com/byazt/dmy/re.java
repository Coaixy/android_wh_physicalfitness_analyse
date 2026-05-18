package com.byazt.dmy;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements lg {
    public static com.byazt.vr.k st;

    public static com.byazt.vr.k st() {
        return st;
    }

    @Override // com.byazt.dmy.lg
    public boolean st(final com.byazt.js.ix ixVar, int i, final dm dmVar) {
        DownloadInfo ix;
        int st2;
        if (ixVar == null || ixVar.d() || !st(ixVar)) {
            return false;
        }
        if (!TextUtils.isEmpty(ixVar.aa())) {
            ix = com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).st(ixVar.aa(), null, true);
        } else {
            ix = com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).ix(ixVar.st());
        }
        if (ix == null) {
            return false;
        }
        long curBytes = ix.getCurBytes();
        long totalBytes = ix.getTotalBytes();
        if (curBytes <= 0 || totalBytes <= 0 || (st2 = com.byazt.yyx.m.st(ix.getId(), (int) ((curBytes * 100) / totalBytes))) <= st(ixVar.q())) {
            return false;
        }
        st = new com.byazt.vr.k() { // from class: com.byazt.dmy.re.1
            @Override // com.byazt.vr.k
            public void ix() {
                com.byazt.vr.k unused = re.st = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", CommonNetImpl.CANCEL);
                } catch (JSONException e) {
                    ax.st(e);
                }
                com.byazt.lt.st.st().st("pause_optimise", jSONObject, ixVar);
                dmVar.st(ixVar);
            }

            @Override // com.byazt.vr.k
            public void st() {
                com.byazt.vr.k unused = re.st = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                } catch (JSONException e) {
                    ax.st(e);
                }
                com.byazt.lt.st.st().st("pause_optimise", jSONObject, ixVar);
            }
        };
        TTDelegateActivity.ix(ixVar, String.format("已下载%s%%，即将下载完成，是否继续下载？", Integer.valueOf(st2)), "继续", "暂停");
        ixVar.ek(true);
        return true;
    }

    private int st(int i) {
        return com.byazt.ytr.st.st(i).st("pause_optimise_download_percent", 50);
    }

    private boolean st(com.byazt.js.st stVar) {
        return com.byazt.cvx.eb.st(stVar).st("pause_optimise_download_percent_switch", 0) == 1 && stVar.iy();
    }
}
