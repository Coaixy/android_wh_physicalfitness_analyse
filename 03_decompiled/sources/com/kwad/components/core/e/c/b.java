package com.kwad.components.core.e.c;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.c.a;
import com.kwad.components.core.proxy.g;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends g {

    @Nullable
    private static b PG;

    @NonNull
    private final C0704b PH;
    private com.kwad.components.core.e.c.a PK;
    private boolean PL;

    public static class a {

        @Nullable
        private DialogInterface.OnShowListener PN;

        @Nullable
        private DialogInterface.OnDismissListener PO;
        private AdTemplate adTemplate;
        private String url;

        public final a aD(AdTemplate adTemplate) {
            this.adTemplate = adTemplate;
            return this;
        }

        public final a am(String str) {
            this.url = str;
            return this;
        }

        public final C0704b pv() {
            if (com.kwad.components.core.a.oF.booleanValue() && (this.adTemplate == null || TextUtils.isEmpty(this.url))) {
                throw new IllegalArgumentException("param is error, please check it");
            }
            return new C0704b(this, (byte) 0);
        }

        public final a a(@Nullable DialogInterface.OnShowListener onShowListener) {
            this.PN = onShowListener;
            return this;
        }

        public final a c(@Nullable DialogInterface.OnDismissListener onDismissListener) {
            this.PO = onDismissListener;
            return this;
        }
    }

    /* renamed from: com.kwad.components.core.e.c.b$b, reason: collision with other inner class name */
    public static class C0704b {

        @Nullable
        protected DialogInterface.OnShowListener PN;

        @Nullable
        protected DialogInterface.OnDismissListener PO;
        protected final AdTemplate adTemplate;
        protected String url;

        public /* synthetic */ C0704b(a aVar, byte b) {
            this(aVar);
        }

        private C0704b(a aVar) {
            this.adTemplate = aVar.adTemplate;
            this.url = aVar.url;
            this.PN = aVar.PN;
            this.PO = aVar.PO;
        }
    }

    private b(Activity activity, @NonNull C0704b c0704b) {
        super(activity);
        this.PL = false;
        this.PH = c0704b;
        if (com.kwad.sdk.c.a.a.f(activity)) {
            getWindow().addFlags(1024);
        }
        setOnShowListener(c0704b.PN);
        setOnDismissListener(c0704b.PO);
    }

    public static boolean a(Context context, C0704b c0704b) {
        Activity activityFromContext;
        b bVar = PG;
        if ((bVar == null || !bVar.isShowing()) && context != null && (activityFromContext = m.getActivityFromContext(context)) != null && !activityFromContext.isFinishing()) {
            com.kwad.sdk.a.a.c.Hh().dismiss();
            try {
                b bVar2 = new b(activityFromContext, c0704b);
                PG = bVar2;
                bVar2.show();
                com.kwad.sdk.core.adlog.c.b(c0704b.adTemplate, 86, (JSONObject) null);
                return true;
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTrace(th);
            }
        }
        return false;
    }

    public static boolean ps() {
        b bVar = PG;
        if (bVar != null) {
            return bVar.isShowing();
        }
        return false;
    }

    public final void an(boolean z) {
        this.PL = z;
        dismiss();
    }

    @Override // com.kwad.components.core.proxy.g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        PG = null;
    }

    @Override // com.kwad.components.core.proxy.g
    public final ViewGroup dy() {
        com.kwad.components.core.e.c.a aVar = new com.kwad.components.core.e.c.a(this.mContext, this, this.PH);
        this.PK = aVar;
        return aVar;
    }

    @Override // com.kwad.components.core.proxy.g
    public final int getLayoutId() {
        return 0;
    }

    @Override // com.kwad.components.core.proxy.g
    public final void h(View view) {
        this.PK.setChangeListener(new a.InterfaceC0703a() { // from class: com.kwad.components.core.e.c.b.1
            @Override // com.kwad.components.core.e.c.a.InterfaceC0703a
            public final void pr() {
                b.this.dismiss();
            }
        });
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return super.isShowing();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        com.kwad.sdk.core.adlog.c.ct(this.PH.adTemplate);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PG = null;
    }

    @Override // com.kwad.components.core.proxy.g, android.app.Dialog
    public final void onStart() {
        super.onStart();
        b bVar = PG;
        if (bVar != null) {
            bVar.setTitle((CharSequence) null);
        }
    }

    @Override // com.kwad.components.core.proxy.g
    public final boolean pt() {
        return true;
    }

    public final boolean pu() {
        return this.PL;
    }

    @Override // android.app.Dialog
    public final void show() {
        Resources resources;
        int identifier;
        try {
            super.show();
            try {
                if (((getContext() == null || (resources = getContext().getResources()) == null || (identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android")) <= 0) ? 0 : getContext().getResources().getDimensionPixelSize(identifier)) > 0) {
                    getWindow().getDecorView().setSystemUiVisibility(5382);
                }
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
    }
}
