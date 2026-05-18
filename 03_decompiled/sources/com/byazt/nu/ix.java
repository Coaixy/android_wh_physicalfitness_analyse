package com.byazt.nu;

import com.byazt.hd.ax;
import com.byazt.iv.vr;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.zw;
import com.byazt.yk.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.br;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static String ix = "tt_csj_node_line_detail";
    public static volatile l st;

    private static l ix() {
        if (st == null) {
            st = vr.st(ix);
        }
        return st;
    }

    public static void st(String str) {
        ax.st("Tme_node_line", "remove_n_l  key:" + str);
        ix().remove(str);
    }

    public static void st(String str, String str2) {
        ax.st("Tme_node_line", "save_n_l key:" + str);
        ix().put(str, str2);
    }

    private static void ix(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String optString = jSONObject.optString("ad_load_id");
            final String optString2 = jSONObject.optString("ad_show_id");
            final String optString3 = jSONObject.optString("node_line_version");
            final int optInt = jSONObject.optInt("unexpected_type");
            final int optInt2 = jSONObject.optInt("bidding_type");
            final String optString4 = jSONObject.optString("node_line");
            final JSONArray optJSONArray = jSONObject.optJSONArray("node_line_detail");
            final String optString5 = jSONObject.optString("creative_id");
            final String optString6 = jSONObject.optString("req_id");
            final String optString7 = jSONObject.optString(BaseConstants.EVENT_LABEL_EXTRA);
            final int optInt3 = jSONObject.optInt(a.hnadsc);
            final String optString8 = jSONObject.optString("rit");
            final String optString9 = jSONObject.optString("ad_info");
            long optLong = jSONObject.optLong("ts");
            final boolean optBoolean = jSONObject.optBoolean("need_node_line_detail");
            com.byazt.vl.ax.st().st(optLong, new com.byazt.lvb.st() { // from class: com.byazt.nu.ix.1
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.putOpt("ad_load_id", optString);
                        jSONObject2.putOpt("ad_show_id", optString2);
                        jSONObject2.putOpt("bidding_type", Integer.valueOf(optInt2));
                        jSONObject2.putOpt("is_from_cache", 1);
                        jSONObject2.putOpt("node_line_version", optString3);
                        jSONObject2.putOpt("unexpected_type", Integer.valueOf(optInt));
                        jSONObject2.putOpt("node_line", optString4);
                        if (optBoolean) {
                            jSONObject2.putOpt("node_line_detail", optJSONArray);
                        }
                    } catch (Throwable unused) {
                    }
                    return com.byazt.ir.ix.ix().k(optString5).re(optString6).dm(optString7).st(optInt3).l(optString8).lg(optString9).ix(jSONObject2.toString());
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void st() {
        ax.st("Tme_node_line", "report_n_l_start");
        Map all = ix().getAll();
        if (all == null || all.isEmpty()) {
            return;
        }
        ax.st("Tme_node_line", "n_l_map.size:" + all.size());
        for (String str : all.keySet()) {
            Object obj = all.get(str);
            if (str != null && str.startsWith("key_tt_csj_node_line_")) {
                if (obj instanceof String) {
                    ix((String) obj);
                }
                ix().remove(str);
            }
        }
    }

    public static void st(final List<st> list, final com.byazt.lq.ix ixVar, final boolean z, final int i) {
        if (ixVar == null || ixVar.re == null) {
            return;
        }
        ax.st("Tme_node_line", "send_n_l_event");
        com.byazt.vl.ax.st().st(System.currentTimeMillis() / 1000, new com.byazt.lvb.st() { // from class: com.byazt.nu.ix.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("ad_load_id", com.byazt.lq.ix.this.st);
                    jSONObject.putOpt("ad_show_id", com.byazt.lq.ix.this.st());
                    jSONObject.putOpt("bidding_type", Integer.valueOf(ix.st(com.byazt.lq.ix.this)));
                    jSONObject.putOpt("node_line_version", "1.0.0");
                    jSONObject.putOpt("unexpected_type", Integer.valueOf(i));
                    jSONObject.putOpt("node_line", ix.st((List<st>) list));
                    if (z) {
                        jSONObject.putOpt("node_line_detail", ix.ix((List<st>) list));
                    }
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().k(com.byazt.lq.ix.this.re.yj()).re(com.byazt.lq.ix.this.re.kr()).dm(com.byazt.lq.ix.this.re.oe()).st(com.byazt.lq.ix.this.ix).l(com.byazt.lq.ix.this.l).lg(com.byazt.lq.ix.this.re.hx()).ix(jSONObject.toString());
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String st(List<st> list) {
        boolean z;
        char c;
        StringBuilder sb = new StringBuilder();
        for (st stVar : list) {
            if ("ad_load".equals(stVar.ix())) {
                String st2 = stVar.st();
                st2.hashCode();
                switch (st2.hashCode()) {
                    case -1097519099:
                        if (st2.equals("loaded")) {
                            z = false;
                            break;
                        }
                        z = -1;
                        break;
                    case 112798:
                        if (st2.equals(HiAnalyticsConstant.Direction.REQUEST)) {
                            z = true;
                            break;
                        }
                        z = -1;
                        break;
                    case 109757538:
                        if (st2.equals("start")) {
                            z = 2;
                            break;
                        }
                        z = -1;
                        break;
                    case 1082290915:
                        if (st2.equals("receive")) {
                            z = 3;
                            break;
                        }
                        z = -1;
                        break;
                    default:
                        z = -1;
                        break;
                }
                switch (z) {
                    case false:
                        sb.append("0104");
                        break;
                    case true:
                        sb.append("0102");
                        break;
                    case true:
                        sb.append("0101");
                        break;
                    case true:
                        sb.append("0103");
                        break;
                }
            } else if ("ad_show".equals(stVar.ix())) {
                String st3 = stVar.st();
                st3.hashCode();
                switch (st3.hashCode()) {
                    case -1901805651:
                        if (st3.equals("invisible")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1352294148:
                        if (st3.equals("create")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 100571:
                        if (st3.equals(TtmlNode.END)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3529469:
                        if (st3.equals(br.b.V)) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 94750088:
                        if (st3.equals("click")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 109757538:
                        if (st3.equals("start")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 466743410:
                        if (st3.equals("visible")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        sb.append("0207");
                        break;
                    case 1:
                        sb.append("0201");
                        break;
                    case 2:
                        sb.append("0205");
                        break;
                    case 3:
                        sb.append("0203");
                        break;
                    case 4:
                        sb.append("0204");
                        break;
                    case 5:
                        sb.append("0202");
                        break;
                    case 6:
                        sb.append("0206");
                        break;
                }
            }
        }
        return sb.toString();
    }

    public static JSONArray ix(List<st> list) {
        JSONArray jSONArray = new JSONArray();
        for (st stVar : list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("l_type", stVar.ix());
                jSONObject.putOpt("type", stVar.st());
                jSONObject.putOpt("ts", Long.valueOf(stVar.l()));
                if (stVar.k() >= 0) {
                    jSONObject.putOpt("source", Integer.valueOf(stVar.k()));
                }
                if (stVar.eb() >= 0 && br.b.V.equals(stVar.st())) {
                    boolean z = true;
                    if (stVar.eb() != 1) {
                        z = false;
                    }
                    jSONObject.putOpt("create_show_tracker", Boolean.valueOf(z));
                }
            } catch (Throwable unused) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static int st(com.byazt.lq.ix ixVar) {
        zw zwVar;
        if (ixVar != null && (zwVar = ixVar.re) != null) {
            try {
                Map<String, Object> hn = zwVar.hn();
                if (hn == null) {
                    return 0;
                }
                Object obj = hn.get("sdk_bidding_type");
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }
}
