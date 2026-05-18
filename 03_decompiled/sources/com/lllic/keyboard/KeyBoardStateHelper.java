package com.lllic.keyboard;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.huawei.openalliance.ad.constant.br;
import com.lllic.keyboard.panel.IPanelLayout;
import com.lllic.keyboard.panel.KeyBoardPanelSwitchHelper;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J>\u0010$\u001a\u00020\u000026\u0010%\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0015J>\u0010&\u001a\u00020\u000026\u0010%\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u001a0\u0015J\b\u0010'\u001a\u00020\u001aH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u001b\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/lllic/keyboard/KeyBoardStateHelper;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "displayHeight", "", "isNavBarShow", "", "keyBoardPanelSwitchHelper", "Lcom/lllic/keyboard/panel/KeyBoardPanelSwitchHelper;", "getKeyBoardPanelSwitchHelper", "()Lcom/lllic/keyboard/panel/KeyBoardPanelSwitchHelper;", "setKeyBoardPanelSwitchHelper", "(Lcom/lllic/keyboard/panel/KeyBoardPanelSwitchHelper;)V", "keyboardHeight", "keybordShow", "layoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "navBarHeight", "onKeyBoardShowListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", br.b.V, "keyBoardHeight", "", "onNavBarChangeListener", "popupWindow", "Landroid/widget/PopupWindow;", "screenRealHeight", "bindPanel", "panelView", "Lcom/lllic/keyboard/panel/IPanelLayout;", "focusEditText", "Landroid/widget/EditText;", "onKeyBoardShow", br.f.s, "onNavBarChange", "onStateChange", "keyboard_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class KeyBoardStateHelper {
    private int displayHeight;
    private boolean isNavBarShow;

    @Nullable
    private KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper;
    private int keyboardHeight;
    private boolean keybordShow;
    private final ViewTreeObserver.OnGlobalLayoutListener layoutListener;
    private int navBarHeight;
    private Function2<? super Boolean, ? super Integer, Unit> onKeyBoardShowListener;
    private Function2<? super Boolean, ? super Integer, Unit> onNavBarChangeListener;
    private final PopupWindow popupWindow;
    private final int screenRealHeight;

    public KeyBoardStateHelper(@NotNull final FragmentActivity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        PopupWindow popupWindow = new PopupWindow();
        this.popupWindow = popupWindow;
        this.keyboardHeight = KeyBoardUtil.INSTANCE.getKeyboardHeight(activity);
        popupWindow.setContentView(new View(activity));
        popupWindow.setWidth(0);
        popupWindow.setHeight(-1);
        popupWindow.setSoftInputMode(16);
        popupWindow.setFocusable(false);
        popupWindow.setOutsideTouchable(false);
        popupWindow.setClippingEnabled(true);
        popupWindow.setBackgroundDrawable(null);
        popupWindow.setInputMethodMode(1);
        try {
            Field declaredField = PopupWindow.class.getDeclaredField("mLayoutInScreen");
            Intrinsics.checkExpressionValueIsNotNull(declaredField, "PopupWindow::class.java.…dField(\"mLayoutInScreen\")");
            declaredField.setAccessible(true);
            declaredField.set(popupWindow, Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.screenRealHeight = KeyBoardStateHelperKt.getScreenRealHeight(activity);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lllic.keyboard.KeyBoardStateHelper.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                KeyBoardStateHelper.this.onStateChange();
            }
        };
        this.layoutListener = onGlobalLayoutListener;
        View contentView = this.popupWindow.getContentView();
        Intrinsics.checkExpressionValueIsNotNull(contentView, "popupWindow.contentView");
        contentView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        Window window = activity.getWindow();
        final View decorView = window != null ? window.getDecorView() : null;
        activity.getLifecycle().addObserver(new DestoryObserver() { // from class: com.lllic.keyboard.KeyBoardStateHelper.2
            @Override // com.lllic.keyboard.DestoryObserver
            public void onDestory() {
                View contentView2 = KeyBoardStateHelper.this.popupWindow.getContentView();
                Intrinsics.checkExpressionValueIsNotNull(contentView2, "popupWindow.contentView");
                contentView2.getViewTreeObserver().removeOnGlobalLayoutListener(KeyBoardStateHelper.this.layoutListener);
                KeyBoardStateHelper.this.popupWindow.dismiss();
            }

            @Override // com.lllic.keyboard.DestoryObserver
            public void onPause() {
                KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper = KeyBoardStateHelper.this.getKeyBoardPanelSwitchHelper();
                if (keyBoardPanelSwitchHelper != null) {
                    keyBoardPanelSwitchHelper.hideKeyBoardPanel();
                }
            }
        });
        if (decorView != null) {
            decorView.post(new Runnable() { // from class: com.lllic.keyboard.KeyBoardStateHelper.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        return;
                    }
                    KeyBoardStateHelper.this.popupWindow.showAtLocation(decorView, 0, 0, 0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChange() {
        View contentView = this.popupWindow.getContentView();
        Intrinsics.checkExpressionValueIsNotNull(contentView, "popupWindow.contentView");
        int height = contentView.getHeight();
        Rect rect = new Rect();
        this.popupWindow.getContentView().getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        this.popupWindow.getContentView().getLocationOnScreen(iArr);
        int i = rect.bottom - iArr[1];
        if (this.displayHeight == i) {
            return;
        }
        this.displayHeight = i;
        int i2 = this.screenRealHeight - height;
        if (this.navBarHeight != i2) {
            this.navBarHeight = i2;
            boolean z = i2 > 0;
            this.isNavBarShow = z;
            Function2<? super Boolean, ? super Integer, Unit> function2 = this.onNavBarChangeListener;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), Integer.valueOf(this.navBarHeight));
            }
        }
        int i3 = height - this.displayHeight;
        if (i3 <= 0) {
            if (this.keybordShow) {
                this.keybordShow = false;
                KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper = this.keyBoardPanelSwitchHelper;
                if (keyBoardPanelSwitchHelper != null) {
                    keyBoardPanelSwitchHelper.onKeyBoardClose$keyboard_release(this.keyboardHeight);
                }
                Function2<? super Boolean, ? super Integer, Unit> function22 = this.onKeyBoardShowListener;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, Integer.valueOf(this.keyboardHeight));
                    return;
                }
                return;
            }
            return;
        }
        if (this.keyboardHeight != i3) {
            this.keyboardHeight = i3;
            KeyBoardUtil keyBoardUtil = KeyBoardUtil.INSTANCE;
            View contentView2 = this.popupWindow.getContentView();
            Intrinsics.checkExpressionValueIsNotNull(contentView2, "popupWindow.contentView");
            Context context = contentView2.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "popupWindow.contentView.context");
            keyBoardUtil.saveKeyboardHeight(context, this.keyboardHeight);
            KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper2 = this.keyBoardPanelSwitchHelper;
            if (keyBoardPanelSwitchHelper2 != null) {
                keyBoardPanelSwitchHelper2.onKeyBoardHeightChange$keyboard_release(this.keyboardHeight);
            }
        }
        if (this.keybordShow) {
            return;
        }
        this.keybordShow = true;
        KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper3 = this.keyBoardPanelSwitchHelper;
        if (keyBoardPanelSwitchHelper3 != null) {
            keyBoardPanelSwitchHelper3.onKeyBoardShow$keyboard_release(this.keyboardHeight);
        }
        Function2<? super Boolean, ? super Integer, Unit> function23 = this.onKeyBoardShowListener;
        if (function23 != null) {
            function23.invoke(Boolean.TRUE, Integer.valueOf(this.keyboardHeight));
        }
    }

    @NotNull
    public final KeyBoardPanelSwitchHelper bindPanel(@NotNull IPanelLayout panelView, @NotNull EditText focusEditText) {
        Intrinsics.checkParameterIsNotNull(panelView, "panelView");
        Intrinsics.checkParameterIsNotNull(focusEditText, "focusEditText");
        KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper = new KeyBoardPanelSwitchHelper(panelView, focusEditText);
        this.keyBoardPanelSwitchHelper = keyBoardPanelSwitchHelper;
        return keyBoardPanelSwitchHelper;
    }

    @Nullable
    public final KeyBoardPanelSwitchHelper getKeyBoardPanelSwitchHelper() {
        return this.keyBoardPanelSwitchHelper;
    }

    @NotNull
    public final KeyBoardStateHelper onKeyBoardShow(@NotNull Function2<? super Boolean, ? super Integer, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.onKeyBoardShowListener = listener;
        return this;
    }

    @NotNull
    public final KeyBoardStateHelper onNavBarChange(@NotNull Function2<? super Boolean, ? super Integer, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.onNavBarChangeListener = listener;
        return this;
    }

    public final void setKeyBoardPanelSwitchHelper(@Nullable KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper) {
        this.keyBoardPanelSwitchHelper = keyBoardPanelSwitchHelper;
    }
}
