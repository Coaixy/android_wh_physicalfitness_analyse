package com.huawei.hms.ads.uiengineloader;

import android.content.Context;
import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class al implements am {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5431a = "PreHiOrDecompress";

    @Override // com.huawei.hms.ads.uiengineloader.am
    public final u a(Context context, Bundle bundle) throws com.huawei.hms.ads.dynamicloader.j {
        String string = bundle.getString("module_name");
        af.b(f5431a, "getLoadingStrategy");
        try {
            int a2 = t.a(context, string);
            int i = s.a(context, string).d;
            af.b(f5431a, "3 module_name:" + string + ", hmsModuleVersion:" + a2 + ", assetModuleVersion:0, decompressedModuleVersion:" + i);
            if (a2 > 0 && a2 > i) {
                af.b(f5431a, "Choose the HMSLoadStrategy");
                return new t();
            }
            if (i > 0) {
                af.b(f5431a, "Choose the DecompressLoadStrategy");
                return new s();
            }
            af.d(f5431a, "PreferHighestOrRemote: Cannot find a valid module version.");
            return null;
        } catch (com.huawei.hms.ads.dynamicloader.j e) {
            throw e;
        } catch (Throwable th) {
            "getLoadingStrategy other exception.".concat(String.valueOf(th));
            return null;
        }
    }
}
