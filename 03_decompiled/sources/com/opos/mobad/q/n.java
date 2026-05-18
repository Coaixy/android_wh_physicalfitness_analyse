package com.opos.mobad.q;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n implements com.opos.mobad.ad.f.d {

    /* renamed from: a, reason: collision with root package name */
    private Context f8635a;
    private ViewGroup b;
    private String c;
    private String d;
    private boolean e = false;

    public n(Context context, String str, String str2) {
        this.f8635a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        b();
    }

    @Override // com.opos.mobad.ad.f.d
    public View a() {
        return this.b;
    }

    public static String a(Context context, String str) {
        String str2;
        String str3 = "";
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str)) {
                    str2 = com.opos.cmn.an.h.d.a.g(context, str);
                    try {
                        if (!com.opos.cmn.an.d.a.a(str2) && str2.length() > 0) {
                            int indexOf = str2.indexOf("(");
                            int indexOf2 = str2.indexOf(")");
                            com.opos.cmn.an.f.a.b("SplashBottomArea", "english first=" + indexOf + ",english last=" + indexOf2);
                            if (-1 == indexOf || -1 == indexOf2) {
                                indexOf = str2.indexOf("（");
                                indexOf2 = str2.indexOf("）");
                                com.opos.cmn.an.f.a.b("SplashBottomArea", "chinese first=" + indexOf + ",chinese last=" + indexOf2);
                            }
                            if (-1 != indexOf && -1 != indexOf2 && indexOf2 > indexOf) {
                                str2 = str2.substring(0, indexOf) + str2.substring(indexOf2 + 1, str2.length());
                            }
                            int indexOf3 = str2.indexOf("-");
                            com.opos.cmn.an.f.a.b("SplashBottomArea", "english - =" + indexOf3);
                            if (-1 == indexOf3) {
                                indexOf3 = str2.indexOf("—");
                                com.opos.cmn.an.f.a.b("SplashBottomArea", "chinese — =" + indexOf3);
                            }
                            if (-1 != indexOf3) {
                                str3 = str2.substring(0, indexOf3);
                            }
                        }
                        str3 = str2;
                    } catch (Exception e) {
                        e = e;
                        com.opos.cmn.an.f.a.a("SplashBottomArea", "", (Throwable) e);
                        com.opos.cmn.an.f.a.b("SplashBottomArea", "getAppDefaultTitle=" + str2);
                        return str2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                str2 = "";
            }
        }
        str2 = str3;
        com.opos.cmn.an.f.a.b("SplashBottomArea", "getAppDefaultTitle=" + str2);
        return str2;
    }

    private void b() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f8635a);
        this.b = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        RelativeLayout relativeLayout2 = new RelativeLayout(this.f8635a);
        a(relativeLayout2);
        a(relativeLayout2, this.c, this.d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(this.f8635a, 55.0f));
        layoutParams.addRule(13);
        this.b.addView(relativeLayout2, layoutParams);
        this.b.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.opos.mobad.q.n.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                n.this.e = false;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                n.this.e = true;
            }
        });
    }

    private void a(RelativeLayout relativeLayout) {
        final ImageView imageView = new ImageView(this.f8635a);
        imageView.setId(2);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.q.n.2
            @Override // java.lang.Runnable
            public void run() {
                final Drawable f;
                if (n.this.e || (f = com.opos.cmn.an.h.d.a.f(n.this.f8635a, n.this.f8635a.getPackageName())) == null) {
                    return;
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.opos.mobad.q.n.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (n.this.e) {
                            return;
                        }
                        imageView.setImageDrawable(f);
                    }
                });
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f8635a, 40.0f), com.opos.cmn.an.h.f.a.a(this.f8635a, 40.0f));
        layoutParams.addRule(15);
        relativeLayout.addView(imageView, layoutParams);
    }

    private void b(RelativeLayout relativeLayout, String str) {
        TextView textView = new TextView(this.f8635a);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(Color.parseColor("#aaaaaa"));
        textView.setTextSize(1, 13.0f);
        textView.setMaxEms(11);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, 3);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        relativeLayout.addView(textView, layoutParams);
    }

    private void a(RelativeLayout relativeLayout, String str) {
        TextView textView = new TextView(this.f8635a);
        textView.setText(str);
        textView.setId(3);
        textView.setGravity(17);
        textView.setTextColor(Color.parseColor("#010036"));
        textView.setTextSize(1, 22.0f);
        textView.setMaxEms(7);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        relativeLayout.addView(textView, layoutParams);
    }

    private void a(RelativeLayout relativeLayout, String str, String str2) {
        RelativeLayout relativeLayout2 = new RelativeLayout(this.f8635a);
        a(relativeLayout2, str);
        b(relativeLayout2, str2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(1, 2);
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(this.f8635a, 10.0f);
        relativeLayout.addView(relativeLayout2, layoutParams);
    }
}
