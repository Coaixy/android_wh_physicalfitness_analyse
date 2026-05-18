package com.lllic.keyboard;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.lllic.keyboard.panel.KeyBoardPanelSwitchHelper;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000eJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lllic/keyboard/KeyBoardUtil;", "", "()V", "lastSaveKeyboardHeight", "", "attach", "Lcom/lllic/keyboard/KeyBoardStateHelper;", "activity", "Landroidx/fragment/app/FragmentActivity;", "getKeyboardHeight", "context", "Landroid/content/Context;", "hideKeyboard", "", "Landroid/app/Activity;", "view", "Landroid/view/View;", "hideKeyboardPanel", "panelSwitchHelper", "Lcom/lllic/keyboard/panel/KeyBoardPanelSwitchHelper;", "saveKeyboardHeight", "keyboardHeight", "showKeyboard", "toggleSoftInput", "keyboard_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class KeyBoardUtil {
    public static final KeyBoardUtil INSTANCE = new KeyBoardUtil();
    private static int lastSaveKeyboardHeight;

    private KeyBoardUtil() {
    }

    @NotNull
    public final KeyBoardStateHelper attach(@NotNull FragmentActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        return new KeyBoardStateHelper(activity);
    }

    public final int getKeyboardHeight(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (lastSaveKeyboardHeight == 0) {
            lastSaveKeyboardHeight = KeyBoardSharedPreferences.INSTANCE.get(context, KeyBoardStateHelperKt.dp2px(300.0f));
        }
        return lastSaveKeyboardHeight;
    }

    public final void hideKeyboard(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            Window window = activity.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            View decorView = window.getDecorView();
            Intrinsics.checkExpressionValueIsNotNull(decorView, "activity.window.decorView");
            View findViewWithTag = decorView.findViewWithTag("keyboardTagView");
            if (findViewWithTag == null) {
                findViewWithTag = new EditText(activity);
                findViewWithTag.setTag("keyboardTagView");
                ((ViewGroup) decorView).addView(findViewWithTag, 0, 0);
            }
            currentFocus = findViewWithTag;
            currentFocus.requestFocus();
        }
        hideKeyboard(currentFocus);
    }

    public final void hideKeyboardPanel(@NotNull KeyBoardPanelSwitchHelper panelSwitchHelper) {
        Intrinsics.checkParameterIsNotNull(panelSwitchHelper, "panelSwitchHelper");
        panelSwitchHelper.hideKeyBoardPanel();
    }

    public final void saveKeyboardHeight(@NotNull Context context, int keyboardHeight) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (lastSaveKeyboardHeight != keyboardHeight && keyboardHeight >= 0) {
            lastSaveKeyboardHeight = keyboardHeight;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(String.format("save keyboard: %d", Arrays.copyOf(new Object[]{Integer.valueOf(keyboardHeight)}, 1)), "java.lang.String.format(format, *args)");
            KeyBoardSharedPreferences.INSTANCE.save(context, keyboardHeight);
        }
    }

    public final void showKeyboard(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
        InputMethodManager inputMethodManager = KeyBoardUtilKt.getInputMethodManager(context);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        Context context2 = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "view.context");
        final Context applicationContext = context2.getApplicationContext();
        final Handler handler = new Handler();
        inputMethodManager.showSoftInput(view, 2, new ResultReceiver(handler) { // from class: com.lllic.keyboard.KeyBoardUtil$showKeyboard$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, @Nullable Bundle resultData) {
                if (resultCode == 1 || resultCode == 3) {
                    KeyBoardUtil keyBoardUtil = KeyBoardUtil.INSTANCE;
                    Context applicationContext2 = applicationContext;
                    Intrinsics.checkExpressionValueIsNotNull(applicationContext2, "applicationContext");
                    keyBoardUtil.toggleSoftInput(applicationContext2);
                }
            }
        });
    }

    public final void toggleSoftInput(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        KeyBoardUtilKt.getInputMethodManager(context).toggleSoftInput(0, 0);
    }

    public final void hideKeyboard(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
        InputMethodManager inputMethodManager = KeyBoardUtilKt.getInputMethodManager(context);
        Context context2 = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "view.context");
        final Context applicationContext = context2.getApplicationContext();
        IBinder windowToken = view.getWindowToken();
        final Handler handler = new Handler();
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0, new ResultReceiver(handler) { // from class: com.lllic.keyboard.KeyBoardUtil$hideKeyboard$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, @Nullable Bundle resultData) {
                if (resultCode == 0 || resultCode == 2) {
                    KeyBoardUtil keyBoardUtil = KeyBoardUtil.INSTANCE;
                    Context applicationContext2 = applicationContext;
                    Intrinsics.checkExpressionValueIsNotNull(applicationContext2, "applicationContext");
                    keyBoardUtil.toggleSoftInput(applicationContext2);
                }
            }
        });
    }
}
