package com.byazt.jt;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.igexin.push.core.b;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 664, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static final Object k = new Object();
    public int eb;
    public l ix = new l();
    public boolean l;
    public Context st;

    public k(Context context, boolean z, int i) {
        this.st = context;
        this.l = z;
        this.eb = i;
    }

    public void ix() {
        try {
            String st = com.byazt.fa.k.st(this.st, 1, this.eb);
            if (TextUtils.isEmpty(st)) {
                com.byazt.fa.l.ix("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            l ix = ix(new JSONObject(st));
            StringBuilder sb = new StringBuilder("loadLocalConfigForOtherProcess, config: ");
            sb.append(ix == null ? b.m : ix.toString());
            com.byazt.fa.l.ix("TNCConfigHandler", sb.toString());
            if (ix != null) {
                this.ix = ix;
            }
        } catch (Throwable th) {
            com.byazt.fa.l.ix("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    public l l() {
        return this.ix;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0126 A[Catch: all -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0074, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0077, B:25:0x007a, B:27:0x0080, B:28:0x0089, B:30:0x008f, B:31:0x0099, B:33:0x009f, B:36:0x00ae, B:39:0x00b8, B:40:0x00d4, B:43:0x00ea, B:55:0x0126, B:67:0x00e6, B:69:0x00c2, B:71:0x00cf), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6 A[Catch: all -> 0x0074, TryCatch #3 {all -> 0x0074, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0077, B:25:0x007a, B:27:0x0080, B:28:0x0089, B:30:0x008f, B:31:0x0099, B:33:0x009f, B:36:0x00ae, B:39:0x00b8, B:40:0x00d4, B:43:0x00ea, B:55:0x0126, B:67:0x00e6, B:69:0x00c2, B:71:0x00cf), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2 A[Catch: all -> 0x0074, TryCatch #3 {all -> 0x0074, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0077, B:25:0x007a, B:27:0x0080, B:28:0x0089, B:30:0x008f, B:31:0x0099, B:33:0x009f, B:36:0x00ae, B:39:0x00b8, B:40:0x00d4, B:43:0x00ea, B:55:0x0126, B:67:0x00e6, B:69:0x00c2, B:71:0x00cf), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jt.k.st(org.json.JSONObject):void");
    }

    private l ix(JSONObject jSONObject) {
        try {
            l lVar = new l();
            if (jSONObject.has("local_enable")) {
                lVar.st = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                lVar.ix = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap hashMap = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(string, 0);
                        }
                    }
                }
                lVar.l = hashMap;
            } else {
                lVar.l = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap hashMap2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            hashMap2.put(next, string2);
                        }
                    }
                }
                lVar.k = hashMap2;
            } else {
                lVar.k = null;
            }
            lVar.eb = jSONObject.optInt("req_to_cnt", lVar.eb);
            lVar.re = jSONObject.optInt("req_to_api_cnt", lVar.re);
            lVar.mi = jSONObject.optInt("req_to_ip_cnt", lVar.mi);
            lVar.dm = jSONObject.optInt("req_err_cnt", lVar.dm);
            lVar.lg = jSONObject.optInt("req_err_api_cnt", lVar.lg);
            lVar.m = jSONObject.optInt("req_err_ip_cnt", lVar.m);
            lVar.v = jSONObject.optInt("update_interval", lVar.v);
            lVar.sl = jSONObject.optInt("update_random_range", lVar.sl);
            lVar.t = jSONObject.optString("http_code_black", lVar.t);
            return lVar;
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }

    public void st() {
        if (this.l) {
            String string = com.byazt.nt.ix.ix(this.st, mi.st().st(this.eb).st(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                com.byazt.fa.l.ix("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                l ix = ix(new JSONObject(string));
                if (ix != null) {
                    this.ix = ix;
                }
                StringBuilder sb = new StringBuilder("loadLocalConfig: ");
                sb.append(ix == null ? b.m : ix.toString());
                com.byazt.fa.l.ix("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                ax.st(th);
                com.byazt.fa.l.ix("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }
}
