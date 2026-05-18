package com.acse.ottn;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.acse.ottn.activity.AcseHelpManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a5 {

    /* renamed from: a, reason: collision with root package name */
    public static AlertDialog f1804a;
    public static ImageView b;
    public static ImageView c;
    public static TextView d;
    public static TextView e;
    public static TextView f;
    public static TextView g;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnClickCallBack f1805a;
        public final /* synthetic */ Activity b;

        public a(AcseHelpManager.OnClickCallBack onClickCallBack, Activity activity) {
            this.f1805a = onClickCallBack;
            this.b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a5.e.getVisibility() == 0) {
                AcseHelpManager.OnClickCallBack onClickCallBack = this.f1805a;
                if (onClickCallBack != null) {
                    onClickCallBack.onDismiss();
                }
            } else {
                AcseHelpManager.OnClickCallBack onClickCallBack2 = this.f1805a;
                if (onClickCallBack2 != null) {
                    onClickCallBack2.onOpen();
                }
            }
            a5.a(this.b, a5.f1804a);
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnClickCallBack f1806a;
        public final /* synthetic */ Activity b;

        public b(AcseHelpManager.OnClickCallBack onClickCallBack, Activity activity) {
            this.f1806a = onClickCallBack;
            this.b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q2.b().a("warning_start_run");
            AcseHelpManager.OnClickCallBack onClickCallBack = this.f1806a;
            if (onClickCallBack != null) {
                onClickCallBack.onOpen();
            }
            a5.a(this.b, a5.f1804a);
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnClickCallBack f1807a;
        public final /* synthetic */ Activity b;

        public c(AcseHelpManager.OnClickCallBack onClickCallBack, Activity activity) {
            this.f1807a = onClickCallBack;
            this.b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AcseHelpManager.OnClickCallBack onClickCallBack = this.f1807a;
            if (onClickCallBack != null) {
                onClickCallBack.onClose();
            }
            a5.a(this.b, a5.f1804a);
        }
    }

    public static AlertDialog a(Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
        return b(activity, null, null, null, null, onClickCallBack);
    }

    public static AlertDialog b(Activity activity, String str, String str2, String str3, String str4, AcseHelpManager.OnClickCallBack onClickCallBack) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.warning_dialog, (ViewGroup) null);
        b = (ImageView) inflate.findViewById(R.id.iv_dismiss);
        d = (TextView) inflate.findViewById(R.id.tv_button);
        e = (TextView) inflate.findViewById(R.id.tv_but2);
        c = (ImageView) inflate.findViewById(R.id.iv_icon);
        f = (TextView) inflate.findViewById(R.id.tv_content);
        g = (TextView) inflate.findViewById(R.id.tv_version_info);
        e.setVisibility(0);
        d.setTextColor(Color.parseColor("#999999"));
        d.setBackground(null);
        h0.a().a(activity, (RelativeLayout) inflate.findViewById(R.id.rl_bg));
        h0.a().a(activity, g, f);
        h0.a().a(activity, (TextView) null, d);
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            g.setText(activity.getString(R.string.warning_dialog_title));
            if (activity.getPackageName().equals(l0.s) || activity.getPackageName().equals(l0.t)) {
                f.setText(activity.getString(R.string.sd_warning_message));
                d.setText("继续开启权限");
            } else {
                f.setText(activity.getString(R.string.warning_message));
                d.setText(activity.getString(R.string.warning_commit));
            }
            e.setText(activity.getString(R.string.warning_cancle));
        } else {
            e.setText(str3);
            d.setText(str4);
            f.setText(str2);
            g.setText(str);
        }
        h0.a().b(activity, e);
        h0.a().b(activity, c);
        d.setOnClickListener(new a(onClickCallBack, activity));
        e.setOnClickListener(new b(onClickCallBack, activity));
        b.setOnClickListener(new c(onClickCallBack, activity));
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.AlertDialogCustom);
        builder.setView(inflate);
        builder.setCancelable(true);
        AlertDialog create = builder.create();
        f1804a = create;
        create.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        b(activity, f1804a);
        return f1804a;
    }

    public static AlertDialog a(Activity activity, String str, String str2, String str3, String str4, AcseHelpManager.OnClickCallBack onClickCallBack) {
        return b(activity, str, str2, str3, str4, onClickCallBack);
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
}
