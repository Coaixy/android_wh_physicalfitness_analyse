package com.byazt.gk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e extends l {
    public final Context eb;
    public final dm re;

    public e(Context context, dm dmVar) {
        super(false, false);
        this.eb = context;
        this.re = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        int i;
        ApplicationInfo applicationInfo;
        int i2;
        String packageName = this.eb.getPackageName();
        PackageInfo packageInfo = null;
        if (TextUtils.isEmpty(this.re.jz())) {
            jSONObject.put("package", packageName);
        } else {
            if (com.byazt.oeb.m.ix) {
                com.byazt.oeb.m.st("has zijie pkg", null);
            }
            jSONObject.put("package", this.re.jz());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            packageInfo = this.eb.getPackageManager().getPackageInfo(packageName, 0);
        } catch (Throwable unused) {
        }
        if (packageInfo != null) {
            try {
                i = packageInfo.versionCode;
            } catch (Throwable th) {
                com.byazt.oeb.m.ix(th);
                return false;
            }
        } else {
            i = 0;
        }
        if (TextUtils.isEmpty(this.re.y())) {
            jSONObject.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        } else {
            jSONObject.put("app_version", this.re.y());
        }
        if (TextUtils.isEmpty(this.re.yq())) {
            jSONObject.put("app_version_minor", "");
        } else {
            jSONObject.put("app_version_minor", this.re.yq());
        }
        if (this.re.ab() != 0) {
            jSONObject.put("version_code", this.re.ab());
        } else {
            jSONObject.put("version_code", i);
        }
        if (this.re.wy() != 0) {
            jSONObject.put("update_version_code", this.re.wy());
        } else {
            jSONObject.put("update_version_code", i);
        }
        if (this.re.mp() != 0) {
            jSONObject.put("manifest_version_code", this.re.mp());
        } else {
            jSONObject.put("manifest_version_code", i);
        }
        if (!TextUtils.isEmpty(this.re.z())) {
            jSONObject.put("app_name", this.re.z());
        }
        if (!TextUtils.isEmpty(this.re.vr())) {
            jSONObject.put("tweaked_channel", this.re.vr());
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (i2 = applicationInfo.labelRes) <= 0) {
            return true;
        }
        jSONObject.put("display_name", this.eb.getString(i2));
        return true;
    }
}
