package com.bytedance.msdk.adapter.baidu;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.baidu.mobads.sdk.api.AdSettings;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.baidu.mobads.sdk.api.MobadsPermissionSettings;
import com.baidu.mobads.sdk.internal.cn;
import com.bytedance.msdk.adapter.BaiduMobAds.BuildConfig;
import com.bytedance.msdk.adapter.baidu.base.MediationInitBaseFunction;
import com.bytedance.msdk.adapter.baidu.base.config.MediationInitConfig;
import com.bytedance.msdk.adapter.baidu.base.utils.MediationValueUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BaiduAdapterConfiguration extends MediationInitBaseFunction {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f3842a = false;

    private void a() {
        BaiduAdapterUtil.printPrivacyLog(this.mInitConfig);
        MobadsPermissionSettings.setPermissionReadDeviceID(this.mInitConfig.isCanUsePhoneState());
        MobadsPermissionSettings.setPermissionLocation(this.mInitConfig.isCanUseLocation());
        MobadsPermissionSettings.setPermissionStorage(this.mInitConfig.isCanUseWriteExternal());
        MobadsPermissionSettings.setPermissionAppList(this.mInitConfig.appList());
        MobadsPermissionSettings.setLimitPersonalAds(this.mInitConfig.isLimitPersonalAds());
        MobadsPermissionSettings.setPermissionOAID(this.mInitConfig.isCanUseOaid());
        StringBuilder sb = new StringBuilder();
        sb.append("baidu_setPermissionOAID:");
        sb.append(this.mInitConfig.isCanUseOaid());
    }

    @Override // com.bytedance.msdk.adapter.baidu.base.MediationInitBaseFunction
    public <T> T callFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        if (i == 8101) {
            return BuildConfig.ADAPTER_VERSION;
        }
        if (i == 8104) {
            try {
                return (T) AdSettings.getSDKVersion();
            } catch (Throwable th) {
                th.printStackTrace();
                return cn.d;
            }
        }
        if (i == 8105) {
            return (T) this.mInitConfig.getGromoreVersion();
        }
        if (i == 8124) {
            this.mInitConfig.setMediationCustomControllerValueSet(MediationValueUtil.objectValue(sparseArray.get(8517), Object.class, null));
            a();
        }
        return null;
    }

    @Override // com.bytedance.msdk.adapter.baidu.base.MediationInitBaseFunction
    public void realInitAdn(Context context, MediationInitConfig mediationInitConfig) {
        synchronized (BaiduAdapterConfiguration.class) {
            try {
                if (!this.f3842a) {
                    if (a(context, mediationInitConfig.getAppId(), mediationInitConfig.getWxAppId(), mediationInitConfig.getBaiduCloseShake())) {
                        this.f3842a = true;
                    } else {
                        notifyFail("baidu init fail");
                    }
                }
                notifySuccess();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean a(Context context, String str, String str2, Object obj) {
        String str3;
        if (context != null && str != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String valueOf = String.valueOf(BaiduAdapterUtil.privacyEnableByName(this.mInitConfig, "installUninstallListen", true));
                BDAdConfig.Builder putExtraParam = new BDAdConfig.Builder().setAppsid(str).putExtraParam("pk_change_rc", valueOf).putExtraParam("mi_market_rc", valueOf);
                if (!TextUtils.isEmpty(str2)) {
                    putExtraParam.setWXAppid(str2);
                }
                if (obj instanceof Boolean) {
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    putExtraParam.setCloseShake(booleanValue);
                    str3 = "--==-- baidu close shake: " + booleanValue;
                } else {
                    str3 = "--==-- baidu close shake: null";
                }
                Log.e("TMe", str3);
                StringBuilder sb = new StringBuilder();
                sb.append("baidu_p:");
                sb.append(valueOf);
                putExtraParam.build(context).init();
                notifyInitTime(1, currentTimeMillis, System.currentTimeMillis());
                a();
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
