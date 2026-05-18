package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b implements com.heytap.mspsdk.interceptor.b<d, Object> {
    @Override // com.heytap.mspsdk.interceptor.b
    public Object a(com.heytap.mspsdk.interceptor.a<d, Object> aVar) {
        d a2 = aVar.a();
        a2.a("compatStart");
        a2.e.b();
        a(a2.f, a2.d);
        a2.e.c();
        a2.a("compatProceedStart");
        return aVar.a(a2);
    }

    private void a(Bundle bundle, com.heytap.mspsdk.core.b bVar) {
        Pair<String, String> pair;
        String str;
        int i;
        int i2 = -1;
        if (bundle != null) {
            String string = bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_RETENTION_TITLE);
            String string2 = bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_RETENTION_CONTENT);
            pair = (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) ? null : new Pair<>(string, string2);
            i2 = bundle.getInt(Constants.BUNDLE_KEY_SHOW_DOWNLOAD_MSP_GUIDE, -1);
        } else {
            pair = null;
        }
        if (!bVar.b()) {
            MspLog.iIgnore("CompatCheckInterceptor", "msp app no exist, showDownloadGuide = " + i2);
            if (i2 == 1 && a(bVar, pair)) {
                throw new MspSdkException(2000, MspSdkCode.EXCEPTION_MSG_2000_DOWN_APP);
            }
            if (i2 == 1) {
                throw new MspSdkException(2006, MspSdkCode.EXCEPTION_MSG_2006_NO_EXIST_GUIDE_SDK);
            }
            throw new MspSdkException(2005, MspSdkCode.EXCEPTION_MSG_2005_NOT_INSTALL_MSP);
        }
        if (bundle != null) {
            i = bundle.getInt(Constants.BUNDLE_KEY_APP_MIN_VERSIONCODE);
            str = bundle.getString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME);
        } else {
            str = null;
            i = 0;
        }
        if (bundle == null) {
            throw new MspSdkException(2004, MspSdkCode.EXCEPTION_MSG_2004_IPC_BUNDLE_NULL);
        }
        if (i == 0) {
            throw new MspSdkException(2002, MspSdkCode.EXCEPTION_MSG_2002_MISS_MSP_APP_MIN_VERSION);
        }
        if (TextUtils.isEmpty(str)) {
            throw new MspSdkException(2003, MspSdkCode.EXCEPTION_MSG_2003_MISS_SDK_KIT_NAME);
        }
        boolean z = !bVar.a();
        boolean z2 = i > bVar.e();
        if (z || z2) {
            MspLog.iIgnore("CompatCheckInterceptor", "need download the newest app, [appMinVersionCode,versionCode] is [" + i + "," + bVar.e() + "], showDownloadGuide = " + i2 + ", isMspCoreBelow2Dot0 = " + z + ", versionCodeIsNotMatched = " + z2);
            if (i2 == 1 && a(bVar, pair)) {
                throw new MspSdkException(2001, MspSdkCode.EXCEPTION_MSG_2001_DOWN_APP);
            }
            if (i2 == 1) {
                throw new MspSdkException(2006, MspSdkCode.EXCEPTION_MSG_2006_NO_EXIST_GUIDE_SDK);
            }
            throw new MspSdkException(2005, MspSdkCode.EXCEPTION_MSG_2005_NOT_INSTALL_MSP);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(com.heytap.mspsdk.core.b r6, android.util.Pair<java.lang.String, java.lang.String> r7) {
        /*
            r5 = this;
            boolean r6 = r6.c()
            r0 = 0
            java.lang.String r1 = "MspCoreInstaller dos not exist"
            java.lang.String r2 = "CompatCheckInterceptor"
            if (r6 != 0) goto Lf
            com.heytap.mspsdk.log.MspLog.e(r2, r1)
            return r0
        Lf:
            r6 = 0
            java.lang.String r3 = "com.heytap.mspsdk.guide.MspCoreInstaller"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Exception -> L3a
            java.lang.String r4 = "getInstance"
            java.lang.reflect.Method r4 = r3.getMethod(r4, r6)     // Catch: java.lang.Exception -> L32
            java.lang.Object r6 = r4.invoke(r3, r6)     // Catch: java.lang.Exception -> L32
            boolean r4 = r6 instanceof com.heytap.mspsdk.guide.a     // Catch: java.lang.Exception -> L32
            if (r4 == 0) goto L34
            com.heytap.mspsdk.guide.a r6 = (com.heytap.mspsdk.guide.a) r6     // Catch: java.lang.Exception -> L32
            com.heytap.mspsdk.core.e r4 = com.heytap.mspsdk.core.e.a()     // Catch: java.lang.Exception -> L32
            android.content.Context r4 = r4.b()     // Catch: java.lang.Exception -> L32
            r6.a(r4, r7)     // Catch: java.lang.Exception -> L32
            goto L43
        L32:
            r6 = move-exception
            goto L3d
        L34:
            java.lang.String r6 = "object is not IMspCoreInstaller"
            com.heytap.mspsdk.log.MspLog.e(r2, r6)     // Catch: java.lang.Exception -> L32
            goto L43
        L3a:
            r7 = move-exception
            r3 = r6
            r6 = r7
        L3d:
            r6.printStackTrace()
            com.heytap.mspsdk.log.MspLog.e(r2, r6)
        L43:
            if (r3 != 0) goto L49
            com.heytap.mspsdk.log.MspLog.e(r2, r1)
            return r0
        L49:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.mspsdk.proxy.b.a(com.heytap.mspsdk.core.b, android.util.Pair):boolean");
    }
}
