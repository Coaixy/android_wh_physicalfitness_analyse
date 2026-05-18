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

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements mi {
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
        long st2 = com.byazt.yyx.m.st(ix2.getId(), ix2.getCurBytes(), ix2.getTotalBytes());
        long totalBytes = ix2.getTotalBytes();
        if (st2 >= 0 && totalBytes > 0) {
            if (totalBytes <= st(ixVar.q())) {
                final int i2 = (int) (st2 / 1048576);
                st = new com.byazt.vr.k() { // from class: com.byazt.dmy.ix.1
                    @Override // com.byazt.vr.k
                    public void ix() {
                        com.byazt.vr.k unused = ix.st = null;
                        ix.this.st(i2, i2, ixVar, "apk_size_cancel", CommonNetImpl.CANCEL);
                        dmVar.st(ixVar);
                    }

                    @Override // com.byazt.vr.k
                    public void st() {
                        com.byazt.vr.k unused = ix.st = null;
                        ix.this.st(i2, i2, ixVar, "apk_size_cancel", "confirm");
                    }
                };
                String format = String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", t.st(totalBytes - st2));
                if (lVar != null) {
                    st(new com.byazt.vr.l() { // from class: com.byazt.dmy.ix.2
                        @Override // com.byazt.vr.l
                        public void delete() {
                            com.byazt.vr.k unused = ix.st = null;
                            ix.this.st(i2, i2, ixVar, "apk_size_cancel", Launcher.Method.DELETE_CALLBACK);
                            lVar.delete();
                        }
                    });
                }
                TTDelegateActivity.st(ixVar, format, "继续", "暂停", "删除");
                return true;
            }
        }
        return false;
    }

    private int st(int i) {
        return com.byazt.ytr.st.st(i).st("cancel_pause_optimise_apk_size", 100) * 1048576;
    }

    private boolean st(com.byazt.js.st stVar) {
        return com.byazt.cvx.eb.st(stVar).st("cancel_pause_optimise_apk_retain_switch", 0) == 1 && stVar.iy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, com.byazt.js.ix ixVar, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i2));
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().st("pause_cancel_optimise", jSONObject, ixVar);
    }
}
