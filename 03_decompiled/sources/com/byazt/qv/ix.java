package com.byazt.qv;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.br;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static Map<String, Map<String, Map<String, Integer>>> st = new HashMap();

    private static void dm(String str, String str2) {
        st(str, str2, "lvs_c");
    }

    private static void eb(String str, String str2) {
        st(str, str2, "fpu_c");
    }

    private static void ix(String str, String str2) {
        st(str, str2, "ps_c");
    }

    private static void k(String str, String str2) {
        st(str, str2, "fo_c");
    }

    private static void l(String str, String str2) {
        st(str, str2, "fpl_c");
    }

    private static void lg(String str, String str2) {
        st(str, str2, "lvsu_c");
    }

    private static void m(String str, String str2) {
        st(str, str2, "lve_c");
    }

    private static void mi(String str, String str2) {
        st(str, str2, "pe_c");
    }

    private static void re(String str, String str2) {
        st(str, str2, "fb_c");
    }

    public static void st(String str, zw zwVar) {
        char c;
        if (TextUtils.isEmpty(str)) {
        }
        com.byazt.ad.l lVar = (com.byazt.ad.l) com.byazt.zx.l.st("pitaya");
        if (lVar == null || lVar.isPitayaEnvAvailable()) {
            try {
                String valueOf = String.valueOf(uh.v(zwVar));
                String st2 = uh.st(zwVar, "-1");
                switch (str.hashCode()) {
                    case -2093321865:
                        if (str.equals("load_video_cancel")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1643912491:
                        if (str.equals("feed_over")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case -1643892427:
                        if (str.equals("feed_play")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3529469:
                        if (str.equals(br.b.V)) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 211925867:
                        if (str.equals("load_video_error")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 224898501:
                        if (str.equals("load_video_start")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 566194974:
                        if (str.equals("feed_break")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 578633749:
                        if (str.equals("feed_pause")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1409113254:
                        if (str.equals("load_video_success")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1912965437:
                        if (str.equals("play_error")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1925938071:
                        if (str.equals("play_start")) {
                            c = 4;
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
                        dm(valueOf, st2);
                        break;
                    case 1:
                        v(valueOf, st2);
                        break;
                    case 2:
                        lg(valueOf, st2);
                        break;
                    case 3:
                        m(valueOf, st2);
                        break;
                    case 4:
                        ix(valueOf, st2);
                        break;
                    case 5:
                        l(valueOf, st2);
                        break;
                    case 6:
                        re(valueOf, st2);
                        break;
                    case 7:
                        eb(valueOf, st2);
                        break;
                    case '\b':
                        k(valueOf, st2);
                        break;
                    case '\t':
                        mi(valueOf, st2);
                        break;
                    case '\n':
                        st(valueOf, st2);
                        break;
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    private static void v(String str, String str2) {
        st(str, str2, "lvc_c");
    }

    private static void st(String str, String str2) {
        st(str, str2, "show_c");
    }

    private static void st(String str, String str2, String str3) {
        Map<String, Map<String, Integer>> map = st.get(str);
        if (map == null) {
            map = new HashMap<>();
            st.put(str, map);
        }
        Map<String, Integer> map2 = map.get(str2);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(str2, map2);
        }
        Integer num = map2.get(str3);
        if (num == null) {
            map2.put(str3, 1);
        } else {
            map2.put(str3, Integer.valueOf(num.intValue() + 1));
        }
    }

    public static JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        if (st.isEmpty()) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Map<String, Map<String, Integer>>> entry : st.entrySet()) {
                String key = entry.getKey();
                Map<String, Map<String, Integer>> value = entry.getValue();
                JSONObject jSONObject2 = new JSONObject();
                if (value != null) {
                    for (Map.Entry<String, Map<String, Integer>> entry2 : value.entrySet()) {
                        String key2 = entry2.getKey();
                        Map<String, Integer> value2 = entry2.getValue();
                        JSONObject jSONObject3 = new JSONObject();
                        if (value2 != null) {
                            for (Map.Entry<String, Integer> entry3 : value2.entrySet()) {
                                jSONObject3.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        jSONObject2.put(key2, jSONObject3);
                    }
                }
                jSONObject.put(key, jSONObject2);
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return jSONObject;
    }
}
