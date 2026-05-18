package com.igexin.assist.control.stp;

import android.content.Context;
import android.text.TextUtils;
import com.gtups.sdk.aidl.UPSRegisterCallback;
import com.gtups.sdk.bean.result.TokenResult;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.MessageBean;
import com.igexin.assist.action.MessageManger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class MyUPSRegisterCallback extends UPSRegisterCallback {
    static String TAG = UPSRegisterCallback.class.getSimpleName();
    private Context appContext;
    private String prefix = "";

    public static class SingletonHolder {
        private static final MyUPSRegisterCallback instance = new MyUPSRegisterCallback();

        private SingletonHolder() {
        }
    }

    public static MyUPSRegisterCallback getInstance() {
        return SingletonHolder.instance;
    }

    @Override // com.gtups.sdk.aidl.UPSRegisterCallback
    public void onToken(TokenResult tokenResult) {
        StringBuilder sb = new StringBuilder("register:");
        sb.append(tokenResult.getResultCode());
        sb.append(PPSLabelView.Code);
        sb.append(tokenResult.getReason());
        if (TextUtils.isEmpty(tokenResult.getToken())) {
            return;
        }
        String str = this.prefix + tokenResult.getToken();
        MessageManger.getInstance().addMessage(new MessageBean(this.appContext, "token", str));
        "register token: ".concat(String.valueOf(str));
    }

    public void setContext(Context context) {
        this.appContext = context;
    }

    public void setPreFix(String str) {
        this.prefix = str;
    }
}
