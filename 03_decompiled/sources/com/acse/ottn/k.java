package com.acse.ottn;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static final int b = 0;
    public static final int d = 0;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 5;
    public static final int l = 6;
    public static final int m = 7;
    public static final int n = 0;
    public static final int o = 0;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f2040a = {android.R.attr.ordering};
    public static final int[] c = {android.R.attr.propertyName};
    public static final int[] e = {android.R.attr.interpolator, android.R.attr.duration, android.R.attr.startOffset, android.R.attr.repeatCount, android.R.attr.repeatMode, android.R.attr.valueFrom, android.R.attr.valueTo, android.R.attr.valueType};

    public static j a(Context context, int i2) throws Resources.NotFoundException {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                xmlResourceParser = context.getResources().getAnimation(i2);
                return a(context, (XmlPullParser) xmlResourceParser);
            } catch (IOException e2) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i2));
                notFoundException.initCause(e2);
                throw notFoundException;
            } catch (XmlPullParserException e3) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i2));
                notFoundException2.initCause(e3);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    public static j a(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return a(context, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0);
    }

    public static j a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, n nVar, int i2) throws XmlPullParserException, IOException {
        int i3;
        int depth = xmlPullParser.getDepth();
        ArrayList arrayList = null;
        j jVar = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if (name.equals("objectAnimator")) {
                        jVar = a(context, attributeSet);
                    } else if (name.equals("animator")) {
                        jVar = a(context, attributeSet, null);
                    } else if (name.equals(p3.h)) {
                        n nVar2 = new n();
                        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2040a);
                        TypedValue typedValue = new TypedValue();
                        obtainStyledAttributes.getValue(0, typedValue);
                        a(context, xmlPullParser, attributeSet, nVar2, typedValue.type == 16 ? typedValue.data : 0);
                        obtainStyledAttributes.recycle();
                        jVar = nVar2;
                    } else {
                        throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                    }
                    if (nVar != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(jVar);
                    }
                }
            }
        }
        if (nVar != null && arrayList != null) {
            j[] jVarArr = new j[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jVarArr[i3] = (j) it.next();
                i3++;
            }
            if (i2 == 0) {
                nVar.b(jVarArr);
            } else {
                nVar.a(jVarArr);
            }
        }
        return jVar;
    }

    public static z2 a(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        z2 z2Var = new z2();
        a(context, attributeSet, z2Var);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c);
        z2Var.b(obtainStyledAttributes.getString(0));
        obtainStyledAttributes.recycle();
        return z2Var;
    }

    public static r4 a(Context context, AttributeSet attributeSet, r4 r4Var) throws Resources.NotFoundException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        float f3;
        float f4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e);
        long j2 = obtainStyledAttributes.getInt(1, 0);
        long j3 = obtainStyledAttributes.getInt(2, 0);
        int i7 = obtainStyledAttributes.getInt(7, 0);
        r4 r4Var2 = r4Var == null ? new r4() : r4Var;
        boolean z = i7 == 0;
        TypedValue peekValue = obtainStyledAttributes.peekValue(5);
        boolean z2 = peekValue != null;
        int i8 = z2 ? peekValue.type : 0;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(6);
        boolean z3 = peekValue2 != null;
        int i9 = z3 ? peekValue2.type : 0;
        if ((z2 && i8 >= 28 && i8 <= 31) || (z3 && i9 >= 28 && i9 <= 31)) {
            r4Var2.a((q4) new s());
            z = false;
        }
        if (z) {
            if (z2) {
                if (i8 == 5) {
                    f3 = obtainStyledAttributes.getDimension(5, 0.0f);
                } else {
                    f3 = obtainStyledAttributes.getFloat(5, 0.0f);
                }
                if (z3) {
                    if (i9 == 5) {
                        f4 = obtainStyledAttributes.getDimension(6, 0.0f);
                    } else {
                        f4 = obtainStyledAttributes.getFloat(6, 0.0f);
                    }
                    i6 = 0;
                    r4Var2.b(f3, f4);
                } else {
                    i6 = 0;
                    r4Var2.b(f3);
                }
            } else {
                i6 = 0;
                if (i9 == 5) {
                    f2 = obtainStyledAttributes.getDimension(6, 0.0f);
                } else {
                    f2 = obtainStyledAttributes.getFloat(6, 0.0f);
                }
                r4Var2.b(f2);
            }
            i2 = i6;
        } else {
            if (z2) {
                if (i8 == 5) {
                    i4 = (int) obtainStyledAttributes.getDimension(5, 0.0f);
                } else if (i8 >= 28 && i8 <= 31) {
                    i4 = obtainStyledAttributes.getColor(5, 0);
                } else {
                    i4 = obtainStyledAttributes.getInt(5, 0);
                }
                if (z3) {
                    if (i9 == 5) {
                        i5 = (int) obtainStyledAttributes.getDimension(6, 0.0f);
                    } else if (i9 >= 28 && i9 <= 31) {
                        i5 = obtainStyledAttributes.getColor(6, 0);
                    } else {
                        i5 = obtainStyledAttributes.getInt(6, 0);
                    }
                    r4Var2.b(i4, i5);
                } else {
                    r4Var2.b(i4);
                }
            } else if (z3) {
                if (i9 == 5) {
                    i3 = (int) obtainStyledAttributes.getDimension(6, 0.0f);
                    i2 = 0;
                } else if (i9 >= 28 && i9 <= 31) {
                    i2 = 0;
                    i3 = obtainStyledAttributes.getColor(6, 0);
                } else {
                    i2 = 0;
                    i3 = obtainStyledAttributes.getInt(6, 0);
                }
                r4Var2.b(i3);
            }
            i2 = 0;
        }
        r4Var2.a(j2);
        r4Var2.b(j3);
        if (obtainStyledAttributes.hasValue(3)) {
            r4Var2.a(obtainStyledAttributes.getInt(3, i2));
        }
        if (obtainStyledAttributes.hasValue(4)) {
            r4Var2.b(obtainStyledAttributes.getInt(4, 1));
        }
        int resourceId = obtainStyledAttributes.getResourceId(i2, i2);
        if (resourceId > 0) {
            r4Var2.a(AnimationUtils.loadInterpolator(context, resourceId));
        }
        obtainStyledAttributes.recycle();
        return r4Var2;
    }
}
