package com.tianmu.c.p;

import android.content.Context;
import com.tianmu.api.iinterface.IAdmApiAd;
import com.tianmu.nis.sdkwrapper.Utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i {
    private static i f;

    /* renamed from: a, reason: collision with root package name */
    private IAdmApiAd f10752a;
    private String c;
    private boolean d;
    private boolean b = false;
    private com.tianmu.api.iinterface.a e = new a(this);

    public class a extends com.tianmu.a.c.b {

        /* renamed from: a, reason: collision with root package name */
        final i f10753a;

        public a(i iVar) {
            this.f10753a = iVar;
        }

        @Override // com.tianmu.api.iinterface.a
        public void a(ClassLoader classLoader) {
            Utils.rL(new Object[]{this, classLoader, 35, 1774515193286L});
        }
    }

    private i() {
    }

    public static /* synthetic */ IAdmApiAd b(i iVar) {
        Object[] objArr = new Object[4];
        objArr[1] = iVar;
        objArr[2] = 39;
        objArr[3] = 1774515193290L;
        return (IAdmApiAd) Utils.rL(objArr);
    }

    public static /* synthetic */ boolean c(i iVar) {
        Object[] objArr = new Object[4];
        objArr[1] = iVar;
        objArr[2] = 41;
        objArr[3] = 1774515193292L;
        return ((Boolean) Utils.rL(objArr)).booleanValue();
    }

    public IAdmApiAd a() {
        return (IAdmApiAd) Utils.rL(new Object[]{this, 42, 1774515193293L});
    }

    public static /* synthetic */ IAdmApiAd a(i iVar, IAdmApiAd iAdmApiAd) {
        Object[] objArr = new Object[5];
        objArr[1] = iVar;
        objArr[2] = iAdmApiAd;
        objArr[3] = 37;
        objArr[4] = 1774515193288L;
        return (IAdmApiAd) Utils.rL(objArr);
    }

    public static i b() {
        Object[] objArr = new Object[3];
        objArr[1] = 40;
        objArr[2] = 1774515193291L;
        return (i) Utils.rL(objArr);
    }

    public static /* synthetic */ String a(i iVar) {
        Object[] objArr = new Object[4];
        objArr[1] = iVar;
        objArr[2] = 38;
        objArr[3] = 1774515193289L;
        return (String) Utils.rL(objArr);
    }

    public void a(Context context, String str, String str2, boolean z) {
        Utils.rL(new Object[]{this, context, str, str2, Boolean.valueOf(z), 43, 1774515193294L});
    }
}
