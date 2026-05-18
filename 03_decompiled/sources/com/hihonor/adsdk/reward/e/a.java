package com.hihonor.adsdk.reward.e;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.reward.e.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class a<VH extends c> {
    private static final String b = "BaseRewardAdapter";

    /* renamed from: a, reason: collision with root package name */
    protected final BaseAd f5004a;

    /* renamed from: com.hihonor.adsdk.reward.e.a$a, reason: collision with other inner class name */
    public enum EnumC0496a {
        LAYOUT_NORMAL,
        LAYOUT_NORMAL_DOWNLOAD,
        LAYOUT_LARGE,
        LAYOUT_LARGE_DOWNLOAD
    }

    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        protected final View f5006a;
        protected final Context b;

        public b(View view, Context context) {
            this.f5006a = view;
            this.b = context;
        }

        public void a(boolean z) {
        }

        public void b() {
        }

        public void c() {
        }

        public View a() {
            return this.f5006a;
        }

        public void b(boolean z) {
        }

        @Nullable
        public <T extends View> T a(@IdRes int i) {
            Context context = this.b;
            if (context == null) {
                return null;
            }
            return (T) ((Activity) context).findViewById(i);
        }

        @Nullable
        public <T extends View> T b(@IdRes int i) {
            View view = this.f5006a;
            if (view == null) {
                return null;
            }
            return (T) view.findViewById(i);
        }
    }

    public a(@NonNull BaseAd baseAd) {
        this.f5004a = baseAd;
    }

    public abstract int a();

    public VH a(@NonNull Context context) {
        View b2 = b(context);
        if (b2 == null) {
            return null;
        }
        return a(b2, context);
    }

    public abstract VH a(@NonNull View view, @NonNull Context context);

    @Nullable
    public View b(@NonNull Context context) {
        try {
            return LayoutInflater.from(context).inflate(a(), (ViewGroup) null);
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsb(b, "onCreateView exception:" + th.getMessage(), new Object[0]);
            return null;
        }
    }

    public void c(@NonNull VH vh) {
        vh.c();
    }

    public boolean d() {
        return com.hihonor.adsdk.reward.c.a();
    }

    public boolean c() {
        return this.f5004a.getPromotionPurpose() == 0 || this.f5004a.getPromotionPurpose() == 4;
    }

    public void a(@NonNull VH vh, AdListener adListener, o oVar, x xVar) {
        vh.a(this.f5004a, adListener, oVar, xVar);
    }

    public void b(@NonNull VH vh) {
        vh.a(true);
    }

    public void a(@NonNull VH vh) {
        vh.b();
    }

    public EnumC0496a b() {
        return c() ? d() ? EnumC0496a.LAYOUT_LARGE_DOWNLOAD : EnumC0496a.LAYOUT_NORMAL_DOWNLOAD : d() ? EnumC0496a.LAYOUT_LARGE : EnumC0496a.LAYOUT_NORMAL;
    }

    public void a(@NonNull VH vh, boolean z) {
        vh.b(z);
    }
}
