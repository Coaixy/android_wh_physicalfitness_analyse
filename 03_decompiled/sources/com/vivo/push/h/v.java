package com.vivo.push.h;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ InsideNotificationItem f11663a;
    final /* synthetic */ com.vivo.push.b.q b;
    final /* synthetic */ boolean c;
    final /* synthetic */ u d;

    public v(u uVar, InsideNotificationItem insideNotificationItem, com.vivo.push.b.q qVar, boolean z) {
        this.d = uVar;
        this.f11663a = insideNotificationItem;
        this.b = qVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        Context context5;
        Context context6;
        int type;
        Context context7;
        Context context8;
        Context context9;
        if (this.f11663a.isNoShowOnForeground()) {
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "msg " + this.f11663a.getMsgId() + " no show on foreground");
            ((ab) this.d).b.onForegroundMessageArrived(com.vivo.push.util.u.a(this.f11663a));
            return;
        }
        if (this.f11663a.isAppInstallCompleteMsg()) {
            com.vivo.push.util.t.d("OnNotificationArrivedTask", "msg " + this.f11663a.getMsgId() + " notify app install");
            ((ab) this.d).b.onAppInstallCompleteShowMsg(this.f11663a.getThirdPackageName());
            return;
        }
        u uVar = this.d;
        PushMessageCallback pushMessageCallback = ((ab) uVar).b;
        context = ((com.vivo.push.s) uVar).f11701a;
        NotifyArriveCallbackByUser onNotificationMessageArrived = pushMessageCallback.onNotificationMessageArrived(context, com.vivo.push.util.u.a(this.f11663a));
        int a2 = this.d.a(onNotificationMessageArrived);
        if (a2 > 0) {
            com.vivo.push.util.f.a(a2, this.d.a(this.b.h()));
            return;
        }
        int b = this.d.b();
        if (b > 0) {
            StringBuilder sb = new StringBuilder("pkg name : ");
            context8 = ((com.vivo.push.s) this.d).f11701a;
            sb.append(context8.getPackageName());
            sb.append(" notify channel switch is ");
            sb.append(b);
            com.vivo.push.util.t.b("OnNotificationArrivedTask", sb.toString());
            context9 = ((com.vivo.push.s) this.d).f11701a;
            com.vivo.push.util.t.b(context9, "允许通知开关或者推送通知渠道开关关闭，导致通知无法展示，请到设置页打开应用通知开关 ".concat(String.valueOf(b)));
            com.vivo.push.util.f.a(b, this.d.a(this.b.h()));
            return;
        }
        if (this.c && this.f11663a.isOperateMsg() && !com.vivo.push.util.ai.a().a(this.f11663a.getWindowPeriod())) {
            com.vivo.push.util.f.a(1017L, this.d.a(this.b.h()));
            context7 = ((com.vivo.push.s) this.d).f11701a;
            com.vivo.push.util.t.b(context7, "内部运营消息不在窗口期内，不做展示");
            return;
        }
        context2 = ((com.vivo.push.s) this.d).f11701a;
        InsideNotificationItem insideNotificationItem = this.f11663a;
        long h = this.b.h();
        u uVar2 = this.d;
        PushMessageCallback pushMessageCallback2 = ((ab) uVar2).b;
        context3 = ((com.vivo.push.s) uVar2).f11701a;
        com.vivo.push.util.o oVar = new com.vivo.push.util.o(context2, insideNotificationItem, h, pushMessageCallback2.isAllowNet(context3), new w(this), onNotificationMessageArrived);
        boolean isShowBigPicOnMobileNet = this.f11663a.isShowBigPicOnMobileNet();
        String purePicUrl = this.f11663a.getPurePicUrl();
        if (TextUtils.isEmpty(purePicUrl)) {
            purePicUrl = this.f11663a.getCoverUrl();
        }
        if (!TextUtils.isEmpty(purePicUrl)) {
            com.vivo.push.util.t.c("OnNotificationArrivedTask", "showCode=".concat(String.valueOf(isShowBigPicOnMobileNet)));
            if (isShowBigPicOnMobileNet) {
                context4 = ((com.vivo.push.s) this.d).f11701a;
                com.vivo.push.util.t.a(context4, "mobile net show");
            } else {
                context5 = ((com.vivo.push.s) this.d).f11701a;
                com.vivo.push.util.t.a(context5, "mobile net unshow");
                context6 = ((com.vivo.push.s) this.d).f11701a;
                NetworkInfo a3 = com.vivo.push.util.x.a(context6);
                if (a3 != null && a3.getState() == NetworkInfo.State.CONNECTED && (type = a3.getType()) != 1 && type == 0) {
                    this.f11663a.clearCoverUrl();
                    this.f11663a.clearPurePicUrl();
                    purePicUrl = null;
                }
            }
        }
        oVar.execute(this.f11663a.getIconUrl(), purePicUrl);
    }
}
