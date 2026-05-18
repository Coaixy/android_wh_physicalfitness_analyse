package com.alibaba.fastjson.codegen;

import com.alipay.sdk.util.f;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.text.Typography;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ClassGen {
    protected Class<?> clazz;
    private String indent;
    private int indentCount;
    protected Appendable out;
    protected Type type;

    public ClassGen(Class<?> cls, Appendable appendable) {
        this(cls, null, appendable);
    }

    public void beginClass(String str) throws IOException {
        print("public class ");
        print(str);
        print(" implements ObjectDeserializer {");
        incrementIndent();
        println();
    }

    public void beginInit(String str) throws IOException {
        print("public ");
        print(str);
        println(" () {");
        incrementIndent();
    }

    public void decrementIndent() {
        this.indentCount--;
    }

    public void endClass() throws IOException {
        decrementIndent();
        println();
        print(f.d);
        println();
    }

    public void endInit() throws IOException {
        decrementIndent();
        print(f.d);
        println();
    }

    public abstract void gen() throws IOException;

    public void genField(String str, Class<?> cls) throws IOException {
        if (cls == char[].class) {
            print("char[]");
        }
        print(PPSLabelView.Code);
        print(str);
        println(";");
    }

    public void incrementIndent() {
        this.indentCount++;
    }

    public void print(String str) throws IOException {
        this.out.append(str);
    }

    public void printClassName(Class<?> cls) throws IOException {
        print(cls.getName().replace(Typography.dollar, '.'));
    }

    public void printIndent() throws IOException {
        for (int i = 0; i < this.indentCount; i++) {
            print(this.indent);
        }
    }

    public void printPackage() throws IOException {
        print("package ");
        print(this.clazz.getPackage().getName());
        println(";");
    }

    public void println() throws IOException {
        this.out.append("\n");
        printIndent();
    }

    public ClassGen(Class<?> cls, Type type, Appendable appendable) {
        this.indent = "\t";
        this.indentCount = 0;
        this.clazz = cls;
        this.type = type;
        this.out = appendable;
    }

    public void println(String str) throws IOException {
        this.out.append(str);
        this.out.append("\n");
        printIndent();
    }
}
