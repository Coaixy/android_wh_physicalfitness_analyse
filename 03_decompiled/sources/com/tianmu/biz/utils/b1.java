package com.tianmu.biz.utils;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.tianmu.biz.activity.AppPermissionsActivity;
import com.tianmu.biz.activity.WebViewActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b1 {

    public class a extends ClickableSpan {

        /* renamed from: a, reason: collision with root package name */
        final e f10379a;
        final boolean b;

        public a(e eVar, boolean z) {
            this.f10379a = eVar;
            this.b = z;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            e eVar = this.f10379a;
            if (eVar != null) {
                eVar.a();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setUnderlineText(this.b);
        }
    }

    public class b implements e {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.j.a f10380a;
        final Context b;
        final boolean c;
        final e d;

        public b(com.tianmu.c.j.a aVar, Context context, boolean z, e eVar) {
            this.f10380a = aVar;
            this.b = context;
            this.c = z;
            this.d = eVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            e eVar;
            try {
                if (!TextUtils.isEmpty(this.f10380a.k())) {
                    WebViewActivity.openUrl(this.b, this.f10380a.k(), "权限信息", this.c);
                    eVar = this.d;
                    if (eVar == null) {
                        return;
                    }
                } else {
                    if (TextUtils.isEmpty(this.f10380a.j())) {
                        return;
                    }
                    AppPermissionsActivity.start(this.b, this.f10380a.j(), this.c);
                    eVar = this.d;
                    if (eVar == null) {
                        return;
                    }
                }
                eVar.a();
            } catch (Exception unused) {
            }
        }
    }

    public class c implements e {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.j.a f10381a;
        final Context b;
        final boolean c;
        final e d;

        public c(com.tianmu.c.j.a aVar, Context context, boolean z, e eVar) {
            this.f10381a = aVar;
            this.b = context;
            this.c = z;
            this.d = eVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            try {
                if (TextUtils.isEmpty(this.f10381a.l())) {
                    return;
                }
                WebViewActivity.openUrl(this.b, this.f10381a.l(), "隐私政策", this.c);
                e eVar = this.d;
                if (eVar != null) {
                    eVar.a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public class d implements e {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.j.a f10382a;
        final Context b;
        final boolean c;
        final e d;

        public d(com.tianmu.c.j.a aVar, Context context, boolean z, e eVar) {
            this.f10382a = aVar;
            this.b = context;
            this.c = z;
            this.d = eVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            try {
                if (TextUtils.isEmpty(this.f10382a.g())) {
                    return;
                }
                WebViewActivity.openUrl(this.b, this.f10382a.g(), "功能介绍", this.c);
                e eVar = this.d;
                if (eVar != null) {
                    eVar.a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public interface e {
        void a();
    }

    public static SpannableStringBuilder a(Context context, com.tianmu.c.j.a aVar, boolean z, e eVar, boolean z2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (aVar != null) {
            String d2 = aVar.d();
            String i = aVar.i();
            String f = aVar.f();
            String a2 = aVar.a();
            if (!TextUtils.isEmpty(d2)) {
                spannableStringBuilder.append((CharSequence) "应用名：");
                spannableStringBuilder.append((CharSequence) d2);
                spannableStringBuilder.append((CharSequence) "；");
            }
            if (!TextUtils.isEmpty(i)) {
                spannableStringBuilder.append((CharSequence) "备案信息：");
                spannableStringBuilder.append((CharSequence) i);
                spannableStringBuilder.append((CharSequence) "；");
            }
            if (!TextUtils.isEmpty(f)) {
                spannableStringBuilder.append((CharSequence) "版本号：");
                spannableStringBuilder.append((CharSequence) f);
                spannableStringBuilder.append((CharSequence) "；");
            }
            if (!TextUtils.isEmpty(a2)) {
                spannableStringBuilder.append((CharSequence) "开发者：");
                spannableStringBuilder.append((CharSequence) a2);
                spannableStringBuilder.append((CharSequence) "；");
            }
            if (z) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            a(context, aVar, spannableStringBuilder, eVar, z2);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a(Context context, com.tianmu.c.j.a aVar, boolean z, boolean z2) {
        return a(context, aVar, z, (e) null, z2);
    }

    public static void a(Context context, com.tianmu.c.j.a aVar, SpannableStringBuilder spannableStringBuilder, e eVar, boolean z) {
        if (aVar.p()) {
            return;
        }
        if (!aVar.m()) {
            a(spannableStringBuilder, "权限信息", (e) new b(aVar, context, z, eVar), true);
        }
        if (!TextUtils.isEmpty(aVar.l())) {
            if (!aVar.m()) {
                spannableStringBuilder.append(" | ");
            }
            a(spannableStringBuilder, "隐私政策", (e) new c(aVar, context, z, eVar), true);
        }
        if (TextUtils.isEmpty(aVar.g())) {
            return;
        }
        if (!aVar.m() || !TextUtils.isEmpty(aVar.l())) {
            spannableStringBuilder.append(" | ");
        }
        a(spannableStringBuilder, "功能介绍", (e) new d(aVar, context, z, eVar), true);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, String str, e eVar, boolean z) {
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new a(eVar, z), spannableStringBuilder.toString().indexOf(str), spannableStringBuilder.toString().indexOf(str) + 4, 33);
    }
}
