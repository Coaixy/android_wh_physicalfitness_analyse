package com.byazt.cr;

import com.byazt.se.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class x extends com.byazt.se.k<JSONObject, JSONObject> {
    public WeakReference<com.byazt.hv.mp> st;

    public x(com.byazt.hv.mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    @Override // com.byazt.se.k
    public void k() {
        this.st = null;
    }

    public static void st(com.byazt.se.iy iyVar, final com.byazt.hv.mp mpVar) {
        iyVar.st("mallTopbarClick", new k.ix() { // from class: com.byazt.cr.x.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new x(com.byazt.hv.mp.this);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        com.byazt.hv.dm.iy().rt();
        WeakReference<com.byazt.hv.mp> weakReference = this.st;
        if (weakReference == null) {
            return;
        }
        if (weakReference.get() != null && jSONObject != null) {
            String optString = jSONObject.optString("schema");
            if (optString.isEmpty()) {
                l();
                return;
            } else {
                st(optString, jSONObject.optBoolean("sync_auth", false));
                return;
            }
        }
        l();
    }

    private void st(final String str, boolean z) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        if (2 == com.byazt.qd.ix.st().eb()) {
            st(str, jSONObject);
            return;
        }
        int st = com.byazt.qd.ix.st().st(new com.byazt.qyb.ix() { // from class: com.byazt.cr.x.2
            @Override // com.byazt.qyb.ix
            public void st(Object obj) {
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    if (map.containsKey("code")) {
                        Object obj2 = map.get("code");
                        if (obj2 instanceof String) {
                            try {
                                int parseInt = Integer.parseInt((String) obj2);
                                if (parseInt == 1) {
                                    x.this.st(str, jSONObject);
                                    return;
                                }
                                try {
                                    jSONObject.putOpt("code", Integer.valueOf(parseInt));
                                } catch (JSONException unused) {
                                }
                                x.this.st(parseInt, "授权失败");
                                x.this.st((x) jSONObject);
                                return;
                            } catch (NumberFormatException unused2) {
                            }
                        }
                    }
                }
                try {
                    jSONObject.putOpt("code", -1);
                } catch (JSONException unused3) {
                }
                x.this.st(-1, "授权失败");
                x.this.st((x) jSONObject);
            }
        }, z);
        jSONObject.putOpt("code", Integer.valueOf(st));
        if (st != 1) {
            st(st, "执行授权失败");
            st((x) jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, JSONObject jSONObject) {
        int st = com.byazt.qd.ix.st().st(str);
        try {
            jSONObject.putOpt("code", Integer.valueOf(st));
        } catch (JSONException unused) {
        }
        if (st != 1) {
            st(st, "schema 解析失败");
        }
        st((x) jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str) {
        com.byazt.hd.ax.ix("MallTopBarClickMethod", "code = " + i + ", msg = " + str);
        com.byazt.hd.z.st(com.byazt.hv.jf.getContext(), "努力加载中，请稍后再试", 1);
    }
}
