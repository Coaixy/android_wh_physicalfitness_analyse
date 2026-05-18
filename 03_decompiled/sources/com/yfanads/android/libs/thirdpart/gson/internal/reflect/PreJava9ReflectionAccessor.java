package com.yfanads.android.libs.thirdpart.gson.internal.reflect;

import java.lang.reflect.AccessibleObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
final class PreJava9ReflectionAccessor extends ReflectionAccessor {
    @Override // com.yfanads.android.libs.thirdpart.gson.internal.reflect.ReflectionAccessor
    public void makeAccessible(AccessibleObject accessibleObject) {
        accessibleObject.setAccessible(true);
    }
}
