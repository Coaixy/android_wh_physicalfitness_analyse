package com.byazt.gx;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alipay.sdk.sys.a;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.vr;
import com.byazt.tmb.c;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 685, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m {
    public static boolean dm(zw zwVar) {
        return zwVar != null && zwVar.i() > 0;
    }

    public static boolean eb(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        int ab = zwVar.ab();
        com.byazt.rk.st wy = zwVar.wy();
        return wy != null && ab == 1 && wy.k() == 2;
    }

    public static boolean ix(zw zwVar) {
        com.byazt.ow.st mp;
        JSONObject l;
        return (zwVar == null || (mp = zwVar.mp()) == null || (l = mp.l()) == null || l.optInt("reward_slide_type", 0) != 1) ? false : true;
    }

    public static boolean k(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        int ab = zwVar.ab();
        com.byazt.rk.st wy = zwVar.wy();
        return wy != null && ab == 1 && wy.k() == 3;
    }

    public static boolean l(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        int ab = zwVar.ab();
        com.byazt.rk.st wy = zwVar.wy();
        return wy != null && ab == 1 && wy.k() == 4;
    }

    public static boolean lg(zw zwVar) {
        return (zwVar == null || zwVar.ai() == null) ? false : true;
    }

    public static boolean mi(zw zwVar) {
        return (zwVar == null || zwVar.ab() != 1 || q.st(zwVar)) ? false : true;
    }

    public static boolean re(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        return mi(zwVar) || dm(zwVar);
    }

    public static int st(zw zwVar) {
        com.byazt.ow.st mp;
        JSONObject l;
        int optInt;
        if (zwVar == null || (mp = zwVar.mp()) == null || (l = mp.l()) == null || (optInt = l.optInt("pre_request_ad_num", 4)) <= 0) {
            return 4;
        }
        return optInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final boolean z, final String str, final l lVar) {
        if (lVar != null) {
            com.byazt.hd.lg.ix().post(new com.byazt.id.lg("tt_ugen_tpl") { // from class: com.byazt.gx.m.1
                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        lVar.st(str);
                    } else {
                        lVar.st();
                    }
                }
            });
        }
    }

    private static void ix(String str, final String str2, final l lVar) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            ix(false, (String) null, lVar);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        com.byazt.rf.l l = com.byazt.xn.eb.st().ix().l();
        if (l == null) {
            ix(false, (String) null, lVar);
        } else {
            l.st(str);
            l.st(new com.byazt.ng.st() { // from class: com.byazt.gx.m.2
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    if (ixVar != null) {
                        try {
                            if (ixVar.lg() && ixVar.eb() != null) {
                                com.byazt.yk.l st = vr.st("ugeno_template_kv");
                                String eb = ixVar.eb();
                                st.put(str2, eb);
                                m.ix(true, eb, lVar);
                                return;
                            }
                        } catch (Exception unused) {
                            m.ix(false, (String) null, lVar);
                            return;
                        }
                    }
                    m.ix(false, (String) null, lVar);
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    m.ix(false, (String) null, lVar);
                }
            });
        }
    }

    public static JSONObject st(zw zwVar, View view, boolean z) {
        JSONObject cb = zwVar.cb();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            boolean z2 = false;
            jSONObject.put("voice_control", zwVar.er() == 1);
            Context context = jf.getContext();
            jSONObject3.put("width", tp.k(context, tp.k(context)));
            jSONObject3.put("height", tp.k(context, tp.eb(context)));
            if (view != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("width", tp.k(context, width) * 1.0f);
                jSONObject4.put("height", tp.k(context, height) * 1.0f);
                jSONObject2.put("content_size", jSONObject4);
            }
            jSONObject2.put("screen_size", jSONObject3);
            cb.put("env_info", jSONObject2);
            cb.put(a.j, jSONObject);
            cb.put("meta_hashcode", zwVar.dm());
            if (z && jf.ix().ow()) {
                z2 = true;
            }
            cb.put("gesture_through_enable", z2);
            cb.put("is_adapt_two_finger", jf.ix().cb());
        } catch (JSONException e) {
            ax.st(e);
        }
        return cb;
    }

    public static int ix(Context context, zw zwVar, String str) {
        if (zwVar == null) {
            return -1;
        }
        c ai = zwVar.ai();
        if (ai == null) {
            return -2;
        }
        if (TextUtils.isEmpty(str)) {
            return -3;
        }
        if (str.length() > 15) {
            return 4;
        }
        if (context != null && context.getResources().getConfiguration().orientation != 1) {
            return 9;
        }
        String ix = ai.ix();
        if (st(ix, ai.l(), (l) null) == null) {
            return TextUtils.isEmpty(ix) ? 2 : 3;
        }
        return 1;
    }

    public static boolean st(Context context, zw zwVar, String str) {
        return ix(context, zwVar, str) == 1;
    }

    public static String st(Context context, String str, zw zwVar, String str2) {
        c ai = zwVar.ai();
        JSONObject fm = zwVar.fm();
        if (str == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("icon_url", str2);
            }
            String gc = zwVar.gc();
            if (!TextUtils.isEmpty(gc)) {
                jSONObject.put("description", gc);
            }
            if (fm != null) {
                jSONObject.put("easy_pl_material", fm.toString());
            }
            if (ai != null) {
                jSONObject.put("ugen_dialog_url", ai.ix());
                jSONObject.put("ugen_dialog_md5", ai.l());
            }
            if (context != null) {
                if (context.getResources().getConfiguration().orientation == 1) {
                    jSONObject.put("vertical", "true");
                } else {
                    jSONObject.put("vertical", "false");
                }
            }
            return jSONObject.toString();
        } catch (Exception e) {
            ax.st(e);
            return "";
        }
    }

    public static JSONObject st(String str, String str2, l lVar) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            if (lVar != null) {
                lVar.st();
            }
            return null;
        }
        com.byazt.yk.l st = vr.st("ugeno_template_kv");
        if (st == null) {
            if (lVar != null) {
                lVar.st();
            }
            return null;
        }
        try {
            str3 = st.get(str2, "");
        } catch (Exception unused) {
            if (lVar != null) {
                lVar.st();
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            if (lVar != null) {
                lVar.st(str3);
            }
            return new JSONObject(str3);
        }
        if (!TextUtils.isEmpty(str)) {
            ix(str, str2, lVar);
            return null;
        }
        if (lVar != null) {
            lVar.st();
        }
        return null;
    }
}
