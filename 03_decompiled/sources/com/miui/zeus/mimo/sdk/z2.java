package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPSkipCountDownView;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPlayablePBottomView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class z2 extends f2 {
    public MimoAdInfo G;
    public AdMarkICP H;
    public RewardPlayablePBottomView I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final Runnable N;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z2 z2Var;
            Runnable runnable;
            long j;
            z2 z2Var2 = z2.this;
            long j2 = z2Var2.G.p1 * 1000;
            z2Var2.x = j2;
            long j3 = z2Var2.j;
            try {
                if (j3 <= j2) {
                    try {
                        z2.a(z2Var2, j3, j2);
                        z2Var = z2.this;
                        j = z2Var.j + 1000;
                        z2Var.j = j;
                    } catch (Exception e) {
                        m.b(ijiami_1011.s.s.s.d(new byte[]{48, 3, Ascii.SYN, 2, 70, 81, 49, 9, 83, 73, 86, 4, 14, 3, 49, 53, 93, 80, Ascii.SYN}, "bfac45"), ijiami_1011.s.s.s.d(new byte[]{102, Ascii.ETB, 87, 16, 76, 17, 17, 10, 65, 89, 67, 15, 88, 12, Ascii.DC2, 7, 77, 82, 4, Ascii.NAK, 70, 89, 88, 8}, "7b2b51"), e);
                        z2Var = z2.this;
                        if (z2Var.j > z2Var.x) {
                            return;
                        } else {
                            runnable = z2Var.N;
                        }
                    }
                    if (j <= z2Var.x) {
                        runnable = z2Var.N;
                        z2Var.postDelayed(runnable, 1000L);
                    }
                }
            } catch (Throwable th) {
                z2 z2Var3 = z2.this;
                if (z2Var3.j <= z2Var3.x) {
                    z2Var3.postDelayed(z2Var3.N, 1000L);
                }
                throw th;
            }
        }
    }

    public z2(@NonNull Context context) {
        super(context);
        this.J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = new a();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(int i) {
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public boolean c() {
        try {
            Class<?> cls = Class.forName(ijiami_1011.s.s.s.d(new byte[]{85, 86, 88, 74, 91, 8, Ascii.DC4, 12, Ascii.FS, 88, 78, 4, 68, 80, 81, 74, 81, 0, 12, 0, Ascii.FS, 85, 79, Ascii.DC2, 83, 87, 70, 13, 89, 15, 79, 49, SignedBytes.MAX_POWER_OF_TWO, 89, 86, 10, 102, 85, 84, Ascii.GS, 113, 0, 12, 0, 122, 85, 91, Ascii.SYN, 83, 75}, "695d6a"));
            Object invoke = cls.getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{86, 81, 66, 123, 93, 65, Ascii.NAK, 4, 92, 83, 82}, "146232"), null).invoke(null, null);
            Method declaredMethod = cls.getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{12, 70, 40, 19, 16, 93, 5}, "e5efd8"), null);
            declaredMethod.setAccessible(true);
            boolean booleanValue = ((Boolean) declaredMethod.invoke(invoke, null)).booleanValue();
            ImageView imageView = this.f6696a;
            if (imageView != null) {
                imageView.setSelected(booleanValue);
            }
            m.d(ijiami_1011.s.s.s.d(new byte[]{98, 1, Ascii.DC2, 3, 67, 82, 49, 9, 83, 73, 86, 4, 92, 1, 53, 52, 88, 83, Ascii.SYN}, "0deb16"), ijiami_1011.s.s.s.d(new byte[]{8, Ascii.DC2, Byte.MAX_VALUE, 69, Ascii.SYN, 80, 5, 95, Ascii.DC2}, "aa20b5") + booleanValue);
            return booleanValue;
        } catch (Exception e) {
            e.printStackTrace();
            m.b(ijiami_1011.s.s.s.d(new byte[]{102, 4, 65, 5, Ascii.DC4, 86, 49, 9, 83, 73, 86, 4, 88, 4, 102, 50, 15, 87, Ascii.SYN}, "4a6df2"), ijiami_1011.s.s.s.d(new byte[]{35, 74, Ascii.ETB, 12, 17, Ascii.DC2, 2, 13, 87, 83, 92, 15, 8, 95, 69, 14, Ascii.SYN, 70, 4, 69, 65, 68, 86, Ascii.DC2, 19, 75}, "f8ecc2"), e);
            return false;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public boolean d() {
        return false;
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void g() {
        a2 a2Var = this.e;
        if (a2Var != null) {
            a2Var.dismiss();
            this.e = null;
        }
        RewardPlayablePBottomView rewardPlayablePBottomView = this.I;
        if (rewardPlayablePBottomView != null) {
            rewardPlayablePBottomView.setDrawerViewExpanded(false);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View[] getDownloadViews() {
        RewardPlayablePBottomView rewardPlayablePBottomView = this.I;
        return new View[]{rewardPlayablePBottomView == null ? null : rewardPlayablePBottomView.getDownloadButton()};
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View getGuideTargetView() {
        return this.I;
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public int getLayoutId() {
        return a0.a3;
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void h() {
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.c();
        }
        k();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void i() {
        r3 r3Var;
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.a();
        }
        Runnable runnable = this.N;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        if (this.J || (r3Var = this.g) == null) {
            return;
        }
        r3Var.onVideoPause();
    }

    public final void k() {
        r3 r3Var;
        Runnable runnable = this.N;
        if (runnable != null) {
            removeCallbacks(runnable);
            post(this.N);
        }
        if (this.J || (r3Var = this.g) == null) {
            return;
        }
        r3Var.onVideoResume();
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        r3 r3Var;
        super.pause();
        Runnable runnable = this.N;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        if (this.J || (r3Var = this.g) == null) {
            return;
        }
        r3Var.onVideoPause();
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        super.resume();
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ab, code lost:
    
        if (com.miui.zeus.mimo.sdk.b.h(r1) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00da, code lost:
    
        r3.f.setText(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d8, code lost:
    
        if (com.miui.zeus.mimo.sdk.b.h(r1) != false) goto L25;
     */
    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAdInfo(android.app.Activity r19, com.miui.zeus.mimo.sdk.bean.MimoAdInfo r20, com.miui.zeus.mimo.sdk.r3 r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = 21
            r2 = 6
            r3 = 11
            super.setAdInfo(r19, r20, r21)
            r4 = r20
            r0.G = r4
            com.miui.zeus.mimo.sdk.ad.reward.view.RewardPSkipCountDownView r4 = r0.i
            r5 = 0
            r4.setVisibility(r5)
            com.miui.zeus.mimo.sdk.view.component.AdMarkICP r4 = r0.H
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r5 = r0.G
            android.widget.TextView r6 = r4.f6948a
            android.text.SpannableStringBuilder r7 = r5.a()
            r6.setText(r7)
            com.miui.zeus.mimo.sdk.view.component.AdMarkICP$a r6 = new com.miui.zeus.mimo.sdk.view.component.AdMarkICP$a
            r6.<init>(r5, r0)
            r4.setOnClickListener(r6)
            com.miui.zeus.mimo.sdk.ad.reward.view.RewardPlayablePBottomView r4 = r0.I
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r5 = r0.G
            r6 = r21
            r4.a(r5, r6, r0)
            java.lang.Runnable r4 = r0.N
            r0.post(r4)
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r4 = r0.G
            r5 = 0
            if (r4 == 0) goto L40
            java.lang.String r7 = r4.u
            r8 = r7
            goto L41
        L40:
            r8 = r5
        L41:
            if (r4 == 0) goto L4b
            long r9 = r4.d
            java.lang.String r4 = java.lang.String.valueOf(r9)
            r9 = r4
            goto L4c
        L4b:
            r9 = r5
        L4c:
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r4 = r0.G
            if (r4 == 0) goto L52
            com.miui.zeus.mimo.sdk.n3 r5 = r4.e0
        L52:
            r10 = r5
            long r14 = java.lang.System.currentTimeMillis()
            byte[] r4 = new byte[r3]
            r4 = {x00e8: FILL_ARRAY_DATA , data: [67, 13, 83, 74, 32, 1, 50, 17, 83, 66, 67} // fill-array
            java.lang.String r5 = "3a23ae"
            java.lang.String r11 = ijiami_1011.s.s.s.d(r4, r5)
            byte[] r3 = new byte[r3]
            r3 = {x00f2: FILL_ARRAY_DATA , data: [19, 10, 87, 72, 119, 7, 50, 17, 83, 66, 67} // fill-array
            java.lang.String r4 = "cf616c"
            java.lang.String r12 = ijiami_1011.s.s.s.d(r3, r4)
            r16 = 0
            r17 = 0
            r13 = 0
            com.miui.zeus.mimo.sdk.b.a(r8, r9, r10, r11, r12, r13, r14, r16, r17)
            android.content.Context r3 = r18.getContext()
            com.miui.zeus.mimo.sdk.bean.MimoAdInfo r4 = r0.G
            boolean r3 = com.miui.zeus.mimo.sdk.r6.a(r3, r4)
            if (r3 == 0) goto Lae
            com.miui.zeus.mimo.sdk.ad.reward.view.RewardPSkipCountDownView r3 = r0.i
            byte[] r2 = new byte[r2]
            r2 = {x00fc: FILL_ARRAY_DATA , data: [-40, -51, -94, -44, -68, -52} // fill-array
            java.lang.String r4 = "0b732e"
            java.lang.String r2 = ijiami_1011.s.s.s.d(r2, r4)
            byte[] r1 = new byte[r1]
            r1 = {x0104: FILL_ARRAY_DATA , data: [-123, -61, -12, -45, -71, -16, -121, -20, -95, -43, -117, -26, -121, -35, -39, -48, -96, -20, -124, -37, -91} // fill-array
            java.lang.String r4 = "bdf51f"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r4)
            r3.getClass()
            boolean r4 = com.miui.zeus.mimo.sdk.b.h(r2)
            if (r4 == 0) goto La7
            android.widget.TextView r4 = r3.e
            r4.setText(r2)
        La7:
            boolean r2 = com.miui.zeus.mimo.sdk.b.h(r1)
            if (r2 == 0) goto Ldf
            goto Lda
        Lae:
            com.miui.zeus.mimo.sdk.ad.reward.view.RewardPSkipCountDownView r3 = r0.i
            byte[] r2 = new byte[r2]
            r2 = {x0114: FILL_ARRAY_DATA , data: [-115, -54, -10, -34, -20, -98} // fill-array
            java.lang.String r4 = "eec9b7"
            java.lang.String r2 = ijiami_1011.s.s.s.d(r2, r4)
            byte[] r1 = new byte[r1]
            r1 = {x011c: FILL_ARRAY_DATA , data: [-127, -106, -9, -33, -69, -92, -124, -53, -69, -40, -108, -29, -125, -120, -38, -36, -94, -72, -124, -37, -91} // fill-array
            java.lang.String r4 = "f1e932"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r4)
            r3.getClass()
            boolean r4 = com.miui.zeus.mimo.sdk.b.h(r2)
            if (r4 == 0) goto Ld4
            android.widget.TextView r4 = r3.e
            r4.setText(r2)
        Ld4:
            boolean r2 = com.miui.zeus.mimo.sdk.b.h(r1)
            if (r2 == 0) goto Ldf
        Lda:
            android.widget.TextView r2 = r3.f
            r2.setText(r1)
        Ldf:
            boolean r1 = r21.isMuted()
            r0.setMute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.z2.setAdInfo(android.app.Activity, com.miui.zeus.mimo.sdk.bean.MimoAdInfo, com.miui.zeus.mimo.sdk.r3):void");
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void setMute(boolean z) {
        try {
            Class<?> cls = Class.forName(ijiami_1011.s.s.s.d(new byte[]{90, 91, 85, 26, 89, 95, Ascii.DC4, 12, Ascii.FS, 88, 78, 4, 75, 93, 92, 26, 83, 87, 12, 0, Ascii.FS, 85, 79, Ascii.DC2, 92, 90, 75, 93, 91, 88, 79, 49, SignedBytes.MAX_POWER_OF_TWO, 89, 86, 10, 105, 88, 89, 77, 115, 87, 12, 0, 122, 85, 91, Ascii.SYN, 92, 70}, "948446"));
            Object invoke = cls.getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{95, 1, 77, 40, 88, 69, Ascii.NAK, 4, 92, 83, 82}, "8d9a66"), null).invoke(null, null);
            Method declaredMethod = cls.getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{71, 83, 68, 120, 67, 69, 4}, "460561"), Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(invoke, Boolean.valueOf(z));
            ImageView imageView = this.f6696a;
            if (imageView != null) {
                imageView.setSelected(!z);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(View view) {
        super.a(view);
        this.H = (AdMarkICP) view.findViewById(a0.f2);
        this.I = (RewardPlayablePBottomView) view.findViewById(a0.H0);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public boolean a(int i, long j) {
        if (this.y || i == 4 || i == 3) {
            return true;
        }
        return i == 5 && !r6.a(getContext(), this.G);
    }

    public static void a(z2 z2Var, long j, long j2) {
        z2Var.j = j;
        if (j2 > 0) {
            double d = j / j2;
            if (!z2Var.K && d >= 0.25d) {
                z2Var.K = true;
                MimoAdInfo mimoAdInfo = z2Var.G;
                String str = mimoAdInfo != null ? mimoAdInfo.u : null;
                String valueOf = mimoAdInfo != null ? String.valueOf(mimoAdInfo.d) : null;
                MimoAdInfo mimoAdInfo2 = z2Var.G;
                b.a(str, valueOf, mimoAdInfo2 != null ? mimoAdInfo2.e0 : null, ijiami_1011.s.s.s.d(new byte[]{71, 89, 89, Ascii.US, 35, 0, 50, 17, 83, 66, 67, 84, 2}, "758fbd"), ijiami_1011.s.s.s.d(new byte[]{11, 83, Ascii.FS}, "9f96f1"), null, System.currentTimeMillis(), null, null);
            }
            if (!z2Var.L && d >= 0.5d) {
                z2Var.L = true;
                MimoAdInfo mimoAdInfo3 = z2Var.G;
                String str2 = mimoAdInfo3 != null ? mimoAdInfo3.u : null;
                String valueOf2 = mimoAdInfo3 != null ? String.valueOf(mimoAdInfo3.d) : null;
                MimoAdInfo mimoAdInfo4 = z2Var.G;
                b.a(str2, valueOf2, mimoAdInfo4 != null ? mimoAdInfo4.e0 : null, ijiami_1011.s.s.s.d(new byte[]{17, 13, 80, 75, 119, 0, 50, 17, 83, 66, 67, 83, 81}, "aa126d"), ijiami_1011.s.s.s.d(new byte[]{81, 7, Ascii.DC4}, "d714ba"), null, System.currentTimeMillis(), null, null);
            }
            if (!z2Var.M && d >= 0.75d) {
                z2Var.M = true;
                MimoAdInfo mimoAdInfo5 = z2Var.G;
                String str3 = mimoAdInfo5 != null ? mimoAdInfo5.u : null;
                String valueOf3 = mimoAdInfo5 != null ? String.valueOf(mimoAdInfo5.d) : null;
                MimoAdInfo mimoAdInfo6 = z2Var.G;
                b.a(str3, valueOf3, mimoAdInfo6 != null ? mimoAdInfo6.e0 : null, ijiami_1011.s.s.s.d(new byte[]{17, 90, 85, 72, 113, 1, 50, 17, 83, 66, 67, 81, 84}, "a6410e"), ijiami_1011.s.s.s.d(new byte[]{86, 86, 71}, "acbb78"), null, System.currentTimeMillis(), null, null);
            }
        }
        String valueOf4 = String.valueOf(Math.round(Math.round(Math.max(j2 - z2Var.j, 0L) / 1000.0d)));
        if (j >= j2) {
            z2Var.J = true;
            z2Var.b(1);
            z2Var.b();
            r3 r3Var = z2Var.g;
            if (r3Var != null) {
                r3Var.onVideoComplete();
            }
        }
        RewardPSkipCountDownView rewardPSkipCountDownView = z2Var.i;
        if (rewardPSkipCountDownView != null) {
            rewardPSkipCountDownView.d.setVisibility(0);
            rewardPSkipCountDownView.g.setVisibility(0);
            if (j <= j2) {
                z2Var.i.a(valueOf4);
            } else if (z2Var.y) {
                z2Var.i.a();
                z2Var.i.h = true;
            } else {
                z2Var.i.a(String.valueOf(0));
            }
            z2Var.i.setVisibility(0);
        }
    }
}
