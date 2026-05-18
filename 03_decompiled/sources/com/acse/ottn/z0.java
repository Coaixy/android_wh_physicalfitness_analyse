package com.acse.ottn;

import android.app.Activity;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    public static AlertDialog f2282a;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f2283a;
        public final /* synthetic */ c b;

        public a(Activity activity, c cVar) {
            this.f2283a = activity;
            this.b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z0.a(this.f2283a, z0.f2282a);
            this.b.b();
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f2284a;
        public final /* synthetic */ c b;

        public b(Activity activity, c cVar) {
            this.f2284a = activity;
            this.b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z0.a(this.f2284a, z0.f2282a);
            this.b.a();
        }
    }

    public interface c {
        void a();

        void b();
    }

    public static void b(Activity activity, Dialog dialog) {
        try {
            if (activity.isFinishing() || dialog == null || dialog.isShowing()) {
                return;
            }
            dialog.setCanceledOnTouchOutside(false);
            dialog.show();
        } catch (Exception e) {
            h2.a("samop", "error =" + e.getMessage());
        }
    }

    public static AlertDialog a(Activity activity, String str, String str2, String str3, boolean z, c cVar) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_single_green_button_dialog, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_button2);
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_version_info);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_dissmiss);
        h0.a().a(activity, (RelativeLayout) inflate.findViewById(R.id.rl_bg));
        h0.a().a(activity, textView, textView3);
        if (str == null) {
            textView.setVisibility(8);
            imageView.setVisibility(8);
            textView3.setGravity(1);
        } else {
            textView.setText(str);
        }
        textView3.setText(str2);
        textView2.setText(str3);
        h0.a().b(activity, textView2);
        textView2.setOnClickListener(new a(activity, cVar));
        imageView.setOnClickListener(new b(activity, cVar));
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.AlertDialogCustom);
        builder.setView(inflate);
        builder.setCancelable(true);
        AlertDialog create = builder.create();
        f2282a = create;
        create.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        b(activity, f2282a);
        return f2282a;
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
