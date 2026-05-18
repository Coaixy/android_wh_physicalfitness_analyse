package com.kwad.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.sdk.R;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends c {
    private b bsp;
    private String bsq;
    private String bsr;
    private int bss;
    private String bst;
    private int bsu;

    public static class a {
        private b bsp;
        private String bsq;
        private String bsr;
        private int bss;
        private String bst;
        private int bsu;
        private Context mContext;

        public a(@NonNull Context context) {
            this.mContext = context;
        }

        public final e Xz() {
            return new e(this);
        }

        public final a a(b bVar) {
            this.bsp = bVar;
            return this;
        }

        public final a iA(String str) {
            this.bsr = str;
            return this;
        }

        public final a iB(String str) {
            this.bst = str;
            return this;
        }

        public final a iz(@NonNull String str) {
            this.bsq = str;
            return this;
        }
    }

    public interface b {
        void a(DialogInterface dialogInterface);

        void b(DialogInterface dialogInterface);

        void c(DialogInterface dialogInterface);
    }

    public e(a aVar) {
        super(aVar.mContext);
        a(aVar);
    }

    private View uT() {
        View inflate = LayoutInflater.from(m.wrapContextIfNeed(getContext())).inflate(R.layout.ksad_no_title_common_dialog_content_layout, (ViewGroup) null, false);
        inflate.findViewById(R.id.ksad_no_title_common_dialog_layout).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.widget.e.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (e.this.bsp != null) {
                    e.this.bsp.c(e.this);
                }
            }
        });
        TextView textView = (TextView) inflate.findViewById(R.id.ksad_no_title_common_positive_btn);
        if (!TextUtils.isEmpty(this.bsr)) {
            textView.setText(this.bsr);
        }
        textView.setTextColor(this.bss);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.widget.e.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (e.this.bsp != null) {
                    e.this.bsp.a(e.this);
                }
            }
        });
        TextView textView2 = (TextView) inflate.findViewById(R.id.ksad_no_title_common_negative_btn);
        if (!TextUtils.isEmpty(this.bst)) {
            textView2.setText(this.bst);
        }
        textView2.setTextColor(this.bsu);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.widget.e.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (e.this.bsp != null) {
                    e.this.bsp.b(e.this);
                }
            }
        });
        ((TextView) inflate.findViewById(R.id.ksad_no_title_common_content_text)).setText(this.bsq);
        return inflate;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            requestWindowFeature(1);
            setContentView(uT());
            setCanceledOnTouchOutside(true);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().setLayout(-1, -1);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void a(a aVar) {
        if (aVar.mContext instanceof Activity) {
            setOwnerActivity((Activity) aVar.mContext);
        }
        this.bsp = aVar.bsp;
        this.bsq = aVar.bsq;
        this.bsr = !TextUtils.isEmpty(aVar.bsr) ? aVar.bsr : aVar.mContext.getString(R.string.ksad_no_title_common_dialog_positivebtn_title);
        this.bss = aVar.bss != 0 ? aVar.bss : aVar.mContext.getResources().getColor(R.color.ksad_no_title_common_dialog_positivebtn_color);
        this.bst = !TextUtils.isEmpty(aVar.bst) ? aVar.bst : aVar.mContext.getString(R.string.ksad_no_title_common_dialog_negativebtn_title);
        this.bsu = aVar.bsu != 0 ? aVar.bsu : aVar.mContext.getResources().getColor(R.color.ksad_no_title_common_dialog_negativebtn_color);
    }
}
