package com.yfanads.android.adx.router;

import android.app.Activity;
import android.text.TextUtils;
import com.yfanads.android.adx.core.TransparentActivity;
import com.yfanads.android.adx.core.impl.NativeAdImpl;
import com.yfanads.android.adx.router.b;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a implements TransparentActivity.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f12499a;
    public final /* synthetic */ b b;

    public a(b bVar, Activity activity) {
        this.b = bVar;
        this.f12499a = activity;
    }

    public final void a(String str, String str2, long j) {
        StringBuilder sb = new StringBuilder("回调结果-->用户拒绝打开 ");
        sb.append(str);
        sb.append("，原因: ");
        sb.append(str2);
        sb.append("，用时: ");
        sb.append(j);
        sb.append("ms");
        b.a aVar = this.b.d;
        if (aVar != null) {
            ((NativeAdImpl.c) aVar).a(1, 5, "0");
        }
        if (TextUtils.isEmpty(this.b.b)) {
            return;
        }
        boolean a2 = this.b.a(this.f12499a);
        YFLog.high("LaunchResult open url isOpenSuc " + a2);
        b.a aVar2 = this.b.d;
        if (aVar2 != null) {
            ((NativeAdImpl.c) aVar2).a(a2, new boolean[0]);
        }
    }

    public final void a(String str, long j) {
        StringBuilder sb = new StringBuilder("回调结果-->用户接受打开 ");
        sb.append(str);
        sb.append("，用时: ");
        sb.append(j);
        sb.append("ms");
        b.a aVar = this.b.d;
        if (aVar != null) {
            ((NativeAdImpl.c) aVar).a(1, 4, new String[0]);
        }
        b.a aVar2 = this.b.d;
        if (aVar2 != null) {
            ((NativeAdImpl.c) aVar2).a(true, new boolean[0]);
        }
    }
}
