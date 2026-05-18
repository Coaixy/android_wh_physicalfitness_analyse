package com.igexin.assist.control.vivo;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.igexin.assist.MessageBean;
import com.igexin.assist.action.MessageManger;
import com.igexin.assist.control.AbstractPushManager;
import com.igexin.assist.sdk.AssistPushConsts;
import com.igexin.sdk.PushManager;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.listener.IPushQueryActionListener;
import java.io.File;
import java.lang.reflect.Field;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ManufacturePushManager implements AbstractPushManager {
    public static final String PLUGIN_VERSION = "3.2.0";
    public static final String TAG = "Assist_VV";
    private static final String VIVO_VERSION = "sdk_version_vivo";
    private Context context;
    private String mSdkSwitchPath;
    private String mToken = "";
    public static final String VIVO = "Vivo".toLowerCase();
    private static final String phoneBrand = Build.BRAND;

    public ManufacturePushManager(Context context) {
        try {
            PushConfig build = new PushConfig.Builder().agreePrivacyStatement(true).build();
            this.context = context;
            this.mSdkSwitchPath = context.getFilesDir().getPath() + "/init.pid";
            PushClient.getInstance(context).initialize(build);
            PushClient.getInstance(context).checkManifest();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addVivoMessageBeanExtra(MessageBean messageBean) {
        try {
            Field declaredField = MessageBean.class.getDeclaredField(BaseConstants.EVENT_LABEL_EXTRA);
            declaredField.setAccessible(true);
            ((Bundle) declaredField.get(messageBean)).putBoolean("isForce", true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean isSdkInit() {
        if (this.mSdkSwitchPath != null) {
            return new File(this.mSdkSwitchPath).exists();
        }
        return false;
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public String getBrandCode() {
        return "6";
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public String getToken(Context context) {
        return this.mToken;
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public boolean isSupport() {
        try {
            if (!TextUtils.equals(VIVO, phoneBrand.toLowerCase())) {
                return false;
            }
            boolean isSupport = PushClient.getInstance(this.context).isSupport();
            "the vivo system push support = ".concat(String.valueOf(isSupport));
            return isSupport;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public void register(Context context) {
        try {
            new StringBuilder("Register vivo push, pkg = ").append(context.getPackageName());
            if (!PushManager.getInstance().isPushTurnedOn(context) && isSdkInit()) {
                return;
            }
            if (isSupport()) {
                turnOnPush(context, false);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public void setSilentTime(Context context, int i, int i2) {
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public void turnOffPush(final Context context) {
        try {
            PushClient.getInstance(context).turnOffPush(new IPushActionListener() { // from class: com.igexin.assist.control.vivo.ManufacturePushManager.2
                @Override // com.vivo.push.IPushActionListener
                public void onStateChanged(int i) {
                    ManufacturePushManager.this.mToken = "";
                    "turnOffPush finish, state = ".concat(String.valueOf(i));
                    if (context != null) {
                        MessageManger.getInstance().addMessage(new MessageBean(context, "token", "false"));
                    }
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public void turnOnPush(Context context) {
        turnOnPush(context, true);
    }

    @Override // com.igexin.assist.control.AbstractPushManager
    public void unregister(Context context) {
        try {
            turnOffPush(context);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void turnOnPush(final Context context, final boolean z) {
        try {
            PushClient.getInstance(context).turnOnPush(new IPushActionListener() { // from class: com.igexin.assist.control.vivo.ManufacturePushManager.1
                @Override // com.vivo.push.IPushActionListener
                public void onStateChanged(int i) {
                    "turnOnPush finish, state = ".concat(String.valueOf(i));
                    if (i == 0) {
                        PushClient.getInstance(context).getRegId(new IPushQueryActionListener() { // from class: com.igexin.assist.control.vivo.ManufacturePushManager.1.1
                            @Override // com.vivo.push.listener.IPushRequestListener
                            public void onFail(Integer num) {
                                "get fail token = ".concat(String.valueOf(num));
                            }

                            @Override // com.vivo.push.listener.IPushRequestListener
                            public void onSuccess(String str) {
                                ManufacturePushManager.this.mToken = str;
                                new StringBuilder("get success token = ").append(ManufacturePushManager.this.mToken);
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                if (context == null || TextUtils.isEmpty(ManufacturePushManager.this.mToken)) {
                                    return;
                                }
                                MessageBean messageBean = new MessageBean(context, "token", AssistPushConsts.VIVO_PREFIX + ManufacturePushManager.this.mToken);
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                if (z) {
                                    ManufacturePushManager.this.addVivoMessageBeanExtra(messageBean);
                                }
                                MessageManger.getInstance().addMessage(messageBean);
                            }
                        });
                    }
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
