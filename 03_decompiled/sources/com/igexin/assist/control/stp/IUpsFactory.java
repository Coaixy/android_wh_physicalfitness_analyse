package com.igexin.assist.control.stp;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.gtups.sdk.PushManager;
import com.gtups.sdk.aidl.UPSTurnCallBack;
import com.gtups.sdk.aidl.UPSUnRegisterCallback;
import com.gtups.sdk.bean.result.CodeResult;
import com.gtups.sdk.bean.result.TokenResult;
import com.huawei.openalliance.ad.views.PPSLabelView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class IUpsFactory {
    private static final String TAG = "Assist_iups";

    public abstract String getPrefix();

    public void register(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            String str = (String) applicationInfo.metaData.get("GETUI_APPID");
            if (TextUtils.isEmpty(str)) {
                str = (String) applicationInfo.metaData.get("GETUI_APPID");
            }
            MyUPSRegisterCallback.getInstance().setPreFix(getPrefix());
            MyUPSRegisterCallback.getInstance().setContext(context.getApplicationContext());
            PushManager.getInstance().registerToken(context.getApplicationContext(), str, null, null, MyUPSRegisterCallback.getInstance());
            MyUPSPayloadCallback.getInstance().setContext(context.getApplicationContext());
            PushManager.getInstance().addPayloadCallback(context, MyUPSPayloadCallback.getInstance());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void turnOffPush(Context context) {
        if (context != null) {
            PushManager.getInstance().turnOffPush(context, new UPSTurnCallBack() { // from class: com.igexin.assist.control.stp.IUpsFactory.3
                @Override // com.gtups.sdk.aidl.UPSTurnCallBack
                public void onResult(CodeResult codeResult) {
                    StringBuilder sb = new StringBuilder("turn off push:");
                    sb.append(codeResult.getResultCode());
                    sb.append(PPSLabelView.Code);
                    sb.append(codeResult.getReason());
                }
            });
        }
    }

    public void turnOnPush(Context context) {
        if (context != null) {
            PushManager.getInstance().turnOnPush(context, new UPSTurnCallBack() { // from class: com.igexin.assist.control.stp.IUpsFactory.2
                @Override // com.gtups.sdk.aidl.UPSTurnCallBack
                public void onResult(CodeResult codeResult) {
                    StringBuilder sb = new StringBuilder("turn on push:");
                    sb.append(codeResult.getResultCode());
                    sb.append(PPSLabelView.Code);
                    sb.append(codeResult.getReason());
                }
            });
        }
    }

    public void unregister(Context context) {
        PushManager.getInstance().unRegisterToken(context.getApplicationContext(), new UPSUnRegisterCallback() { // from class: com.igexin.assist.control.stp.IUpsFactory.1
            @Override // com.gtups.sdk.aidl.UPSUnRegisterCallback
            public void onResult(TokenResult tokenResult) {
                StringBuilder sb = new StringBuilder("unregister:");
                sb.append(tokenResult.getResultCode());
                sb.append(PPSLabelView.Code);
                sb.append(tokenResult.getReason());
            }
        });
    }
}
