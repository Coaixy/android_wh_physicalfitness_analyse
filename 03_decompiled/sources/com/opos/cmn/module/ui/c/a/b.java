package com.opos.cmn.module.ui.c.a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.opos.cmn.module.ui.c.d.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends a {
    private ImageView f;
    private TextView g;
    private com.opos.cmn.module.ui.a.a h;

    public b(Context context, c cVar) {
        super(context, cVar);
    }

    private void c() {
        ImageView imageView = new ImageView(this.f7543a);
        this.f = imageView;
        imageView.setId(1);
        this.f.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f7543a, 43.0f), com.opos.cmn.an.h.f.a.a(this.f7543a, 43.0f));
        layoutParams.addRule(15);
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(this.f7543a, 12.0f);
        this.c.addView(this.f, layoutParams);
    }

    private String d(String str) {
        String g = com.opos.cmn.an.h.d.a.g(this.f7543a, str);
        try {
            if (!com.opos.cmn.an.d.a.a(g) && g.length() > 0) {
                int indexOf = g.indexOf("(");
                int indexOf2 = g.indexOf(")");
                com.opos.cmn.an.f.a.b("ReminderToast", "english first=" + indexOf + ",english last=" + indexOf2);
                if (-1 == indexOf || -1 == indexOf2) {
                    indexOf = g.indexOf("（");
                    indexOf2 = g.indexOf("）");
                    com.opos.cmn.an.f.a.b("ReminderToast", "chinese first=" + indexOf + ",chinese last=" + indexOf2);
                }
                if (-1 != indexOf && -1 != indexOf2 && indexOf2 > indexOf) {
                    g = g.substring(0, indexOf) + g.substring(indexOf2 + 1, g.length());
                }
                int indexOf3 = g.indexOf("-");
                com.opos.cmn.an.f.a.b("ReminderToast", "english - =" + indexOf3);
                if (-1 == indexOf3) {
                    indexOf3 = g.indexOf("—");
                    com.opos.cmn.an.f.a.b("ReminderToast", "chinese — =" + indexOf3);
                }
                if (-1 != indexOf3) {
                    g = g.substring(0, indexOf3);
                }
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("ReminderToast", "", (Throwable) e);
        }
        com.opos.cmn.an.f.a.b("ReminderToast", "getAppDefaultTitle=" + g);
        return g;
    }

    private void e() {
        com.opos.cmn.module.ui.a.a aVar = new com.opos.cmn.module.ui.a.a(this.f7543a, "opos_module_biz_ui_cmn_reminder_toast_click_bn_normal_img.png", "opos_module_biz_ui_cmn_reminder_toast_click_bn_pressed_img.png");
        this.h = aVar;
        aVar.setText("立即打开");
        this.h.setId(2);
        this.h.setTextColor(-1);
        this.h.setTextSize(1, 10.0f);
        this.h.setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f7543a, 66.0f), com.opos.cmn.an.h.f.a.a(this.f7543a, 22.0f));
        layoutParams.addRule(15);
        layoutParams.addRule(11);
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(this.f7543a, 12.0f);
        this.c.addView(this.h, layoutParams);
    }

    @Override // com.opos.cmn.module.ui.c.a.a
    public void a(String str, boolean z, Object... objArr) {
        com.opos.cmn.module.ui.a.a aVar;
        try {
            if (com.opos.cmn.an.d.a.a(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("setCustomViewData pkgName=");
            sb.append(str);
            sb.append(",gbClick=");
            sb.append(z);
            sb.append(",objects=");
            sb.append(objArr != null ? objArr : com.igexin.push.core.b.m);
            com.opos.cmn.an.f.a.b("ReminderToast", sb.toString());
            b(str);
            c(str);
            a(str);
            if (z) {
                a(this.c, str);
                aVar = this.h;
            } else {
                a(this.c);
                aVar = this.h;
            }
            a(aVar, str);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("ReminderToast", "", (Throwable) e);
        }
    }

    @Override // com.opos.cmn.module.ui.c.a.a
    public void b() {
        c();
        e();
        d();
    }

    private void b(String str) {
        Drawable f = com.opos.cmn.an.h.d.a.f(this.f7543a, str);
        if (f != null) {
            this.f.setImageDrawable(f);
        }
    }

    private void c(String str) {
        this.g.setText("您下载的【" + d(str) + "】已经安装完成，是否立即打开？");
    }

    private void d() {
        TextView textView = new TextView(this.f7543a);
        this.g = textView;
        textView.setTextColor(Color.parseColor("#2f2f2f"));
        this.g.setTextSize(1, 12.0f);
        this.g.setMaxLines(2);
        this.g.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(1, 1);
        layoutParams.addRule(0, 2);
        layoutParams.addRule(15);
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(this.f7543a, 19.0f);
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(this.f7543a, 19.0f);
        this.c.addView(this.g, layoutParams);
    }
}
