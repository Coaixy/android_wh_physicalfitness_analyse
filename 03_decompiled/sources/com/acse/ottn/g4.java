package com.acse.ottn;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.acse.ottn.activity.SeedWebViewActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g4 {

    /* renamed from: a, reason: collision with root package name */
    public static AlertDialog f1992a;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f1993a;
        public final /* synthetic */ Activity b;

        public a(e eVar, Activity activity) {
            this.f1993a = eVar;
            this.b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1993a.onOpen();
            g4.a(this.b, g4.f1992a);
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1994a;

        public b(Activity activity) {
            this.f1994a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g4.a(this.f1994a, g4.f1992a);
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1995a;

        public c(Activity activity) {
            this.f1995a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(this.f1995a, (Class<?>) SeedWebViewActivity.class);
            intent.putExtra("url", h0.a().c(this.f1995a));
            this.f1995a.startActivity(intent);
        }
    }

    public class d implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1996a;

        public d(Activity activity) {
            this.f1996a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(this.f1996a, (Class<?>) SeedWebViewActivity.class);
            intent.putExtra("url", h0.a().e(this.f1996a));
            this.f1996a.startActivity(intent);
        }
    }

    public interface e {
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

    public static AlertDialog a(Activity activity, e eVar) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.main_dialog, (ViewGroup) null);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.AlertDialogCustom);
        builder.setView(inflate);
        builder.setCancelable(true);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_but2);
        textView.setOnClickListener(new a(eVar, activity));
        ((TextView) inflate.findViewById(R.id.tv_button)).setOnClickListener(new b(activity));
        ((TextView) inflate.findViewById(R.id.title)).setText("请先同意" + l0.b);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_privacy);
        textView2.setOnClickListener(new c(activity));
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_service);
        textView3.setOnClickListener(new d(activity));
        h0.a().d(activity, textView3);
        h0.a().d(activity, textView2);
        h0.a().d(activity, textView);
        AlertDialog create = builder.create();
        f1992a = create;
        create.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        b(activity, f1992a);
        return f1992a;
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
