package com.kwad.components.ad.reward.k.a;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.webview.tachikoma.d.e;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.core.webview.tachikoma.d.e {
    private static WeakReference<b> BL;
    private g BI;
    private long BK;

    public static b a(g gVar, e.b bVar) {
        b bVar2 = new b();
        bVar2.BI = gVar;
        bVar2.mAdResultData = bVar.iB();
        bVar2.BE = bVar.getTemplateId();
        bVar2.aub = bVar.lE();
        bVar2.auk = bVar.zy();
        Bundle bundle = new Bundle();
        bundle.putString("templateId", bVar.getTemplateId());
        bVar2.setArguments(bundle);
        return bVar2;
    }

    private static boolean kK() {
        WeakReference<b> weakReference = BL;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void q(long j) {
        this.BK = j;
        com.kwad.components.core.webview.tachikoma.d.b bVar = this.atX;
        if (bVar != null) {
            bVar.BK = j;
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.e
    public final com.kwad.components.core.webview.tachikoma.d.b kL() {
        return new a(this.BI);
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.e
    public final com.kwad.components.core.webview.tachikoma.d.c kM() {
        return new c();
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.e
    public final void kN() {
        super.kN();
        this.atX.BK = this.BK;
    }

    @Override // com.kwad.components.core.webview.tachikoma.d.e, android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.BI = null;
        BL = null;
    }

    @Nullable
    public static b a(b bVar, Activity activity, long j, com.kwad.components.core.webview.tachikoma.f.c cVar, e.a aVar) {
        if (activity == null || activity.isFinishing() || kK()) {
            return null;
        }
        bVar.akg = cVar;
        bVar.auc = aVar;
        bVar.show(activity.getFragmentManager(), "tkCloseDialog");
        if (j > 0) {
            bVar.q(j);
        }
        BL = new WeakReference<>(bVar);
        return bVar;
    }

    @Nullable
    public static b a(g gVar, Activity activity, long j, DialogInterface.OnDismissListener onDismissListener, com.kwad.components.core.webview.tachikoma.f.c cVar) {
        if (activity == null || activity.isFinishing() || kK()) {
            return null;
        }
        e.b bVar = new e.b();
        bVar.a(gVar.mAdResultData);
        bVar.bN(com.kwad.sdk.core.response.b.b.em(gVar.mAdTemplate));
        b a2 = a(gVar, bVar);
        a2.akg = cVar;
        a2.d(onDismissListener);
        a2.q(j);
        a2.show(activity.getFragmentManager(), "tkExtraReward");
        BL = new WeakReference<>(a2);
        return a2;
    }
}
