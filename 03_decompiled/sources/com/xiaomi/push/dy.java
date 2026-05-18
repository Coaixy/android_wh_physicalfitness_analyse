package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class dy extends dw {

    /* renamed from: a, reason: collision with root package name */
    private int f12163a;

    /* renamed from: a, reason: collision with other field name */
    protected Bitmap f379a;

    /* renamed from: a, reason: collision with other field name */
    private RemoteViews f380a;

    /* renamed from: a, reason: collision with other field name */
    protected CharSequence f381a;

    /* renamed from: a, reason: collision with other field name */
    private String f382a;

    /* renamed from: a, reason: collision with other field name */
    private ArrayList<Notification.Action> f383a;

    /* renamed from: a, reason: collision with other field name */
    protected Map<String, String> f384a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f385a;
    private int b;

    /* renamed from: b, reason: collision with other field name */
    protected CharSequence f386b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f387b;

    public dy(Context context, int i, String str) {
        super(context);
        this.f383a = new ArrayList<>();
        this.b = 0;
        this.f382a = str;
        this.f12163a = i;
        m446c();
    }

    private String c() {
        boolean e = e();
        this.f387b = e;
        return e ? b() : mo450a();
    }

    private void d() {
        super.setContentTitle(this.f381a);
        super.setContentText(this.f386b);
    }

    private boolean e() {
        return m448d() && f();
    }

    private boolean f() {
        List<StatusBarNotification> m771b = com.xiaomi.push.service.af.a(a(), this.f382a).m771b();
        if (m771b != null && !m771b.isEmpty()) {
            Iterator<StatusBarNotification> it = m771b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                StatusBarNotification next = it.next();
                if (next.getId() == this.f12163a) {
                    Notification notification = next.getNotification();
                    if (notification != null && !notification.extras.getBoolean("mipush.customCopyLayout", true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int a(float f) {
        return (int) ((f * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a, reason: collision with other method in class */
    public abstract String mo450a();

    /* renamed from: a */
    public abstract boolean mo444a();

    @Override // android.app.Notification.Builder
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dy setContentText(CharSequence charSequence) {
        this.f386b = charSequence;
        return this;
    }

    public abstract String b();

    public dy(Context context, String str) {
        this(context, 0, str);
    }

    private Bitmap a() {
        return com.xiaomi.push.service.x.a(g.m528a(a(), this.f382a));
    }

    /* renamed from: c, reason: collision with other method in class */
    private void m446c() {
        int a2 = a(a().getResources(), c(), TtmlNode.TAG_LAYOUT, a().getPackageName());
        if (a2 == 0) {
            com.xiaomi.channel.commonutils.logger.b.m131a("create RemoteViews failed, no such layout resource was found");
        } else {
            this.f380a = new RemoteViews(a().getPackageName(), a2);
            this.f385a = mo444a();
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    private boolean m448d() {
        return (TextUtils.isEmpty(b()) || TextUtils.isEmpty(this.f382a)) ? false : true;
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m452b() {
        super.setContentTitle(this.f381a);
        super.setContentText(this.f386b);
        Bitmap bitmap = this.f379a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    private boolean m447c() {
        Map<String, String> map = this.f384a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    public Bitmap a(Bitmap bitmap, float f) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: b, reason: collision with other method in class */
    public final boolean m453b() {
        return this.f385a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final RemoteViews m449a() {
        return this.f380a;
    }

    @Override // com.xiaomi.push.dw
    public dw a(Map<String, String> map) {
        this.f384a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public dy addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        addAction(new Notification.Action(i, charSequence, pendingIntent));
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public dy addAction(Notification.Action action) {
        if (action != null) {
            this.f383a.add(action);
        }
        int i = this.b;
        this.b = i + 1;
        a(i, action);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public dy setLargeIcon(Bitmap bitmap) {
        this.f379a = bitmap;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public dy setContentTitle(CharSequence charSequence) {
        this.f381a = charSequence;
        return this;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public void mo443a() {
        super.mo443a();
        Bundle bundle = new Bundle();
        if (m448d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f387b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", a("large_icon"));
        if (this.f383a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f383a.size()];
            this.f383a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (m447c() || !com.xiaomi.push.service.ag.m773a(a().getContentResolver())) {
            d();
        } else {
            bundle.putCharSequence("mipush.customTitle", this.f381a);
            bundle.putCharSequence("mipush.customContent", this.f386b);
        }
        addExtras(bundle);
    }

    public void a(int i) {
        Bitmap a2 = a();
        if (a2 != null) {
            m449a().setImageViewBitmap(i, a2);
            return;
        }
        int b = g.b(a(), this.f382a);
        if (b != 0) {
            m449a().setImageViewResource(i, b);
        }
    }

    public void a(int i, Notification.Action action) {
    }

    /* renamed from: a, reason: collision with other method in class */
    public final boolean m451a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }
}
