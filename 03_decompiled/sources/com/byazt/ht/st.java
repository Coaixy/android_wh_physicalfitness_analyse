package com.byazt.ht;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.cvx.t;
import com.byazt.gf.AdDownloadModel;
import com.byazt.lkz.DeepLink;
import com.byazt.pw.BaseConstants;
import com.byazt.qjk.DownloadModel;
import com.byazt.yyx.sl;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final String st = "st";

    public static void ix(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        String re = com.byazt.ytr.st.l().ix("app_link_opt") == 1 ? ixVar.re() : null;
        JSONObject st2 = com.byazt.cvx.re.st(new JSONObject(), ixVar);
        t.st(st2, "applink_source", "dialog_click_by_sdk");
        com.byazt.lt.st.st().ix("applink_click", st2, ixVar);
        com.byazt.bgu.mi st3 = com.byazt.cvx.lg.st(re, ixVar);
        if (st3.getType() == 2) {
            if (!TextUtils.isEmpty(re)) {
                ix("dialog_by_url", st3, st2, ixVar);
            }
            st3 = com.byazt.cvx.lg.st(sl.getContext(), ixVar.eb(), ixVar);
        }
        int type = st3.getType();
        if (type == 1) {
            ix("dialog_by_url", st2, ixVar);
            return;
        }
        if (type == 3) {
            st("dialog_by_package", st2, ixVar);
        } else if (type != 4) {
            com.byazt.uzz.l.st().ix("AppLinkClickDialog default");
        } else {
            st("dialog_by_package", st3, st2, ixVar);
        }
    }

    public static boolean st(@NonNull com.byazt.bgu.eb ebVar) {
        boolean z;
        DeepLink deepLink = ebVar.ix.getDeepLink();
        String openUrl = deepLink == null ? null : deepLink.getOpenUrl();
        JSONObject st2 = com.byazt.cvx.re.st(new JSONObject(), ebVar);
        t.st(st2, "applink_source", "click_by_sdk");
        com.byazt.lt.st.st().ix("applink_click", st2, ebVar);
        com.byazt.bgu.mi st3 = com.byazt.cvx.lg.st(openUrl, ebVar);
        if (st3.getType() == 2) {
            if (!TextUtils.isEmpty(openUrl)) {
                ix("by_url", st3, st2, ebVar);
            }
            st3 = com.byazt.cvx.lg.st(sl.getContext(), ebVar.ix.getPackageName(), ebVar);
        }
        boolean z2 = false;
        if (st(ebVar.st) && sl.lg().optInt("link_ad_click_event") == 1) {
            DownloadModel downloadModel = ebVar.ix;
            if (downloadModel instanceof AdDownloadModel) {
                ((AdDownloadModel) downloadModel).setFunnelType(4);
            }
            com.byazt.lt.st.st().st(ebVar.st, 0);
            z = true;
        } else {
            z = false;
        }
        int type = st3.getType();
        if (type == 1) {
            ix("by_url", st2, ebVar);
        } else {
            if (type != 3) {
                if (type != 4) {
                    com.byazt.uzz.l.st().ix("AppLinkClick default");
                } else {
                    st("by_package", st3, st2, ebVar);
                }
                if (z2 && !z && ((com.byazt.lt.l.st().ix() && !com.byazt.lt.l.st().ix(ebVar.st, ebVar.ix.getLogExtra())) || com.byazt.lt.l.st().l())) {
                    com.byazt.lt.st.st().st(ebVar.st, 2);
                }
                return z2;
            }
            st("by_package", st2, ebVar);
        }
        z2 = true;
        if (z2) {
            com.byazt.lt.st.st().st(ebVar.st, 2);
        }
        return z2;
    }

    public static void ix(String str, @NonNull final JSONObject jSONObject, @NonNull final com.byazt.js.st stVar) {
        t.st(jSONObject, "applink_source", str);
        t.st(jSONObject, "download_scene", Integer.valueOf(stVar.g()));
        com.byazt.lt.st.st().ix("deeplink_url_open", jSONObject, stVar);
        str.hashCode();
        switch (str) {
            case "auto_by_url":
            case "by_url":
            case "notify_by_url":
            case "dialog_by_url":
                if ((sl.lg().optInt("check_applink_mode") & 1) != 0) {
                    t.st(jSONObject, "check_applink_result_by_sdk", (Object) 1);
                    eb.st().st(new k() { // from class: com.byazt.ht.st.2
                        @Override // com.byazt.ht.k
                        public void st(boolean z) {
                            com.byazt.lt.st.st().ix(z ? "deeplink_success" : "deeplink_failed", jSONObject, stVar);
                            if (z) {
                                sl.jf();
                                sl.getContext();
                                stVar.jf();
                                stVar.p();
                                stVar.i();
                                stVar.eb();
                            }
                        }
                    });
                    break;
                } else {
                    sl.ix();
                    sl.getContext();
                    stVar.jf();
                    stVar.p();
                    stVar.i();
                    stVar.eb();
                    break;
                }
        }
    }

    public static void st(@NonNull com.byazt.js.ix ixVar) {
        String re = ixVar.re();
        JSONObject st2 = com.byazt.cvx.re.st(new JSONObject(), ixVar);
        t.st(st2, "applink_source", "notify_click_by_sdk");
        com.byazt.lt.st.st().ix("applink_click", st2, ixVar);
        com.byazt.bgu.mi st3 = com.byazt.cvx.lg.st(re, ixVar);
        if (st3.getType() == 2) {
            if (!TextUtils.isEmpty(re)) {
                ix("notify_by_url", st3, st2, ixVar);
            }
            st3 = com.byazt.cvx.lg.st(sl.getContext(), ixVar.eb(), ixVar);
        }
        int type = st3.getType();
        if (type == 1) {
            ix("notify_by_url", st2, ixVar);
            return;
        }
        if (type == 3) {
            st("notify_by_package", st2, ixVar);
        } else if (type != 4) {
            com.byazt.uzz.l.st().ix("AppLinkClickNotification default");
        } else {
            st("notify_by_package", st3, st2, ixVar);
        }
    }

    public static void ix(String str, @NonNull com.byazt.bgu.mi miVar, @NonNull JSONObject jSONObject, @NonNull com.byazt.js.st stVar) {
        t.st(jSONObject, "applink_source", str);
        t.st(jSONObject, "error_code", Integer.valueOf(miVar.st()));
        t.st(jSONObject, "download_scene", Integer.valueOf(stVar.g()));
        com.byazt.lt.st.st().ix("deeplink_url_open_fail", jSONObject, stVar);
    }

    public static boolean st(String str, @NonNull com.byazt.js.ix ixVar) {
        if (!com.byazt.yyx.lg.ix(ixVar.zw())) {
            return false;
        }
        if (TextUtils.isEmpty(ixVar.re()) && TextUtils.isEmpty(str)) {
            return false;
        }
        com.byazt.nmb.ix.st().re(ixVar.q());
        JSONObject jSONObject = new JSONObject();
        com.byazt.cvx.re.st(jSONObject, ixVar);
        t.st(jSONObject, "applink_source", "auto_click");
        com.byazt.lt.st.st().ix("applink_click", ixVar);
        com.byazt.bgu.mi st2 = com.byazt.cvx.lg.st(ixVar, ixVar.re(), ixVar.eb());
        int type = st2.getType();
        if (type == 1) {
            ix("auto_by_url", jSONObject, ixVar);
            return true;
        }
        if (type == 2) {
            ix("auto_by_url", st2, jSONObject, ixVar);
            return false;
        }
        if (type == 3) {
            st("auto_by_package", jSONObject, ixVar);
            return true;
        }
        if (type != 4) {
            return false;
        }
        st("auto_by_package", st2, jSONObject, ixVar);
        return false;
    }

    public static void st(String str, @NonNull final JSONObject jSONObject, @NonNull final com.byazt.js.st stVar) {
        t.st(jSONObject, "applink_source", str);
        t.st(jSONObject, "download_scene", Integer.valueOf(stVar.g()));
        com.byazt.lt.st.st().ix("deeplink_app_open", jSONObject, stVar);
        str.hashCode();
        switch (str) {
            case "notify_by_package":
            case "auto_by_package":
            case "by_package":
            case "dialog_by_package":
                if ((sl.lg().optInt("check_applink_mode") & 1) != 0) {
                    t.st(jSONObject, "check_applink_result_by_sdk", (Object) 1);
                    eb.st().st(new k() { // from class: com.byazt.ht.st.1
                        @Override // com.byazt.ht.k
                        public void st(boolean z) {
                            com.byazt.lt.st.st().ix(z ? "deeplink_success" : "deeplink_failed", jSONObject, stVar);
                            if (z) {
                                sl.jf();
                                sl.getContext();
                                stVar.jf();
                                stVar.p();
                                stVar.i();
                                stVar.eb();
                            }
                        }
                    });
                    break;
                } else {
                    sl.ix();
                    sl.getContext();
                    stVar.jf();
                    stVar.p();
                    stVar.i();
                    stVar.eb();
                    break;
                }
        }
    }

    public static void st(String str, @NonNull com.byazt.bgu.mi miVar, @NonNull JSONObject jSONObject, @NonNull com.byazt.js.st stVar) {
        t.st(jSONObject, "applink_source", str);
        t.st(jSONObject, "error_code", Integer.valueOf(miVar.st()));
        t.st(jSONObject, "download_scene", Integer.valueOf(stVar.g()));
        com.byazt.lt.st.st().ix("deeplink_app_open_fail", jSONObject, stVar);
    }

    public static boolean st(@NonNull com.byazt.bgu.eb ebVar, int i) {
        JSONObject jSONObject = new JSONObject();
        t.st(jSONObject, "download_scene", Integer.valueOf(ebVar.g()));
        com.byazt.lt.st.st().ix("market_click_open", jSONObject, ebVar);
        com.byazt.bgu.mi st2 = com.byazt.cvx.lg.st(sl.getContext(), ebVar, ebVar.ix.getPackageName());
        String st3 = t.st(st2.ix(), "open_market");
        int type = st2.getType();
        if (type == 5) {
            st(st3, jSONObject, ebVar, true);
        } else {
            if (type == 6) {
                t.st(jSONObject, "error_code", Integer.valueOf(st2.st()));
                t.st(jSONObject, "download_scene", Integer.valueOf(ebVar.g()));
                com.byazt.lt.st.st().ix("market_open_failed", jSONObject, ebVar);
                return false;
            }
            if (type != 7) {
                return false;
            }
        }
        com.byazt.lt.st.st().st(ebVar.st, i);
        return true;
    }

    public static void st(final String str, @Nullable final JSONObject jSONObject, final com.byazt.bgu.eb ebVar, boolean z) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                com.byazt.uzz.l.st().st(e, "onMarketSuccess");
                return;
            }
        }
        t.st(jSONObject, "applink_source", str);
        t.st(jSONObject, "download_scene", Integer.valueOf(ebVar.g()));
        if (z) {
            com.byazt.lt.st.st().ix("market_open_success", jSONObject, ebVar);
        }
        if ((sl.lg().optInt("check_applink_mode") & 4) != 0) {
            eb.st().ix(new k() { // from class: com.byazt.ht.st.3
                @Override // com.byazt.ht.k
                public void st(boolean z2) {
                    if (!z2 && !"open_market".equals(str)) {
                        st.st(com.byazt.cvx.lg.st(sl.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + ebVar.eb())), ebVar, false);
                    }
                    com.byazt.lt.st.st().st(z2 ? "market_delay_success" : "market_delay_failed", jSONObject, ebVar);
                    if (z2) {
                        sl.jf();
                        sl.getContext();
                        ebVar.ix.getPackageName();
                    }
                }
            });
        } else {
            sl.ix();
            sl.getContext();
            ebVar.ix.getPackageName();
        }
        com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(ebVar.ix.getPackageName());
        if (st2 != null) {
            com.byazt.cvx.sl.st().st(st, "onMarketSuccess", "商店场景,缓存中已有NativeDownloadModel记录,进行复用");
        } else {
            com.byazt.cvx.sl.st().st(st, "onMarketSuccess", "商店场景,缓存中没有相应的NativeDownloadModel,需要新建");
            st2 = new com.byazt.js.ix(ebVar.ix, ebVar.l, ebVar.k);
        }
        st2.eb(2);
        st2.re(System.currentTimeMillis());
        st2.dm(4);
        st2.lg(2);
        com.byazt.bgu.re.st().st(st2);
        com.byazt.cvx.sl.st().st(st, "onMarketSuccess", "检测到跳商店成功事件,准备开始检测安装行为");
        com.byazt.mk.lg.st().st(ebVar, st2);
    }

    public static void st(com.byazt.bgu.mi miVar, com.byazt.bgu.eb ebVar, boolean z) {
        String st2 = t.st(miVar.ix(), "open_market");
        JSONObject jSONObject = new JSONObject();
        t.st(jSONObject, "ttdownloader_type", LiveConfigKey.BACKUP);
        int type = miVar.getType();
        if (type == 5) {
            st(st2, jSONObject, ebVar, z);
        } else {
            if (type != 6) {
                return;
            }
            t.st(jSONObject, "error_code", Integer.valueOf(miVar.st()));
            t.st(jSONObject, "download_scene", Integer.valueOf(ebVar.g()));
            com.byazt.lt.st.st().ix("market_open_failed", jSONObject, ebVar);
        }
    }

    public static boolean st(long j) {
        return com.byazt.bgu.re.st().k(j) == null;
    }
}
