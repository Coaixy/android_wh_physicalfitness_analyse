package com.byazt.qyb;

import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.wy;
import com.byazt.pw.BaseConstants;
import com.byazt.zc.st;
import com.byazt.zr.mi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final mi st;

    public st(mi miVar) {
        this.st = miVar;
    }

    private Integer dm(PluginValueSet pluginValueSet) {
        String mi = com.byazt.qd.ix.st().mi();
        if (mi == null) {
            return null;
        }
        if (mi.replaceAll(FileUtil.FILE_EXTENSION_SEPARATOR, "").startsWith("2112")) {
            Object[] arrayValue = pluginValueSet.arrayValue(1, Object[].class);
            if (arrayValue == null || arrayValue.length == 0) {
                return null;
            }
            return (Integer) arrayValue[0];
        }
        Map map = (Map) pluginValueSet.objectValue(1, Map.class);
        if (map == null || map.size() == 0) {
            return null;
        }
        return Integer.valueOf((String) map.get("adType"));
    }

    private Object eb(PluginValueSet pluginValueSet) {
        try {
            Integer dm = dm(pluginValueSet);
            if (dm == null) {
                return null;
            }
            return jf.st().st(wy.st(dm.intValue()));
        } catch (Throwable th) {
            ax.ix("TTLiveSDkBridge", "invokeGetBiddingToken failed:" + th.getMessage());
            return null;
        }
    }

    private void ix(PluginValueSet pluginValueSet) {
        String message;
        int i = -3;
        try {
            String str = (String) ((Map) pluginValueSet.objectValue(1, Map.class)).get("success");
            message = null;
            if (str != null) {
                if (Boolean.parseBoolean(str)) {
                    i = 2;
                } else {
                    message = "fake init failed";
                }
            }
        } catch (Exception e) {
            ax.ix("LiveServiceBridge", e);
            message = e.getMessage();
        }
        this.st.st(i, message, false, true);
    }

    private void k(PluginValueSet pluginValueSet) {
        try {
            this.st.ix((Map<String, String>) pluginValueSet.objectValue(1, Map.class));
        } catch (Exception e) {
            ax.ix("LiveServiceBridge", e);
        }
    }

    private void l(PluginValueSet pluginValueSet) {
        try {
            this.st.l((Map<String, String>) pluginValueSet.objectValue(1, Map.class));
        } catch (Exception e) {
            ax.ix("LiveServiceBridge", e);
        }
    }

    private void mi(PluginValueSet pluginValueSet) {
        try {
            boolean z = true;
            Map map = (Map) pluginValueSet.objectValue(1, Map.class);
            String str = (String) map.get("is_auth");
            mi miVar = this.st;
            if (Integer.valueOf(str).intValue() == 0) {
                z = false;
            }
            miVar.st(z, (String) map.get("open_uid"));
        } catch (Exception e) {
            ax.ix("LiveServiceBridge", e);
        }
    }

    private void re(PluginValueSet pluginValueSet) {
        Map<String, String> map = (Map) pluginValueSet.objectValue(1, Map.class);
        if (map == null) {
            return;
        }
        this.st.st(map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006d, code lost:
    
        if (r1.equals("sendGoldExchangeCoupon") == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object st(com.bykv.vk.openvk.api.proto.PluginValueSet r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = r6.stringValue(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            if (r2 == 0) goto Ld
            return r3
        Ld:
            r1.hashCode()
            r2 = -1
            int r4 = r1.hashCode()
            switch(r4) {
                case -1828730287: goto L67;
                case -955478604: goto L5c;
                case -366799433: goto L51;
                case 862273347: goto L46;
                case 1186389324: goto L3b;
                case 1388496268: goto L30;
                case 1562160023: goto L25;
                case 1979487267: goto L1a;
                default: goto L18;
            }
        L18:
            r0 = r2
            goto L70
        L1a:
            java.lang.String r0 = "reportPangleEvent"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L23
            goto L18
        L23:
            r0 = 7
            goto L70
        L25:
            java.lang.String r0 = "getPangleApiVersion"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2e
            goto L18
        L2e:
            r0 = 6
            goto L70
        L30:
            java.lang.String r0 = "onAuthCallback"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L39
            goto L18
        L39:
            r0 = 5
            goto L70
        L3b:
            java.lang.String r0 = "getPanglePluginVersion"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            goto L18
        L44:
            r0 = 4
            goto L70
        L46:
            java.lang.String r0 = "onLiveFakeInitFinish"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4f
            goto L18
        L4f:
            r0 = 3
            goto L70
        L51:
            java.lang.String r0 = "onTaskFinish"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5a
            goto L18
        L5a:
            r0 = 2
            goto L70
        L5c:
            java.lang.String r0 = "getBiddingToken"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L65
            goto L18
        L65:
            r0 = 1
            goto L70
        L67:
            java.lang.String r4 = "sendGoldExchangeCoupon"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L70
            goto L18
        L70:
            switch(r0) {
                case 0: goto L97;
                case 1: goto L92;
                case 2: goto L8e;
                case 3: goto L8a;
                case 4: goto L83;
                case 5: goto L7f;
                case 6: goto L78;
                case 7: goto L74;
                default: goto L73;
            }
        L73:
            goto L9a
        L74:
            r5.re(r6)
            goto L9a
        L78:
            int r6 = com.byazt.hv.z.k
            java.lang.String r6 = java.lang.String.valueOf(r6)
            return r6
        L7f:
            r5.mi(r6)
            goto L9a
        L83:
            r6 = 7421(0x1cfd, float:1.0399E-41)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        L8a:
            r5.ix(r6)
            goto L9a
        L8e:
            r5.k(r6)
            goto L9a
        L92:
            java.lang.Object r6 = r5.eb(r6)
            return r6
        L97:
            r5.l(r6)
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.qyb.st.st(com.bykv.vk.openvk.api.proto.PluginValueSet):java.lang.Object");
    }

    public void st(boolean z, String str, String str2, Map<String, String> map) {
        final JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!jSONObject.has(entry.getKey())) {
                            jSONObject.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                ax.st(e);
                return;
            }
        }
        new st.C0327st().st(str).ix(str2).l(BaseConstants.CATEGORY_UMENG).eb(jSONObject.optString("value")).k(jSONObject.optString("log_extra")).st(new com.byazt.ao.st() { // from class: com.byazt.qyb.st.1
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                if (!TextUtils.isEmpty(jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA))) {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA));
                }
                if (!TextUtils.isEmpty(jSONObject.optString("is_other_channel"))) {
                    jSONObject2.put("is_other_channel", jSONObject.optString("is_other_channel"));
                }
                if (jSONObject2.has(BaseConstants.EVENT_LABEL_IS_AD_EVENT)) {
                    return;
                }
                jSONObject2.putOpt(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
            }
        });
    }

    private boolean st(PluginValueSet pluginValueSet, int i) {
        try {
            Map map = (Map) pluginValueSet.objectValue(i, Map.class);
            if (map != null && map.containsKey("onlyUpdateState")) {
                if (Boolean.parseBoolean(String.valueOf(map.get("onlyUpdateState")))) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        if (intValue == 0) {
            return st(ix);
        }
        if (intValue == 1) {
            st(ix.booleanValue(0), ix.stringValue(1), ix.stringValue(2), (Map) ix.objectValue(3, Map.class));
        } else if (intValue == 2) {
            this.st.st(ix.intValue(0), ix.stringValue(1), st(ix, 2), false);
        } else if (intValue == 3) {
            int intValue2 = ix.intValue(0);
            boolean st = st(ix, 4);
            if (1000 == intValue2) {
                this.st.st(5, (String) null, st, false);
                if (!st) {
                    this.st.st();
                }
            } else if (1001 == intValue2) {
                this.st.st(-2, ix.stringValue(1), st, false);
            }
        }
        return null;
    }
}
