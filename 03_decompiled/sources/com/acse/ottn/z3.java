package com.acse.ottn;

import android.app.Activity;
import android.app.Dialog;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.acse.ottn.activity.AcseHelpManager;
import com.acse.ottn.n0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class z3 {

    /* renamed from: a, reason: collision with root package name */
    public static AlertDialog f2285a;
    public static TextView b;
    public static TextView c;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f2286a;
        public final /* synthetic */ AcseHelpManager.OnClickCallBack b;

        public a(Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
            this.f2286a = activity;
            this.b = onClickCallBack;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.a(this.f2286a, z3.f2285a);
            AcseHelpManager.startAccessibilityIntroduceActivityForResult(this.f2286a, 10010);
            this.b.onOpen();
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f2287a;
        public final /* synthetic */ AcseHelpManager.OnClickCallBack b;

        public b(Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
            this.f2287a = activity;
            this.b = onClickCallBack;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            z3.c.setText(((j / 1000) - 1) + "秒");
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            if (this.f2287a.isFinishing() || !z3.f2285a.isShowing()) {
                return;
            }
            z3.a(this.f2287a, z3.f2285a);
            this.b.onDismiss();
        }
    }

    public class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f2288a;
        public final /* synthetic */ AcseHelpManager.OnClickCallBack b;

        public c(Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
            this.f2288a = activity;
            this.b = onClickCallBack;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z3.a(this.f2288a, z3.f2285a);
            AcseHelpManager.startAccessibilityIntroduceActivityForResult(this.f2288a, 10010);
            this.b.onOpen();
        }
    }

    public static AlertDialog a(Activity activity, AcseHelpManager.OnClickCallBack onClickCallBack) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.save_monery_dialog, (ViewGroup) null);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.AlertDialogCustom);
        builder.setView(inflate);
        Spanned fromHtml = Html.fromHtml("<b><big><big><big><font color=#4D230A> 购物省钱神器</font></big></big></big></b><font color=#90713A>  体验机会</font>");
        TextView textView = (TextView) inflate.findViewById(R.id.tv_content);
        b = textView;
        textView.setText(fromHtml);
        ((TextView) inflate.findViewById(R.id.tv_content2)).setText("自动发现隐藏优惠券,淘宝、京东最高省80%!");
        c = (TextView) inflate.findViewById(R.id.iv_dismiss);
        inflate.findViewById(R.id.rl_content).setOnClickListener(new a(activity, onClickCallBack));
        n0.a().b(11000, 1000, new b(activity, onClickCallBack));
        inflate.findViewById(R.id.tv_open).setOnClickListener(new c(activity, onClickCallBack));
        AlertDialog create = builder.create();
        f2285a = create;
        create.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        b(activity, f2285a);
        return f2285a;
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
