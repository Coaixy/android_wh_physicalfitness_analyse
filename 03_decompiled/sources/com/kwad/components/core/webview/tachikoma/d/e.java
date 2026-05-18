package com.kwad.components.core.webview.tachikoma.d;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.j;
import com.kwad.components.core.webview.tachikoma.k;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.R;
import com.kwad.sdk.components.l;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e extends j {
    public String BE;
    private KSFrameLayout ahB;
    public com.kwad.components.core.webview.tachikoma.f.c akg;
    protected StyleTemplate aki;
    protected com.kwad.components.core.webview.tachikoma.d.b atX;
    protected l atZ;
    protected k aua;
    public boolean aub;
    public a auc;
    private com.kwad.components.core.webview.tachikoma.f.e auf;
    private d aui;
    protected List<DialogInterface.OnDismissListener> auj = new CopyOnWriteArrayList();
    public boolean auk = false;
    public AdResultData mAdResultData;
    private Presenter mPresenter;

    public interface a {
        boolean hj();
    }

    public static class b {
        private l atZ;
        private boolean aub;
        private boolean auk;
        private StyleTemplate aum;
        private k aun;
        private AdResultData mAdResultData;
        private String templateId;

        public final void a(AdResultData adResultData) {
            this.mAdResultData = adResultData;
        }

        public final void bN(String str) {
            this.templateId = str;
        }

        public final void bo(boolean z) {
            this.aub = false;
        }

        public final void bp(boolean z) {
            this.auk = true;
        }

        public final String getTemplateId() {
            return this.templateId;
        }

        public final AdResultData iB() {
            return this.mAdResultData;
        }

        public final boolean lE() {
            return this.aub;
        }

        public final boolean zy() {
            return this.auk;
        }

        public final void a(StyleTemplate styleTemplate) {
            this.aum = styleTemplate;
        }

        public final void c(l lVar) {
            this.atZ = lVar;
        }

        public final void a(k kVar) {
            this.aun = kVar;
        }
    }

    private void H(View view) {
        if (this.atX == null) {
            this.atX = kL();
        }
        kN();
        if (this.mPresenter == null) {
            Presenter bD = bD();
            this.mPresenter = bD;
            bD.O(view);
        }
        this.mPresenter.q(this.atX);
    }

    public static e b(b bVar) {
        e eVar = new e();
        eVar.mAdResultData = bVar.iB();
        eVar.BE = bVar.getTemplateId();
        eVar.aub = bVar.aub;
        eVar.auk = bVar.auk;
        eVar.aki = bVar.aum;
        eVar.atZ = bVar.atZ;
        eVar.aua = bVar.aun;
        Bundle bundle = new Bundle();
        bundle.putString("templateId", bVar.getTemplateId());
        eVar.setArguments(bundle);
        return eVar;
    }

    private Presenter bD() {
        Presenter presenter = new Presenter();
        this.mPresenter = presenter;
        if (this.atX.aua != null) {
            presenter.a(zx());
        } else {
            presenter.a(kM());
        }
        return this.mPresenter;
    }

    private static boolean f(Activity activity) {
        return activity != null && (activity.getWindow().getAttributes().flags & 1024) == 1024;
    }

    private d zx() {
        if (this.aui == null) {
            this.aui = new d();
        }
        return this.aui;
    }

    public final void d(DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null) {
            this.auj.add(onDismissListener);
        }
    }

    public final void e(DialogInterface.OnDismissListener onDismissListener) {
        this.auj.remove(onDismissListener);
    }

    public com.kwad.components.core.webview.tachikoma.d.b kL() {
        return new com.kwad.components.core.webview.tachikoma.d.b();
    }

    public c kM() {
        return new c();
    }

    public void kN() {
        this.atX.a(this.mAdResultData);
        this.atX.mActivity = getActivity();
        com.kwad.components.core.webview.tachikoma.d.b bVar = this.atX;
        bVar.arS = this;
        bVar.atY = this.ahB;
        bVar.BE = this.BE;
        bVar.aki = this.aki;
        bVar.aub = this.aub;
        bVar.atZ = this.atZ;
        bVar.aua = this.aua;
        bVar.auc = this.auc;
        bVar.akg = this.akg;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        Window window;
        Resources resources;
        int identifier;
        try {
            super.onActivityCreated(bundle);
        } catch (Throwable unused) {
        }
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.0f;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        int i = 0;
        getDialog().setCanceledOnTouchOutside(false);
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        window.setSoftInputMode(16);
        if (f(getDialog().getOwnerActivity())) {
            window.setFlags(1024, 1024);
        }
        try {
            if (this.atZ.isHideNavigationBar()) {
                if (getContext() != null && (resources = getContext().getResources()) != null && (identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android")) > 0) {
                    i = getContext().getResources().getDimensionPixelSize(identifier);
                }
                if (i > 0) {
                    getDialog().getWindow().getDecorView().setSystemUiVisibility(5382);
                }
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.core.webview.tachikoma.d.e.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                if (i2 != 4 || keyEvent.getAction() != 0) {
                    return false;
                }
                e eVar = e.this;
                if (eVar.auk) {
                    return true;
                }
                if (eVar.aui != null) {
                    return e.this.aui.onBackPressed();
                }
                return false;
            }
        });
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.BE = getArguments().getString("templateId");
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
            this.mPresenter = null;
        }
        com.kwad.components.core.webview.tachikoma.d.b bVar = this.atX;
        if (bVar != null) {
            bVar.release();
            this.atX = null;
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        try {
            super.onDestroyView();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e("TkDialogFragment", "destroy view failed:" + th);
        }
        KSFrameLayout kSFrameLayout = this.ahB;
        if (kSFrameLayout != null && (kSFrameLayout.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.ahB.getParent()).removeView(this.ahB);
            this.ahB = null;
        }
        com.kwad.components.core.webview.tachikoma.f.e eVar = this.auf;
        if (eVar != null) {
            eVar.hp();
        }
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        com.kwad.components.core.webview.tachikoma.f.c cVar = this.akg;
        if (cVar != null) {
            cVar.hp();
        }
        for (DialogInterface.OnDismissListener onDismissListener : this.auj) {
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialogInterface);
            }
        }
        l lVar = this.atZ;
        if (lVar != null) {
            lVar.callbackDialogDismiss();
        }
    }

    @Override // android.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        H(view);
        com.kwad.components.core.webview.tachikoma.f.c cVar = this.akg;
        if (cVar != null) {
            cVar.hh();
        }
        com.kwad.components.core.webview.tachikoma.f.e eVar = this.auf;
        if (eVar != null) {
            eVar.hh();
        }
    }

    public final void a(com.kwad.components.core.webview.tachikoma.f.e eVar) {
        this.auf = eVar;
    }

    @Override // com.kwad.components.core.proxy.j
    public final View a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        if (this.ahB == null) {
            this.ahB = (KSFrameLayout) layoutInflater.inflate(R.layout.ksad_video_tk_dialog_layout, viewGroup, false);
        }
        return this.ahB;
    }
}
