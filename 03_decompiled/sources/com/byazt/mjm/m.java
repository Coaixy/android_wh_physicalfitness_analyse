package com.byazt.mjm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.ys.x;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.msdk.api.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class m {
    public static st ix = null;
    public static long k = -1;
    public static long l = -1;
    public static Context st;

    @Nullable
    public static Map<String, String> dm() {
        return com.byazt.cm.st.v().e();
    }

    public static String eb() {
        return com.byazt.esl.ix.ix();
    }

    public static long ix() {
        return l;
    }

    public static void k() {
        if (st == null || ix == null) {
            return;
        }
        if (k == -1) {
            k = System.currentTimeMillis();
            com.byazt.orw.ix.ix("TMe", "call start up time " + k);
        }
        ix(st, ix);
        com.byazt.eex.k.ix();
    }

    public static long l() {
        return k;
    }

    public static boolean lg() {
        return com.byazt.hv.dm.iy().jz();
    }

    @Nullable
    public static String m() {
        return com.byazt.cm.st.v().f();
    }

    @Nullable
    public static String mi() {
        return com.byazt.cm.st.v().ek();
    }

    public static boolean re() {
        return com.byazt.cm.st.v().ax();
    }

    @Deprecated
    public static void sl() {
        com.byazt.cm.ix.ix().k(com.byazt.wp.st.st().l("if_test"));
    }

    public static void st(final Activity activity, final List<t> list, final int i, final int i2) {
        st(new e() { // from class: com.byazt.mjm.m.1
            @Override // com.byazt.mjm.e
            public void st() {
                com.byazt.hxk.k.st().st(activity, list, i, i2);
            }
        });
    }

    @Nullable
    public static Map<String, Object> t() {
        return com.byazt.cm.st.v().mp();
    }

    @Nullable
    public static String v() {
        return com.byazt.cm.st.v().sl();
    }

    @Nullable
    @Deprecated
    public static com.byazt.bx.st eb(String str) {
        return com.byazt.de.st.st(str);
    }

    private static void ix(@NonNull Context context, @NonNull st stVar) {
        com.byazt.cm.st.v().l(stVar.st());
        com.byazt.cm.st.v().l(stVar.ek());
        com.byazt.kn.st.st().re();
        com.byazt.eex.l.st(stVar, context.getApplicationContext());
        com.byazt.kn.st.st().mi();
    }

    @Nullable
    public static String l(String str) {
        str.hashCode();
        switch (str) {
            case "tt_pangle_preview_ext":
                return com.byazt.ct.eb.l();
            case "tt_pangle_preview_creative_id":
                return com.byazt.ct.eb.ix();
            case "tt_pangle_preview_ad_id":
                return com.byazt.ct.eb.st();
            default:
                return null;
        }
    }

    @Nullable
    @Deprecated
    public static com.byazt.sa.k re(String str) {
        return com.byazt.de.ix.st().st(str);
    }

    public static void st(e eVar) {
        com.byazt.cm.ix.ix().st(eVar);
    }

    public static boolean st() {
        if (TextUtils.isEmpty(com.byazt.cm.st.v().sl())) {
            return false;
        }
        return com.byazt.cm.ix.ix().y();
    }

    public static void st(@NonNull Context context, @NonNull st stVar) {
        if (l == -1) {
            l = System.currentTimeMillis();
            if (stVar != null && stVar.l()) {
                com.byazt.orw.ix.st();
                com.byazt.kf.st.st();
            }
            com.byazt.orw.ix.ix("TMe", "call init time " + l);
            st = context;
            ix = stVar;
        }
    }

    public static void ix(String str) {
        com.byazt.cm.st.v().eb(str);
    }

    @Nullable
    public static String ix(Context context) {
        return x.ix();
    }

    @Deprecated
    public static boolean k(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(com.byazt.cm.st.v().sl())) {
            return false;
        }
        return com.byazt.cm.ix.ix().l(str);
    }

    public static boolean ix(String str, String str2) {
        return com.byazt.eex.st.ix(str, str2);
    }

    @Deprecated
    public static void ix(int i) {
        com.byazt.cm.ix.ix().k(i);
    }

    public static void st(re reVar) {
        com.byazt.cm.st.v().st(reVar, false);
    }

    public static void st(String str) {
        com.byazt.orw.ix.st("TTMediationSDK", "app运行中setPulisherDid: ".concat(String.valueOf(str)));
        com.byazt.cm.st.v().k(str);
    }

    public static void st(com.byazt.cy.k kVar) {
        com.byazt.cm.st.v().ix().ix(com.byazt.de.eb.st(kVar));
        com.byazt.cm.st.v().i();
        com.byazt.eex.l.st(com.byazt.de.eb.st(kVar));
    }

    public static void st(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 3);
        com.byazt.ys.k.st(context, intent, null);
    }

    public static void st(Context context, int[] iArr) {
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permissions", iArr);
        if (context != null) {
            com.byazt.ys.k.st(context, intent, null);
        }
    }

    public static void st(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put(com.byazt.sa.st.eb, Integer.valueOf(i));
        Map<String, com.byazt.sa.k> ix2 = com.byazt.de.ix.st().ix();
        if (ix2 == null || ix2.size() == 0) {
            return;
        }
        for (com.byazt.sa.k kVar : com.byazt.de.ix.st().l()) {
            if (kVar != null) {
                kVar.st(hashMap);
            }
        }
    }

    public static int st(l lVar) {
        com.byazt.sa.k st2 = com.byazt.de.ix.st().st(MediationConstant.ADN_GDT);
        if (st2 == null) {
            return 0;
        }
        return st2.st(lVar);
    }

    public static boolean st(String str, String str2) {
        return com.byazt.eex.st.st(str, str2);
    }

    public static void st(com.byazt.eqa.st stVar) {
        if (!com.byazt.eex.l.ix()) {
            com.byazt.cm.st.v().st(stVar);
        } else if (stVar != null) {
            stVar.st();
        }
    }
}
