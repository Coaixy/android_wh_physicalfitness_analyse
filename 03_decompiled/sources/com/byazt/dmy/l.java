package com.byazt.dmy;

import android.text.TextUtils;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.Launcher;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements mi {
    public static com.byazt.vr.l ix;
    public static com.byazt.vr.k st;

    public static com.byazt.vr.l ix() {
        return ix;
    }

    public static com.byazt.vr.k st() {
        return st;
    }

    public static void st(com.byazt.vr.l lVar) {
        ix = lVar;
    }

    @Override // com.byazt.dmy.mi
    public boolean st(final com.byazt.js.ix ixVar, int i, final dm dmVar, final com.byazt.vr.l lVar) {
        DownloadInfo ix2;
        String format;
        if (ixVar == null || !st(ixVar)) {
            return false;
        }
        if (!TextUtils.isEmpty(ixVar.aa())) {
            ix2 = com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).st(ixVar.aa(), null, true);
        } else {
            ix2 = com.byazt.mk.m.st(com.byazt.yyx.sl.getContext()).ix(ixVar.st());
        }
        if (ix2 == null) {
            return false;
        }
        long curBytes = ix2.getCurBytes();
        long totalBytes = ix2.getTotalBytes();
        if (curBytes < 0 || totalBytes <= 0) {
            return false;
        }
        final int st2 = com.byazt.yyx.m.st(ix2.getId(), (int) ((100 * curBytes) / totalBytes));
        final int i2 = (int) (curBytes / 1048576);
        boolean z = st2 > st(ixVar.q());
        st = new com.byazt.vr.k() { // from class: com.byazt.dmy.l.1
            @Override // com.byazt.vr.k
            public void ix() {
                com.byazt.vr.k unused = l.st = null;
                l.this.st(st2, i2, i2, ixVar, "download_percent_cancel", CommonNetImpl.CANCEL);
                dmVar.st(ixVar);
            }

            @Override // com.byazt.vr.k
            public void st() {
                com.byazt.vr.k unused = l.st = null;
                l.this.st(st2, i2, i2, ixVar, "download_percent_cancel", "confirm");
            }
        };
        String st3 = t.st(com.byazt.yyx.m.st(ixVar.q(), curBytes, totalBytes));
        if (z) {
            format = String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", st3, t.st(totalBytes - curBytes));
        } else {
            format = String.format("该任务已下载%s，即将下载完成，是否继续下载？", st3);
        }
        String str = format;
        if (lVar != null) {
            st(new com.byazt.vr.l() { // from class: com.byazt.dmy.l.2
                @Override // com.byazt.vr.l
                public void delete() {
                    com.byazt.vr.k unused = l.st = null;
                    l.this.st(st2, i2, i2, ixVar, "download_percent_cancel", Launcher.Method.DELETE_CALLBACK);
                    lVar.delete();
                }
            });
        }
        TTDelegateActivity.ix(ixVar, str, "继续", "暂停", "删除");
        return true;
    }

    private int st(int i) {
        return com.byazt.ytr.st.st(i).st("cancel_pause_optimise_download_percent_value", 50);
    }

    private boolean st(com.byazt.js.st stVar) {
        return com.byazt.cvx.eb.st(stVar).st("cancel_pause_optimise_download_percent_retain_switch", 0) == 1 && stVar.iy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, int i3, com.byazt.js.ix ixVar, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().st("pause_cancel_optimise", jSONObject, ixVar);
    }
}
