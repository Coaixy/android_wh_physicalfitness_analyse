package com.byazt.yyx;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.byazt.cvx.ax;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ax.st {
    public static st ix = null;
    public static final String st = "st";
    public long k;
    public com.byazt.cvx.ax l = new com.byazt.cvx.ax(Looper.getMainLooper(), this);

    private st() {
    }

    public static st st() {
        if (ix == null) {
            synchronized (st.class) {
                try {
                    if (ix == null) {
                        ix = new st();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public void st(@NonNull DownloadInfo downloadInfo, long j, long j2, String str, String str2, String str3, String str4) {
        int i;
        com.byazt.bgu.st stVar = new com.byazt.bgu.st(downloadInfo.getId(), j, j2, str, str2, str3, str4);
        if (com.byazt.ytr.st.st(downloadInfo.getId()).st("back_miui_silent_install", 1) == 0 && ((com.byazt.ho.eb.t() || com.byazt.ho.eb.ax()) && com.byazt.eox.m.st(sl.getContext(), "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"))) {
            if (com.byazt.eox.re.st(downloadInfo.getTempCacheData().get("extra_silent_install_succeed"), false)) {
                Message obtainMessage = this.l.obtainMessage(200, stVar);
                obtainMessage.arg1 = 2;
                this.l.sendMessageDelayed(obtainMessage, r1.st("check_silent_install_interval", 60000));
                return;
            }
            com.byazt.js.ix k = com.byazt.bgu.re.st().k(stVar.ix);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has not started service");
                i = 5;
            } catch (Exception unused) {
                i = -1;
            }
            sl.re().st(null, new BaseException(i, jSONObject.toString()), i);
            com.byazt.lt.st.st().st("embeded_ad", "ah_result", jSONObject, k);
        }
        if (com.byazt.cvx.eb.l()) {
            long currentTimeMillis = System.currentTimeMillis() - this.k;
            long k2 = com.byazt.cvx.eb.k();
            if (currentTimeMillis < com.byazt.cvx.eb.eb()) {
                long eb = com.byazt.cvx.eb.eb() - currentTimeMillis;
                k2 += eb;
                this.k = System.currentTimeMillis() + eb;
            } else {
                this.k = System.currentTimeMillis();
            }
            com.byazt.cvx.ax axVar = this.l;
            axVar.sendMessageDelayed(axVar.obtainMessage(200, stVar), k2);
        }
    }

    private void st(com.byazt.bgu.st stVar, int i) {
        int i2;
        if (sl.sl() == null || sl.sl().st() || stVar == null) {
            return;
        }
        if (2 == i) {
            com.byazt.js.ix k = com.byazt.bgu.re.st().k(stVar.ix);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                if (com.byazt.cvx.t.eb(sl.getContext(), stVar.k)) {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_succeed");
                    i2 = 4;
                } else {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has started service");
                    i2 = 5;
                }
            } catch (Exception unused) {
                i2 = -1;
            }
            sl.re().st(null, new BaseException(i2, jSONObject.toString()), i2);
            com.byazt.lt.st.st().st("embeded_ad", "ah_result", jSONObject, k);
        }
        if (com.byazt.cvx.t.eb(sl.getContext(), stVar.k)) {
            com.byazt.lt.st.st().ix("delayinstall_installed", stVar.ix);
            return;
        }
        if (!com.byazt.cvx.t.st(stVar.mi)) {
            com.byazt.lt.st.st().ix("delayinstall_file_lost", stVar.ix);
        } else if (com.byazt.vr.st.st().st(stVar.k)) {
            com.byazt.lt.st.st().ix("delayinstall_conflict_with_back_dialog", stVar.ix);
        } else {
            com.byazt.lt.st.st().ix("delayinstall_install_start", stVar.ix);
            com.byazt.hx.k.st(sl.getContext(), (int) stVar.st);
        }
    }

    @Override // com.byazt.cvx.ax.st
    public void st(Message message) {
        if (message.what != 200) {
            return;
        }
        st((com.byazt.bgu.st) message.obj, message.arg1);
    }
}
