package com.byazt.tn;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.pw.BaseConstants;
import com.byazt.qjk.DownloadModel;
import com.byazt.tmb.zw;
import com.byazt.tn.lg;
import com.byazt.yon.DownloadInfo;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 290, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements k {
    private t() {
    }

    public static k k() {
        return new t();
    }

    @Override // com.byazt.tn.k
    public mi ix() {
        return null;
    }

    @Override // com.byazt.tn.k
    public boolean l() {
        return com.byazt.hv.dm.iy().st();
    }

    @Override // com.byazt.tn.k
    public boolean st(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        return true;
    }

    @Override // com.byazt.tn.k
    public void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.hd.mi.l(new File(str));
    }

    @Override // com.byazt.tn.k
    public void st(JSONObject jSONObject, String str) {
        com.byazt.uo.ix st;
        zw zwVar;
        JSONObject optJSONObject = jSONObject.optJSONObject(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY);
        if (optJSONObject == null || !tp.st() || (st = com.byazt.uo.ix.st(optJSONObject)) == null || (zwVar = st.st) == null) {
            return;
        }
        com.byazt.ln.lg.st(str, zwVar);
    }

    @Override // com.byazt.tn.k
    public boolean ix(DownloadModel downloadModel, DownloadInfo downloadInfo) {
        String str;
        JSONObject optJSONObject;
        if (downloadModel == null || downloadInfo == null) {
            return false;
        }
        String logExtra = downloadModel.getLogExtra();
        String appIcon = downloadModel.getAppIcon();
        String name = downloadModel.getName();
        String packageName = downloadModel.getPackageName();
        String targetFilePath = downloadInfo.getTargetFilePath();
        long id = downloadModel.getId();
        int id2 = downloadInfo.getId();
        com.byazt.js.ix k = com.byazt.bgu.re.st().k(id);
        String savePath = downloadInfo.getSavePath();
        String url = downloadInfo.getUrl();
        JSONObject mi = k.mi();
        String str2 = null;
        if (mi == null || (optJSONObject = mi.optJSONObject(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY)) == null) {
            str = null;
        } else {
            String optString = optJSONObject.optString("tag");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("material_meta");
            if (optJSONObject2 != null) {
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("download_conf");
                r0 = optJSONObject3 != null ? optJSONObject3.optInt("enable_notification", 0) : 0;
                str2 = optJSONObject2.optString("ad_id");
            }
            if (TextUtils.isEmpty(logExtra)) {
                logExtra = optJSONObject2.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
            }
            str = str2;
            str2 = optString;
        }
        com.byazt.ln.re reVar = new com.byazt.ln.re();
        com.byazt.uo.st stVar = new com.byazt.uo.st();
        stVar.st(name);
        stVar.ix(appIcon);
        stVar.l(packageName);
        stVar.st(id2);
        stVar.k(logExtra);
        stVar.eb(targetFilePath);
        stVar.ix(r0);
        stVar.re(str2);
        stVar.mi(str);
        stVar.dm(savePath);
        stVar.lg(url);
        return reVar.st(stVar);
    }

    @Override // com.byazt.tn.k
    public JSONObject st() {
        JSONObject ix = com.byazt.ln.lg.ix();
        try {
            if (!jf.ix().j()) {
                ix.put("enable_app_install_receiver", 0);
            }
            if (ix.optInt("enable_target_34", -1) == -1) {
                ix.put("enable_target_34", jf.ix().wp());
            }
            if (!ix.has("use_network_callback")) {
                ix.put("use_network_callback", 1);
            }
        } catch (Exception unused) {
        }
        return ix;
    }

    @Override // com.byazt.tn.k
    public String st(boolean z) {
        return com.byazt.ln.lg.st(z);
    }

    @Override // com.byazt.tn.k
    public void st(Activity activity, String[] strArr, re reVar) {
        sl.st(activity, strArr, reVar);
    }

    @Override // com.byazt.tn.k
    public boolean st(Context context, String str) {
        return sl.st(context, str);
    }

    @Override // com.byazt.tn.k
    public void st(int i, String str, Map<String, Object> map, eb ebVar) {
        m.st(i, str, map, ebVar);
    }

    @Override // com.byazt.tn.k
    public void st(String str, byte[] bArr, String str2, eb ebVar) {
        m.st(str, bArr, str2, 0, ebVar);
    }

    @Override // com.byazt.tn.k
    public AlertDialog st(Activity activity, boolean z, st stVar) {
        return v.st(activity, z, stVar);
    }

    @Override // com.byazt.tn.k
    public void st(WeakReference<Context> weakReference, boolean z, st stVar) {
        v.st(weakReference, z, stVar);
    }

    @Override // com.byazt.tn.k
    public boolean st(String str) {
        return lg.st(str);
    }

    @Override // com.byazt.tn.k
    public void st(dm dmVar, boolean z) {
        if (st(dmVar)) {
            try {
                com.byazt.id.mi.st(lg.st.st(dmVar, z), 5);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.tn.k
    public boolean st(DownloadModel downloadModel) {
        String str;
        JSONObject optJSONObject;
        if (downloadModel == null) {
            return true;
        }
        String logExtra = downloadModel.getLogExtra();
        String appIcon = downloadModel.getAppIcon();
        String name = downloadModel.getName();
        String packageName = downloadModel.getPackageName();
        JSONObject mi = com.byazt.bgu.re.st().k(downloadModel.getId()).mi();
        String str2 = null;
        if (mi == null || (optJSONObject = mi.optJSONObject(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY)) == null) {
            str = null;
        } else {
            String optString = optJSONObject.optString("tag");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("material_meta");
            if (optJSONObject2 != null) {
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("download_conf");
                r5 = optJSONObject3 != null ? optJSONObject3.optInt("enable_notification", 0) : 0;
                str2 = optJSONObject2.optString("ad_id");
            }
            if (TextUtils.isEmpty(logExtra)) {
                logExtra = optJSONObject2.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
            }
            str = str2;
            str2 = optString;
        }
        com.byazt.ln.re reVar = new com.byazt.ln.re();
        com.byazt.uo.st stVar = new com.byazt.uo.st();
        stVar.st(name);
        stVar.ix(appIcon);
        stVar.l(packageName);
        stVar.k(logExtra);
        stVar.ix(r5);
        stVar.re(str2);
        stVar.mi(str);
        return reVar.ix(stVar);
    }

    private boolean st(dm dmVar) {
        JSONObject k;
        if (dmVar == null || (k = dmVar.k()) == null) {
            return false;
        }
        String optString = k.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        if (TextUtils.isEmpty(optString)) {
            return false;
        }
        try {
            return new JSONObject(optString).optJSONObject(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY) != null;
        } catch (Throwable unused) {
            return false;
        }
    }
}
