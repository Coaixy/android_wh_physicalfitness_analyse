package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b7 extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6641a;
    public Context b;

    public b7(@NonNull Activity activity, @NonNull Context context, int i) {
        super(activity, i);
        this.b = context;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        View inflate = LayoutInflater.from(this.b).inflate(a0.f0, (ViewGroup) null, false);
        setContentView(inflate);
        ImageView imageView = (ImageView) inflate.findViewById(a0.e0);
        TextView textView = (TextView) inflate.findViewById(a0.I2);
        if (this.f6641a) {
            imageView.setImageResource(a0.f5);
            i = a0.l;
        } else {
            imageView.setImageResource(a0.k4);
            i = a0.L;
        }
        textView.setText(i);
        getWindow().setDimAmount(0.0f);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }
}
