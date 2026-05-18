package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dx extends dy {

    /* renamed from: a, reason: collision with root package name */
    private int f12162a;

    /* renamed from: a, reason: collision with other field name */
    private PendingIntent f376a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    private Bitmap f377b;
    private int c;

    /* renamed from: c, reason: collision with other field name */
    private CharSequence f378c;

    public dx(Context context, int i, String str) {
        super(context, i, str);
        this.f12162a = 16777216;
        this.b = 16777216;
        this.c = 16777216;
    }

    private Drawable a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    public dx b(String str) {
        if (m453b() && !TextUtils.isEmpty(str)) {
            try {
                this.f12162a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m131a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    public dx c(String str) {
        if (m453b() && !TextUtils.isEmpty(str)) {
            try {
                this.c = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m131a("parse colorful notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    public dx setLargeIcon(Bitmap bitmap) {
        if (m453b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                com.xiaomi.channel.commonutils.logger.b.m131a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f377b = bitmap;
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy
    public String b() {
        return "notification_colorful_copy";
    }

    public dx a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m453b()) {
            super.addAction(0, charSequence, pendingIntent);
            this.f378c = charSequence;
            this.f376a = pendingIntent;
        }
        return this;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public dx mo445a(String str) {
        if (m453b() && !TextUtils.isEmpty(str)) {
            try {
                this.b = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m131a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    public String mo450a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.dy, com.xiaomi.push.dw
    /* renamed from: a */
    public void mo443a() {
        RemoteViews m449a;
        Bitmap bitmap;
        boolean z;
        RemoteViews m449a2;
        RemoteViews m449a3;
        Drawable a2;
        if (!m453b()) {
            m452b();
            return;
        }
        super.mo443a();
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int a3 = a(resources, "icon", "id", packageName);
        if (((dy) this).f379a == null) {
            a(a3);
        } else {
            m449a().setImageViewBitmap(a3, ((dy) this).f379a);
        }
        int a4 = a(resources, "title", "id", packageName);
        int a5 = a(resources, "content", "id", packageName);
        m449a().setTextViewText(a4, ((dy) this).f381a);
        m449a().setTextViewText(a5, ((dy) this).f386b);
        if (!TextUtils.isEmpty(this.f378c)) {
            int a6 = a(resources, "buttonContainer", "id", packageName);
            int a7 = a(resources, com.hihonor.adsdk.base.g.j.e.a.hnadsk, "id", packageName);
            int a8 = a(resources, "buttonBg", "id", packageName);
            m449a().setViewVisibility(a6, 0);
            m449a().setTextViewText(a7, this.f378c);
            m449a().setOnClickPendingIntent(a6, this.f376a);
            if (this.b != 16777216) {
                int a9 = a(70.0f);
                int a10 = a(29.0f);
                m449a().setImageViewBitmap(a8, com.xiaomi.push.service.x.a(a(this.b, a9, a10, a10 / 2.0f)));
                m449a().setTextColor(a7, m451a(this.b) ? -1 : -16777216);
            }
        }
        int a11 = a(resources, OapsKey.KEY_BG, "id", packageName);
        int a12 = a(resources, TtmlNode.RUBY_CONTAINER, "id", packageName);
        if (this.f12162a != 16777216) {
            if (j.a(a()) >= 10) {
                m449a3 = m449a();
                a2 = a(this.f12162a, 984, 192, 30.0f);
            } else {
                m449a3 = m449a();
                a2 = a(this.f12162a, 984, 192, 0.0f);
            }
            m449a3.setImageViewBitmap(a11, com.xiaomi.push.service.x.a(a2));
            m449a2 = m449a();
            z = m451a(this.f12162a);
        } else {
            if (this.f377b == null) {
                m449a().setViewVisibility(a3, 8);
                m449a().setViewVisibility(a11, 8);
                try {
                    ax.a((Object) this, "setStyle", s.a(a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(null).newInstance(null));
                } catch (Exception unused) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("load class DecoratedCustomViewStyle failed");
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("miui.customHeight", true);
                addExtras(bundle);
                setCustomContentView(m449a());
            }
            if (j.a(a()) >= 10) {
                m449a = m449a();
                bitmap = a(this.f377b, 30.0f);
            } else {
                m449a = m449a();
                bitmap = this.f377b;
            }
            m449a.setImageViewBitmap(a11, bitmap);
            Map<String, String> map = ((dy) this).f384a;
            if (map != null && this.c == 16777216) {
                c(map.get("notification_image_text_color"));
            }
            int i = this.c;
            z = i == 16777216 || !m451a(i);
            m449a2 = m449a();
        }
        a(m449a2, a12, a4, a5, z);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("miui.customHeight", true);
        addExtras(bundle2);
        setCustomContentView(m449a());
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int a2 = a(6.0f);
        remoteViews.setViewPadding(i, a2, 0, a2, 0);
        int i4 = z ? -1 : -16777216;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    public boolean mo444a() {
        if (!j.m707a()) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        return (a(resources, "icon", "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || a(resources, "content", "id", packageName) == 0) ? false : true;
    }
}
