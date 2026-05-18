package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.baidu.mobads.sdk.internal.cb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 D2\u00020\u0001:\u0002DEB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010%\u001a\u00020\u001bH\u0002J\u0006\u0010&\u001a\u00020\u001bJ\u0006\u0010'\u001a\u00020\u0010J\u0006\u0010(\u001a\u00020\nJ\u0006\u0010)\u001a\u00020\u0012J\u0006\u0010*\u001a\u00020\u0014J\u0006\u0010+\u001a\u00020\u001bJ\u0012\u0010,\u001a\u00020\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010-\u001a\u00020\u001bH\u0002J\u0010\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u0017H\u0016J\u000e\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u0014J\u001a\u00102\u001a\u00020\u001b2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0014\u00104\u001a\u00020\u001b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001dJ\u001a\u00105\u001a\u00020\u001b2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0010\u00106\u001a\u00020\u001b2\b\u00107\u001a\u0004\u0018\u000108J\u001f\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u00142\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010<J\u000e\u0010=\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u0014J\b\u0010>\u001a\u00020\u001bH\u0002J\u000e\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u0014J\u0006\u0010A\u001a\u00020\u001bJ\b\u0010B\u001a\u00020\u001bH\u0002J\b\u0010C\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/LeapInputField;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clearButton", "Landroid/widget/ImageView;", "currentState", "Lcom/zjwh/android_wh_physicalfitness/view/LeapInputField$InputState;", "editLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "editText", "Landroid/widget/EditText;", "errorText", "Landroid/widget/TextView;", "hintText", "", RemoteMessageConst.INPUT_TYPE, "isInputEnabled", "", "isPasswordVisible", "onFocusChangeListener", "Lkotlin/Function1;", "", "onRightTextClickListener", "Lkotlin/Function0;", "onTextChangedListener", "rightIcon", "rightIconRes", "rightText", "rightTextColor", "rightTextValue", "showClearButton", "applyAttributes", "clearError", "getEditText", "getRightImageView", "getRightText", "getText", "hideRightText", "initAttributes", "initView", "setEnabled", "enabled", "setHint", "hint", "setOnFocusChangeListener", br.f.s, "setOnRightTextClickListener", "setOnTextChangedListener", "setRightIcon", "drawable", "Landroid/graphics/drawable/Drawable;", "setRightText", "text", "color", "(Ljava/lang/String;Ljava/lang/Integer;)V", "setText", "setupListeners", "showError", "errorMessage", "showRightText", "togglePasswordVisibility", "updateBackground", "Companion", "InputState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLeapInputField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LeapInputField.kt\ncom/zjwh/android_wh_physicalfitness/view/LeapInputField\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1#2:331\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LeapInputField extends LinearLayout {
    public static final int INPUT_TYPE_EMAIL = 3;
    public static final int INPUT_TYPE_NUMBER = 2;
    public static final int INPUT_TYPE_PASSWORD = 1;
    public static final int INPUT_TYPE_TEXT = 0;
    private ImageView clearButton;

    @NotNull
    private InputState currentState;
    private ConstraintLayout editLayout;
    private EditText editText;
    private TextView errorText;

    @Nullable
    private String hintText;
    private int inputType;
    private boolean isInputEnabled;
    private boolean isPasswordVisible;

    @Nullable
    private Function1<? super Boolean, Unit> onFocusChangeListener;

    @Nullable
    private Function0<Unit> onRightTextClickListener;

    @Nullable
    private Function1<? super String, Unit> onTextChangedListener;
    private ImageView rightIcon;
    private int rightIconRes;
    private TextView rightText;
    private int rightTextColor;

    @Nullable
    private String rightTextValue;
    private boolean showClearButton;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/LeapInputField$InputState;", "", "(Ljava/lang/String;I)V", "DEFAULT", "FOCUSED", cb.l, "DISABLED", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InputState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InputState[] $VALUES;
        public static final InputState DEFAULT = new InputState("DEFAULT", 0);
        public static final InputState FOCUSED = new InputState("FOCUSED", 1);
        public static final InputState ERROR = new InputState(cb.l, 2);
        public static final InputState DISABLED = new InputState("DISABLED", 3);

        private static final /* synthetic */ InputState[] $values() {
            return new InputState[]{DEFAULT, FOCUSED, ERROR, DISABLED};
        }

        static {
            InputState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private InputState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<InputState> getEntries() {
            return $ENTRIES;
        }

        public static InputState valueOf(String str) {
            return (InputState) Enum.valueOf(InputState.class, str);
        }

        public static InputState[] values() {
            return (InputState[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InputState.values().length];
            try {
                iArr[InputState.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputState.FOCUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InputState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InputState.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LeapInputField(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void applyAttributes() {
        EditText editText = this.editText;
        TextView textView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.setHint(this.hintText);
        int i = this.inputType;
        if (i == 1) {
            EditText editText2 = this.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText2 = null;
            }
            editText2.setInputType(129);
            EditText editText3 = this.editText;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText3 = null;
            }
            editText3.setTransformationMethod(PasswordTransformationMethod.getInstance());
            ImageView imageView = this.rightIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.ic_eye_close_line);
            ImageView imageView2 = this.rightIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
        } else if (i == 2) {
            EditText editText4 = this.editText;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText4 = null;
            }
            editText4.setInputType(2);
        } else if (i != 3) {
            EditText editText5 = this.editText;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText5 = null;
            }
            editText5.setInputType(1);
        } else {
            EditText editText6 = this.editText;
            if (editText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText6 = null;
            }
            editText6.setInputType(33);
        }
        if (this.rightIconRes != 0 && this.inputType != 1) {
            ImageView imageView3 = this.rightIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView3 = null;
            }
            imageView3.setImageResource(this.rightIconRes);
            ImageView imageView4 = this.rightIcon;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView4 = null;
            }
            imageView4.setVisibility(0);
        }
        String str = this.rightTextValue;
        if (str != null) {
            TextView textView2 = this.rightText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView2 = null;
            }
            textView2.setText(str);
            TextView textView3 = this.rightText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView3 = null;
            }
            textView3.setTextColor(this.rightTextColor);
            TextView textView4 = this.rightText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView4 = null;
            }
            textView4.setVisibility(0);
        }
        ImageView imageView5 = this.clearButton;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
            imageView5 = null;
        }
        imageView5.setVisibility(8);
        TextView textView5 = this.errorText;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorText");
        } else {
            textView = textView5;
        }
        textView.setVisibility(8);
    }

    private final void initAttributes(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.LeapInputField);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            this.hintText = obtainStyledAttributes.getString(R.styleable.LeapInputField_leap_hint);
            this.rightIconRes = obtainStyledAttributes.getResourceId(R.styleable.LeapInputField_leap_rightIcon, 0);
            this.showClearButton = obtainStyledAttributes.getBoolean(R.styleable.LeapInputField_leap_showClearButton, true);
            this.inputType = obtainStyledAttributes.getInt(R.styleable.LeapInputField_leap_inputType, 0);
            this.rightTextValue = obtainStyledAttributes.getString(R.styleable.LeapInputField_leap_rightText);
            this.rightTextColor = obtainStyledAttributes.getColor(R.styleable.LeapInputField_leap_rightTextColor, ContextCompat.getColor(getContext(), R.color.color_primary));
            this.isInputEnabled = obtainStyledAttributes.getBoolean(R.styleable.LeapInputField_leap_enabled, true);
            boolean z = obtainStyledAttributes.getBoolean(R.styleable.LeapInputField_leap_enabled, true);
            obtainStyledAttributes.recycle();
            applyAttributes();
            setEnabled(z);
            updateBackground();
        }
    }

    private final void initView() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(R.layout.view_leap_input_field, (ViewGroup) this, true);
        View findViewById = findViewById(R.id.et_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.editLayout = (ConstraintLayout) findViewById;
        View findViewById2 = findViewById(R.id.et_input);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.editText = (EditText) findViewById2;
        View findViewById3 = findViewById(R.id.iv_right_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.rightIcon = (ImageView) findViewById3;
        View findViewById4 = findViewById(R.id.iv_clear);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.clearButton = (ImageView) findViewById4;
        View findViewById5 = findViewById(R.id.tv_right_text);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.rightText = (TextView) findViewById5;
        View findViewById6 = findViewById(R.id.tv_error);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.errorText = (TextView) findViewById6;
    }

    public static /* synthetic */ void setRightText$default(LeapInputField leapInputField, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        leapInputField.setRightText(str, num);
    }

    private final void setupListeners() {
        EditText editText = this.editText;
        TextView textView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.zjwh.android_wh_physicalfitness.view.LeapInputField$setupListeners$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                String str;
                Function1 function1;
                boolean z;
                LeapInputField.InputState inputState;
                ImageView imageView;
                int i;
                EditText editText2;
                if (s == null || (str = s.toString()) == null) {
                    str = "";
                }
                function1 = LeapInputField.this.onTextChangedListener;
                if (function1 != null) {
                    function1.invoke(str);
                }
                z = LeapInputField.this.showClearButton;
                if (z) {
                    inputState = LeapInputField.this.currentState;
                    if (inputState != LeapInputField.InputState.DISABLED) {
                        imageView = LeapInputField.this.clearButton;
                        EditText editText3 = null;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
                            imageView = null;
                        }
                        if (str.length() > 0) {
                            editText2 = LeapInputField.this.editText;
                            if (editText2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editText");
                            } else {
                                editText3 = editText2;
                            }
                            if (editText3.hasFocus()) {
                                i = 0;
                                imageView.setVisibility(i);
                            }
                        }
                        i = 8;
                        imageView.setVisibility(i);
                    }
                }
            }
        });
        EditText editText2 = this.editText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText2 = null;
        }
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: wz
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                LeapInputField.setupListeners$lambda$2(LeapInputField.this, view, z);
            }
        });
        ImageView imageView = this.clearButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: xz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeapInputField.setupListeners$lambda$3(LeapInputField.this, view);
            }
        });
        ImageView imageView2 = this.rightIcon;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: yz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeapInputField.setupListeners$lambda$4(LeapInputField.this, view);
            }
        });
        TextView textView2 = this.rightText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: zz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeapInputField.setupListeners$lambda$5(LeapInputField.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$2(LeapInputField this$0, View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<? super Boolean, Unit> function1 = this$0.onFocusChangeListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        InputState inputState = this$0.currentState;
        if (inputState != InputState.ERROR && inputState != InputState.DISABLED) {
            this$0.currentState = z ? InputState.FOCUSED : InputState.DEFAULT;
            this$0.updateBackground();
        }
        if (!this$0.showClearButton || this$0.currentState == InputState.DISABLED) {
            return;
        }
        ImageView imageView = this$0.clearButton;
        EditText editText = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
            imageView = null;
        }
        if (z) {
            EditText editText2 = this$0.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
            } else {
                editText = editText2;
            }
            Editable text = editText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                i = 0;
                imageView.setVisibility(i);
            }
        }
        i = 8;
        imageView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$3(LeapInputField this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EditText editText = this$0.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.setText("");
        this$0.clearError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$4(LeapInputField this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.inputType == 1) {
            this$0.togglePasswordVisibility();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$5(LeapInputField this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onRightTextClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void togglePasswordVisibility() {
        boolean z = !this.isPasswordVisible;
        this.isPasswordVisible = z;
        EditText editText = null;
        if (z) {
            EditText editText2 = this.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText2 = null;
            }
            editText2.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            ImageView imageView = this.rightIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.ic_eye_line);
        } else {
            EditText editText3 = this.editText;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText3 = null;
            }
            editText3.setTransformationMethod(PasswordTransformationMethod.getInstance());
            ImageView imageView2 = this.rightIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.ic_eye_close_line);
        }
        EditText editText4 = this.editText;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText4 = null;
        }
        EditText editText5 = this.editText;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            editText = editText5;
        }
        editText4.setSelection(editText.getText().length());
    }

    private final void updateBackground() {
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        if (i2 == 1) {
            i = R.drawable.bg_leap_input_default;
        } else if (i2 == 2) {
            i = R.drawable.bg_leap_input_focused;
        } else if (i2 == 3) {
            i = R.drawable.bg_leap_input_error;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.drawable.bg_leap_input_disabled;
        }
        ConstraintLayout constraintLayout = this.editLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editLayout");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundResource(i);
    }

    public final void clearError() {
        if (this.currentState == InputState.ERROR) {
            EditText editText = this.editText;
            TextView textView = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText = null;
            }
            this.currentState = editText.hasFocus() ? InputState.FOCUSED : InputState.DEFAULT;
            updateBackground();
            TextView textView2 = this.errorText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorText");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
        }
    }

    @NotNull
    public final EditText getEditText() {
        EditText editText = this.editText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editText");
        return null;
    }

    @NotNull
    public final ImageView getRightImageView() {
        ImageView imageView = this.rightIcon;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
        return null;
    }

    @NotNull
    public final TextView getRightText() {
        TextView textView = this.rightText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightText");
        return null;
    }

    @NotNull
    public final String getText() {
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        return editText.getText().toString();
    }

    public final void hideRightText() {
        TextView textView = this.rightText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
            textView = null;
        }
        textView.setVisibility(8);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        InputState inputState;
        super.setEnabled(enabled);
        EditText editText = this.editText;
        ImageView imageView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.setEnabled(enabled);
        if (enabled) {
            EditText editText2 = this.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText2 = null;
            }
            inputState = editText2.hasFocus() ? InputState.FOCUSED : InputState.DEFAULT;
        } else {
            inputState = InputState.DISABLED;
        }
        this.currentState = inputState;
        updateBackground();
        if (enabled) {
            return;
        }
        ImageView imageView2 = this.clearButton;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearButton");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(8);
    }

    public final void setHint(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.setHint(hint);
    }

    public final void setOnFocusChangeListener(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onFocusChangeListener = listener;
    }

    public final void setOnRightTextClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRightTextClickListener = listener;
    }

    public final void setOnTextChangedListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTextChangedListener = listener;
    }

    public final void setRightIcon(@Nullable Drawable drawable) {
        if (this.inputType != 1) {
            ImageView imageView = this.rightIcon;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
                imageView = null;
            }
            imageView.setImageDrawable(drawable);
            ImageView imageView3 = this.rightIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightIcon");
            } else {
                imageView2 = imageView3;
            }
            imageView2.setVisibility(drawable != null ? 0 : 8);
        }
    }

    public final void setRightText(@NotNull String text, @Nullable Integer color) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.rightText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
            textView = null;
        }
        textView.setText(text);
        if (color != null) {
            int intValue = color.intValue();
            TextView textView3 = this.rightText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView3 = null;
            }
            textView3.setTextColor(intValue);
        }
        TextView textView4 = this.rightText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
        } else {
            textView2 = textView4;
        }
        textView2.setVisibility(0);
    }

    public final void setText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.setText(text);
    }

    public final void showError(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.currentState = InputState.ERROR;
        updateBackground();
        TextView textView = this.errorText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorText");
            textView = null;
        }
        textView.setText(errorMessage);
        TextView textView3 = this.errorText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorText");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(0);
    }

    public final void showRightText() {
        TextView textView = this.rightText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightText");
            textView = null;
        }
        textView.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LeapInputField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ LeapInputField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LeapInputField(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showClearButton = true;
        this.currentState = InputState.DEFAULT;
        this.isInputEnabled = true;
        initView();
        initAttributes(attributeSet);
        setupListeners();
    }
}
