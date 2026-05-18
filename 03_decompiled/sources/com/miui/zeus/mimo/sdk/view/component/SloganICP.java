package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o6;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SloganICP extends RelativeLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public TextView f6968a;
    public ImageView b;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6969a;

        public a(z7 z7Var) {
            this.f6969a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6969a;
            if (z7Var != null) {
                z7Var.onClick(view, SloganICP.this.getClickAreaType());
            }
        }
    }

    public SloganICP(Context context) {
        super(context);
        a();
    }

    public final void a() {
        Drawable drawable;
        setBackgroundColor(-1);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(linearLayout, layoutParams);
        this.b = new ImageView(getContext());
        int a2 = w8.a(getContext(), 37.5f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a2, a2);
        layoutParams2.gravity = 16;
        ImageView imageView = this.b;
        Context context = p8.f6839a;
        String str = null;
        try {
            drawable = context.getPackageManager().getApplicationIcon(context.getPackageName());
        } catch (PackageManager.NameNotFoundException e) {
            m.b(s.d(new byte[]{118, 15, 83, 16, 94, 94, 5, 48, 70, 89, 91, Ascii.NAK}, "7a7b17"), s.d(new byte[]{6, 92, Ascii.DC2, 117, 72, 68, 40, 6, 93, 94, 115, Ascii.DC4, 0, 78, 7, 86, 84, 81, 65, 0, 74, 83, 82, Ascii.SYN, Ascii.NAK, 80, 9, 90}, "a9f484"), e);
            drawable = null;
        }
        imageView.setBackground(drawable);
        this.b.setOutlineProvider(new o6(w8.a(getContext(), 5.4f)));
        this.b.setClipToOutline(true);
        linearLayout.addView(this.b, layoutParams2);
        this.f6968a = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = w8.a(getContext(), 8.7f);
        layoutParams3.gravity = 16;
        this.f6968a.setTextColor(-536870912);
        this.f6968a.setTextSize(1, 17.0f);
        TextView textView = this.f6968a;
        Context context2 = p8.f6839a;
        String packageName = context2.getPackageName();
        try {
            PackageManager packageManager = context2.getPackageManager();
            str = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0));
        } catch (Exception unused) {
        }
        textView.setText(str);
        linearLayout.addView(this.f6968a, layoutParams3);
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_SLOGAN;
    }

    public void setIClickAreaListener(z7 z7Var) {
        setOnClickListener(new a(z7Var));
    }

    public void setRpkIcon(String str) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            Glide.with(p8.f6839a).load(str).placeholder(getResources().getDrawable(a0.U3)).into(this.b);
        }
    }

    public void setRpkText(String str) {
        TextView textView = this.f6968a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public SloganICP(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public SloganICP(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
