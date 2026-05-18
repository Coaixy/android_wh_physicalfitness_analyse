package com.geetest.captcha.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.geetest.captcha.utils.LogUtils;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LogUtils.a f4255a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Looper looper, LogUtils.a aVar) {
        super(looper);
        this.f4255a = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        try {
            if (Thread.interrupted()) {
                return;
            }
            int i = msg.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                SimpleDateFormat simpleDateFormat = LogUtils.a.c;
                LogUtils.a.C0373a.a();
                return;
            }
            Object obj = msg.obj;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.geetest.captcha.utils.LogUtils.Logger.Item");
            }
            LogUtils.a.b bVar = (LogUtils.a.b) obj;
            LogUtils.a.a(this.f4255a, LogUtils.a.C0373a.a(LogUtils.a.c, bVar.f4254a, bVar.b, bVar.c));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
