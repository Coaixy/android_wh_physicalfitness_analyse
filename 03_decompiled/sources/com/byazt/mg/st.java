package com.byazt.mg;

import android.app.Fragment;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.jl.k;
import com.byazt.juy.l;
import com.byazt.oqj.eb;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.util.AssistUtils;

@com.byazt.od.st(st = {0, 1, 847, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends Fragment {
    private Context eb() {
        Context zw = l.zw();
        return (zw != null || getActivity() == null || getActivity().isFinishing()) ? zw : getActivity().getApplicationContext();
    }

    public static Intent k() {
        return new Intent("android.settings.APPLICATION_SETTINGS");
    }

    private Intent re() {
        Context eb = eb();
        if (eb == null) {
            return null;
        }
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        String packageName = eb.getPackageName();
        intent.putExtra("package", packageName);
        intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
        intent.putExtra(a.hnadsn, packageName);
        int i = eb.getApplicationInfo().uid;
        intent.putExtra("uid", i);
        intent.putExtra("app_uid", i);
        return intent;
    }

    public Intent ix() {
        Context eb = eb();
        if (eb == null) {
            return null;
        }
        String packageName = eb.getPackageName();
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            if (lowerCase.contains(eb.l)) {
                Intent intent = new Intent();
                intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, packageName);
                intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
                return intent;
            }
            if (lowerCase.contains(AssistUtils.BRAND_VIVO)) {
                Intent intent2 = new Intent();
                intent2.putExtra("packagename", packageName);
                intent2.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
                return intent2;
            }
            lowerCase.contains(AssistUtils.BRAND_MZ);
        }
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + eb.getPackageName()));
    }

    public Intent l() {
        Context eb = eb();
        if (eb == null) {
            return null;
        }
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + eb.getPackageName()));
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (k.st()) {
            k.st(true);
        } else {
            k.st(false);
        }
    }

    public void st() {
        try {
            try {
                try {
                    startActivityForResult(re(), 1000);
                } catch (Throwable unused) {
                    startActivityForResult(l(), 1000);
                }
            } catch (Throwable unused2) {
                startActivityForResult(k(), 1000);
            }
        } catch (Throwable unused3) {
            startActivityForResult(ix(), 1000);
        }
    }
}
