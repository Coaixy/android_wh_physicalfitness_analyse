package com.huawei.hms.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.msgnotify.NotifyCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dn {
    private static dn V;
    private static final byte[] Z = new byte[0];
    private BroadcastReceiver B;
    private Context I;

    /* renamed from: com.huawei.hms.ads.dn$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IntentFilter intentFilter = new IntentFilter("com.huawei.hms.pps.action.PPS_REWARD_STATUS_CHANGED");
            dn.this.B = new a(null);
            if (com.huawei.openalliance.ad.utils.z.B(dn.this.I)) {
                com.huawei.openalliance.ad.utils.z.Code(dn.this.I, dn.this.B, intentFilter, "com.huawei.permission.app.DOWNLOAD", null);
            } else {
                com.huawei.openalliance.ad.msgnotify.b.Code(dn.this.I, com.huawei.openalliance.ad.constant.bq.Code, new NotifyCallback() { // from class: com.huawei.hms.ads.dn.1.1
                    @Override // com.huawei.openalliance.ad.msgnotify.NotifyCallback
                    public void onMessageNotify(String str, final Intent intent) {
                        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dn.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (dn.this.B != null) {
                                    dn.this.B.onReceive(dn.this.I, intent);
                                }
                            }
                        });
                    }
                });
            }
            fh.V("RewardAdStatusHandler", "registerPPSReceiver");
        }
    }

    public static class a extends BroadcastReceiver {
        private a() {
        }

        private boolean Code(int i, com.huawei.openalliance.ad.inter.listeners.h hVar) {
            if (hVar == null) {
                return false;
            }
            if (8 == i) {
                hVar.S();
                return true;
            }
            if (9 != i) {
                return false;
            }
            hVar.C();
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            StringBuilder sb;
            fh.V("RewardAdStatusHandler", "onReceive:" + intent.getAction());
            if ("com.huawei.hms.pps.action.PPS_REWARD_STATUS_CHANGED".equals(intent.getAction())) {
                try {
                    com.huawei.openalliance.ad.inter.data.i Code = dl.Code();
                    if (Code != null && (Code instanceof com.huawei.openalliance.ad.inter.data.q)) {
                        com.huawei.openalliance.ad.inter.data.q qVar = (com.huawei.openalliance.ad.inter.data.q) Code;
                        com.huawei.openalliance.ad.inter.listeners.g Z = qVar.Z();
                        com.huawei.openalliance.ad.inter.listeners.h I = qVar.I();
                        int intExtra = intent.getIntExtra("reward_ad_status", -1);
                        String stringExtra = intent.getStringExtra("show_id");
                        fh.V("RewardAdStatusHandler", "status:" + intExtra);
                        if (Code(intExtra, I)) {
                            return;
                        }
                        if (Z == null) {
                            fh.I("RewardAdStatusHandler", "there is no status listener");
                            return;
                        }
                        switch (intExtra) {
                            case 1:
                                Z.Code();
                                qVar.Z(true);
                                break;
                            case 2:
                                Z.V();
                                break;
                            case 3:
                                Z.I();
                                break;
                            case 4:
                                Z.Z();
                                break;
                            case 5:
                                if (!qVar.F()) {
                                    Z.B();
                                    qVar.I(true);
                                    AdContentData q = qVar.q();
                                    q.I(stringExtra);
                                    jk.Code(context, q, qVar.N(), qVar.O(), "");
                                    break;
                                }
                                break;
                            case 6:
                                Z.Code(intent.getIntExtra("reward_ad_error", -1), intent.getIntExtra("reward_ad_extra", -1));
                                break;
                            case 7:
                                if (dn.V != null) {
                                    dn.V.V();
                                    break;
                                }
                                break;
                        }
                    }
                    fh.I("RewardAdStatusHandler", "can not get reward");
                } catch (Exception e) {
                    e = e;
                    sb = new StringBuilder();
                    sb.append("handler reward status changed error,");
                    sb.append(e.getClass().getSimpleName());
                    fh.Z("RewardAdStatusHandler", sb.toString());
                } catch (Throwable th) {
                    e = th;
                    sb = new StringBuilder();
                    sb.append("handler reward status changed error,");
                    sb.append(e.getClass().getSimpleName());
                    fh.Z("RewardAdStatusHandler", sb.toString());
                }
            }
        }

        public /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private dn(Context context) {
        this.I = context.getApplicationContext();
    }

    private static dn V(Context context) {
        dn dnVar;
        synchronized (Z) {
            try {
                if (V == null) {
                    V = new dn(context);
                }
                dnVar = V;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dnVar;
    }

    public static dn Code(Context context) {
        return V(context);
    }

    public void V() {
        if (this.B != null) {
            com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dn.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        fh.V("RewardAdStatusHandler", "unregisterPPSReceiver");
                        dn.this.I.unregisterReceiver(dn.this.B);
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }
        com.huawei.openalliance.ad.msgnotify.b.Code(this.I, com.huawei.openalliance.ad.constant.bq.Code);
    }

    public void Code() {
        if (this.B != null) {
            V();
        }
        com.huawei.openalliance.ad.utils.bj.Code(new AnonymousClass1());
    }
}
