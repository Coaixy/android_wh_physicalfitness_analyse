package com.kwad.components.core.proxy;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class g extends AlertDialog {
    protected ViewGroup Dz;
    public Activity mActivity;
    protected final Context mContext;

    public g(Activity activity) {
        super(activity);
        setOwnerActivity(activity);
        this.mActivity = activity;
        this.mContext = com.kwad.sdk.wrapper.m.wrapContextIfNeed(activity);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    @CallSuper
    public void dismiss() {
        Activity activity = this.mActivity;
        if (activity == null) {
            return;
        }
        try {
            com.kwad.sdk.wrapper.m.u(activity);
        } catch (Throwable unused) {
        }
        try {
            super.dismiss();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    public float dx() {
        return -1.0f;
    }

    public ViewGroup dy() {
        return null;
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        T t = (T) this.Dz.findViewById(i);
        return t != null ? t : (T) super.findViewById(i);
    }

    @LayoutRes
    public abstract int getLayoutId();

    public abstract void h(View view);

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (getLayoutId() != 0) {
                this.Dz = (ViewGroup) com.kwad.sdk.wrapper.m.inflate(this.mContext, getLayoutId(), null);
            } else {
                this.Dz = dy();
            }
            setContentView(this.Dz);
            setCanceledOnTouchOutside(pt());
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().clearFlags(131072);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            if (dx() != -1.0f) {
                attributes.dimAmount = dx();
            }
            getWindow().setAttributes(attributes);
            setCancelable(rg());
            h(this.Dz);
        } catch (Throwable th) {
            if (!com.kwad.sdk.l.Gq().Ft()) {
                throw th;
            }
            com.kwad.components.core.d.a.reportSdkCaughtException(th);
            dismiss();
        }
    }

    @Override // android.app.Dialog
    @CallSuper
    public void onStart() {
        super.onStart();
        setTitle((CharSequence) null);
    }

    public boolean pt() {
        return false;
    }

    public boolean rg() {
        return true;
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        this.Dz = (ViewGroup) com.kwad.sdk.wrapper.m.inflate(this.mContext, i, null);
    }
}
