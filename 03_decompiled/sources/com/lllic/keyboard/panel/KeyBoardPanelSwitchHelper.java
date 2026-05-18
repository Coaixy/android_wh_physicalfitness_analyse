package com.lllic.keyboard.panel;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.huawei.openalliance.ad.constant.br;
import com.lllic.keyboard.KeyBoardUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\bJ\u0006\u0010&\u001a\u00020\u0019J\u0006\u0010'\u001a\u00020\u0019J\u0006\u0010(\u001a\u00020\fJ\u0015\u0010)\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0002\b*J\u0015\u0010+\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0002\b,J>\u0010-\u001a\u00020\u000026\u0010.\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0013J>\u0010/\u001a\u00020\u000026\u0010.\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0013JU\u00100\u001a\u00020\u00002M\u0010.\u001aI\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00190\u001bJ\u0015\u00101\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0002\b2J\u0010\u00103\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u00104\u001a\u00020\u0019H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000RW\u0010\u001a\u001aK\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u0010¨\u00065"}, d2 = {"Lcom/lllic/keyboard/panel/KeyBoardPanelSwitchHelper;", "", "panelView", "Lcom/lllic/keyboard/panel/IPanelLayout;", "editText", "Landroid/widget/EditText;", "(Lcom/lllic/keyboard/panel/IPanelLayout;Landroid/widget/EditText;)V", "clickSwitchBotton", "Landroid/view/View;", "getEditText", "()Landroid/widget/EditText;", "keyBoardPanelShowing", "", "getKeyBoardPanelShowing", "()Z", "setKeyBoardPanelShowing", "(Z)V", "needShowPanel", "onKeyBoardPanelShowListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", br.b.V, "", "height", "", "onKeyBoardPanelSwitchListener", "Lkotlin/Function3;", "isKeyBoard", "switchView", "panelShowing", "getPanelView", "()Lcom/lllic/keyboard/panel/IPanelLayout;", "reactKeyboardChange", "getReactKeyboardChange", "setReactKeyboardChange", "attachSwitch", "btSwitch", "hideKeyBoardPanel", "hidePanelLayout", "onBackPressed", "onKeyBoardClose", "onKeyBoardClose$keyboard_release", "onKeyBoardHeightChange", "onKeyBoardHeightChange$keyboard_release", "onKeyBoardPanelShow", br.f.s, "onKeyBoardPanelShowDelay", "onKeyBoardPanelSwitch", "onKeyBoardShow", "onKeyBoardShow$keyboard_release", "showPanelLayout", "switchKeyBoardPanel", "keyboard_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class KeyBoardPanelSwitchHelper {
    private View clickSwitchBotton;

    @NotNull
    private final EditText editText;
    private boolean keyBoardPanelShowing;
    private boolean needShowPanel;
    private Function2<? super Boolean, ? super Integer, Unit> onKeyBoardPanelShowListener;
    private Function3<? super Boolean, ? super Integer, ? super View, Unit> onKeyBoardPanelSwitchListener;
    private boolean panelShowing;

    @NotNull
    private final IPanelLayout panelView;
    private boolean reactKeyboardChange;

    public KeyBoardPanelSwitchHelper(@NotNull IPanelLayout panelView, @NotNull EditText editText) {
        Intrinsics.checkParameterIsNotNull(panelView, "panelView");
        Intrinsics.checkParameterIsNotNull(editText, "editText");
        this.panelView = panelView;
        this.editText = editText;
        this.reactKeyboardChange = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPanelLayout(int height) {
        this.needShowPanel = false;
        if (this.keyBoardPanelShowing) {
            this.panelView.showPanel(height, false);
        } else {
            this.keyBoardPanelShowing = true;
            Function2<? super Boolean, ? super Integer, Unit> function2 = this.onKeyBoardPanelShowListener;
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, Integer.valueOf(height));
            }
            this.panelView.showPanel(height, true);
        }
        this.panelShowing = true;
        Function3<? super Boolean, ? super Integer, ? super View, Unit> function3 = this.onKeyBoardPanelSwitchListener;
        if (function3 != null) {
            function3.invoke(Boolean.FALSE, Integer.valueOf(height), this.clickSwitchBotton);
        }
        this.clickSwitchBotton = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchKeyBoardPanel() {
        if (this.panelShowing) {
            this.needShowPanel = false;
            KeyBoardUtil.INSTANCE.showKeyboard(this.editText);
        } else {
            this.needShowPanel = true;
            KeyBoardUtil.INSTANCE.hideKeyboard(this.editText);
        }
    }

    @NotNull
    public final KeyBoardPanelSwitchHelper attachSwitch(@NotNull View btSwitch) {
        Intrinsics.checkParameterIsNotNull(btSwitch, "btSwitch");
        btSwitch.setOnClickListener(new View.OnClickListener() { // from class: com.lllic.keyboard.panel.KeyBoardPanelSwitchHelper$attachSwitch$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                KeyBoardPanelSwitchHelper.this.clickSwitchBotton = it;
                if (KeyBoardPanelSwitchHelper.this.getKeyBoardPanelShowing()) {
                    KeyBoardPanelSwitchHelper.this.switchKeyBoardPanel();
                    return;
                }
                KeyBoardPanelSwitchHelper keyBoardPanelSwitchHelper = KeyBoardPanelSwitchHelper.this;
                KeyBoardUtil keyBoardUtil = KeyBoardUtil.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                Context context = it.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "it.context");
                keyBoardPanelSwitchHelper.showPanelLayout(keyBoardUtil.getKeyboardHeight(context));
            }
        });
        return this;
    }

    @NotNull
    public final EditText getEditText() {
        return this.editText;
    }

    public final boolean getKeyBoardPanelShowing() {
        return this.keyBoardPanelShowing;
    }

    @NotNull
    public final IPanelLayout getPanelView() {
        return this.panelView;
    }

    public final boolean getReactKeyboardChange() {
        return this.reactKeyboardChange;
    }

    public final void hideKeyBoardPanel() {
        if (!this.panelShowing) {
            KeyBoardUtil.INSTANCE.hideKeyboard(this.editText);
            return;
        }
        this.panelView.closePanel(0, true);
        this.keyBoardPanelShowing = false;
        this.panelShowing = false;
        Function2<? super Boolean, ? super Integer, Unit> function2 = this.onKeyBoardPanelShowListener;
        if (function2 != null) {
            Boolean bool = Boolean.FALSE;
            KeyBoardUtil keyBoardUtil = KeyBoardUtil.INSTANCE;
            Context context = this.editText.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "editText.context");
            function2.invoke(bool, Integer.valueOf(keyBoardUtil.getKeyboardHeight(context)));
        }
    }

    public final void hidePanelLayout() {
        KeyBoardUtil keyBoardUtil = KeyBoardUtil.INSTANCE;
        Context context = this.editText.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "editText.context");
        int keyboardHeight = keyBoardUtil.getKeyboardHeight(context);
        this.panelView.closePanel(keyboardHeight, true);
        this.keyBoardPanelShowing = false;
        this.panelShowing = false;
        Function2<? super Boolean, ? super Integer, Unit> function2 = this.onKeyBoardPanelShowListener;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, Integer.valueOf(keyboardHeight));
        }
    }

    public final boolean onBackPressed() {
        if (!this.panelShowing) {
            return false;
        }
        hidePanelLayout();
        return true;
    }

    public final void onKeyBoardClose$keyboard_release(int height) {
        if (this.reactKeyboardChange) {
            if (this.needShowPanel) {
                showPanelLayout(height);
            } else {
                hidePanelLayout();
            }
            this.clickSwitchBotton = null;
        }
    }

    public final void onKeyBoardHeightChange$keyboard_release(int height) {
        if (this.reactKeyboardChange) {
            this.panelView.placeHolderOnKeyBoardShow(height, false);
        }
    }

    @NotNull
    public final KeyBoardPanelSwitchHelper onKeyBoardPanelShow(@NotNull Function2<? super Boolean, ? super Integer, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.onKeyBoardPanelShowListener = listener;
        return this;
    }

    @NotNull
    public final KeyBoardPanelSwitchHelper onKeyBoardPanelShowDelay(@NotNull Function2<? super Boolean, ? super Integer, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.panelView.setOnKeyBoardPanelShowDelayListener(listener);
        return this;
    }

    @NotNull
    public final KeyBoardPanelSwitchHelper onKeyBoardPanelSwitch(@NotNull Function3<? super Boolean, ? super Integer, ? super View, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.onKeyBoardPanelSwitchListener = listener;
        return this;
    }

    public final void onKeyBoardShow$keyboard_release(int height) {
        if (this.reactKeyboardChange) {
            if (this.keyBoardPanelShowing) {
                this.panelView.placeHolderOnKeyBoardShow(height, false);
            } else {
                this.panelView.placeHolderOnKeyBoardShow(height, true);
                Function2<? super Boolean, ? super Integer, Unit> function2 = this.onKeyBoardPanelShowListener;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, Integer.valueOf(height));
                }
            }
            Function3<? super Boolean, ? super Integer, ? super View, Unit> function3 = this.onKeyBoardPanelSwitchListener;
            if (function3 != null) {
                function3.invoke(Boolean.TRUE, Integer.valueOf(height), this.clickSwitchBotton);
            }
            this.clickSwitchBotton = null;
            this.panelShowing = false;
            this.keyBoardPanelShowing = true;
        }
    }

    public final void setKeyBoardPanelShowing(boolean z) {
        this.keyBoardPanelShowing = z;
    }

    public final void setReactKeyboardChange(boolean z) {
        this.reactKeyboardChange = z;
    }
}
