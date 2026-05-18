package com.efs.sdk.pa;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.file.EfsTextFile;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.efs.sdk.base.protocol.file.section.TextSection;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.umcrash.UMCrash;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class c {
    public static synchronized void a(PAFactory pAFactory, String str, String str2) {
        synchronized (c.class) {
            try {
                EfsTextFile efsTextFile = new EfsTextFile(str);
                KVSection createAndAddKVSection = efsTextFile.createAndAddKVSection(GlobalSetting.CUSTOM_INFO_KEY);
                createAndAddKVSection.put("bserial", pAFactory.getSerial());
                createAndAddKVSection.put("bsver", pAFactory.getSver());
                HashMap<String, String> extend = pAFactory.getExtend();
                if (extend != null && !extend.isEmpty()) {
                    for (Map.Entry<String, String> entry : extend.entrySet()) {
                        createAndAddKVSection.put(entry.getKey(), entry.getValue());
                    }
                }
                createAndAddKVSection.put("crver", "2.1.157.umeng");
                String a2 = a(pAFactory.getContext());
                if (!TextUtils.isEmpty(a2)) {
                    createAndAddKVSection.put(UMCrash.KEY_CALLBACK_SESSION_ID, a2);
                }
                if (!TextUtils.isEmpty(str2)) {
                    if (pAFactory.getPaClient() != null && !TextUtils.isEmpty(pAFactory.getPaClient().onGetCallbackInfo())) {
                        createAndAddKVSection.put("um_user_string", pAFactory.getPaClient().onGetCallbackInfo());
                    }
                    TextSection createAndAddTextSection = efsTextFile.createAndAddTextSection("stack");
                    createAndAddTextSection.setBody(str2);
                    createAndAddTextSection.setSep(AbsSection.SEP_LINE_BREAK);
                }
                EfsReporter reporter = pAFactory.getReporter();
                if (reporter != null) {
                    reporter.send(efsTextFile);
                }
                pAFactory.getConfigManager().increaseUploadSmoothLogCnt();
                "reportPaWpkStats: stack: ".concat(String.valueOf(str2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String a(Context context) {
        Class<?> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getSid", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, context);
            if (invoke != null) {
                return invoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }
}
