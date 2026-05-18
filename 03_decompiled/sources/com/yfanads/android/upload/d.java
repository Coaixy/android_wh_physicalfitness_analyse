package com.yfanads.android.upload;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yfanads.android.YFAdsConfig;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.db.dao.b;
import com.yfanads.android.libs.net.NetCallBack;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.yfanads.android.libs.thirdpart.gson.Gson;
import com.yfanads.android.lifecycle.BFLifecycleListener;
import com.yfanads.android.lifecycle.LifecycleObserver;
import com.yfanads.android.model.EventData;
import com.yfanads.android.model.YFAdsPhone;
import com.yfanads.android.upload.d;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class d extends Handler implements BFLifecycleListener {
    public static int f = 20;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f12574a;
    public boolean b;
    public double c;
    public boolean d;
    public final Gson e;

    public class a extends NetCallBack.NetCallBackString {
        public a(boolean z) {
            super(false, z);
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        /* renamed from: onFailure */
        public final void lambda$onError$0(int i, String str) {
            YFLog.high("ScheduledTask rtReport fail " + i);
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        /* renamed from: onResponse */
        public final void lambda$onSuccess$3(String str) {
            YFLog.high("ScheduledTask rtReport success " + Thread.currentThread().getName());
        }
    }

    public d(Looper looper, int i) {
        super(looper);
        this.f12574a = new AtomicInteger(-1);
        this.b = false;
        this.c = 0.0d;
        this.d = false;
        this.e = new Gson();
        if (i > 0) {
            f = i;
        }
        YFLog.high("ScheduledTask ScheduledTask max=" + i);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(EventData eventData) {
        if (eventData == null) {
            YFLog.error("ScheduledTask event is null, return.");
            return;
        }
        eventData.sdkVer = YFAdsPhone.getInstance().getSDKVersion();
        boolean a2 = b.a.f12532a.a(eventData);
        int i = this.f12574a.get();
        if (a2) {
            this.f12574a.set(i + 1);
        }
        if (!this.d || this.f12574a.get() <= f) {
            return;
        }
        YFLog.high("ScheduledTask wakeUpMessage from ".concat("report"));
        sendMessageAtFrontOfQueue(obtainMessage(1));
    }

    public final void b() {
        LifecycleObserver.getInstance().unRegisterLifecycleListener(this);
        LifecycleObserver.getInstance().registerLifecycleListener(this);
    }

    public final void c(final EventData eventData) {
        post(new Runnable() { // from class: dk1
            @Override // java.lang.Runnable
            public final void run() {
                d.this.a(eventData);
            }
        });
    }

    public final void d(final EventData eventData) {
        post(new Runnable() { // from class: xk1
            @Override // java.lang.Runnable
            public final void run() {
                d.this.b(eventData);
            }
        });
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
        if (message.what == 1) {
            synchronized (this) {
                if (a()) {
                    sendMessageDelayed(obtainMessage(1), 1000L);
                    return;
                }
                if (this.c >= 2.147483647E9d) {
                    this.c = 0.0d;
                }
                double d = this.c + 1000.0d;
                this.c = d;
                if (d % 10000.0d != 0.0d) {
                    if (this.f12574a.get() == -1) {
                        int a2 = b.a.f12532a.a();
                        YFLog.debug("ScheduledTaskevent count init " + a2);
                        this.f12574a.set(a2);
                    }
                    if (this.f12574a.get() < f) {
                        if (!this.d) {
                            sendMessageDelayed(obtainMessage(1), 1000L);
                        } else if (this.f12574a.get() == 0) {
                            YFLog.high("ScheduledTask sleepMessage from action");
                            this.c = 0.0d;
                            removeMessages(1);
                        } else {
                            YFLog.high("ScheduledTask wakeUpMessage from ".concat("action"));
                            sendMessageAtFrontOfQueue(obtainMessage(1));
                        }
                    }
                }
                b(b.a.f12532a.a(f));
                sendMessageDelayed(obtainMessage(1), 1000L);
            }
        }
    }

    @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
    public final void onBackToBackground() {
        this.d = true;
        YFLog.high("ScheduledTask onBackToBackground");
    }

    @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
    public final void onBackToForeground() {
        this.d = false;
        YFLog.high("ScheduledTask onBackToForeground");
        YFLog.high("ScheduledTask wakeUpMessage from ".concat("onBackToForeground"));
        sendMessageAtFrontOfQueue(obtainMessage(1));
    }

    public final void b(ArrayList arrayList) {
        if (YFListUtils.isEmpty(arrayList)) {
            return;
        }
        synchronized (this) {
            this.b = true;
        }
        String a2 = a(arrayList);
        boolean z = UrlHttpUtil.IS_AES;
        UrlHttpUtil.uploadJson(a2, z, new c(this, z, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(EventData eventData) {
        eventData.sdkVer = YFAdsPhone.getInstance().getSDKVersion();
        ArrayList arrayList = new ArrayList();
        arrayList.add(eventData);
        String a2 = a(arrayList);
        boolean z = UrlHttpUtil.IS_AES;
        UrlHttpUtil.uploadJsonByTry(a2, z, new a(z));
    }

    public final String a(ArrayList arrayList) {
        YFLog.high("ScheduledTask uploadData start " + arrayList.size());
        YFAdsConfig yFAdsConfig = YFAdsManager.getInstance().getYFAdsConfig();
        YFAdsPhone yFAdsPhone = YFAdsPhone.getInstance();
        HashMap hashMap = new HashMap();
        hashMap.put(YFAdsConst.REPORT_DEV_ID, yFAdsPhone.getDeviceId());
        hashMap.put("appID", yFAdsConfig.getAppId());
        hashMap.put(YFAdsConst.REPORT_DEV_TYPE, 0);
        hashMap.put("at", Long.valueOf(yFAdsPhone.getActivationTime()));
        hashMap.put(YFAdsConst.REPORT_DB, yFAdsPhone.brand);
        hashMap.put("dm", yFAdsPhone.model);
        hashMap.put("dt", Integer.valueOf(yFAdsPhone.isTablet ? 2 : 1));
        hashMap.put(YFAdsConst.REPORT_IDFA, 1);
        hashMap.put("events", arrayList);
        hashMap.put(YFAdsConst.REPORT_APP_VER, yFAdsConfig.getAppVer());
        hashMap.put(YFAdsConst.REPORT_BULDLE, yFAdsConfig.getAppName());
        Map<String, Object> customDefine = yFAdsConfig.getCustomDefine();
        if (!YFListUtils.isMapEmpty(customDefine)) {
            hashMap.put(YFAdsConst.REPORT_EX, customDefine);
        }
        Map<String, Object> userDefine = yFAdsConfig.getUserDefine();
        if (!YFListUtils.isMapEmpty(userDefine)) {
            hashMap.put(YFAdsConst.REPORT_UD, userDefine);
        }
        return this.e.toJson(hashMap);
    }

    public final synchronized boolean a() {
        return this.b;
    }
}
