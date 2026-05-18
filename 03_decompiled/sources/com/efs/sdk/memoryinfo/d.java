package com.efs.sdk.memoryinfo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
final class d implements UMMemoryMonitorApi {
    private boolean A;
    private boolean u;
    private boolean v = true;
    private b w;
    private WeakReference<Activity> x;
    private boolean y;
    private int z;

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final String getCurrentActivity() {
        Activity activity;
        WeakReference<Activity> weakReference = this.x;
        return (weakReference == null || (activity = weakReference.get()) == null) ? "" : activity.getClass().getName();
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isEnable() {
        b bVar;
        return this.v && (bVar = this.w) != null && bVar.b;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isForeground() {
        return this.y;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityResumed(Activity activity) {
        if (this.v) {
            this.x = new WeakReference<>(activity);
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStarted(Activity activity) {
        if (this.v && activity != null) {
            if (this.A) {
                this.A = false;
                return;
            }
            int i = this.z + 1;
            this.z = i;
            if (i == 1) {
                this.y = true;
            }
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStopped(Activity activity) {
        if (this.v && activity != null) {
            if (activity.isChangingConfigurations()) {
                this.A = true;
                return;
            }
            int i = this.z - 1;
            this.z = i;
            if (i == 0) {
                this.y = false;
            }
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void setEnable(boolean z) {
        this.v = z;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void start(Context context, EfsReporter efsReporter) {
        if ((this.v || IntegrationTestingUtil.isIntegrationTestingInPeriod()) && !this.u) {
            this.u = true;
            final b bVar = new b(context, efsReporter);
            this.w = bVar;
            bVar.f4114a.getAllSdkConfig(new String[]{"apm_memperf_sampling_rate", "apm_memperf_collect_interval", "apm_memperf_collect_max_period_sec"}, new IConfigCallback() { // from class: com.efs.sdk.memoryinfo.b.1

                /* renamed from: com.efs.sdk.memoryinfo.b$1$1 */
                public class HandlerC03711 extends Handler {
                    final /* synthetic */ HandlerThread d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public HandlerC03711(Looper looper, HandlerThread handlerThread) {
                        super(looper);
                        r3 = handlerThread;
                    }

                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        super.handleMessage(message);
                        if (message.what == 1) {
                            try {
                                r3.quit();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }

                /* renamed from: com.efs.sdk.memoryinfo.b$1$2 */
                public class AnonymousClass2 implements Runnable {
                    final /* synthetic */ Handler f;
                    final /* synthetic */ int g;
                    final /* synthetic */ int h;

                    public AnonymousClass2(Handler handler, int i, int i2) {
                        r2 = handler;
                        r3 = i;
                        r4 = i2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            String uuid = UUID.randomUUID().toString();
                            String lowerCase = UMUtils.MD5(Process.myPid() + uuid).toLowerCase();
                            b bVar = b.this;
                            Handler handler = r2;
                            handler.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2
                                final /* synthetic */ Handler f;
                                final /* synthetic */ long i;
                                final /* synthetic */ int j;
                                final /* synthetic */ e k;
                                final /* synthetic */ String l;
                                final /* synthetic */ int m;

                                public AnonymousClass2(long j, int i, Handler handler2, e eVar, String lowerCase2, int i2) {
                                    r2 = j;
                                    r4 = i;
                                    r5 = handler2;
                                    r6 = eVar;
                                    r7 = lowerCase2;
                                    r8 = i2;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (SystemClock.elapsedRealtime() - r2 > r4 * 1000) {
                                        r5.sendEmptyMessage(1);
                                        return;
                                    }
                                    try {
                                        b.a(b.this, r6, r7);
                                    } catch (Throwable th) {
                                        f.a("collect ", th);
                                    }
                                    r5.postDelayed(this, r8 * 1000);
                                }
                            });
                        } catch (Throwable unused) {
                            r2.sendEmptyMessage(1);
                        }
                    }
                }

                public AnonymousClass1() {
                }

                @Override // com.efs.sdk.base.observer.IConfigCallback
                public final void onChange(Map<String, Object> map) {
                    Object obj;
                    Object obj2;
                    try {
                        if (b.this.b || (obj = map.get("apm_memperf_sampling_rate")) == null) {
                            return;
                        }
                        int parseInt = Integer.parseInt(obj.toString());
                        if ((parseInt == 0 || (parseInt != 100 && !SamplingWhiteListUtil.isHitWL() && new Random().nextInt(100) > parseInt)) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                            return;
                        }
                        Object obj3 = map.get("apm_memperf_collect_interval");
                        if (obj3 == null || (obj2 = map.get("apm_memperf_collect_max_period_sec")) == null) {
                            return;
                        }
                        int parseInt2 = Integer.parseInt(obj3.toString());
                        int parseInt3 = Integer.parseInt(obj2.toString());
                        HandlerThread handlerThread = new HandlerThread("mem-info");
                        handlerThread.start();
                        HandlerC03711 handlerC03711 = new Handler(handlerThread.getLooper()) { // from class: com.efs.sdk.memoryinfo.b.1.1
                            final /* synthetic */ HandlerThread d;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public HandlerC03711(Looper looper, HandlerThread handlerThread2) {
                                super(looper);
                                r3 = handlerThread2;
                            }

                            @Override // android.os.Handler
                            public final void handleMessage(Message message) {
                                super.handleMessage(message);
                                if (message.what == 1) {
                                    try {
                                        r3.quit();
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        };
                        handlerC03711.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.1.2
                            final /* synthetic */ Handler f;
                            final /* synthetic */ int g;
                            final /* synthetic */ int h;

                            public AnonymousClass2(Handler handlerC037112, int parseInt22, int parseInt32) {
                                r2 = handlerC037112;
                                r3 = parseInt22;
                                r4 = parseInt32;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    String uuid = UUID.randomUUID().toString();
                                    String lowerCase2 = UMUtils.MD5(Process.myPid() + uuid).toLowerCase();
                                    b bVar2 = b.this;
                                    Handler handler2 = r2;
                                    handler2.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2
                                        final /* synthetic */ Handler f;
                                        final /* synthetic */ long i;
                                        final /* synthetic */ int j;
                                        final /* synthetic */ e k;
                                        final /* synthetic */ String l;
                                        final /* synthetic */ int m;

                                        public AnonymousClass2(long j, int i, Handler handler22, e eVar, String lowerCase22, int i2) {
                                            r2 = j;
                                            r4 = i;
                                            r5 = handler22;
                                            r6 = eVar;
                                            r7 = lowerCase22;
                                            r8 = i2;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (SystemClock.elapsedRealtime() - r2 > r4 * 1000) {
                                                r5.sendEmptyMessage(1);
                                                return;
                                            }
                                            try {
                                                b.a(b.this, r6, r7);
                                            } catch (Throwable th) {
                                                f.a("collect ", th);
                                            }
                                            r5.postDelayed(this, r8 * 1000);
                                        }
                                    });
                                } catch (Throwable unused) {
                                    r2.sendEmptyMessage(1);
                                }
                            }
                        });
                        b.this.b = true;
                    } catch (Throwable th) {
                        f.a("collect ", th);
                    }
                }
            });
        }
    }
}
