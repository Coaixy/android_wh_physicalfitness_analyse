package com.tianmu.biz.utils;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.wmm.AdBaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tianmu.TianmuSDK;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {
    public static File a(String str) {
        try {
            return new File(b(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(String str) {
        try {
            return com.tianmu.c.i.b.a.a(str, TianmuSDK.getInstance().getContext());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Intent c(String str) {
        try {
            return TianmuSDK.getInstance().getContext().getPackageManager().getLaunchIntentForPackage(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean d(String str) {
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent();
            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.setFlags(805339136);
            TianmuSDK.getInstance().getContext().startActivity(intent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void a(File file, boolean z) {
        String str;
        if (file == null || !file.exists()) {
            if (z) {
                d1.a("文件不存在或已被删除");
                return;
            }
            return;
        }
        try {
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setFlags(268435456);
            if (TextUtils.isEmpty(TianmuSDK.getAuthoritiesPath())) {
                str = TianmuSDK.getInstance().getContext().getPackageName() + FileUtil.FILE_EXTENSION_SEPARATOR + "tianmu.fileprovider";
            } else {
                str = TianmuSDK.getAuthoritiesPath();
            }
            Uri uriForFile = FileProvider.getUriForFile(TianmuSDK.getInstance().getContext(), str, file);
            intent.addFlags(1);
            intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
            TianmuSDK.getInstance().getContext().startActivity(intent);
        } catch (Exception e) {
            if (z) {
                d1.a("安装失败了");
            }
            e.printStackTrace();
        }
    }

    public static void a(String str, boolean z) {
        a(a(str), z);
    }

    public static boolean a(String str, String str2) {
        Intent c;
        try {
            c = c(str);
        } catch (Exception e) {
            e.printStackTrace();
            d1.a("启动APP失败了");
        }
        if (c == null) {
            return false;
        }
        if (!TextUtils.isEmpty(str2)) {
            c.setData(Uri.parse(str2));
        }
        c.setFlags(805339136);
        TianmuSDK.getInstance().getContext().startActivity(c);
        return true;
    }
}
