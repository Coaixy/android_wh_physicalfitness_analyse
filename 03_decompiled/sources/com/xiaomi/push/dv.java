package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.cdo.oaps.ad.OapsKey;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dv extends dy {

    /* renamed from: a, reason: collision with root package name */
    private int f12160a;
    private Bitmap b;
    private Bitmap c;

    public dv(Context context, String str) {
        super(context, str);
        this.f12160a = 16777216;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    public dv setLargeIcon(Bitmap bitmap) {
        if (m453b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                com.xiaomi.channel.commonutils.logger.b.m131a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.b = bitmap;
            }
        }
        return this;
    }

    public dv b(Bitmap bitmap) {
        if (m453b() && bitmap != null) {
            this.c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public dv mo445a(String str) {
        if (m453b() && !TextUtils.isEmpty(str)) {
            try {
                this.f12160a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m131a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy
    public String b() {
        return null;
    }

    @Override // com.xiaomi.push.dy, android.app.Notification.Builder
    /* renamed from: a */
    public dy setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    public String mo450a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.dy, com.xiaomi.push.dw
    /* renamed from: a, reason: collision with other method in class */
    public void mo443a() {
        RemoteViews m449a;
        Bitmap bitmap;
        if (!m453b() || this.b == null) {
            m452b();
            return;
        }
        super.mo443a();
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int a2 = a(resources, OapsKey.KEY_BG, "id", packageName);
        if (j.a(a()) >= 10) {
            m449a = m449a();
            bitmap = a(this.b, 30.0f);
        } else {
            m449a = m449a();
            bitmap = this.b;
        }
        m449a.setImageViewBitmap(a2, bitmap);
        int a3 = a(resources, "icon", "id", packageName);
        if (this.c != null) {
            m449a().setImageViewBitmap(a3, this.c);
        } else {
            a(a3);
        }
        int a4 = a(resources, "title", "id", packageName);
        m449a().setTextViewText(a4, ((dy) this).f381a);
        Map<String, String> map = ((dy) this).f384a;
        if (map != null && this.f12160a == 16777216) {
            mo445a(map.get("notification_image_text_color"));
        }
        RemoteViews m449a2 = m449a();
        int i = this.f12160a;
        m449a2.setTextColor(a4, (i == 16777216 || !m451a(i)) ? -1 : -16777216);
        setCustomContentView(m449a());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo444a() {
        if (!j.m707a()) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        return (a(a().getResources(), OapsKey.KEY_BG, "id", a().getPackageName()) == 0 || a(resources, "icon", "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || j.a(a()) < 9) ? false : true;
    }
}
