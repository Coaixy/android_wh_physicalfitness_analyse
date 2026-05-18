package com.kwad.components.core.page.widget.a;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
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
import androidx.annotation.StyleRes;
import com.kwad.components.core.proxy.j;
import com.kwad.components.core.t.q;
import com.kwad.components.core.t.w;
import com.kwad.sdk.R;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b extends j implements DialogInterface.OnKeyListener {
    protected int afT;
    protected int afU;
    private boolean afV;

    @StyleRes
    private int afX;
    protected a afY;
    protected Fragment afZ;
    protected View mRootView;
    protected boolean afR = false;
    protected boolean afS = true;
    protected boolean afW = true;
    private boolean aga = true;
    private int agb = -1;
    private float agc = -1.0f;
    private final com.kwad.sdk.l.a.a mBackPressDelete = new com.kwad.sdk.l.a.a();
    private boolean agd = true;
    protected int age = R.style.ksad_Theme_Dialog_Translucent;

    public interface a {
        Fragment vi();
    }

    private void b(Dialog dialog) {
        int i;
        Window window = dialog == null ? null : dialog.getWindow();
        if (window != null) {
            int i2 = -2;
            if (vc()) {
                i = -2;
            } else {
                i = this.afU;
                if (i == 0) {
                    i = com.kwad.sdk.c.a.a.k(getActivity());
                }
            }
            if (!vd() && (i2 = this.afT) == 0) {
                i2 = -1;
            }
            window.setLayout(i2, i);
            window.setGravity(17);
            if (!this.afW) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setDimAmount(0.0f);
            }
            boolean vg = vg();
            int i3 = this.afX;
            if (i3 != 0) {
                window.setWindowAnimations(i3);
            } else if (vf()) {
                window.setWindowAnimations(ve());
            }
            window.setGravity((this.afV && vg) ? 21 : 81);
        }
    }

    private boolean vc() {
        return this.afS;
    }

    private boolean vd() {
        return this.afR;
    }

    private static int ve() {
        return R.style.ksad_Theme_Slide;
    }

    private boolean vf() {
        return this.aga;
    }

    private boolean vg() {
        Activity activity = getActivity();
        if (q.isInMultiWindowMode(activity)) {
            return q.e(activity);
        }
        Resources resources = ServiceProvider.getContext().getApplicationContext().getResources();
        return (resources == null || resources.getConfiguration() == null || resources.getConfiguration().orientation != 2) ? false : true;
    }

    private void vh() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, this.agb);
    }

    @Override // com.kwad.components.core.proxy.j
    public final View a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        a aVar = this.afY;
        if (aVar != null) {
            this.afZ = aVar.vi();
            try {
                getChildFragmentManager().beginTransaction().replace(R.id.ksad_half_container_content_fragment, this.afZ).commitAllowingStateLoss();
                getChildFragmentManager().executePendingTransactions();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        if (this.mRootView == null) {
            this.mRootView = layoutInflater.inflate(getLayoutId(), viewGroup, true);
        }
        return this.mRootView;
    }

    public final b br(@StyleRes int i) {
        this.afX = i;
        return this;
    }

    public final void bs(int i) {
        this.agb = i;
        vh();
    }

    public int getLayoutId() {
        return R.layout.ksad_half_container_dialog_fragment;
    }

    public final void j(float f) {
        this.agc = f;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        b(dialog);
        Window window = dialog != null ? dialog.getWindow() : null;
        super.onActivityCreated(bundle);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (this.agb < 0 && !Objects.equals(getTag(), "sensitive_words")) {
                this.agb = w.aQ(ServiceProvider.getContext().getApplicationContext()) ? -2 : -1;
            }
            window.setLayout(-1, this.agb);
            if (this.agc > -1.0f) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = this.agc;
                window.setAttributes(attributes);
            }
        }
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.core.page.widget.a.b.1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    ComponentCallbacks2 componentCallbacks2 = b.this.afZ;
                    if (!(componentCallbacks2 instanceof DialogInterface.OnKeyListener)) {
                        return false;
                    }
                    ((DialogInterface.OnKeyListener) componentCallbacks2).onKey(dialogInterface, i, keyEvent);
                    return false;
                }
            });
        }
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnKeyListener(this);
        onCreateDialog.setCanceledOnTouchOutside(this.agd);
        if (uV() != 0) {
            setStyle(1, uV());
        }
        return onCreateDialog;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4) {
            return this.mBackPressDelete.onBackPressed();
        }
        return false;
    }

    public final void setCanceledOnTouchOutside(boolean z) {
        this.agd = z;
        if (getDialog() != null) {
            getDialog().setCanceledOnTouchOutside(this.agd);
        }
    }

    public int uV() {
        return this.age;
    }

    public final void a(a aVar) {
        this.afY = aVar;
    }
}
