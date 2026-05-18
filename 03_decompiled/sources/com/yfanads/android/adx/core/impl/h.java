package com.yfanads.android.adx.core.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.yfanads.android.adx.core.TransparentActivity;
import com.yfanads.android.adx.core.annotate.AdRouter;
import com.yfanads.android.adx.core.model.ApiBean;
import com.yfanads.android.dp.DpNative;
import com.yfanads.android.libs.utils.RomUtils;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class h implements AdRouter {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f12480a = {"ops1", "hn1", "xm1", "hw1"};

    public static boolean a(Context context, String str, String str2) {
        boolean ghr = DpNative.ghr(context, str, str2);
        if (ghr) {
            b("hit hn");
        }
        return !ghr;
    }

    public static void b(String str) {
        YFLog.high("Router|" + str);
    }

    @Override // com.yfanads.android.adx.core.annotate.AdRouter
    public final boolean navigation(Activity activity, ApiBean apiBean) {
        try {
            Intent a2 = a(apiBean.dpLink);
            if (RomUtils.isOps()) {
                String str = apiBean.npd;
                String str2 = f12480a[0];
                if (TextUtils.isEmpty(str) || !str.contains(str2)) {
                    b("hit ops default");
                    activity.startActivityForResult(a2, apiBean.code);
                    return false;
                }
                DpNative.gop(a2);
                b("hit ops");
                activity.startActivityForResult(a2, apiBean.code);
            } else if (RomUtils.isHn()) {
                String str3 = apiBean.npd;
                String str4 = f12480a[1];
                if (TextUtils.isEmpty(str3) || !str3.contains(str4)) {
                    b("hit hn default");
                    activity.startActivityForResult(a2, apiBean.code);
                    return false;
                }
                if (TextUtils.isEmpty(apiBean.pkgName) || a(activity, apiBean.dpLink, apiBean.pkgName)) {
                    if (a(activity)) {
                        DpNative.ghr2(a2, apiBean.dpLink);
                        b("hit hn fail to system");
                    } else {
                        b("hit hn last default");
                    }
                    activity.startActivityForResult(a2, apiBean.code);
                }
            } else if (RomUtils.isXm()) {
                String str5 = apiBean.npd;
                String str6 = f12480a[2];
                if (TextUtils.isEmpty(str5) || !str5.contains(str6) || Build.VERSION.SDK_INT > 35) {
                    b("hit xm default " + Build.VERSION.SDK_INT);
                    activity.startActivityForResult(a2, apiBean.code);
                    return false;
                }
                if (a(activity, a2)) {
                    b("hit xm fail to default");
                    activity.startActivityForResult(a2, apiBean.code);
                    return false;
                }
            } else {
                if (!RomUtils.isHw()) {
                    b("hit default ");
                    activity.startActivityForResult(a2, apiBean.code);
                    return false;
                }
                String str7 = apiBean.npd;
                String str8 = f12480a[3];
                if (TextUtils.isEmpty(str7) || !str7.contains(str8)) {
                    b("hit hw default ");
                    activity.startActivityForResult(a2, apiBean.code);
                    return false;
                }
                DpNative.scl(a2);
                b("hit hw");
                activity.startActivityForResult(a2, apiBean.code);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TransparentActivity.TAG, "startActivity error" + e.getMessage());
            return false;
        }
    }

    public static boolean a(Context context) {
        try {
            return context.getPackageManager().resolveActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("hihonor://com.hihonor.sceneservice")), 65536) != null;
        } catch (Exception e) {
            e.printStackTrace();
            YFLog.error("hasHN error " + e.getMessage());
            return false;
        }
    }

    public static boolean a(Context context, Intent intent) {
        boolean txm = DpNative.txm(context, intent);
        if (txm) {
            b("hit xm");
        }
        return !txm;
    }

    public static Intent a(String str) {
        Intent intent = new Intent();
        try {
            Uri parse = Uri.parse(str);
            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
            if (str.startsWith("tbopen://")) {
                intent.setFlags(1476395009);
            } else {
                intent.setFlags(1342177280);
            }
            intent.setData(parse);
            b("set intent " + intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return intent;
    }
}
