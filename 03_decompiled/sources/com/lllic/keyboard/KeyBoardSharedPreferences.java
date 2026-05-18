package com.lllic.keyboard;

import android.content.Context;
import android.content.SharedPreferences;
import com.acse.ottn.p3;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0086\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lllic/keyboard/KeyBoardSharedPreferences;", "", "()V", "FILE_NAME", "", "KEY_KEYBOARD_HEIGHT", "sp", "Landroid/content/SharedPreferences;", p3.f, "", "context", "Landroid/content/Context;", "defaultHeight", "save", "", "keyboardHeight", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "keyboard_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class KeyBoardSharedPreferences {
    private static volatile SharedPreferences sp;
    public static final KeyBoardSharedPreferences INSTANCE = new KeyBoardSharedPreferences();
    private static final String FILE_NAME = FILE_NAME;
    private static final String FILE_NAME = FILE_NAME;
    private static final String KEY_KEYBOARD_HEIGHT = KEY_KEYBOARD_HEIGHT;
    private static final String KEY_KEYBOARD_HEIGHT = KEY_KEYBOARD_HEIGHT;

    private KeyBoardSharedPreferences() {
    }

    private final SharedPreferences with(Context context) {
        if (sp == null) {
            synchronized (KeyBoardSharedPreferences.class) {
                try {
                    if (sp == null) {
                        sp = context.getSharedPreferences(FILE_NAME, 0);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sp;
    }

    public final int get(@NotNull Context context, int defaultHeight) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        SharedPreferences with = with(context);
        if (with == null) {
            Intrinsics.throwNpe();
        }
        return with.getInt(KEY_KEYBOARD_HEIGHT, defaultHeight);
    }

    public final void save(@NotNull Context context, int keyboardHeight) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        SharedPreferences with = with(context);
        if (with == null) {
            Intrinsics.throwNpe();
        }
        with.edit().putInt(KEY_KEYBOARD_HEIGHT, keyboardHeight).apply();
    }
}
