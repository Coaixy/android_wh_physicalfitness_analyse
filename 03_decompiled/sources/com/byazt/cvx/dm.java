package com.byazt.cvx;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.gf.AdDownloadController;
import com.byazt.oh.JumpKllkActivity;
import com.byazt.pw.BaseConstants;
import com.byazt.qjk.DownloadController;
import com.byazt.suh.DownloadMarketInterceptor;
import com.byazt.suh.q;
import com.byazt.wmm.AdBaseConstants;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.x;
import com.igexin.push.core.b;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.tencent.smtt.sdk.TbsListener;
import com.tianmu.http.constant.HttpConstant;
import com.umeng.ccg.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 294, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public static final String st = "dm";

    private static void dm(final Context context, final com.byazt.bgu.eb ebVar, final String str) {
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.cvx.dm.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject lg = com.byazt.yyx.sl.lg();
                String optString = lg.optString("s");
                final JSONObject jSONObject = new JSONObject();
                String st2 = com.byazt.ho.l.st(lg.optString("x"), optString);
                JSONObject jSONObject2 = new JSONObject();
                t.st(jSONObject2, "t", "v");
                t.st(jSONObject2, "p", str);
                byte[] bytes = jSONObject2.toString().getBytes();
                com.byazt.yyx.sl.k().st(st2, com.byazt.yyx.sl.f().st(bytes, bytes.length), "application/octet-stream;tt-data=a", 0, new q() { // from class: com.byazt.cvx.dm.7.1
                    @Override // com.byazt.suh.q
                    public void st(String str2) {
                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                        dm.ix(context, str, str2, ebVar, jSONObject);
                    }

                    @Override // com.byazt.suh.q
                    public void st(Throwable th) {
                        com.byazt.ht.st.st(dm.st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
                        t.st(jSONObject, "ttdownloader_message", th != null ? th.getMessage() : b.m);
                        dm.ix(ebVar, jSONObject, 7, 5, BaseConstants.MARKET_PREFIX + str);
                    }
                });
            }
        });
    }

    private static void eb(final Context context, final com.byazt.bgu.eb ebVar, final String str) {
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.cvx.dm.5
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ht.st.st(dm.st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject lg = com.byazt.yyx.sl.lg();
                    Thread.sleep(lg.optInt("m2_delay_millis", 1000));
                    com.byazt.ur.st.st().st(context, true);
                    com.byazt.ur.ix ixVar = new com.byazt.ur.ix();
                    ixVar.st = 1;
                    ixVar.ix = 0;
                    String st2 = com.byazt.ho.l.st(lg.optString("v"), lg.optString("s"));
                    ixVar.l = String.format(st2, str);
                    com.byazt.ur.st.st().st(ixVar, (com.byazt.ur.k) null);
                    com.byazt.ur.st.st().ix();
                    dm.ix(ebVar, jSONObject, -1, 2, String.format(st2, str));
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                    dm.ix(ebVar, jSONObject, 1, 2, BaseConstants.MARKET_PREFIX + str);
                }
            }
        });
    }

    private static com.byazt.bgu.mi k(@NonNull Context context, @NonNull String str) {
        try {
            Uri parse = Uri.parse("https://www.samsungapps.com/appquery/appDetail.as?appId=" + str);
            Intent intent = new Intent();
            intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
            intent.setData(parse);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            return new com.byazt.bgu.mi(5);
        } catch (Exception unused) {
            return new com.byazt.bgu.mi(6, 14);
        }
    }

    private static void l(Context context, com.byazt.bgu.eb ebVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.st(context, str, ebVar.st);
        } catch (Exception unused) {
            com.byazt.ht.st.st(st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
            ix(ebVar, jSONObject, 14, 11, BaseConstants.MARKET_PREFIX + str);
        }
    }

    private static void lg(Context context, com.byazt.bgu.eb ebVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.st(str, ebVar.st, BaseConstants.VIVO_MARKET_NEED_COMMENT);
        } catch (Exception unused) {
            com.byazt.ht.st.st(st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
            ix(ebVar, jSONObject, 9, 8, BaseConstants.MARKET_PREFIX + str);
        }
    }

    private static void mi(Context context, com.byazt.bgu.eb ebVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.st(str, ebVar.st);
        } catch (Exception unused) {
            com.byazt.ht.st.st(st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
            ix(ebVar, jSONObject, 13, 10, BaseConstants.MARKET_PREFIX + str);
        }
    }

    private static void re(final Context context, final com.byazt.bgu.eb ebVar, final String str) {
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.cvx.dm.6
            @Override // java.lang.Runnable
            public void run() {
                JSONObject lg = com.byazt.yyx.sl.lg();
                final JSONObject jSONObject = new JSONObject();
                try {
                    String optString = lg.optString("s");
                    String st2 = com.byazt.ho.l.st(lg.optString("bw"), optString);
                    String st3 = com.byazt.ho.l.st(lg.optString("bx"), optString);
                    String st4 = com.byazt.ho.l.st(lg.optString("by"), optString);
                    Uri.Builder builder = new Uri.Builder();
                    builder.scheme("https").authority(st2).appendPath(st3).appendQueryParameter(st4, str);
                    com.byazt.yyx.sl.k().st("GET", builder.build().toString(), null, new q() { // from class: com.byazt.cvx.dm.6.1
                        @Override // com.byazt.suh.q
                        public void st(String str2) {
                            if (!TextUtils.isEmpty(str2)) {
                                String l = dm.l(str2);
                                if (!TextUtils.isEmpty(l)) {
                                    String k = dm.k(l);
                                    if (!TextUtils.isEmpty(k)) {
                                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                        dm.ix(context, ebVar, str, k);
                                        return;
                                    }
                                }
                            }
                            com.byazt.ht.st.st(dm.st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
                            dm.ix(ebVar, jSONObject, 10, 9, BaseConstants.MARKET_PREFIX + str);
                        }

                        @Override // com.byazt.suh.q
                        public void st(Throwable th) {
                            com.byazt.ht.st.st(dm.st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
                            t.st(jSONObject, "ttdownloader_message", th != null ? th.getMessage() : b.m);
                            dm.ix(ebVar, jSONObject, 11, 9, BaseConstants.MARKET_PREFIX + str);
                        }
                    });
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                    dm.ix(ebVar, jSONObject, 4, 9, BaseConstants.MARKET_PREFIX + str);
                }
            }
        });
    }

    private static com.byazt.bgu.mi ix(Context context, com.byazt.bgu.eb ebVar, String str) {
        Intent intent = new Intent(context, (Class<?>) JumpKllkActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("p", str);
        intent.putExtra("id", ebVar.st);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        JSONObject jSONObject = new JSONObject();
        try {
            context.startActivity(intent);
            return new com.byazt.bgu.mi(7, "am_kllk2");
        } catch (Throwable unused) {
            ix(ebVar, jSONObject, 1, 3, BaseConstants.MARKET_PREFIX + str);
            return st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
    }

    public static boolean l(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(uri);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        String m = com.byazt.ho.eb.m();
        if (t.eb(com.byazt.yyx.sl.getContext(), m)) {
            intent.setPackage(m);
        }
        if (!t.st(com.byazt.yyx.sl.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "start HM2");
            return false;
        }
    }

    public static com.byazt.bgu.mi st(Context context, Uri uri) {
        Intent intent;
        if (!com.byazt.ho.eb.l() && (context == null || uri == null || !BaseConstants.SCHEME_MARKET.equals(uri.getScheme()))) {
            return new com.byazt.bgu.mi(6, 12);
        }
        try {
            String m = com.byazt.ho.eb.m();
            if (com.byazt.ho.eb.iy() && (TextUtils.isEmpty(m) || !t.eb(context, m))) {
                m = x.af;
                Uri.Builder buildUpon = uri.buildUpon();
                buildUpon.scheme(BaseConstants.SCHEME_MARKET);
                intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, buildUpon.build());
            } else {
                intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, uri);
            }
            if (!t.st(context, intent)) {
                return new com.byazt.bgu.mi(6, 13);
            }
            if (t.eb(context, m) && !com.byazt.ho.eb.mi()) {
                intent.setPackage(m);
            }
            if (com.byazt.ytr.st.l().st("fix_jump_market")) {
                intent.addFlags(335544320);
            } else if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            if (com.byazt.ytr.st.l().ix("test_jump_market_failed") == 1) {
                com.byazt.uzz.l.st().st(false, "jump market error");
                return new com.byazt.bgu.mi(6, 25);
            }
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            return new com.byazt.bgu.mi(5);
        } catch (Exception unused) {
            return new com.byazt.bgu.mi(6, 14);
        }
    }

    private static com.byazt.bgu.mi k(Context context, com.byazt.bgu.eb ebVar, String str) {
        Intent intent = new Intent(context, (Class<?>) JumpKllkActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("dl", true);
        intent.putExtra("p", str);
        intent.putExtra("id", ebVar.st);
        if (Build.VERSION.SDK_INT >= 29) {
            intent.putExtra("bk", BaseConstants.KLLK_PROMOTION_HEYTAP_PKG_INFO);
        } else if (t.eb(context, BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO)) {
            intent.putExtra("bk", BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO);
        } else if (t.eb(context, BaseConstants.KLLK_PROMOTION_COLOROS_PKG_INFO)) {
            intent.putExtra("bk", BaseConstants.KLLK_PROMOTION_COLOROS_PKG_INFO);
        } else {
            return st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        JSONObject jSONObject = new JSONObject();
        try {
            context.startActivity(intent);
            return new com.byazt.bgu.mi(7, "am_kllk3");
        } catch (Throwable unused) {
            ix(ebVar, jSONObject, 1, 3, BaseConstants.MARKET_PREFIX + str);
            return st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Context context, String str, String str2, @NonNull com.byazt.bgu.eb ebVar, @NonNull JSONObject jSONObject) {
        t.st(jSONObject, "ttdownloader_type", (Object) 5);
        try {
            String st2 = com.byazt.ho.l.st(new JSONObject(str2).optString("a"));
            if (!TextUtils.isEmpty(st2)) {
                TTDelegateActivity.st(str, ebVar.st, st2, jSONObject);
                return;
            }
            com.byazt.ht.st.st(st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
            ix(ebVar, jSONObject, 5, 5, BaseConstants.MARKET_PREFIX + str);
        } catch (Exception unused) {
            com.byazt.ht.st.st(st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
            ix(ebVar, jSONObject, 6, 5, BaseConstants.MARKET_PREFIX + str);
        }
    }

    public static boolean l(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.addFlags(268435456);
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return false;
        }
    }

    public static boolean ix(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(uri);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        String m = com.byazt.ho.eb.m();
        if (t.eb(com.byazt.yyx.sl.getContext(), m)) {
            intent.setPackage(m);
        }
        if (!t.st(com.byazt.yyx.sl.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "start HM1");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String l(String str) {
        String str2;
        Matcher matcher = Pattern.compile("<input[\\s\\S]*>\\n").matcher(str);
        if (matcher.find()) {
            str2 = matcher.group();
        } else {
            str2 = "";
        }
        if (!str2.equals(null) && str2.length() > 0) {
            for (String str3 : str2.split("\\n")) {
                if (str3.startsWith("<input")) {
                    for (String str4 : str3.split("\\s")) {
                        if (str4.startsWith("value")) {
                            return str4.substring(7, str4.length() - 1);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(String str) {
        List<String> pathSegments = Uri.parse(str).getPathSegments();
        if (pathSegments.size() > 0) {
            return pathSegments.get(pathSegments.size() - 1);
        }
        return null;
    }

    public static com.byazt.bgu.mi st(final Context context, Uri uri, com.byazt.bgu.eb ebVar) {
        com.byazt.js.ix ixVar;
        if (context != null && com.byazt.ht.m.st(uri)) {
            try {
                final Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, uri);
                if (!t.st(context, intent)) {
                    return new com.byazt.bgu.mi(6, 13);
                }
                String m = com.byazt.ho.eb.m();
                if (t.eb(context, m)) {
                    intent.setPackage(m);
                }
                intent.addFlags(335544320);
                if (com.byazt.ytr.st.l().ix("test_jump_market_failed") == 1 && "local_test".equals(com.byazt.yyx.sl.m().l)) {
                    com.byazt.uzz.l.st().st(false, "jump market error");
                    return new com.byazt.bgu.mi(6, 25);
                }
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                long optLong = com.byazt.yyx.sl.lg().optLong("market_jump_delay", 1000L);
                if (optLong > 0 && ebVar != null && (ixVar = ebVar.eb) != null && !ixVar.o()) {
                    com.byazt.mk.dm.st().ix().post(new Runnable() { // from class: com.byazt.cvx.dm.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.yyx.sl.l().st(8, com.byazt.yyx.sl.getContext(), null, "浏览器跳转失败，正在前往应用商店", null, 0);
                        }
                    });
                }
                com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.cvx.dm.2
                    @Override // java.lang.Runnable
                    public void run() {
                        context.startActivity(intent);
                    }
                }, optLong);
                return new com.byazt.bgu.mi(5);
            } catch (Exception unused) {
                return new com.byazt.bgu.mi(6, 14);
            }
        }
        return new com.byazt.bgu.mi(6, 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(com.byazt.bgu.eb ebVar, JSONObject jSONObject, int i, int i2, String str) {
        t.st(jSONObject, "error_code", Integer.valueOf(i));
        t.st(jSONObject, "ttdownloader_type", Integer.valueOf(i2));
        t.st(jSONObject, "rmu", str);
        t.st(jSONObject, com.byazt.ho.eb.m(), Integer.valueOf(t.ix(com.byazt.yyx.sl.getContext(), com.byazt.ho.eb.m())));
        com.byazt.lt.st.st().ix("am_result", jSONObject, ebVar);
    }

    public static com.byazt.bgu.mi ix(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return new com.byazt.bgu.mi(4, 11);
        }
        if (context == null) {
            context = com.byazt.yyx.sl.getContext();
        }
        Intent mi = t.mi(context, str);
        if (mi == null) {
            return new com.byazt.bgu.mi(4, 22);
        }
        mi.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        try {
            context.startActivity(mi);
            return new com.byazt.bgu.mi(3);
        } catch (Exception unused) {
            return new com.byazt.bgu.mi(4, 23);
        }
    }

    public static com.byazt.bgu.mi ix(String str, com.byazt.js.st stVar) {
        if (TextUtils.isEmpty(str)) {
            return new com.byazt.bgu.mi(2, 21);
        }
        Context context = com.byazt.yyx.sl.getContext();
        String packageName = stVar.jf().getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            sl.st().st(st, "tryOpenByUrl", "获取到跳转中转Activity的intent");
            Intent st2 = st(context, stVar, packageName, 2, str);
            if (st2 != null) {
                com.byazt.bgu.mi st3 = st(context, st2, stVar, true, str);
                if (st3.getType() == 1) {
                    return st3;
                }
            }
        }
        Uri parse = Uri.parse(str);
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(parse);
        intent.addFlags(268435456);
        intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        if (com.byazt.ytr.st.l().st("fix_app_link_flag")) {
            intent.addFlags(67108864);
        }
        return st(context, intent, stVar, false, str);
    }

    public static com.byazt.bgu.mi st(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if (com.byazt.ho.eb.mi() && t.eb(context, "com.sec.android.app.samsungapps")) {
                return k(context, str);
            }
            return st(context, com.byazt.lfu.st.st(context, str));
        }
        return new com.byazt.bgu.mi(6, 11);
    }

    public static com.byazt.bgu.mi st(Context context, com.byazt.bgu.eb ebVar, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if (com.byazt.ho.eb.mi() && t.eb(context, "com.sec.android.app.samsungapps")) {
                return k(context, str);
            }
            if (ebVar.ix.isAd() && ebVar.k.enableAM()) {
                JSONArray optJSONArray = com.byazt.yyx.sl.lg().optJSONArray("am_plans");
                if (com.byazt.ho.eb.eb() && com.byazt.ho.st.st(optJSONArray, "am_3")) {
                    return ix(context, ebVar, str);
                }
                if (com.byazt.ho.eb.re() && com.byazt.ho.st.st(optJSONArray, "am_2")) {
                    eb(context, ebVar, str);
                    return new com.byazt.bgu.mi(7, "am_m2");
                }
                if (com.byazt.ho.eb.k() && com.byazt.ho.st.st(optJSONArray, "am_5")) {
                    dm(context, ebVar, str);
                    return new com.byazt.bgu.mi(7, "am_v1");
                }
                if (com.byazt.ho.eb.eb() && com.byazt.ho.st.st(optJSONArray, "am_7")) {
                    DownloadController downloadController = ebVar.k;
                    if ((downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).enableOppoAutoDownload()) {
                        return k(context, ebVar, str);
                    }
                }
                if (com.byazt.ho.eb.k() && com.byazt.ho.st.st(optJSONArray, "am_8") && t.st(t.l(context, "com.bbk.appstore"), BaseConstants.VIVO_V2_REQUIRED_MARKET_VERSION) >= 0) {
                    lg(context, ebVar, str);
                    return new com.byazt.bgu.mi(7, "am_v2");
                }
                if ((com.byazt.ho.eb.st() || com.byazt.ho.eb.ix()) && com.byazt.ho.st.st(optJSONArray, "am_9")) {
                    re(context, ebVar, str);
                    return new com.byazt.bgu.mi(7, "am_hr");
                }
                if ((com.byazt.ho.eb.st() || com.byazt.ho.eb.ix()) && com.byazt.ho.st.st(optJSONArray, "am_10")) {
                    mi(context, ebVar, str);
                    return new com.byazt.bgu.mi(7, "am_hr2");
                }
                DownloadController downloadController2 = ebVar.k;
                if ((downloadController2 instanceof AdDownloadController) && ((AdDownloadController) downloadController2).enableOppoAutoDownload() && ((AdDownloadController) ebVar.k).getDownloadMarketInterceptor() != null && ebVar.ix.getDownloadSettings().optInt("is_use_obm_convert", 0) == 1) {
                    l(context, ebVar, str);
                    return new com.byazt.bgu.mi(7, "am_kllk4");
                }
                return st(context, com.byazt.lfu.st.st(context, str));
            }
            return st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str));
        }
        return new com.byazt.bgu.mi(6, 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Context context, @NonNull com.byazt.bgu.eb ebVar, @NonNull String str, @NonNull String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            TTDelegateActivity.ix(str, ebVar.st, str2);
        } catch (Exception unused) {
            com.byazt.ht.st.st(st(context, Uri.parse(BaseConstants.MARKET_PREFIX + str)), ebVar, true);
            ix(ebVar, jSONObject, 12, 9, BaseConstants.MARKET_PREFIX + str);
        }
    }

    public static void ix(@NonNull Activity activity, String str, long j, String str2) {
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject lg = com.byazt.yyx.sl.lg();
        String optString = lg.optString("s");
        String st2 = com.byazt.ho.l.st(lg.optString("bz"), optString);
        String st3 = com.byazt.ho.l.st(lg.optString(b.ab), optString);
        String st4 = com.byazt.ho.l.st(lg.optString(OapsKey.KEY_CALLBACK), optString);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(BaseConstants.MARKET_SCHEME_HW_HONOR).authority(x.af);
        if (!TextUtils.isEmpty(st2)) {
            builder.appendQueryParameter(st2, str2);
        }
        if (!TextUtils.isEmpty(st3) && !TextUtils.isEmpty(st4)) {
            builder.appendQueryParameter(st3, st4);
        }
        if (ix(activity, builder.build())) {
            ix(eb, jSONObject, -1, 9, BaseConstants.MARKET_PREFIX + str);
            com.byazt.ht.st.st("am_hr", jSONObject, eb, true);
            return;
        }
        ix(eb, jSONObject, 2, 9, BaseConstants.MARKET_PREFIX + str);
        com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
    }

    public static void ix(@NonNull Activity activity, String str, long j) {
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        JSONObject jSONObject = new JSONObject();
        DownloadController downloadController = eb.k;
        if (downloadController instanceof AdDownloadController) {
            boolean enableOppoAutoDownload = ((AdDownloadController) downloadController).enableOppoAutoDownload();
            HashMap hashMap = new HashMap();
            hashMap.put("is_button", Boolean.valueOf(enableOppoAutoDownload));
            t.st(jSONObject, "is_button", Boolean.valueOf(enableOppoAutoDownload));
            DownloadMarketInterceptor downloadMarketInterceptor = ((AdDownloadController) eb.k).getDownloadMarketInterceptor();
            if (downloadMarketInterceptor != null) {
                Map<String, Object> interceptObmMarket = downloadMarketInterceptor.interceptObmMarket(hashMap);
                if (interceptObmMarket != null && interceptObmMarket.get("convert_result") != null && Boolean.parseBoolean(interceptObmMarket.get("convert_result").toString())) {
                    ix(eb, jSONObject, -1, 11, BaseConstants.MARKET_PREFIX + str);
                    com.byazt.ht.st.st("am_kllk4", jSONObject, eb, true);
                    return;
                }
                ix(eb, jSONObject, 15, 11, BaseConstants.MARKET_PREFIX + str);
                com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
                return;
            }
            ix(eb, jSONObject, 15, 11, BaseConstants.MARKET_PREFIX + str);
            com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
            return;
        }
        ix(eb, jSONObject, 15, 11, BaseConstants.MARKET_PREFIX + str);
        com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
    }

    public static boolean st(Context context, com.byazt.bgu.eb ebVar, String str, JSONObject jSONObject, boolean z, int i) {
        t.st(jSONObject, "download_scene", Integer.valueOf(ebVar.g()));
        com.byazt.lt.st.st().ix("market_click_open", jSONObject, ebVar);
        com.byazt.bgu.mi st2 = st(context, Uri.parse(str));
        String st3 = t.st(st2.ix(), "open_market");
        int type = st2.getType();
        if (type == 5) {
            com.byazt.ht.st.st(st3, jSONObject, ebVar, true);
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
        if (z) {
            com.byazt.lt.st.st().st(ebVar.st, i);
        }
        return true;
    }

    public static void st(Context context, String str, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        try {
            JSONObject lg = com.byazt.yyx.sl.lg();
            String optString = lg.optString("s");
            String st2 = com.byazt.ho.l.st(lg.optString("aa"), optString);
            String st3 = com.byazt.ho.l.st(lg.optString(OapsKey.KEY_ACTIVE_CODE), optString);
            String st4 = com.byazt.ho.l.st(lg.optString("af"), optString);
            boolean st5 = com.byazt.ho.st.st(lg, context, st3);
            StringBuilder sb = new StringBuilder(String.format(st2, str, st4, st3));
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            String m = com.byazt.ho.eb.m();
            if (t.eb(context, m)) {
                intent.setPackage(m);
            }
            if (z) {
                sb.append(com.byazt.ho.l.st(lg.optString("ae"), optString));
            } else {
                intent.addFlags(335544320);
            }
            t.st(jSONObject, "mf", Boolean.valueOf(st5));
            t.st(jSONObject, "if", Boolean.valueOf(z));
            intent.setData(Uri.parse(sb.toString()));
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            context.startActivity(intent);
            com.byazt.ht.st.st("am_kllk2", jSONObject, eb, true);
            if (st5) {
                ix(eb, jSONObject, -1, 3, sb.toString());
            } else {
                ix(eb, jSONObject, 3, 3, sb.toString());
            }
        } catch (Exception unused) {
            com.byazt.ht.st.st(st(com.byazt.yyx.sl.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
            ix(eb, jSONObject, 2, 3, BaseConstants.MARKET_PREFIX + str);
        }
    }

    public static void st(final Context context, String str, long j, String str2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        try {
            JSONObject lg = com.byazt.yyx.sl.lg();
            String optString = lg.optString("s");
            String st2 = com.byazt.ho.l.st(lg.optString(TtmlNode.TAG_BR), optString);
            String st3 = com.byazt.ho.l.st(lg.optString("bs_1"), optString);
            String st4 = com.byazt.ho.l.st(lg.optString("bs_2"), optString);
            String st5 = com.byazt.ho.l.st(lg.optString("bs_3"), optString);
            String st6 = com.byazt.ho.l.st(lg.optString("bt"), optString);
            String st7 = com.byazt.ho.l.st(lg.optString("bu"), optString);
            StringBuilder sb = new StringBuilder(String.format(HttpConstant.HTTPS, new Object[0]));
            sb.append(st2);
            sb.append(st3);
            sb.append(st4);
            sb.append(st5);
            sb.append(st6);
            sb.append(st7);
            final Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setPackage(str2);
            if (z) {
                sb.append("pkg=" + str);
                sb.append("&dl=true");
            } else {
                intent.addFlags(335544320);
            }
            t.st(jSONObject, "dl", Boolean.valueOf(z));
            intent.setData(Uri.parse(sb.toString()));
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
            long optLong = com.byazt.yyx.sl.lg().optLong("oppo_browser_jump_delay", 1000L);
            if (optLong > 0) {
                com.byazt.mk.dm.st().ix().post(new Runnable() { // from class: com.byazt.cvx.dm.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.byazt.yyx.sl.l().st(12, com.byazt.yyx.sl.getContext(), null, "正在前往浏览器下载", null, 0);
                    }
                });
            }
            com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.cvx.dm.4
                @Override // java.lang.Runnable
                public void run() {
                    context.startActivity(intent);
                }
            }, optLong);
            com.byazt.js.ix ixVar = eb.eb;
            if (ixVar != null) {
                ixVar.i(true);
            }
            com.byazt.ht.st.st("am_kllk3", jSONObject, eb, true);
            ix(eb, jSONObject, -1, 7, sb.toString());
        } catch (Exception unused) {
            com.byazt.js.ix ixVar2 = eb.eb;
            if (ixVar2 != null) {
                ixVar2.i(false);
            }
            com.byazt.ht.st.st(st(com.byazt.yyx.sl.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + str), eb), eb, true);
            ix(eb, jSONObject, 2, 7, BaseConstants.MARKET_PREFIX + str);
        }
    }

    private static boolean st(@NonNull Activity activity, @NonNull String str, @NonNull HashMap<String, String> hashMap) {
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(Uri.parse(BaseConstants.MARKET_PREFIX + str));
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        intent.putExtra(RemoteMessageConst.MessageBody.PARAM, hashMap);
        String m = com.byazt.ho.eb.m();
        if (t.eb(com.byazt.yyx.sl.getContext(), m)) {
            intent.setPackage(m);
        }
        if (!t.st(com.byazt.yyx.sl.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "start v1");
            return false;
        }
    }

    public static void st(@NonNull Activity activity, String str, long j, String str2, String str3) {
        JSONObject jSONObject;
        int i;
        try {
            jSONObject = new JSONObject(str3);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        try {
            JSONObject lg = com.byazt.yyx.sl.lg();
            boolean st2 = com.byazt.ho.st.st(lg, activity, com.byazt.ho.l.st(lg.optString(OapsKey.KEY_BG), lg.optString("s")));
            HashMap<String, String> ix = t.ix(new JSONObject(str2));
            if (!st2 || ix.isEmpty() || !st(activity, str, ix)) {
                if (st2) {
                    i = ix.isEmpty() ? 1 : 2;
                } else {
                    i = 3;
                }
                ix(eb, jSONObject, i, 5, BaseConstants.MARKET_PREFIX + str);
                com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
                return;
            }
            ix(eb, jSONObject, -1, 5, BaseConstants.MARKET_PREFIX + str);
            com.byazt.ht.st.st("am_v1", jSONObject, eb, true);
        } catch (Exception unused2) {
            com.byazt.ht.st.st(st(com.byazt.yyx.sl.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
            ix(eb, jSONObject, 4, 5, BaseConstants.MARKET_PREFIX + str);
        }
    }

    public static void st(@NonNull Activity activity, String str, long j, String str2) {
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject lg = com.byazt.yyx.sl.lg();
        String st2 = com.byazt.ho.l.st(lg.optString("bv"), lg.optString("s"));
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(BaseConstants.SCHEME_MARKET).authority(BaseConstants.MARKET_URI_AUTHORITY_DETAIL).appendQueryParameter("id", str);
        if (!TextUtils.isEmpty(st2)) {
            builder.appendQueryParameter(st2, str2);
        }
        if (st(activity, builder.build())) {
            ix(eb, jSONObject, -1, 8, BaseConstants.MARKET_PREFIX + str);
            com.byazt.ht.st.st("am_v2", jSONObject, eb, true);
            return;
        }
        ix(eb, jSONObject, 2, 8, BaseConstants.MARKET_PREFIX + str);
        com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
    }

    public static boolean st(@NonNull Activity activity, Uri uri) {
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(uri);
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        String m = com.byazt.ho.eb.m();
        if (t.eb(com.byazt.yyx.sl.getContext(), m)) {
            intent.setPackage(m);
        }
        if (!t.st(com.byazt.yyx.sl.getContext(), intent)) {
            return false;
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "start v2");
            return false;
        }
    }

    public static com.byazt.bgu.mi st(Context context, String str, com.byazt.js.st stVar) {
        Intent st2 = st(context, stVar, str, 1, (String) null);
        if (st2 != null) {
            sl.st().st(st, "tryOpenByPackage", "成功构造了跳转中转Activity的intent");
            com.byazt.bgu.mi st3 = st(st2, true, context, str, stVar);
            if (st3.getType() == 3) {
                return st3;
            }
        }
        Intent mi = t.mi(context, str);
        if (mi == null) {
            return new com.byazt.bgu.mi(4, 22);
        }
        return st(mi, false, context, str, stVar);
    }

    private static com.byazt.bgu.mi st(Intent intent, boolean z, Context context, String str, com.byazt.js.st stVar) {
        if (com.byazt.yyx.sl.lg().optInt("open_package_mode") == 1 && com.byazt.yyx.sl.sl() != null && com.byazt.yyx.sl.sl().st() && stVar.iy() && !z) {
            TTDelegateActivity.ix(str, stVar);
            return new com.byazt.bgu.mi(3);
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        try {
            context.startActivity(intent);
            return new com.byazt.bgu.mi(3);
        } catch (Exception e) {
            if (z) {
                sl.st().ix(st, "realTryOpenByPackage", "调起中转Activity出现异常，可能是没接转化SDK，回退普通调起" + e.getMessage());
                return new com.byazt.bgu.mi(8, 23);
            }
            sl.st().ix(st, "realTryOpenByPackage", "包名调起失败了，抛出异常" + e.getMessage());
            return new com.byazt.bgu.mi(4, 23);
        }
    }

    public static com.byazt.bgu.mi st(String str, com.byazt.js.st stVar) {
        return st(com.byazt.yyx.sl.getContext(), str, stVar);
    }

    private static com.byazt.bgu.mi st(Context context, Intent intent, com.byazt.js.st stVar, boolean z, String str) {
        if (context == null) {
            context = com.byazt.yyx.sl.getContext();
        }
        if (t.ix(context, intent)) {
            if (com.byazt.yyx.sl.lg().optInt("open_url_mode") == 0 && com.byazt.yyx.sl.sl() != null && com.byazt.yyx.sl.sl().st() && stVar.iy() && !z) {
                TTDelegateActivity.st(str, stVar);
                return new com.byazt.bgu.mi(1);
            }
            try {
                context.startActivity(intent);
                return new com.byazt.bgu.mi(1);
            } catch (Exception e) {
                if (z) {
                    sl.st().ix(st, "realTryOpenByUrl", "商店直投注入clickId优化url调起场景，抛出异常，没接转化SDK，回退普通调起" + e.getMessage());
                    return new com.byazt.bgu.mi(9);
                }
                sl.st().ix(st, "realTryOpenByUrl", "url调起失败了，抛出异常" + e.getMessage());
                return new com.byazt.bgu.mi(2);
            }
        }
        return new com.byazt.bgu.mi(2, 24);
    }

    public static com.byazt.bgu.mi st(@NonNull com.byazt.js.ix ixVar, String str, String str2) {
        com.byazt.bgu.mi ix = ix(str, ixVar);
        return (com.byazt.ht.re.st(ixVar) && ix.getType() == 2) ? st(str2, ixVar) : ix;
    }

    public static void st(@NonNull Activity activity, String str, long j) {
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        JSONObject jSONObject = new JSONObject();
        JSONObject lg = com.byazt.yyx.sl.lg();
        String optString = lg.optString("s");
        String st2 = com.byazt.ho.l.st(lg.optString(b.ab), optString);
        String st3 = com.byazt.ho.l.st(lg.optString(a.f11329a), optString);
        StringBuilder sb = new StringBuilder(BaseConstants.MARKET_PREFIX);
        if (!TextUtils.isEmpty(st2) && !TextUtils.isEmpty(st3)) {
            sb.append(str);
            sb.append("&");
            sb.append(st2);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(st3);
        }
        if (l(activity, Uri.parse(sb.toString()))) {
            ix(eb, jSONObject, -1, 10, BaseConstants.MARKET_PREFIX + str);
            com.byazt.ht.st.st("am_hr2", jSONObject, eb, true);
            return;
        }
        ix(eb, jSONObject, 2, 10, BaseConstants.MARKET_PREFIX + str);
        com.byazt.ht.st.st(st((Context) activity, Uri.parse(BaseConstants.MARKET_PREFIX + str)), eb, true);
    }

    private static Intent st(Context context, com.byazt.js.st stVar, String str, int i, String str2) {
        if (!stVar.l() || stVar.p() == null || stVar.p().getDownloadMode() != 2 || stVar.jf() == null || eb.st(stVar).st("app_link_market_open_add_info", 0) != 1) {
            return null;
        }
        String l = com.byazt.yyx.lg.l(stVar.jf());
        String k = com.byazt.yyx.lg.k(stVar.jf());
        Intent intent = new Intent();
        intent.setClassName(str, AdBaseConstants.MARKET_OPEN_BRIDGE_ACTIVITY);
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (TextUtils.isEmpty(l) || resolveActivity == null) {
            return null;
        }
        intent.putExtra(AdBaseConstants.MARKET_OPEN_CLICK_ID, l);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        if (!TextUtils.isEmpty(k)) {
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_EXTRA, k);
        }
        if (i == 2 && !TextUtils.isEmpty(str2)) {
            intent.putExtra(AdBaseConstants.MARKET_OPEN_INTENT_OPEN_URL, str2);
        }
        return intent;
    }
}
