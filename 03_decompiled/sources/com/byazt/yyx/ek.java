package com.byazt.yyx;

import com.byazt.juy.Downloader;
import com.byazt.stf.f;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public static com.byazt.vr.l ix;
    public static com.byazt.vr.k st;

    public static com.byazt.vr.l ix() {
        return ix;
    }

    public static boolean st(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 7 || i == 8;
    }

    public static com.byazt.vr.k st() {
        return st;
    }

    public static void st(com.byazt.vr.k kVar) {
        st = kVar;
    }

    public static void st(com.byazt.vr.l lVar) {
        ix = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public static boolean st(final com.byazt.js.ix ixVar, DownloadInfo downloadInfo, int i, final com.byazt.dmy.dm dmVar, final boolean z, final com.byazt.vr.l lVar) {
        ?? r2;
        if (ixVar == null) {
            com.byazt.uzz.l.st().st("tryReverseWifi nativeModel null");
            return false;
        }
        if (downloadInfo == null) {
            com.byazt.uzz.l.st().st("tryReverseWifi info null");
            return false;
        }
        final int id = downloadInfo.getId();
        if (z) {
            r2 = com.byazt.cvx.eb.l((com.byazt.js.st) ixVar);
        } else {
            r2 = com.byazt.cvx.eb.ix((com.byazt.js.st) ixVar);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("switch_status", Integer.valueOf((int) r2));
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        if (z) {
            com.byazt.lt.st.st().st("cancel_pause_reserve_wifi_switch_status", jSONObject, ixVar);
        } else {
            com.byazt.lt.st.st().st("pause_reserve_wifi_switch_status", jSONObject, ixVar);
        }
        if (r2 == 0 || !st(i) || com.byazt.eox.re.ix(sl.getContext())) {
            return false;
        }
        if (!z && downloadInfo.hasPauseReservedOnWifi()) {
            return false;
        }
        st(new com.byazt.vr.k() { // from class: com.byazt.yyx.ek.1
            @Override // com.byazt.vr.k
            public void ix() {
                ek.st((com.byazt.vr.k) null);
                DownloadInfo downloadInfo2 = Downloader.getInstance(sl.getContext()).getDownloadInfo(id);
                if (downloadInfo2 != null) {
                    downloadInfo2.stopPauseReserveOnWifi();
                }
                if (z) {
                    com.byazt.lt.st.st().st("cancel_pause_reserve_wifi_cancel", ixVar);
                } else {
                    com.byazt.lt.st.st().ix("pause_reserve_wifi_cancel", ixVar);
                }
                dmVar.st(ixVar);
            }

            @Override // com.byazt.vr.k
            public void st() {
                ek.st((com.byazt.vr.k) null);
                DownloadInfo downloadInfo2 = Downloader.getInstance(sl.getContext()).getDownloadInfo(id);
                if (downloadInfo2 != null) {
                    downloadInfo2.startPauseReserveOnWifi();
                    f.st().st(downloadInfo2);
                    if (z) {
                        com.byazt.lt.st.st().st("cancel_pause_reserve_wifi_confirm", ixVar);
                    } else {
                        com.byazt.lt.st.st().ix("pause_reserve_wifi_confirm", ixVar);
                    }
                }
                dmVar.st(ixVar);
            }
        });
        if (z && lVar != null) {
            st(new com.byazt.vr.l() { // from class: com.byazt.yyx.ek.2
                @Override // com.byazt.vr.l
                public void delete() {
                    com.byazt.lt.st.st().st("cancel_pause_reserve_wifi_delete", com.byazt.js.ix.this);
                    lVar.delete();
                }
            });
        }
        if (z) {
            TTDelegateActivity.st(ixVar, "删除");
        } else {
            TTDelegateActivity.ix(ixVar);
        }
        return true;
    }
}
