package com.opos.mobad.f.b;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.byazt.wmm.AdBaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    public static boolean a(Context context, File file) {
        if (context == null || !com.opos.cmn.an.e.b.a.a(file)) {
            return false;
        }
        context.startActivity(b(context, file));
        return true;
    }

    private static Intent b(Context context, File file) {
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".MobFileProvider", file);
        intent.setFlags(1);
        context.grantUriPermission(context.getPackageName(), uriForFile, 1);
        intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
        intent.addFlags(268435456);
        return intent;
    }

    public static boolean a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return a(context, new File(str));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("InstallUtils", "", (Throwable) e);
            return false;
        }
    }

    public static Intent b(Context context, String str) {
        return b(context, new File(str));
    }
}
