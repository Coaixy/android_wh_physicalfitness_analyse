package com.kwad.sdk.a.a;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.kwad.sdk.a.a.b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.utils.y;
import com.kwad.sdk.wrapper.m;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private e aGq;
    private final Map<String, Integer> aGr;
    private final Map<String, Integer> aGs;
    private final Stack<AdTemplate> aGt;
    private volatile boolean aGu;
    public volatile boolean aGv;
    public volatile boolean aGw;

    public static final class a {
        static final c aGB = new c(0);
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    public static c Hh() {
        return a.aGB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hl() {
        if (!this.aGv && com.kwad.sdk.a.a.a.b.dQ() <= 0) {
            by.runOnUiThread(new Runnable() { // from class: com.kwad.sdk.a.a.c.6
                @Override // java.lang.Runnable
                @SuppressLint({"WrongConstant"})
                public final void run() {
                    try {
                        AdTemplate Hf = b.He().Hf();
                        if (Hf == null || com.kwad.sdk.core.config.e.JB() == 0) {
                            return;
                        }
                        c.this.aGv = true;
                        com.kwad.sdk.core.c.b.LQ();
                        com.kwad.sdk.a.a.a.b.J(com.kwad.sdk.core.c.b.getCurrentActivity());
                        c.this.bv(Hf);
                    } catch (Throwable th) {
                        com.kwad.components.core.d.a.reportSdkCaughtException(th);
                    }
                }
            });
        }
    }

    public static /* synthetic */ e a(c cVar, e eVar) {
        cVar.aGq = null;
        return null;
    }

    private static boolean bq(AdTemplate adTemplate) {
        String J;
        if (adTemplate == null) {
            return false;
        }
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (au.ax(ServiceProvider.getContext(), com.kwad.sdk.core.response.b.a.aC(eM)) || (J = com.kwad.sdk.core.download.a.J(eM)) == null || TextUtils.isEmpty(J)) {
            return false;
        }
        return new File(J).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bv(final AdTemplate adTemplate) {
        a(adTemplate, (DialogInterface.OnDismissListener) null, new DialogInterface.OnClickListener() { // from class: com.kwad.sdk.a.a.c.7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                try {
                    if (i == -1) {
                        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                        bVar.dU(29);
                        bVar.eb(23);
                        com.kwad.sdk.core.adlog.c.e(adTemplate, null, bVar);
                        com.kwad.sdk.a.a.a.Hb();
                    } else {
                        if (i != -2) {
                            return;
                        }
                        c cVar = c.this;
                        c.j(adTemplate, 1);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        by.runOnUiThreadDelay(new bi() { // from class: com.kwad.sdk.a.a.c.8
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (com.kwad.sdk.a.a.a.Hb()) {
                    c cVar = c.this;
                    c.j(adTemplate, 2);
                }
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final AdTemplate adTemplate, final boolean z) {
        by.runOnUiThread(new bi() { // from class: com.kwad.sdk.a.a.c.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                int JA = com.kwad.sdk.core.config.e.JA();
                boolean z2 = z;
                if (z2 && JA == 2) {
                    c.this.a(adTemplate, (DialogInterface.OnDismissListener) null, new DialogInterface.OnClickListener() { // from class: com.kwad.sdk.a.a.c.3.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            if (i == -1) {
                                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                                bVar.dU(29);
                                bVar.eb(23);
                                com.kwad.sdk.core.adlog.c.e(adTemplate, null, bVar);
                                com.kwad.sdk.a.a.a.Hb();
                                return;
                            }
                            if (i == -2) {
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                c cVar = c.this;
                                c.j(adTemplate, 1);
                            }
                        }
                    });
                } else {
                    c.this.a(adTemplate, z2, JA, false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.adlog.c.e(adTemplate, null, new com.kwad.sdk.core.adlog.c.b().dU(69).eb(23).ef(i));
    }

    @Nullable
    public final AdTemplate Hi() {
        AdTemplate adTemplate = null;
        while (!this.aGt.isEmpty()) {
            AdTemplate pop = this.aGt.pop();
            if (bq(pop)) {
                adTemplate = pop;
            }
        }
        if (adTemplate != null) {
            this.aGt.add(0, adTemplate);
        }
        return adTemplate;
    }

    @SuppressLint({"WrongConstant"})
    public final void Hj() {
        b.He().a(new b.a() { // from class: com.kwad.sdk.a.a.c.4
            @Override // com.kwad.sdk.a.a.b.a
            public final void Hg() {
                com.kwad.sdk.core.d.c.d("InstallTipsManager", "showInitDelayDialog failed");
            }

            @Override // com.kwad.sdk.a.a.b.a
            public final void hF() {
                by.runOnUiThreadDelay(new bi() { // from class: com.kwad.sdk.a.a.c.4.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        if (c.this.aGu) {
                            c.this.aGw = true;
                        } else {
                            c.this.Hl();
                        }
                    }
                }, com.kwad.sdk.core.config.e.JC());
            }
        });
    }

    public final void Hk() {
        bB(false);
        if (this.aGv || !this.aGw) {
            return;
        }
        by.runOnUiThreadDelay(new bi() { // from class: com.kwad.sdk.a.a.c.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                c.this.Hl();
            }
        }, 5000L);
    }

    public final void Hm() {
        this.aGq = null;
    }

    public final void bB(boolean z) {
        this.aGu = z;
    }

    public final void br(AdTemplate adTemplate) {
        if (bq(adTemplate)) {
            this.aGt.add(adTemplate);
        }
    }

    public final void bs(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        this.aGt.remove(adTemplate);
    }

    public final void bt(final AdTemplate adTemplate) {
        int i;
        int Jz = com.kwad.sdk.core.config.e.Jz();
        if (adTemplate == null || Jz <= 0) {
            return;
        }
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (adTemplate.mAdScene.getAdStyle() == 0) {
            return;
        }
        String valueOf = String.valueOf(com.kwad.sdk.core.response.b.e.eW(adTemplate));
        if (this.aGr.containsKey(valueOf)) {
            Integer num = this.aGr.get(valueOf);
            i = num.intValue();
            this.aGr.put(valueOf, num);
        } else {
            i = 0;
        }
        if (i > 0) {
            return;
        }
        i.schedule(new bi() { // from class: com.kwad.sdk.a.a.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                int i2 = eM.status;
                if (i2 == 12 || i2 == 10 || !y.hF(com.kwad.sdk.core.download.a.J(com.kwad.sdk.core.response.b.e.eM(adTemplate)))) {
                    return;
                }
                c.this.f(adTemplate, true);
            }
        }, Jz, TimeUnit.SECONDS);
    }

    public final void bu(final AdTemplate adTemplate) {
        int i;
        int JM = com.kwad.sdk.core.config.e.JM();
        if (JM < 0) {
            return;
        }
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        String valueOf = String.valueOf(eM.adBaseInfo.creativeId);
        if (this.aGs.containsKey(valueOf)) {
            Integer num = this.aGs.get(valueOf);
            i = num.intValue();
            this.aGs.put(valueOf, num);
        } else {
            i = 0;
        }
        if (i > 0) {
            return;
        }
        i.schedule(new Runnable() { // from class: com.kwad.sdk.a.a.c.2
            @Override // java.lang.Runnable
            public final void run() {
                if (au.ay(ServiceProvider.getContext(), com.kwad.sdk.core.response.b.a.aC(eM)) == 1) {
                    return;
                }
                c.this.f(adTemplate, false);
            }
        }, JM, TimeUnit.SECONDS);
    }

    public final void dismiss() {
        com.kwad.sdk.a.a.a.Hb();
        e eVar = this.aGq;
        if (eVar != null) {
            eVar.dismiss();
            this.aGq = null;
        }
    }

    private c() {
        this.aGr = new HashMap();
        this.aGs = new HashMap();
        this.aGt = new Stack<>();
        this.aGu = false;
        this.aGv = false;
        this.aGw = false;
    }

    @UiThread
    private void b(final AdTemplate adTemplate, boolean z, boolean z2, boolean z3) {
        Context context;
        Context wrapContextIfNeed;
        com.kwad.sdk.core.c.b.LQ();
        Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
        if (currentActivity == null || (context = ((f) ServiceProvider.get(f.class)).getContext()) == null || (wrapContextIfNeed = m.wrapContextIfNeed(context)) == null) {
            return;
        }
        e eVar = new e(wrapContextIfNeed, adTemplate, z, z2, z3);
        View findViewById = currentActivity.getWindow().getDecorView().findViewById(R.id.content);
        if (findViewById instanceof FrameLayout) {
            eVar.b((FrameLayout) findViewById);
            this.aGq = eVar;
            a(adTemplate, z, z3);
        }
        if (z3) {
            com.kwad.sdk.core.c.b.LQ();
            com.kwad.sdk.a.a.a.b.J(com.kwad.sdk.core.c.b.getCurrentActivity());
            by.runOnUiThreadDelay(new bi() { // from class: com.kwad.sdk.a.a.c.9
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (c.this.aGq != null) {
                        c.this.aGq.dismiss();
                        c.a(c.this, (e) null);
                        c cVar = c.this;
                        c.j(adTemplate, 2);
                    }
                }
            }, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void a(AdTemplate adTemplate, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        if (com.kwad.sdk.a.a.a.ps()) {
            return;
        }
        com.kwad.sdk.core.c.b.LQ();
        Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
        if (currentActivity != null && com.kwad.sdk.a.a.a.a(currentActivity, adTemplate, onDismissListener, onClickListener)) {
            a(adTemplate, true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        if (r4 == 1) goto L12;
     */
    @androidx.annotation.MainThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.kwad.sdk.core.response.model.AdTemplate r2, boolean r3, int r4, boolean r5) {
        /*
            r1 = this;
            com.kwad.sdk.a.a.e r0 = r1.aGq
            if (r0 != 0) goto L15
            boolean r0 = com.kwad.components.core.e.c.b.ps()
            if (r0 == 0) goto Lb
            goto L15
        Lb:
            if (r3 == 0) goto L11
            r0 = 1
            if (r4 != r0) goto L11
            goto L12
        L11:
            r0 = 0
        L12:
            r1.b(r2, r3, r0, r5)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.sdk.a.a.c.a(com.kwad.sdk.core.response.model.AdTemplate, boolean, int, boolean):void");
    }

    private void a(AdTemplate adTemplate, boolean z, boolean z2) {
        String valueOf = String.valueOf(com.kwad.sdk.core.response.b.e.eW(adTemplate));
        if (z) {
            b(this.aGr, valueOf);
            com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
            if (z2) {
                bVar.eb(23);
                bVar.dU(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED);
            } else {
                bVar.dU(92);
            }
            com.kwad.sdk.core.adlog.c.d(adTemplate, (JSONObject) null, bVar);
            return;
        }
        com.kwad.sdk.core.adlog.c.c(adTemplate, 93, (JSONObject) null);
        b(this.aGs, valueOf);
    }

    private static void b(Map<String, Integer> map, String str) {
        if (map.containsKey(str)) {
            map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
        } else {
            map.put(str, 1);
        }
    }
}
