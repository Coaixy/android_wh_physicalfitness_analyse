package com.acse.ottn;

import android.app.Activity;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c {
    public static AlertDialog b;
    public static ImageView c;
    public static TextView d;
    public static TextView e;
    public static TextView f;

    /* renamed from: a, reason: collision with root package name */
    public d f1887a;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1888a;

        public a(Activity activity) {
            this.f1888a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.a(this.f1888a, c.b);
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1889a;
        public final /* synthetic */ d b;

        public b(Activity activity, d dVar) {
            this.f1889a = activity;
            this.b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.a(this.f1889a, c.b);
            d dVar = this.b;
            if (dVar != null) {
                dVar.onDismiss();
            }
        }
    }

    /* renamed from: com.acse.ottn.c$c, reason: collision with other inner class name */
    public class ViewOnClickListenerC0054c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1890a;
        public final /* synthetic */ d b;

        public ViewOnClickListenerC0054c(Activity activity, d dVar) {
            this.f1890a = activity;
            this.b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.a(this.f1890a, c.b);
            d dVar = this.b;
            if (dVar != null) {
                dVar.onOpen();
            }
        }
    }

    public interface d {
        void onDismiss();

        void onOpen();
    }

    public static void b(Activity activity, Dialog dialog) {
        try {
            if (activity.isFinishing() || dialog == null || dialog.isShowing()) {
                return;
            }
            dialog.setCanceledOnTouchOutside(false);
            dialog.show();
        } catch (Exception unused) {
        }
    }

    public static AlertDialog a(Activity activity, String str, d dVar) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.accessiblity_seeding_green_fragment_dialog, (ViewGroup) null);
        c = (ImageView) inflate.findViewById(R.id.iv_dissmiss);
        e = (TextView) inflate.findViewById(R.id.tv_button);
        f = (TextView) inflate.findViewById(R.id.tv_but2);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_version_info);
        d = textView;
        textView.setText(str + "😭");
        c.setOnClickListener(new a(activity));
        e.setOnClickListener(new b(activity, dVar));
        f.setOnClickListener(new ViewOnClickListenerC0054c(activity, dVar));
        h0.a().b(activity, f);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.AlertDialogCustom);
        builder.setView(inflate);
        builder.setCancelable(true);
        AlertDialog create = builder.create();
        b = create;
        create.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        b(activity, b);
        return b;
    }

    public static void a(Activity activity, Dialog dialog) {
        try {
            if (activity.isFinishing() || dialog == null || !dialog.isShowing()) {
                return;
            }
            dialog.dismiss();
        } catch (Exception unused) {
        }
    }
}
