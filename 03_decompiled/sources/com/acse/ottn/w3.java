package com.acse.ottn;

import android.app.Activity;
import android.app.Dialog;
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
public class w3 {

    /* renamed from: a, reason: collision with root package name */
    public static AlertDialog f2254a;
    public static ImageView b;
    public static TextView c;
    public static TextView d;
    public static ImageView e;
    public static ImageView f;
    public static RelativeLayout g;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2255a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ AcseHelpManager.OnClickCallBack c;

        public a(boolean z, Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
            this.f2255a = z;
            this.b = activity;
            this.c = onClickCallBack;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f2255a) {
                try {
                    w3.f2254a.dismiss();
                } catch (Exception unused) {
                }
                a5.a(this.b, this.c);
                return;
            }
            q2.b().a("not_now");
            AcseHelpManager.OnClickCallBack onClickCallBack = this.c;
            if (onClickCallBack != null) {
                onClickCallBack.onDismiss();
            }
            try {
                w3.f2254a.dismiss();
            } catch (Exception unused2) {
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnClickCallBack f2256a;
        public final /* synthetic */ Activity b;

        public b(AcseHelpManager.OnClickCallBack onClickCallBack, Activity activity) {
            this.f2256a = onClickCallBack;
            this.b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q2.b().a("not_now");
            AcseHelpManager.OnClickCallBack onClickCallBack = this.f2256a;
            if (onClickCallBack != null) {
                onClickCallBack.onClose();
            }
            w3.a(this.b, w3.f2254a);
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnClickCallBack f2257a;
        public final /* synthetic */ Activity b;

        public c(AcseHelpManager.OnClickCallBack onClickCallBack, Activity activity) {
            this.f2257a = onClickCallBack;
            this.b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AcseHelpManager.OnClickCallBack onClickCallBack = this.f2257a;
            if (onClickCallBack != null) {
                onClickCallBack.onOpen();
            }
            q2.b().a("click_now_start");
            w3.a(this.b, w3.f2254a);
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

    public static AlertDialog a(Activity activity, String str, String str2, String str3, String str4, AcseHelpManager.OnClickCallBack onClickCallBack) {
        return a(activity, str, str2, str3, str4, false, onClickCallBack);
    }

    public static AlertDialog a(Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
        return a(activity, null, null, null, null, false, onClickCallBack);
    }

    public static AlertDialog a(Activity activity, boolean z, AcseHelpManager.OnClickCallBack onClickCallBack) {
        return a(activity, null, null, null, null, z, onClickCallBack);
    }

    public static AlertDialog a(Activity activity, String str, String str2, String str3, String str4, boolean z, AcseHelpManager.OnClickCallBack onClickCallBack) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.seeding_running_dialog, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_version_info);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            textView.setText(activity.getString(R.string.invite_title));
        }
        b = (ImageView) inflate.findViewById(R.id.iv_dismiss);
        d = (TextView) inflate.findViewById(R.id.tv_but2);
        if (!TextUtils.isEmpty(str3)) {
            d.setText(str3);
        } else {
            d.setText(activity.getString(R.string.invite_commit));
        }
        q2.b().a("show_run_dialog");
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_icon);
        e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        c = (TextView) inflate.findViewById(R.id.tv_button);
        f = (ImageView) inflate.findViewById(R.id.iv_icon1);
        g = (RelativeLayout) inflate.findViewById(R.id.rl_bg);
        h0.a().a(activity, (RelativeLayout) inflate.findViewById(R.id.rl_b));
        if (!TextUtils.isEmpty(str4)) {
            c.setText(str4);
        } else {
            c.setText(activity.getString(R.string.invite_cancle));
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_content);
        if (!TextUtils.isEmpty(str2)) {
            textView2.setText(str2);
        } else if (!activity.getPackageName().equals(l0.s) && !activity.getPackageName().equals(l0.t)) {
            textView2.setText(activity.getString(R.string.invite_message));
        } else {
            textView2.setText("请先开启必要权限，以便于持续稳定，准确完整地记录您运动期间的数据！");
        }
        h0.a().c(activity, c);
        h0.a().b(activity, d);
        h0.a().a(activity, e, f);
        h0.a().a(activity, textView, textView2);
        h0.a().a(activity, (TextView) null, c);
        c.setOnClickListener(new a(z, activity, onClickCallBack));
        b.setOnClickListener(new b(onClickCallBack, activity));
        d.setOnClickListener(new c(onClickCallBack, activity));
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.AlertDialogCustom);
        builder.setView(inflate);
        builder.setCancelable(true);
        AlertDialog create = builder.create();
        f2254a = create;
        create.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        b(activity, f2254a);
        return f2254a;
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
