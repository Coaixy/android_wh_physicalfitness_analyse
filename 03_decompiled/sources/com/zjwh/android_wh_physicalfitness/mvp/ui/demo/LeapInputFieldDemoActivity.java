package com.zjwh.android_wh_physicalfitness.mvp.ui.demo;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvp/ui/demo/LeapInputFieldDemoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "countDownTimer", "Landroid/os/CountDownTimer;", "inputDefault", "Lcom/zjwh/android_wh_physicalfitness/view/LeapInputField;", "inputDisabled", "inputError", "inputPassword", "inputSelector", "inputVerifyCode", "isCodeSent", "", "initViews", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "sendVerificationCode", "setupListeners", "showCampusSelector", "startCountDown", "verifyCode", "code", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LeapInputFieldDemoActivity extends AppCompatActivity {

    @Nullable
    private CountDownTimer countDownTimer;
    private LeapInputField inputDefault;
    private LeapInputField inputDisabled;
    private LeapInputField inputError;
    private LeapInputField inputPassword;
    private LeapInputField inputSelector;
    private LeapInputField inputVerifyCode;
    private boolean isCodeSent;

    private final void initViews() {
        View findViewById = findViewById(R.id.input_default);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.inputDefault = (LeapInputField) findViewById;
        View findViewById2 = findViewById(R.id.input_password);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.inputPassword = (LeapInputField) findViewById2;
        View findViewById3 = findViewById(R.id.input_verify_code);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.inputVerifyCode = (LeapInputField) findViewById3;
        View findViewById4 = findViewById(R.id.input_error);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.inputError = (LeapInputField) findViewById4;
        View findViewById5 = findViewById(R.id.input_disabled);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.inputDisabled = (LeapInputField) findViewById5;
        View findViewById6 = findViewById(R.id.input_selector);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.inputSelector = (LeapInputField) findViewById6;
        LeapInputField leapInputField = this.inputDisabled;
        LeapInputField leapInputField2 = null;
        if (leapInputField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputDisabled");
            leapInputField = null;
        }
        leapInputField.setEnabled(false);
        LeapInputField leapInputField3 = this.inputError;
        if (leapInputField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputError");
        } else {
            leapInputField2 = leapInputField3;
        }
        leapInputField2.showError("账号或密码错误，请重新输入");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendVerificationCode() {
        if (this.isCodeSent) {
            Toast.makeText(this, "验证码已发送，请稍后再试", 0).show();
            return;
        }
        this.isCodeSent = true;
        Toast.makeText(this, "验证码已发送", 0).show();
        startCountDown();
    }

    private final void setupListeners() {
        LeapInputField leapInputField = this.inputDefault;
        LeapInputField leapInputField2 = null;
        if (leapInputField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputDefault");
            leapInputField = null;
        }
        leapInputField.setOnTextChangedListener(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity$setupListeners$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }
        });
        LeapInputField leapInputField3 = this.inputPassword;
        if (leapInputField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPassword");
            leapInputField3 = null;
        }
        leapInputField3.setOnTextChangedListener(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity$setupListeners$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                LeapInputField leapInputField4;
                Intrinsics.checkNotNullParameter(text, "text");
                if (text.length() >= 6) {
                    leapInputField4 = LeapInputFieldDemoActivity.this.inputPassword;
                    if (leapInputField4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputPassword");
                        leapInputField4 = null;
                    }
                    leapInputField4.clearError();
                }
            }
        });
        LeapInputField leapInputField4 = this.inputVerifyCode;
        if (leapInputField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputVerifyCode");
            leapInputField4 = null;
        }
        leapInputField4.setOnRightTextClickListener(new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity$setupListeners$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LeapInputFieldDemoActivity.this.sendVerificationCode();
            }
        });
        LeapInputField leapInputField5 = this.inputVerifyCode;
        if (leapInputField5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputVerifyCode");
            leapInputField5 = null;
        }
        leapInputField5.setOnTextChangedListener(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity$setupListeners$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                if (text.length() == 6) {
                    LeapInputFieldDemoActivity.this.verifyCode(text);
                }
            }
        });
        LeapInputField leapInputField6 = this.inputError;
        if (leapInputField6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputError");
            leapInputField6 = null;
        }
        leapInputField6.setOnTextChangedListener(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity$setupListeners$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                LeapInputField leapInputField7;
                Intrinsics.checkNotNullParameter(text, "text");
                if (text.length() > 0) {
                    leapInputField7 = LeapInputFieldDemoActivity.this.inputError;
                    if (leapInputField7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputError");
                        leapInputField7 = null;
                    }
                    leapInputField7.clearError();
                }
            }
        });
        LeapInputField leapInputField7 = this.inputSelector;
        if (leapInputField7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputSelector");
        } else {
            leapInputField2 = leapInputField7;
        }
        EditText editText = leapInputField2.getEditText();
        editText.setFocusable(false);
        editText.setClickable(true);
        editText.setOnClickListener(new View.OnClickListener() { // from class: a00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeapInputFieldDemoActivity.setupListeners$lambda$1$lambda$0(LeapInputFieldDemoActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$1$lambda$0(LeapInputFieldDemoActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showCampusSelector();
    }

    private final void showCampusSelector() {
        final String[] strArr = {"主校区", "东校区", "西校区", "南校区"};
        new AlertDialog.Builder(this).setTitle("选择校区").setItems(strArr, new DialogInterface.OnClickListener() { // from class: b00
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LeapInputFieldDemoActivity.showCampusSelector$lambda$2(LeapInputFieldDemoActivity.this, strArr, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCampusSelector$lambda$2(LeapInputFieldDemoActivity this$0, String[] campuses, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(campuses, "$campuses");
        LeapInputField leapInputField = this$0.inputSelector;
        if (leapInputField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputSelector");
            leapInputField = null;
        }
        leapInputField.setText(campuses[i]);
    }

    private final void startCountDown() {
        this.countDownTimer = new CountDownTimer() { // from class: com.zjwh.android_wh_physicalfitness.mvp.ui.demo.LeapInputFieldDemoActivity$startCountDown$1
            {
                super(60000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                LeapInputField leapInputField;
                leapInputField = LeapInputFieldDemoActivity.this.inputVerifyCode;
                if (leapInputField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputVerifyCode");
                    leapInputField = null;
                }
                leapInputField.setRightText("获取验证码", Integer.valueOf(LeapInputFieldDemoActivity.this.getResources().getColor(R.color.color_primary, null)));
                LeapInputFieldDemoActivity.this.isCodeSent = false;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                LeapInputField leapInputField;
                long j = millisUntilFinished / 1000;
                leapInputField = LeapInputFieldDemoActivity.this.inputVerifyCode;
                if (leapInputField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputVerifyCode");
                    leapInputField = null;
                }
                leapInputField.setRightText("重新获取 (" + j + ")", Integer.valueOf(LeapInputFieldDemoActivity.this.getResources().getColor(R.color.text_color_999, null)));
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyCode(String code) {
        LeapInputField leapInputField = null;
        if (!Intrinsics.areEqual(code, "123456")) {
            LeapInputField leapInputField2 = this.inputVerifyCode;
            if (leapInputField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputVerifyCode");
            } else {
                leapInputField = leapInputField2;
            }
            leapInputField.showError("验证码错误");
            return;
        }
        Toast.makeText(this, "验证码正确", 0).show();
        LeapInputField leapInputField3 = this.inputVerifyCode;
        if (leapInputField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputVerifyCode");
        } else {
            leapInputField = leapInputField3;
        }
        leapInputField.clearError();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leap_input_field_demo);
        initViews();
        setupListeners();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
