package com.baidu.mobads.sdk.internal.a;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.api.IAdInterListener;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e implements a {

    /* renamed from: a, reason: collision with root package name */
    private c f3505a;

    public void a(IAdInterListener iAdInterListener) {
        if (iAdInterListener != null) {
            this.f3505a = c.a(iAdInterListener, this);
        }
    }

    public void b(@Nullable Bundle bundle) {
        this.f3505a.a("onActivityCreated", bundle);
    }

    public void c() {
        this.f3505a.a("onPause");
    }

    public void d() {
        this.f3505a.a("onStop");
    }

    public void e() {
        this.f3505a.a("onDestroyView");
    }

    public void f() {
        this.f3505a.a("onDestroy");
    }

    public void g() {
        this.f3505a.a("onDetach");
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        return this.f3505a.getCode();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        return this.f3505a.getData();
    }

    @Override // com.baidu.mobads.sdk.internal.a.a
    @NonNull
    public IAdInterListener getDelegator() {
        return this.f3505a.getDelegator();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        return this.f3505a.getMessage();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        return this.f3505a.getTarget();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        return this.f3505a.getType();
    }

    @Override // com.baidu.mobads.sdk.internal.a.a
    public Object handleEvent(String str, String str2, Object[] objArr) {
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
        this.f3505a.setTarget(obj);
    }

    public void a(Context context) {
        this.f3505a.a("onAttach", context);
    }

    public void b() {
        this.f3505a.a("onResume");
    }

    public void a(@Nullable Bundle bundle) {
        this.f3505a.a("onCreate", bundle);
    }

    @Nullable
    public View a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        Object a2 = this.f3505a.a("onCreateView", layoutInflater, viewGroup, bundle);
        if (a2 instanceof View) {
            return (View) a2;
        }
        return null;
    }

    public void a() {
        this.f3505a.a("onStart");
    }
}
