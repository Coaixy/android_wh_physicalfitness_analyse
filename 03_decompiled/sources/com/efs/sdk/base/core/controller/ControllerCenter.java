package com.efs.sdk.base.core.controller;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cdo.oaps.ad.wrapper.download.RedirectRespWrapper;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.a.c;
import com.efs.sdk.base.core.config.b;
import com.efs.sdk.base.core.controller.a.a;
import com.efs.sdk.base.core.e.d;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.sdk.PushConsts;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ControllerCenter implements Handler.Callback {
    private static GlobalEnvStruct h;

    /* renamed from: a, reason: collision with root package name */
    private int f4077a = 0;
    private final int b = 0;
    private final int c = 1;
    private final int d = 2;
    private final int e = 3;
    private volatile boolean f = false;
    private a g;
    private Handler i;

    public ControllerCenter(EfsReporter.Builder builder) {
        h = builder.getGlobalEnvStruct();
        Handler handler = new Handler(com.efs.sdk.base.core.util.concurrent.a.f4102a.getLooper(), this);
        this.i = handler;
        handler.sendEmptyMessage(0);
    }

    private void a() {
        if (this.g == null) {
            this.g = new a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
            h.mAppContext.registerReceiver(this.g, intentFilter);
        } catch (Throwable th) {
            Log.w("efs.base", "register network change receiver error", th);
            int i = this.f4077a + 1;
            this.f4077a = i;
            if (i < 3) {
                this.i.sendEmptyMessageDelayed(3, 6000L);
            }
        }
    }

    private void b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar;
                final d dVar;
                try {
                    ILogProtocol iLogProtocol2 = iLogProtocol;
                    bVar = b.a.f4076a;
                    iLogProtocol2.insertGlobal(bVar.a());
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.a(iLogProtocol);
                    }
                    if (ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        final com.efs.sdk.base.core.d.b a2 = com.efs.sdk.base.core.d.b.a(iLogProtocol);
                        dVar = d.a.f4086a;
                        WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.e.d.1

                            /* renamed from: a */
                            final /* synthetic */ com.efs.sdk.base.core.d.b f4085a;

                            public AnonymousClass1(final com.efs.sdk.base.core.d.b a22) {
                                r2 = a22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                d.this.f4084a.a(r2);
                            }
                        });
                    }
                } catch (Throwable th) {
                    Log.e("efs.base", "log send error", th);
                }
            }
        });
    }

    @NonNull
    public static GlobalEnvStruct getGlobalEnvStruct() {
        return h;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        b bVar;
        f fVar;
        f fVar2;
        com.efs.sdk.base.core.c.f unused;
        int i = message.what;
        if (i == 0) {
            bVar = b.a.f4076a;
            Log.e("ballack", "initGlobalInfo called once.");
            com.efs.sdk.base.core.config.a aVar = new com.efs.sdk.base.core.config.a();
            bVar.f4075a = aVar;
            aVar.a("appid", getGlobalEnvStruct().getAppid());
            int myPid = ProcessUtil.myPid();
            bVar.f4075a.a(PushConsts.KEY_SERVICE_PIT, Integer.valueOf(myPid));
            bVar.f4075a.a("ps", ProcessUtil.getProcessName(myPid));
            String a2 = com.efs.sdk.base.core.util.d.a(bVar.b);
            bVar.f4075a.a("wid", a2);
            if (TextUtils.isEmpty(getGlobalEnvStruct().getUid())) {
                bVar.f4075a.a("uid", a2);
            } else {
                bVar.f4075a.a("uid", getGlobalEnvStruct().getUid());
            }
            com.efs.sdk.base.core.config.a aVar2 = bVar.f4075a;
            com.efs.sdk.base.core.a.a.a();
            aVar2.a("stime", Long.valueOf(com.efs.sdk.base.core.a.a.b() - Process.getElapsedCpuTime()));
            bVar.f4075a.a("pkg", PackageUtil.getPackageName(bVar.b));
            bVar.f4075a.a("ver", PackageUtil.getAppVersionName(bVar.b));
            bVar.f4075a.a(RedirectRespWrapper.KEY_VERCODE, PackageUtil.getAppVersionCode(bVar.b));
            bVar.f4075a.a("sdk_ver", BuildConfig.VERSION_NAME);
            bVar.f4075a.a("brand", Build.BRAND.toLowerCase());
            com.efs.sdk.base.core.config.a aVar3 = bVar.f4075a;
            String str = Build.MODEL;
            aVar3.a("model", str == null ? "unknown" : str.replace(PPSLabelView.Code, "-").replace(BundleUtil.UNDERLINE_TAG, "-").toLowerCase());
            bVar.f4075a.a("build_model", str);
            DisplayMetrics displayMetrics = bVar.b.getResources().getDisplayMetrics();
            bVar.f4075a.a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
            bVar.f4075a.a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
            bVar.f4075a.a(SocializeProtocolConstants.PROTOCOL_KEY_FR, "android");
            bVar.f4075a.a("rom", Build.VERSION.RELEASE);
            bVar.f4075a.a("sdk", Integer.valueOf(Build.VERSION.SDK_INT));
            bVar.f4075a.a(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, Locale.getDefault().getLanguage());
            bVar.f4075a.a("tzone", TimeZone.getDefault().getID());
            bVar.f4075a.a("net", NetworkUtil.getNetworkType(bVar.b));
            try {
                String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(bVar.b);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    bVar.f4075a.a(UMCrash.KEY_HEADER_ACCESS, NetworkUtil.NETWORK_TYPE_WIFI);
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    bVar.f4075a.a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                } else {
                    bVar.f4075a.a(UMCrash.KEY_HEADER_ACCESS, "unknow");
                }
                if (!"".equals(networkAccessMode[1])) {
                    bVar.f4075a.a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                }
                bVar.f4075a.a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(bVar.b)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            unused = f.a.f4065a;
            c.a().b();
            a();
            fVar = f.a.f4091a;
            boolean isIntl = h.isIntl();
            com.efs.sdk.base.core.f.c cVar = fVar.f4090a;
            if (isIntl) {
                cVar.f4089a = "https://errnewlogos.umeng.com/api/crashsdk/logcollect";
                cVar.b = "4ea4e41a3993";
            } else {
                cVar.f4089a = "https://errnewlog.umeng.com/api/crashsdk/logcollect";
                cVar.b = "28ef1713347d";
            }
            fVar.b = this;
            fVar.c.f4087a = this;
            fVar.d.f4087a = this;
            this.f = true;
            com.efs.sdk.base.core.c.d.a().sendEmptyMessageDelayed(0, h.getLogSendDelayMills());
            fVar2 = f.a.f4091a;
            if (fVar2.b != null && getGlobalEnvStruct().isEnableWaStat()) {
                fVar2.b.send(new com.efs.sdk.base.core.f.b("efs_core", "pvuv", fVar2.f4090a.c));
            }
        } else if (i == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                b((ILogProtocol) obj);
            }
        } else if (i == 3) {
            a();
        }
        return true;
    }

    public void send(ILogProtocol iLogProtocol) {
        if (this.f) {
            b(iLogProtocol);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = iLogProtocol;
        this.i.sendMessage(obtain);
    }

    @Nullable
    public HttpResponse sendSyncImmediately(String str, int i, String str2, boolean z, File file) {
        d dVar;
        com.efs.sdk.base.core.d.b bVar = new com.efs.sdk.base.core.d.b(str, (byte) 2);
        bVar.b(1);
        bVar.d = file;
        bVar.a(str2);
        bVar.a(i);
        bVar.b.b = z;
        bVar.c();
        dVar = d.a.f4086a;
        dVar.f4084a.a(bVar);
        return bVar.b.c;
    }

    public static /* synthetic */ void a(ILogProtocol iLogProtocol) {
        for (ValueCallback<Pair<Message, Message>> valueCallback : getGlobalEnvStruct().getCallback(9)) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("log_type", iLogProtocol.getLogType());
            hashMap.put(com.igexin.c.a.c.a.d.d, iLogProtocol.generateString());
            hashMap.put("link_key", iLogProtocol.getLinkKey());
            hashMap.put("link_id", iLogProtocol.getLinkId());
            Message obtain = Message.obtain(null, 9, hashMap);
            Message obtain2 = Message.obtain();
            valueCallback.onReceiveValue(new Pair<>(obtain, obtain2));
            obtain.recycle();
            obtain2.recycle();
        }
    }
}
