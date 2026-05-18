package com.kwad.sdk.a.a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.ErrorCode;
import com.kwad.components.core.proxy.g;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.au;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends g {

    @SuppressLint({"StaticFieldLeak"})
    private static a aGf;

    @Nullable
    private final DialogInterface.OnDismissListener aGg;
    private final AdTemplate mAdTemplate;

    @Nullable
    private final DialogInterface.OnClickListener mOnClickListener;

    private a(@NonNull Activity activity, @NonNull AdTemplate adTemplate, @Nullable DialogInterface.OnDismissListener onDismissListener, @Nullable DialogInterface.OnClickListener onClickListener) {
        super(activity);
        this.mAdTemplate = adTemplate;
        this.aGg = onDismissListener;
        this.mOnClickListener = onClickListener;
    }

    public static boolean Hb() {
        a aVar = aGf;
        if (aVar == null || !aVar.isShowing()) {
            return false;
        }
        aGf.dismiss();
        return true;
    }

    public static boolean ps() {
        a aVar = aGf;
        return aVar != null && aVar.isShowing();
    }

    @Override // com.kwad.components.core.proxy.g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
            DialogInterface.OnDismissListener onDismissListener = this.aGg;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            aGf = null;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.g
    public final int getLayoutId() {
        return R.layout.ksad_install_dialog;
    }

    @Override // com.kwad.components.core.proxy.g
    public final void h(View view) {
        TextView textView = (TextView) view.findViewById(R.id.ksad_install_tips_content);
        TextView textView2 = (TextView) view.findViewById(R.id.ksad_install_cancel);
        TextView textView3 = (TextView) view.findViewById(R.id.ksad_install_tv);
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        String H = d.H(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate));
        if (H.equals("")) {
            H = this.mContext.getString(R.string.ksad_install_tips, com.kwad.sdk.core.response.b.a.az(eM));
        }
        textView.setText(H);
        textView3.setText(d.Hn());
        textView2.setText(d.Ho());
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.a.a.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.this.dismiss();
                if (a.this.mOnClickListener != null) {
                    a.this.mOnClickListener.onClick(a.this, -2);
                }
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.a.a.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (a.this.mOnClickListener != null) {
                    a.this.mOnClickListener.onClick(a.this, -1);
                }
                au.a(com.kwad.sdk.core.download.a.J(eM), new au.a() { // from class: com.kwad.sdk.a.a.a.2.1
                    @Override // com.kwad.sdk.utils.au.a
                    public final void d(Throwable th) {
                        com.kwad.sdk.commercial.a.a.j(a.this.mAdTemplate, ErrorCode.d.hnadse, Log.getStackTraceString(th));
                    }

                    @Override // com.kwad.sdk.utils.au.a
                    public final void qp() {
                        com.kwad.sdk.core.adlog.c.k(a.this.mAdTemplate, 1);
                        com.kwad.sdk.commercial.a.a.bC(a.this.mAdTemplate);
                    }
                });
            }
        });
    }

    public static boolean a(Activity activity, AdTemplate adTemplate, @Nullable DialogInterface.OnDismissListener onDismissListener, @Nullable DialogInterface.OnClickListener onClickListener) {
        if (activity != null && !activity.isFinishing() && adTemplate != null) {
            a aVar = aGf;
            if (aVar != null && aVar.isShowing()) {
                aGf.dismiss();
            }
            try {
                a aVar2 = new a(activity, adTemplate, onDismissListener, onClickListener);
                aVar2.show();
                aGf = aVar2;
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean a(Activity activity, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        AdTemplate Hi;
        if (activity == null || activity.isFinishing() || (Hi = c.Hh().Hi()) == null) {
            return false;
        }
        return a(activity, Hi, onDismissListener, onClickListener);
    }
}
