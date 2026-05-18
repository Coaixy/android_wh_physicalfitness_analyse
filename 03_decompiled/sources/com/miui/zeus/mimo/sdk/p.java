package com.miui.zeus.mimo.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class p extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public n f6827a;
    public final String b;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f6828a;
        public final /* synthetic */ String b;

        public a(Intent intent, String str) {
            this.f6828a = intent;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            n nVar;
            String str2;
            n nVar2;
            int intExtra = this.f6828a.getIntExtra(ijiami_1011.s.s.s.d(new byte[]{83, 66, 69, 14, 65, 33, 14, 1, 87}, "607a3b"), Integer.MIN_VALUE);
            int intExtra2 = this.f6828a.getIntExtra(ijiami_1011.s.s.s.d(new byte[]{73, 68, 88, 87, 66, 87, Ascii.DC2, Ascii.SYN}, "967002"), Integer.MIN_VALUE);
            int intExtra3 = this.f6828a.getIntExtra(ijiami_1011.s.s.s.d(new byte[]{66, 17, 81, 66, 19, Ascii.SYN}, "1e06fe"), Integer.MIN_VALUE);
            m.a(ijiami_1011.s.s.s.d(new byte[]{122, 81, 19, 89, 3, 68, 37, 10, 69, 94, 91, 9, 86, 84, 35, SignedBytes.MAX_POWER_OF_TWO, 9, 81, 5, 6, 83, 67, 67, 52, 82, 83, 4, 91, 16, 85, 19}, "70a2f0"), ijiami_1011.s.s.s.d(new byte[]{80, 9, 86, 83, 11}, "3f2669") + intExtra + ijiami_1011.s.s.s.d(new byte[]{79, Ascii.DC2, Ascii.ETB, 12, 94, 16, 4, Ascii.SYN, 65, 13}, "cbec9b") + intExtra2 + ijiami_1011.s.s.s.d(new byte[]{73, SignedBytes.MAX_POWER_OF_TWO, 76, 88, 16, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 88}, "e389d5") + intExtra3);
            if (intExtra != -8) {
                if (intExtra == -4) {
                    p pVar = p.this;
                    str2 = this.b;
                    pVar.getClass();
                    m.a(ijiami_1011.s.s.s.d(new byte[]{126, 86, 68, 92, 6, Ascii.NAK, 37, 10, 69, 94, 91, 9, 82, 83, 116, 69, 12, 0, 5, 6, 83, 67, 67, 52, 86, 84, 83, 94, Ascii.NAK, 4, 19}, "3767ca"), ijiami_1011.s.s.s.d(new byte[]{10, 11, 125, 89, 79, 89, 13, 10, 83, 84, 113, 7, 12, 9}, "ee9687"));
                    nVar2 = pVar.f6827a;
                    if (nVar2 == null) {
                        return;
                    }
                } else {
                    if (intExtra == -3) {
                        p pVar2 = p.this;
                        String str3 = this.b;
                        pVar2.getClass();
                        m.a(ijiami_1011.s.s.s.d(new byte[]{117, 3, 66, 88, 84, Ascii.SYN, 37, 10, 69, 94, 91, 9, 89, 6, 114, 65, 94, 3, 5, 6, 83, 67, 67, 52, 93, 1, 85, 90, 71, 7, 19}, "8b031b"), ijiami_1011.s.s.s.d(new byte[]{92, 90, Byte.MAX_VALUE, 91, 71, Ascii.NAK, 0, 9, 94, 118, 86, 15, 95}, "34654a"));
                        n nVar3 = pVar2.f6827a;
                        if (nVar3 != null) {
                            nVar3.onInstallFailed(str3, intExtra3);
                            return;
                        }
                        return;
                    }
                    if (intExtra != -2) {
                        if (intExtra == -1) {
                            p pVar3 = p.this;
                            String str4 = this.b;
                            n nVar4 = pVar3.f6827a;
                            if (nVar4 != null) {
                                nVar4.onExistDownload(str4);
                                return;
                            }
                            return;
                        }
                        if (intExtra == 1) {
                            p pVar4 = p.this;
                            String str5 = this.b;
                            pVar4.getClass();
                            m.a(ijiami_1011.s.s.s.d(new byte[]{117, 85, 19, 10, 92, 69, 37, 10, 69, 94, 91, 9, 89, 80, 35, 19, 86, 80, 5, 6, 83, 67, 67, 52, 93, 87, 4, 8, 79, 84, 19}, "84aa91"), ijiami_1011.s.s.s.d(new byte[]{89, 88, 34, 89, 19, 12, 13, 10, 83, 84, 100, Ascii.DC2, 87, 68, Ascii.DC2}, "66f6db"));
                            n nVar5 = pVar4.f6827a;
                            if (nVar5 != null) {
                                nVar5.onDownloadStarted(str5);
                                return;
                            }
                            return;
                        }
                        if (intExtra == 2) {
                            p pVar5 = p.this;
                            String str6 = this.b;
                            pVar5.getClass();
                            m.a(ijiami_1011.s.s.s.d(new byte[]{117, 88, 74, 8, 87, 17, 37, 10, 69, 94, 91, 9, 89, 93, 122, 17, 93, 4, 5, 6, 83, 67, 67, 52, 93, 90, 93, 10, 68, 0, 19}, "898c2e"), ijiami_1011.s.s.s.d(new byte[]{87, 87, 125, 91, 65, 88, 13, 10, 83, 84, 100, 19, 91, 90, 92, 71, 69}, "899466"));
                            n nVar6 = pVar5.f6827a;
                            if (nVar6 != null) {
                                nVar6.onDownloadFinished(str6);
                                return;
                            }
                            return;
                        }
                        if (intExtra == 3) {
                            p pVar6 = p.this;
                            String str7 = this.b;
                            pVar6.getClass();
                            m.a(ijiami_1011.s.s.s.d(new byte[]{122, 0, 66, 13, 82, Ascii.SYN, 37, 10, 69, 94, 91, 9, 86, 5, 114, Ascii.DC4, 88, 3, 5, 6, 83, 67, 67, 52, 82, 2, 85, 15, 65, 7, 19}, "7a0f7b"), ijiami_1011.s.s.s.d(new byte[]{9, 89, 122, 86, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 0, 9, 94, 99, 67, 7, Ascii.DC4, 67}, "f738e4"));
                            n nVar7 = pVar6.f6827a;
                            if (nVar7 != null) {
                                nVar7.onInstallStart(str7);
                                return;
                            }
                            return;
                        }
                        if (intExtra == 4) {
                            p pVar7 = p.this;
                            String str8 = this.b;
                            pVar7.getClass();
                            m.a(ijiami_1011.s.s.s.d(new byte[]{124, 87, SignedBytes.MAX_POWER_OF_TWO, 91, 80, 70, 37, 10, 69, 94, 91, 9, 80, 82, 112, 66, 90, 83, 5, 6, 83, 67, 67, 52, 84, 85, 87, 89, 67, 87, 19}, "162052"), ijiami_1011.s.s.s.d(new byte[]{94, 12, 47, 95, 74, SignedBytes.MAX_POWER_OF_TWO, 0, 9, 94, 99, 66, 5, 82, 7, Ascii.NAK, 66}, "1bf194"));
                            n nVar8 = pVar7.f6827a;
                            if (nVar8 != null) {
                                nVar8.onInstallSuccess(str8);
                                return;
                            }
                            return;
                        }
                        if (intExtra != 5) {
                            return;
                        }
                        if (intExtra3 == -3) {
                            p pVar8 = p.this;
                            String str9 = this.b;
                            pVar8.getClass();
                            m.a(ijiami_1011.s.s.s.d(new byte[]{126, 86, 67, 92, 86, 16, 37, 10, 69, 94, 91, 9, 82, 83, 115, 69, 92, 5, 5, 6, 83, 67, 67, 52, 86, 84, 84, 94, 69, 1, 19}, "37173d"), ijiami_1011.s.s.s.d(new byte[]{94, 86, 38, 92, 66, 89, 13, 10, 83, 84, 103, 7, 68, 75, 7}, "18b357"));
                            n nVar9 = pVar8.f6827a;
                            if (nVar9 != null) {
                                nVar9.onDownloadPaused(str9);
                                return;
                            }
                            return;
                        }
                        if (intExtra3 != -2) {
                            return;
                        }
                        p pVar9 = p.this;
                        String str10 = this.b;
                        pVar9.getClass();
                        m.a(ijiami_1011.s.s.s.d(new byte[]{116, 7, 66, 13, 92, SignedBytes.MAX_POWER_OF_TWO, 37, 10, 69, 94, 91, 9, 88, 2, 114, Ascii.DC4, 86, 85, 5, 6, 83, 67, 67, 52, 92, 5, 85, 15, 79, 81, 19}, "9f0f94"), ijiami_1011.s.s.s.d(new byte[]{92, 8, 125, 86, 67, 8, 13, 10, 83, 84, 94, 8, 84, 54, 75, 86, 83, Ascii.DC4, 4, Ascii.SYN, 65}, "3f994f"));
                        n nVar10 = pVar9.f6827a;
                        if (nVar10 != null) {
                            nVar10.onDownloadProgressUpdated(str10, intExtra2);
                            return;
                        }
                        return;
                    }
                    if (s.d) {
                        p pVar10 = p.this;
                        str = this.b;
                        pVar10.getClass();
                        m.a(ijiami_1011.s.s.s.d(new byte[]{41, 4, 16, 91, 86, 71, 37, 10, 69, 94, 91, 9, 5, 1, 32, 66, 92, 82, 5, 6, 83, 67, 67, 52, 1, 6, 7, 89, 69, 86, 19}, "deb033"), ijiami_1011.s.s.s.d(new byte[]{11, 11, 113, 88, 12, 1, 4, 9, 118, 95, SignedBytes.MAX_POWER_OF_TWO, 8, 8, 10, 83, 93}, "de29bb"));
                        nVar = pVar10.f6827a;
                        if (nVar == null) {
                            return;
                        }
                    } else {
                        p pVar11 = p.this;
                        str2 = this.b;
                        pVar11.getClass();
                        m.a(ijiami_1011.s.s.s.d(new byte[]{126, 0, 71, 8, 82, 66, 37, 10, 69, 94, 91, 9, 82, 5, 119, 17, 88, 87, 5, 6, 83, 67, 67, 52, 86, 2, 80, 10, 65, 83, 19}, "3a5c76"), ijiami_1011.s.s.s.d(new byte[]{93, 11, 115, 91, 65, 91, 13, 10, 83, 84, 113, 7, 91, 9}, "2e7465"));
                        nVar2 = pVar11.f6827a;
                        if (nVar2 == null) {
                            return;
                        }
                    }
                }
                nVar2.onDownloadFailed(str2, intExtra);
                return;
            }
            p pVar12 = p.this;
            str = this.b;
            pVar12.getClass();
            m.a(ijiami_1011.s.s.s.d(new byte[]{120, 88, 70, 91, 81, Ascii.ETB, 37, 10, 69, 94, 91, 9, 84, 93, 118, 66, 91, 2, 5, 6, 83, 67, 67, 52, 80, 90, 81, 89, 66, 6, 19}, "59404c"), ijiami_1011.s.s.s.d(new byte[]{92, 88, 115, 2, 12, 2, 4, 9, 118, 95, SignedBytes.MAX_POWER_OF_TWO, 8, 95, 89, 81, 7}, "360cba"));
            nVar = pVar12.f6827a;
            if (nVar == null) {
                return;
            }
            nVar.onCancelDownload(str);
        }
    }

    public p(String str) {
        this.b = str;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            return;
        }
        String action = intent.getAction();
        m.a(ijiami_1011.s.s.s.d(new byte[]{126, 7, 71, 9, 84, 77, 37, 10, 69, 94, 91, 9, 82, 2, 119, 16, 94, 88, 5, 6, 83, 67, 67, 52, 86, 5, 80, 11, 71, 92, 19}, "3f5b19"), ijiami_1011.s.s.s.d(new byte[]{88, 81, 71, 13, 92, 89, 92}, "923d37") + action);
        if (ijiami_1011.s.s.s.d(new byte[]{1, 13, 9, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 11, 0, 10, 95, 89, Ascii.EM, 11, 3, 16, 15, 93, 76, 76, 37, 42, 101, 126, 123, 41, 35, 38, 59, 113, 118, 49, 53, 36, 126, 124, 104, 52, 39, 49, 49, 116, 108}, "bbd88b").equals(action)) {
            String stringExtra = intent.getStringExtra(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 88, 2, 92, 83, 86, 4, 43, 83, 93, 82}, "d9a721"));
            m.a(ijiami_1011.s.s.s.d(new byte[]{121, 7, 19, 82, 80, Ascii.SYN, 37, 10, 69, 94, 91, 9, 85, 2, 35, 75, 90, 3, 5, 6, 83, 67, 67, 52, 81, 5, 4, 80, 67, 7, 19}, "4fa95b"), ijiami_1011.s.s.s.d(new byte[]{72, 83, 5, 95, 89, 95, 4, 43, 83, 93, 82, 91}, "82f488") + stringExtra + ijiami_1011.s.s.s.d(new byte[]{67, 79, 17, 11, 101, 84, 2, 14, 83, 87, 82, 40, 2, 14, 84, 70, 8, Ascii.NAK}, "cc1f55") + this.b);
            if (TextUtils.isEmpty(this.b) || TextUtils.equals(this.b, stringExtra)) {
                o8.h.execute(new a(intent, stringExtra));
            }
        }
    }
}
