package com.getui.gtc.api;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.getui.gtc.api.GtcIdCallback;
import com.getui.gtc.api.OnDycEnableChangedListener;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.ProcessSwitchContract;
import com.getui.gtc.base.publish.Broker;
import com.getui.gtc.base.publish.Subscriber;
import com.getui.gtc.base.util.BundleCompat;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.base.util.ScheduleQueue;
import com.getui.gtc.d.a;
import com.getui.gtc.dim.Caller;
import com.getui.gtc.dim.DimManager;
import com.getui.gtc.f.b;
import com.getui.gtc.i.c.a;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class GtcManager implements Subscriber {
    private static String methodName;

    public static class InstanceHolder {
        private static final GtcManager instance = new GtcManager();

        private InstanceHolder() {
        }
    }

    private GtcManager() {
    }

    private void checkSdkInfo(SdkInfo sdkInfo) {
        if (TextUtils.isEmpty(sdkInfo.getModuleName())) {
            a.c("moduleName not set for sdkinfo");
            throw new RuntimeException("moduleName not set for sdkinfo");
        }
        if (TextUtils.isEmpty(sdkInfo.getAppid())) {
            a.c("appid not set for sdkinfo");
            throw new RuntimeException("appid not set for sdkinfo");
        }
        if (TextUtils.isEmpty(sdkInfo.getVersion())) {
            a.c("version not set for sdkinfo");
            throw new RuntimeException("version not set for sdkinfo");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle createBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(ProcessSwitchContract.CLASS_NAME, getClass().getName());
        bundle.putString(ProcessSwitchContract.GET_INSTANCE, methodName);
        return bundle;
    }

    private static Caller getFromTrace() {
        String className;
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = GtcManager.class.getName();
            int i = -1;
            for (int i2 = 2; i2 < stackTrace.length; i2++) {
                if (!stackTrace[i2].getClassName().equals(name)) {
                    if (i > 0) {
                        break;
                    }
                } else {
                    i = i2;
                }
            }
            className = stackTrace[i + 1].getClassName();
        } catch (Throwable th) {
            a.c(th);
        }
        if (className.startsWith("com.igexin")) {
            return Caller.PUSH;
        }
        if (className.startsWith("com.g.gysdk")) {
            return Caller.GY;
        }
        if (className.startsWith("com.getui.gs")) {
            return Caller.IDO;
        }
        if (className.startsWith("com.sdk.plus")) {
            return Caller.WUS;
        }
        return Caller.UNKNOWN;
    }

    public static GtcManager getInstance() {
        methodName = Thread.currentThread().getStackTrace()[2].getMethodName();
        return InstanceHolder.instance;
    }

    public void addOnDycEnableChangedListener(Context context, OnDycEnableChangedListener.Stub stub) {
        if (CommonUtil.isGtcProcess()) {
            b.a().a(stub);
            return;
        }
        GtcProvider.setContext(context);
        Bundle createBundle = createBundle();
        createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-5-1");
        BundleCompat.putBinder(createBundle, "gtc-5-2", stub);
        Bundle subscribe = Broker.getInstance().subscribe(createBundle);
        if (subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION) != null) {
            a.c((Throwable) subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION));
        }
    }

    public ClassLoader getClassLoader(Bundle bundle) {
        return com.getui.gtc.g.b.a(bundle);
    }

    @Deprecated
    public void init(Context context, GtcIdCallback.Stub stub) {
        initialize(context, stub);
    }

    @Deprecated
    public String initialize(Context context, GtcIdCallback.Stub stub) {
        return initialize(context, getFromTrace(), stub);
    }

    public boolean loadBundle(Context context, Bundle bundle) {
        if (context != null) {
            GtcProvider.setContext(context.getApplicationContext());
        }
        return com.getui.gtc.g.b.a(context, bundle);
    }

    public void loadSdk(SdkInfo sdkInfo) {
        com.getui.gtc.d.a aVar;
        checkSdkInfo(sdkInfo);
        if (CommonUtil.isGtcProcess()) {
            aVar = a.C0398a.f4680a;
            aVar.a(sdkInfo);
            return;
        }
        Bundle createBundle = createBundle();
        createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-2-1");
        createBundle.putParcelable("gtc-2-2", sdkInfo);
        Bundle subscribe = Broker.getInstance().subscribe(createBundle);
        if (subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION) != null) {
            com.getui.gtc.i.c.a.c((Throwable) subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION));
        }
    }

    public void onHWSmartFenceBind(final Context context, final Intent intent) {
        ScheduleQueue.getInstance().addSchedule(new Runnable() { // from class: com.getui.gtc.api.GtcManager.1
            @Override // java.lang.Runnable
            public void run() {
                if (CommonUtil.isGtcProcess()) {
                    com.getui.gtc.a.a.a(intent);
                    return;
                }
                GtcProvider.setContext(context);
                Bundle createBundle = GtcManager.this.createBundle();
                createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-6-1");
                createBundle.putParcelable("gtc-6-2", intent);
                Bundle subscribe = Broker.getInstance().subscribe(createBundle);
                if (subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION) != null) {
                    com.getui.gtc.i.c.a.c((Throwable) subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION));
                }
            }
        });
    }

    public void onHWSmartFenceLabelChanged(final Context context, final Caller caller, final String str, final String str2) {
        ScheduleQueue.getInstance().addSchedule(new Runnable() { // from class: com.getui.gtc.api.GtcManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (CommonUtil.isGtcProcess()) {
                    com.getui.gtc.a.a.a(caller, str, str2);
                    return;
                }
                GtcProvider.setContext(context);
                Bundle createBundle = GtcManager.this.createBundle();
                createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-7-1");
                Caller caller2 = caller;
                createBundle.putString("gtc-7-2", caller2 != null ? caller2.name() : null);
                createBundle.putString("gtc-7-3", str);
                createBundle.putString("gtc-7-4", str2);
                Bundle subscribe = Broker.getInstance().subscribe(createBundle);
                if (subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION) != null) {
                    com.getui.gtc.i.c.a.c((Throwable) subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION));
                }
            }
        });
    }

    @Override // com.getui.gtc.base.publish.Subscriber
    public void receive(Bundle bundle, Bundle bundle2) {
        char c;
        com.getui.gtc.d.a aVar;
        com.getui.gtc.d.a aVar2;
        com.getui.gtc.d.a aVar3;
        com.getui.gtc.d.a aVar4;
        ArrayList arrayList = new ArrayList();
        try {
            Throwable th = (Throwable) bundle2.getSerializable(ProcessSwitchContract.METHOD_EXCEPTION);
            if (th != null) {
                arrayList.add(th);
            }
            String string = bundle.getString(ProcessSwitchContract.METHOD_NAME);
            if (TextUtils.isEmpty(string)) {
                throw new RuntimeException("methodName missed");
            }
            switch (string.hashCode()) {
                case 337397854:
                    if (string.equals("gtc-1-1")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 337398815:
                    if (string.equals("gtc-2-1")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 337399776:
                    if (string.equals("gtc-3-1")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 337400737:
                    if (string.equals("gtc-4-1")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 337401698:
                    if (string.equals("gtc-5-1")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 337402659:
                    if (string.equals("gtc-6-1")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 337403620:
                    if (string.equals("gtc-7-1")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    DimManager.getInstance().set("dim-2-2-3-1", "dim-2-2-3-1", bundle.getString("gtc-1-3"));
                    GtcIdCallback asInterface = GtcIdCallback.Stub.asInterface(BundleCompat.getBinder(bundle, "gtc-1-2"));
                    aVar = a.C0398a.f4680a;
                    bundle2.putString(ProcessSwitchContract.METHOD_RETURN, aVar.a(asInterface));
                    break;
                case 1:
                    SdkInfo sdkInfo = (SdkInfo) bundle.getParcelable("gtc-2-2");
                    aVar2 = a.C0398a.f4680a;
                    aVar2.a(sdkInfo);
                    break;
                case 2:
                    bundle.getString("gtc-3-2");
                    int[] intArray = bundle.getIntArray("gtc-3-3");
                    aVar3 = a.C0398a.f4680a;
                    aVar3.a(intArray);
                    break;
                case 3:
                    int i = bundle.getInt("gtc-4-2");
                    aVar4 = a.C0398a.f4680a;
                    aVar4.a(i);
                    break;
                case 4:
                    b.a().a(OnDycEnableChangedListener.Stub.asInterface(BundleCompat.getBinder(bundle, "gtc-5-2")));
                    break;
                case 5:
                    com.getui.gtc.a.a.a((Intent) bundle.getParcelable("gtc-6-2"));
                    break;
                case 6:
                    String string2 = bundle.getString("gtc-7-2");
                    com.getui.gtc.a.a.a(TextUtils.isEmpty(string2) ? null : Caller.valueOf(string2), bundle.getString("gtc-7-3"), bundle.getString("gtc-7-4"));
                    break;
            }
        } catch (Throwable th2) {
            try {
                arrayList.add(th2);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    com.getui.gtc.i.c.a.b((Throwable) it.next());
                }
            } finally {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    com.getui.gtc.i.c.a.b((Throwable) it2.next());
                }
            }
        }
    }

    public void removeExt(String str, int[] iArr) {
        com.getui.gtc.d.a aVar;
        if (CommonUtil.isGtcProcess()) {
            aVar = a.C0398a.f4680a;
            aVar.a(iArr);
            return;
        }
        Bundle createBundle = createBundle();
        createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-3-1");
        createBundle.putString("gtc-3-2", str);
        createBundle.putIntArray("gtc-3-3", iArr);
        Bundle subscribe = Broker.getInstance().subscribe(createBundle);
        if (subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION) != null) {
            com.getui.gtc.i.c.a.c((Throwable) subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION));
        }
    }

    public void startType(int i) {
        com.getui.gtc.d.a aVar;
        if (CommonUtil.isGtcProcess()) {
            aVar = a.C0398a.f4680a;
            aVar.a(i);
            return;
        }
        Bundle createBundle = createBundle();
        createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-4-1");
        createBundle.putInt("gtc-4-2", i);
        Bundle subscribe = Broker.getInstance().subscribe(createBundle);
        if (subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION) != null) {
            com.getui.gtc.i.c.a.c((Throwable) subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION));
        }
    }

    public String initialize(Context context, Caller caller, GtcIdCallback.Stub stub) {
        com.getui.gtc.d.a aVar;
        if (CommonUtil.isGtcProcess()) {
            DimManager.getInstance().set("dim-2-2-3-1", "dim-2-2-3-1", caller != null ? caller.name() : null);
            aVar = a.C0398a.f4680a;
            return aVar.a(stub);
        }
        GtcProvider.setContext(context);
        Bundle createBundle = createBundle();
        createBundle.putString(ProcessSwitchContract.METHOD_NAME, "gtc-1-1");
        createBundle.putString("gtc-1-3", caller != null ? caller.name() : null);
        BundleCompat.putBinder(createBundle, "gtc-1-2", stub);
        Bundle subscribe = Broker.getInstance().subscribe(createBundle);
        Object obj = subscribe.get(ProcessSwitchContract.METHOD_EXCEPTION);
        if (obj instanceof Throwable) {
            com.getui.gtc.i.c.a.a("initialize", (Throwable) obj);
        }
        return subscribe.getString(ProcessSwitchContract.METHOD_RETURN);
    }
}
