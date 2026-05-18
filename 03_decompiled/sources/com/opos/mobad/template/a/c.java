package com.opos.mobad.template.a;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.idst.nui.FileUtil;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.opos.mobad.template.cmn.baseview.c {

    /* renamed from: a, reason: collision with root package name */
    private LinearLayout f8733a;
    private TextView b;
    private TextView c;
    private a.InterfaceC0977a d;
    private int e;
    private int f;
    private String g;

    public c(Context context) {
        super(context);
        this.g = "#66FFFFFF";
        a();
    }

    private String b(String str) {
        String str2;
        String str3;
        String[] split = str.split("\\.");
        StringBuilder sb = new StringBuilder("");
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= split.length) {
                break;
            }
            if (!split[i].isEmpty()) {
                int length = split[i].length() + i2;
                int i3 = 3;
                if (length > 3) {
                    if (i == 0) {
                        str2 = split[i];
                    } else {
                        str2 = split[i];
                        i3 = 3 - i2;
                    }
                    sb.append(str2.substring(0, i3));
                } else {
                    if (length == 3) {
                        str3 = i == 0 ? split[i] : split[i];
                    } else if (i != split.length - 1) {
                        sb.append(split[i]);
                        str3 = FileUtil.FILE_EXTENSION_SEPARATOR;
                    } else {
                        str3 = split[i];
                    }
                    sb.append(str3);
                    i2 = length;
                }
            }
            i++;
        }
        return sb.toString();
    }

    public c(Context context, int i) {
        this(context, i, i);
    }

    private String a(String str) {
        String str2;
        String substring;
        String str3;
        String[] split = str.split("\\.");
        StringBuilder sb = new StringBuilder("");
        int i = 0;
        for (int i2 = 0; i2 < split.length; i2++) {
            if (!split[i2].isEmpty()) {
                int length = split[i2].length() + i;
                int i3 = 3;
                if (length > 3) {
                    if (i2 == 0) {
                        str2 = split[i2];
                    } else {
                        str2 = split[i2];
                        i3 = 3 - i;
                    }
                    substring = str2.substring(0, i3);
                } else {
                    int length2 = split.length - 1;
                    if (length == 3) {
                        if (i2 == length2) {
                            str3 = split[i2];
                        } else {
                            substring = split[i2];
                        }
                    } else if (i2 != length2) {
                        sb.append(split[i2]);
                        str3 = FileUtil.FILE_EXTENSION_SEPARATOR;
                    } else {
                        str3 = split[i2];
                    }
                    sb.append(str3);
                    i = length;
                }
                sb.append(substring);
                sb.append("...");
                break;
            }
        }
        return sb.toString();
    }

    public void b(String str, String str2) {
        this.c.setMaxEms(3);
        this.c.setText(ExifInterface.GPS_MEASUREMENT_INTERRUPTED + b(str));
        this.b.setText(str2);
    }

    public c(Context context, int i, int i2) {
        super(context);
        this.g = "#66FFFFFF";
        this.e = i;
        this.f = i2;
        a();
    }

    private void a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f8733a = linearLayout;
        linearLayout.setOrientation(0);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 10.0f);
        int i = this.e;
        if (i == 0) {
            i = Color.parseColor(this.g);
        }
        textView.setTextColor(i);
        textView.setText(R.string.mobad_core_privacy);
        textView.setGravity(17);
        p pVar = new p() { // from class: com.opos.mobad.template.a.c.1
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                if (c.this.d != null) {
                    c.this.d.b(view, iArr);
                }
            }
        };
        textView.setOnTouchListener(pVar);
        textView.setOnClickListener(pVar);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams.gravity = 16;
        this.f8733a.addView(textView, layoutParams);
        TextView textView2 = new TextView(getContext());
        int i2 = this.f;
        if (i2 == 0) {
            i2 = Color.parseColor(this.g);
        }
        textView2.setBackgroundColor(i2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(getContext(), 0.66f), com.opos.cmn.an.h.f.a.a(getContext(), 8.0f));
        layoutParams2.gravity = 16;
        layoutParams2.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(textView2, layoutParams2);
        TextView textView3 = new TextView(getContext());
        textView3.setTextSize(1, 10.0f);
        int i3 = this.e;
        if (i3 == 0) {
            i3 = Color.parseColor(this.g);
        }
        textView3.setTextColor(i3);
        textView3.setGravity(17);
        textView3.setText(R.string.mobad_core_permissions);
        p pVar2 = new p() { // from class: com.opos.mobad.template.a.c.2
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                if (c.this.d != null) {
                    c.this.d.c(view, iArr);
                }
            }
        };
        textView3.setOnTouchListener(pVar2);
        textView3.setOnClickListener(pVar2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams3.gravity = 16;
        layoutParams3.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(textView3, layoutParams3);
        TextView textView4 = new TextView(getContext());
        int i4 = this.f;
        if (i4 == 0) {
            i4 = Color.parseColor(this.g);
        }
        textView4.setBackgroundColor(i4);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(getContext(), 0.66f), com.opos.cmn.an.h.f.a.a(getContext(), 8.0f));
        layoutParams4.gravity = 16;
        layoutParams4.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(textView4, layoutParams4);
        TextView textView5 = new TextView(getContext());
        textView5.setTextSize(1, 10.0f);
        int i5 = this.e;
        if (i5 == 0) {
            i5 = Color.parseColor(this.g);
        }
        textView5.setTextColor(i5);
        textView5.setText(R.string.mobad_core_introduce);
        textView5.setGravity(17);
        p pVar3 = new p() { // from class: com.opos.mobad.template.a.c.3
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                if (c.this.d != null) {
                    c.this.d.d(view, iArr);
                }
            }
        };
        textView5.setOnTouchListener(pVar3);
        textView5.setOnClickListener(pVar3);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams5.gravity = 16;
        layoutParams5.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(textView5, layoutParams5);
        TextView textView6 = new TextView(getContext());
        int i6 = this.f;
        if (i6 == 0) {
            i6 = Color.parseColor(this.g);
        }
        textView6.setBackgroundColor(i6);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(getContext(), 0.66f), com.opos.cmn.an.h.f.a.a(getContext(), 8.0f));
        layoutParams6.gravity = 16;
        layoutParams6.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(textView6, layoutParams6);
        TextView textView7 = new TextView(getContext());
        this.c = textView7;
        textView7.setId(View.generateViewId());
        TextView textView8 = this.c;
        int i7 = this.e;
        if (i7 == 0) {
            i7 = Color.parseColor(this.g);
        }
        textView8.setTextColor(i7);
        this.c.setTextSize(1, 10.0f);
        this.c.setSingleLine();
        TextView textView9 = this.c;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView9.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams7.gravity = 16;
        layoutParams7.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(this.c, layoutParams7);
        TextView textView10 = new TextView(getContext());
        int i8 = this.f;
        if (i8 == 0) {
            i8 = Color.parseColor(this.g);
        }
        textView10.setBackgroundColor(i8);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(getContext(), 0.66f), com.opos.cmn.an.h.f.a.a(getContext(), 8.0f));
        layoutParams8.gravity = 16;
        layoutParams8.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(textView10, layoutParams8);
        TextView textView11 = new TextView(getContext());
        this.b = textView11;
        int i9 = this.e;
        if (i9 == 0) {
            i9 = Color.parseColor(this.g);
        }
        textView11.setTextColor(i9);
        this.b.setTextSize(1, 10.0f);
        this.b.setSingleLine();
        this.b.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams9.gravity = 16;
        layoutParams9.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 4.67f);
        this.f8733a.addView(this.b, layoutParams9);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        layoutParams10.addRule(13);
        addView(this.f8733a, layoutParams10);
    }

    public c(Context context, String str) {
        super(context);
        this.g = str;
        a();
    }

    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.d = interfaceC0977a;
    }

    public void a(String str, String str2) {
        this.c.setText(ExifInterface.GPS_MEASUREMENT_INTERRUPTED + a(str));
        this.b.setText(str2);
    }
}
