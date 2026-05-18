package com.byazt.hv;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.byazt.wy.st;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;

@com.byazt.od.st(st = {0, 1, 26, 209})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ut {
    public static boolean st(zw zwVar, String str, boolean z) {
        if (zwVar == null) {
            return false;
        }
        String oc = zwVar.oc();
        if (TextUtils.isEmpty(oc)) {
            return false;
        }
        return st(oc, zwVar, str, z);
    }

    public static boolean st(String str, zw zwVar, String str2, boolean z) {
        return st(jf.getContext(), str, zwVar, uh.l(str2), str2, z);
    }

    public static boolean st(Context context, String str, zw zwVar, String str2, boolean z) {
        return st(context, str, zwVar, uh.l(str2), str2, z);
    }

    public static boolean st(Context context, String str, zw zwVar, int i, String str2, boolean z) {
        try {
            Intent st = st(context, str, zwVar, i, null, str2, false);
            st.putExtra("web_dl_factors", z);
            return com.byazt.hd.ix.st(context, st, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean st(Object obj) {
        if (obj == null || !(obj instanceof st.InterfaceC0307st)) {
            return false;
        }
        try {
            return ((st.InterfaceC0307st) obj).ab();
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent st(Context context, String str, zw zwVar, int i, Object obj, String str2, boolean z) {
        Class cls;
        boolean z2 = false;
        if (com.byazt.tmb.q.eb(zwVar)) {
            cls = TTSevenScreenWebPageActivity.class;
        } else {
            if (!com.byazt.tmb.q.re(zwVar) || zwVar == null || zwVar.m()) {
                if (com.byazt.gx.m.re(zwVar)) {
                    cls = TTNativePageActivity.class;
                } else if ((obj instanceof com.byazt.uj.lg) || !zw.ix(zwVar) || st(obj) || !uh.mi(zwVar) || (zwVar != null && zwVar.m())) {
                    cls = TTWebPageActivity.class;
                } else {
                    z2 = true;
                }
            }
            cls = TTVideoWebPageActivity.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        if (z2) {
            st(context, zwVar, obj, z, intent);
        }
        st(context, str, zwVar, i, str2, intent);
        return intent;
    }

    private static void st(Context context, zw zwVar, Object obj, boolean z, Intent intent) {
        int i;
        if (obj != null) {
            r1 = obj instanceof st.InterfaceC0307st ? ((st.InterfaceC0307st) obj).mp() : null;
            if (r1 != null) {
                intent.putExtra("multi_process_data", r1.st().toString());
            }
        }
        if ((obj instanceof com.byazt.aji.ix) && (r1 = ((com.byazt.aji.ix) obj).sl()) != null) {
            intent.putExtra("multi_process_data", r1.st().toString());
        }
        if (r1 != null) {
            intent.putExtra("video_is_auto_play", r1.k);
            com.byazt.hd.ax.st("videoDataModel", "videoDataModel=" + r1.st().toString());
        }
        if (r1 != null || z) {
            try {
                if (r1 != null) {
                    i = (int) ((r1.mi / r1.eb) * 100.0f);
                } else {
                    com.byazt.wy.st stVar = new com.byazt.wy.st();
                    stVar.mi = 100L;
                    stVar.st = true;
                    stVar.k = uh.x(zwVar);
                    intent.putExtra("multi_process_data", stVar.st().toString());
                    i = 100;
                }
                if (zwVar.sj() == 0) {
                    intent.setComponent(new ComponentName(context, (Class<?>) TTVideoScrollWebPageActivity.class));
                } else {
                    if (zwVar.sj() <= 0 || i <= zwVar.sj() || !uh.x(zwVar)) {
                        return;
                    }
                    intent.setComponent(new ComponentName(context, (Class<?>) TTVideoScrollWebPageActivity.class));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static void st(Context context, String str, zw zwVar, int i, String str2, Intent intent) {
        if (!new com.byazt.ewo.l(context, zwVar).k(false)) {
            zwVar.l(true);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", zwVar.jr());
        intent.putExtra("title", zwVar.af());
        intent.putExtra("sdk_version", z.k);
        intent.putExtra("ad_id", zwVar.yj());
        intent.putExtra("log_extra", zwVar.oe());
        intent.putExtra("icon_url", zwVar.nx() == null ? null : zwVar.nx().st());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i);
        intent.putExtra("is_outer_click", true);
        intent.putExtra("get_phone_num_status", zwVar.re());
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        uh.st(intent, zwVar);
    }

    public static boolean st(Context context, zw zwVar, int i, String str, String str2) {
        try {
            Intent intent = new Intent(context, (Class<?>) TTNativePageActivity.class);
            intent.putExtra("is_replace_dialog", true);
            st(context, (String) null, zwVar, i, str, intent);
            if (zw.ix(zwVar) && !TextUtils.isEmpty(str2)) {
                intent.putExtra("multi_process_data", str2);
            }
            return com.byazt.hd.ix.st(context, intent, null);
        } catch (Throwable unused) {
            return false;
        }
    }
}
