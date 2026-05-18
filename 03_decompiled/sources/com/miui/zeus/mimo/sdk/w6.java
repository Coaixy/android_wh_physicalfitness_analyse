package com.miui.zeus.mimo.sdk;

import com.bumptech.glide.Glide;
import com.miui.zeus.mimo.sdk.video.BaseVideoAdView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w6 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6981a;
    public final /* synthetic */ BaseVideoAdView b;

    public w6(BaseVideoAdView baseVideoAdView, String str) {
        this.b = baseVideoAdView;
        this.f6981a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Glide.with(p8.f6839a).load(this.f6981a).into(this.b.c);
    }
}
