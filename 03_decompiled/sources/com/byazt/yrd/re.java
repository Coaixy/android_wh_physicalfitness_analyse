package com.byazt.yrd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.suh.q;
import com.byazt.yyx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 156, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public final AtomicInteger st;

    @com.byazt.od.st(st = {0, 1, 156, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public static re st = new re();
    }

    private re() {
        this.st = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ix() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.st.get() < 3 ? "https://apps.bytesfield.com" : "https://apps.bytesfield-b.com");
        sb.append("/customer/api/app/deep_link");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(@NonNull final com.byazt.bgu.eb ebVar, final String str, final byte[] bArr, final dm dmVar) {
        sl.k().st(str, bArr, "application/json; charset=utf-8", 0, new q() { // from class: com.byazt.yrd.re.2
            @Override // com.byazt.suh.q
            public void st(String str2) {
                re.this.st(ebVar, str2, dmVar);
            }

            @Override // com.byazt.suh.q
            public void st(Throwable th) {
                re.this.st(ebVar, str, bArr, dmVar);
            }
        });
    }

    public static re st() {
        return st.st;
    }

    public void st(final com.byazt.bgu.eb ebVar, final dm dmVar) {
        if (sl.k() == null) {
            com.byazt.uzz.l.st().st("getDownloadNetworkFactory == NULL");
            st(401, ebVar);
        } else {
            com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.yrd.re.1
                @Override // java.lang.Runnable
                public void run() {
                    re reVar = re.this;
                    reVar.ix(ebVar, reVar.ix(), re.this.st(ebVar, true, 4), dmVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.bgu.eb ebVar, String str, byte[] bArr, dm dmVar) {
        if (this.st.get() < 6) {
            this.st.incrementAndGet();
            ix(ebVar, str, bArr, dmVar);
        } else {
            st("当前网络不佳，请稍后再试");
            this.st.set(0);
            st(402, ebVar);
        }
    }

    private void st(final String str) {
        com.byazt.mk.dm.st().ix().post(new Runnable() { // from class: com.byazt.yrd.re.3
            @Override // java.lang.Runnable
            public void run() {
                sl.l().st(6, sl.getContext(), null, str, null, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] st(com.byazt.bgu.eb ebVar, boolean z, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("download_url", ebVar.st());
            jSONObject.put("package_name", ebVar.eb());
            jSONObject.put("call_scene", 50);
            if (z) {
                jSONObject.put("sender_package_name", sl.getContext().getPackageName());
                jSONObject.put("sender_version", sl.m().eb);
                if (i > 0) {
                    jSONObject.put("store", i);
                }
            } else {
                jSONObject.put("id", String.valueOf(ebVar.ix()));
                if (ebVar.jf().getDeepLink() != null) {
                    if (TextUtils.isEmpty(ebVar.jf().getDeepLink().getWebUrl())) {
                        com.byazt.uzz.l.st().st("web_url is null");
                    }
                    jSONObject.put("web_url", ebVar.jf().getDeepLink().getWebUrl());
                } else {
                    com.byazt.uzz.l.st().st("deeplink is null");
                }
            }
        } catch (Exception unused) {
            com.byazt.uzz.l.st().st("param build error");
        }
        return jSONObject.toString().getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(@NonNull com.byazt.bgu.eb ebVar, String str, dm dmVar) {
        try {
            if (TextUtils.isEmpty(str)) {
                com.byazt.uzz.l.st().st("response content is null");
                st(404, ebVar);
                dmVar.st();
                return;
            }
            this.st.set(0);
            eb mi = eb.mi(str);
            if (mi.st() != 0) {
                st(403, ebVar);
                dmVar.st();
            } else if (TextUtils.isEmpty(mi.ix())) {
                st(405, ebVar);
                dmVar.st();
            } else {
                dmVar.st(mi.ix());
            }
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "DownloadMiuiMarketHelper parseResponse");
        }
    }

    public void st(int i, com.byazt.bgu.eb ebVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_miui_market_fail_code", Integer.valueOf(i));
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().st("get_miui_market_compliance_error", jSONObject, ebVar);
    }

    public void st(int i, com.byazt.bgu.eb ebVar, JSONObject jSONObject) {
        try {
            jSONObject.putOpt("download_miui_market_success_result", Integer.valueOf(i));
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().st("get_miui_market_compliance_success", jSONObject, ebVar);
    }
}
