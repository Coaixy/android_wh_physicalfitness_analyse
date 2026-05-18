package com.acse.ottn;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.acse.ottn.util.HelpShopAppUtil;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class p4 {

    /* renamed from: a, reason: collision with root package name */
    public static p4 f2103a;

    public static p4 a() {
        if (f2103a == null) {
            synchronized (p4.class) {
                try {
                    if (f2103a == null) {
                        f2103a = new p4();
                    }
                } finally {
                }
            }
        }
        return f2103a;
    }

    public final Object b() throws ObjectStreamException {
        return f2103a;
    }

    public void b(int i, String str, String str2) {
        if (!l0.d || TextUtils.isEmpty(str2)) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) HelpShopAppUtil.getContext().getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(new NotificationChannel("1", "重要通知", 4));
        NotificationCompat.Builder builder = new NotificationCompat.Builder(HelpShopAppUtil.getContext(), "1");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-->");
        sb.append(s0.d().f(System.currentTimeMillis() + ""));
        builder.setContentText(sb.toString()).setContentTitle(str2).setSmallIcon(R.mipmap.up_green).setWhen(System.currentTimeMillis());
        notificationManager.notify(i, builder.build());
    }

    public void a(Context context, String str) {
        View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.toast_layout, (ViewGroup) null);
        ((LinearLayout) inflate.findViewById(R.id.toast_layout)).setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        ((TextView) inflate.findViewById(R.id.toast_text)).setText(str);
        Toast toast = new Toast(context);
        toast.setGravity(AdEventType.AD_MINI_APP, 0, 0);
        toast.setDuration(1);
        toast.setView(inflate);
        toast.show();
    }

    public void a(int i, String str, String str2) {
        if (!n3.a().a("click_location_content") || TextUtils.isEmpty(str2)) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) HelpShopAppUtil.getContext().getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(new NotificationChannel("1", "重要通知", 4));
        NotificationCompat.Builder builder = new NotificationCompat.Builder(HelpShopAppUtil.getContext(), "1");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-->");
        sb.append(s0.d().f(System.currentTimeMillis() + ""));
        builder.setContentText(sb.toString()).setContentTitle(str2).setSmallIcon(R.mipmap.up_green).setWhen(System.currentTimeMillis());
        notificationManager.notify(i, builder.build());
    }
}
