package com.byazt.iv;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.hv.ax;
import com.byazt.pw.BaseConstants;
import com.byazt.zc.st;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static com.byazt.hv.ax ix;
    public static final Map<String, st> st = Collections.synchronizedMap(new HashMap());

    public interface st {
        void onDialogBtnNo();

        void onDialogBtnYes();

        void onDialogCancel();
    }

    public static st eb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st.remove(str);
    }

    public static void k(com.byazt.tmb.zw zwVar, Context context, String str) {
        int q = com.byazt.tmb.g.q(zwVar);
        if (zwVar == null || context == null) {
            return;
        }
        if (zwVar.hb() == 4 || q != 0) {
            com.byazt.pq.st st2 = com.byazt.ln.dm.st(context, zwVar, str);
            if (st2 instanceof com.byazt.pq.st) {
                st2.dm().st(false);
            }
            st2.st(zwVar, false);
        }
    }

    public static void l(final com.byazt.tmb.zw zwVar, String str, final Context context, final String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = zwVar.h();
        }
        st(context, zwVar.yj(), str, new st() { // from class: com.byazt.iv.mi.5
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                mi.k(com.byazt.tmb.zw.this, context, str2);
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
            }
        });
    }

    public static void ix(final com.byazt.tmb.zw zwVar, String str, final Context context, final String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = zwVar.h();
        }
        st(context, zwVar.yj(), new st() { // from class: com.byazt.iv.mi.4
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                mi.k(com.byazt.tmb.zw.this, context, str2);
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
            }
        }, str);
    }

    public static void st(Context context, String str, String str2, String str3, st stVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        st(str, stVar);
        TTDelegateActivity.st(context, str, str2, str3);
    }

    public static void l(com.byazt.tmb.zw zwVar, Context context, String str) {
        l(zwVar, null, context, str);
    }

    public static void st(final Context context, final String str, final String str2, final String str3, final st stVar, final com.byazt.sfz.mi miVar, final com.byazt.tmb.zw zwVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.iv.mi.1
            @Override // java.lang.Runnable
            public void run() {
                boolean st2 = com.byazt.hv.dm.iy().st(true);
                if (!com.byazt.zq.ix.l()) {
                    if (mi.st.containsKey(str)) {
                        return;
                    }
                    if (!uh.k() && !st2) {
                        return;
                    }
                }
                mi.st(str, stVar);
                TTDelegateActivity.st(context, str, str2, str3, miVar, zwVar);
            }
        });
    }

    public static void ix(com.byazt.tmb.zw zwVar, Context context, String str) {
        st(zwVar, (String) null, context, str);
    }

    public static void l(String str) {
        st(str, 2);
    }

    public static void ix(Context context, String str, String str2, st stVar) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        st(str2, stVar);
        TTDelegateActivity.l(context, str2, str);
    }

    public static void k(String str) {
        st(str, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.byazt.hv.ax l() {
        if (ix == null) {
            ix = ax.st.st(com.byazt.ch.st.st(com.byazt.hv.jf.getContext()).st(2));
        }
        return ix;
    }

    public static void ix(String str) {
        st(str, 1);
    }

    public static void st(final Context context, final String str, final String str2, final String str3, final st stVar, final com.byazt.tmb.zw zwVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.iv.mi.2
            @Override // java.lang.Runnable
            public void run() {
                boolean st2 = com.byazt.hv.dm.iy().st(true);
                if (!com.byazt.zq.ix.l()) {
                    if (mi.st.containsKey(str)) {
                        return;
                    }
                    if (!uh.k() && !st2) {
                        return;
                    }
                }
                mi.st(str, stVar);
                TTDelegateActivity.st(context, str, str2, str3, zwVar);
            }
        });
    }

    public static void st(String str) {
        Map<String, st> map = st;
        if (map != null) {
            map.remove(str);
        }
    }

    private static void st(Context context, String str, st stVar, String str2, com.byazt.tmb.zw zwVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        st(str, stVar);
        TTDelegateActivity.st(context, str, str2, zwVar);
    }

    public static void st(final com.byazt.tmb.zw zwVar, String str, final Context context, final String str2) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = zwVar.h();
        }
        st(context, zwVar.yj(), new st() { // from class: com.byazt.iv.mi.3
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                mi.k(com.byazt.tmb.zw.this, context, str2);
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
            }
        }, str, zwVar);
    }

    public static void st(com.byazt.tmb.zw zwVar, Context context, String str) {
        st(zwVar, (String) null, context, str);
    }

    public static void st(Context context, String str, st stVar, String str2) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        st(str, stVar);
        TTDelegateActivity.ix(context, str, str2);
    }

    public static void st(Context context, String str, String str2, st stVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        st(str, stVar);
        TTDelegateActivity.st(context, str, str2);
    }

    public static void st(Context context, com.byazt.tmb.zw zwVar, String str) {
        st(context, (String) null, zwVar, str);
    }

    public static void st(final Context context, String str, final com.byazt.tmb.zw zwVar, final String str2) {
        if (zwVar == null) {
            return;
        }
        String yj = zwVar.yj();
        if (TextUtils.isEmpty(yj)) {
            return;
        }
        st(yj, new st() { // from class: com.byazt.iv.mi.6
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                mi.k(com.byazt.tmb.zw.this, context, str2);
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
            }
        });
        com.byazt.tmb.re yx = zwVar.yx();
        if (yx == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = yx.lg();
        }
        TTDelegateActivity.l(context, yj, str);
    }

    public static void st(Context context, String str) {
        TTDelegateActivity.st(context, str);
        com.byazt.vl.ax.st().st(str);
    }

    public static void st(Context context, String str, String str2, String str3, String str4, String str5, st stVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        st(str, stVar);
        TTDelegateActivity.st(context, str, str2, str3, str4, str5);
    }

    public static void st(Context context, String str, boolean z, st stVar) {
        if (z) {
            TTDelegateActivity.st(context, str, z);
        } else {
            if (TextUtils.isEmpty(str) || stVar == null) {
                return;
            }
            st(str, stVar);
            TTDelegateActivity.st(context, str, z);
        }
    }

    public static void st(final String str, final st stVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        if (com.byazt.zq.ix.l()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("addDialogListener") { // from class: com.byazt.iv.mi.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        mi.l().st(str, new com.byazt.wv.st(stVar));
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
        } else {
            st.put(str, stVar);
        }
    }

    private static void st(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.byazt.zq.ix.l()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("doHandler") { // from class: com.byazt.iv.mi.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        mi.l().st(str, i);
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
            return;
        }
        st eb = eb(str);
        if (eb == null) {
            return;
        }
        if (i == 1) {
            eb.onDialogBtnYes();
            return;
        }
        if (i == 2) {
            eb.onDialogBtnNo();
        } else if (i != 3) {
            eb.onDialogCancel();
        } else {
            eb.onDialogCancel();
        }
    }

    public static void st(Context context, String str, com.byazt.tmb.zw zwVar) {
        TTDelegateActivity.st(context, str, zwVar);
    }

    public static void st(Context context, final com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return;
        }
        new st.C0327st().eb(zwVar.yj()).st("pangle_logo").ix("open_policy").k(zwVar.oe()).st(new com.byazt.ao.st() { // from class: com.byazt.iv.mi.9
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ad_info", com.byazt.tmb.zw.this.hx());
                jSONObject2.put("ad_slot_type", uh.v(com.byazt.tmb.zw.this));
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
        TTDelegateActivity.ix(context, zwVar.hx());
    }

    public static boolean st(com.byazt.tmb.zw zwVar) {
        if (zwVar == null || zwVar.sx() || zwVar.or() == null || com.byazt.tmb.g.ax(zwVar) == 1 || zwVar.hb() != 4 || com.byazt.tmb.g.t(zwVar) == 0) {
            return false;
        }
        int i = zwVar.i();
        return i == 4 || i == 5;
    }
}
