package com.tianmu.biz.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TargetViewFeedbackActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private String f10357a;
    private View b;
    private View c;

    /* renamed from: com.tianmu.biz.activity.TargetViewFeedbackActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final TargetViewFeedbackActivity f10358a;

        public AnonymousClass1(TargetViewFeedbackActivity targetViewFeedbackActivity) {
            this.f10358a = targetViewFeedbackActivity;
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.TargetViewFeedbackActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final TargetViewFeedbackActivity f10359a;

        public AnonymousClass2(TargetViewFeedbackActivity targetViewFeedbackActivity) {
            this.f10359a = targetViewFeedbackActivity;
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* renamed from: com.tianmu.biz.activity.TargetViewFeedbackActivity$3, reason: invalid class name */
    public class AnonymousClass3 implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final TargetViewFeedbackActivity f10360a;

        public AnonymousClass3(TargetViewFeedbackActivity targetViewFeedbackActivity) {
            this.f10360a = targetViewFeedbackActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public native void onClick(DialogInterface dialogInterface, int i);
    }

    /* renamed from: com.tianmu.biz.activity.TargetViewFeedbackActivity$4, reason: invalid class name */
    public class AnonymousClass4 implements DialogInterface.OnClickListener {
        public AnonymousClass4(TargetViewFeedbackActivity targetViewFeedbackActivity) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public native void onClick(DialogInterface dialogInterface, int i);
    }

    private native void a();

    private native void b();

    private native void c();

    /* JADX INFO: Access modifiers changed from: private */
    public native void d();

    public static native void startActivity(Context context, String str);

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);
}
