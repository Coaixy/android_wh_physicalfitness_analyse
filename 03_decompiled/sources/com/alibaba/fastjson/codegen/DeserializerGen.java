package com.alibaba.fastjson.codegen;

import com.alibaba.fastjson.util.DeserializeBeanInfo;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.alipay.sdk.util.f;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DeserializerGen extends ClassGen {
    private DeserializeBeanInfo beanInfo;
    private String genClassName;

    public DeserializerGen(Class<?> cls, Appendable appendable) {
        super(cls, appendable);
    }

    private void genBatchSet(List<FieldInfo> list, boolean z) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            FieldInfo fieldInfo = list.get(i);
            String str = "_asm_flag_" + (i / 32);
            if (z) {
                print("if ((");
                print(str);
                print(" & ");
                print(Integer.toString(1 << i));
                print(") != 0) {");
                println();
                incrementIndent();
            }
            if (fieldInfo.getMethod() != null) {
                print("\tinstance.");
                print(fieldInfo.getMethod().getName());
                print("(");
                printFieldVarName(fieldInfo);
                println(");");
            } else {
                print("\tinstance.");
                print(fieldInfo.getField().getName());
                print(" = ");
                printFieldVarName(fieldInfo);
                println(";");
            }
            if (z) {
                decrementIndent();
                println();
                println(f.d);
            }
        }
    }

    private void genEndCheck() throws IOException {
        println("if (matchedCount <= 0 || lexer.token() != JSONToken.RBRACE) {");
        println("\trestFlag = true;");
        println("} else if (lexer.token() == JSONToken.COMMA) {");
        println("\tlexer.nextToken();");
        println(f.d);
    }

    private void genSetFlag(int i) throws IOException {
        print("_asm_flag_" + (i / 32));
        print(" |= ");
        print(Integer.toString(1 << i));
        print(";");
        println();
    }

    private void printFieldDeser(FieldInfo fieldInfo) throws IOException {
        print(fieldInfo.getName());
        print("_gen_deser__");
    }

    private void printFieldPrefix(FieldInfo fieldInfo) throws IOException {
        print(fieldInfo.getName());
        print("_gen_prefix__");
    }

    private void printFieldVarEnumName(FieldInfo fieldInfo) throws IOException {
        print(fieldInfo.getName());
        print("_gen_enum_name");
    }

    private void printFieldVarName(FieldInfo fieldInfo) throws IOException {
        print(fieldInfo.getName());
        print("_gen");
    }

    private void printListFieldItemDeser(FieldInfo fieldInfo) throws IOException {
        print(fieldInfo.getName());
        print("_gen_list_item_deser__");
    }

    private void printListFieldItemType(FieldInfo fieldInfo) throws IOException {
        print(fieldInfo.getName());
        print("_gen_list_item_type__");
    }

    @Override // com.alibaba.fastjson.codegen.ClassGen
    public void gen() throws IOException {
        this.beanInfo = DeserializeBeanInfo.computeSetters(this.clazz, this.type);
        this.genClassName = this.clazz.getSimpleName() + "GenDecoder";
        print("package ");
        print(this.clazz.getPackage().getName());
        println(";");
        println();
        println("import java.lang.reflect.Type;");
        println();
        println("import com.alibaba.fastjson.parser.DefaultJSONParser;");
        println("import com.alibaba.fastjson.parser.DefaultJSONParser.ResolveTask;");
        println("import com.alibaba.fastjson.parser.ParserConfig;");
        println("import com.alibaba.fastjson.parser.Feature;");
        println("import com.alibaba.fastjson.parser.JSONLexerBase;");
        println("import com.alibaba.fastjson.parser.JSONToken;");
        println("import com.alibaba.fastjson.parser.ParseContext;");
        println("import com.alibaba.fastjson.parser.deserializer.ASMJavaBeanDeserializer;");
        println("import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;");
        println();
        print("public class ");
        print(this.genClassName);
        print(" extends ASMJavaBeanDeserializer implements ObjectDeserializer {");
        incrementIndent();
        println();
        genConstructor();
        genCreateInstance();
        genDeserialze();
        endClass();
    }

    public void genConstructor() throws IOException {
        int size = this.beanInfo.getFieldList().size();
        for (int i = 0; i < size; i++) {
            FieldInfo fieldInfo = this.beanInfo.getFieldList().get(i);
            print("private char[] ");
            printFieldPrefix(fieldInfo);
            print(" = \"\\\"");
            print(fieldInfo.getName());
            print("\\\":\".toCharArray();");
            println();
        }
        println();
        int size2 = this.beanInfo.getFieldList().size();
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            FieldInfo fieldInfo2 = this.beanInfo.getFieldList().get(i2);
            Class<?> fieldClass = fieldInfo2.getFieldClass();
            if (!fieldClass.isPrimitive() && !fieldClass.isEnum()) {
                print("private ObjectDeserializer ");
                if (Collection.class.isAssignableFrom(fieldClass)) {
                    printListFieldItemDeser(fieldInfo2);
                } else {
                    printFieldDeser(fieldInfo2);
                }
                println(";");
                if (Collection.class.isAssignableFrom(fieldClass)) {
                    print("private Type ");
                    printListFieldItemType(fieldInfo2);
                    print(" = ");
                    printClassName(TypeUtils.getCollectionItemClass(fieldInfo2.getFieldType()));
                    println(".class;");
                }
                z = true;
            }
        }
        if (z) {
            println();
        }
        print("public ");
        print(this.genClassName);
        print(" (ParserConfig config, Class clazz) {");
        incrementIndent();
        println();
        println("super(config, clazz);");
        decrementIndent();
        println();
        print(f.d);
        println();
    }

    public void genCreateInstance() throws IOException {
        println();
        print("public Object createInstance(DefaultJSONParser parser, Type type) {");
        incrementIndent();
        println();
        print("return new ");
        print(this.clazz.getSimpleName());
        print("();");
        println();
        decrementIndent();
        println();
        print(f.d);
    }

    public void genDeserialze() throws IOException {
        if (this.beanInfo.getFieldList().size() == 0) {
            return;
        }
        Iterator<FieldInfo> it = this.beanInfo.getFieldList().iterator();
        while (true) {
            if (!it.hasNext()) {
                ArrayList arrayList = new ArrayList(this.beanInfo.getFieldList());
                Collections.sort(arrayList);
                println();
                print("public Object deserialze(DefaultJSONParser parser, Type type, Object fieldName) {");
                incrementIndent();
                println();
                println("JSONLexerBase lexer = (JSONLexerBase) parser.getLexer();");
                println();
                println("if (!lexer.isEnabled(Feature.SortFeidFastMatch)) {");
                println("\treturn super.deserialze(parser, type, fieldName);");
                println(f.d);
                println();
                println("if (isSupportArrayToBean(lexer)) {");
                println("\t// deserialzeArrayMapping");
                println(f.d);
                println();
                println("if (lexer.scanType(\"Department\") == JSONLexerBase.NOT_MATCH) {");
                println("\treturn super.deserialze(parser, type, fieldName);");
                println(f.d);
                println();
                println("ParseContext mark_context = parser.getContext();");
                println("int matchedCount = 0;");
                print(this.clazz.getSimpleName());
                print(" instance = ");
                if (Modifier.isPublic(this.beanInfo.getDefaultConstructor().getModifiers())) {
                    print("new ");
                    print(this.clazz.getSimpleName());
                    println("();");
                } else {
                    print("(");
                    print(this.clazz.getSimpleName());
                    print(") createInstance(parser);");
                }
                println();
                println("ParseContext context = parser.getContext();");
                println("ParseContext childContext = parser.setContext(context, instance, fieldName);");
                println();
                println("if (lexer.matchStat == JSONLexerBase.END) {");
                println("\treturn instance;");
                println(f.d);
                println();
                println("int matchStat = 0;");
                int size = arrayList.size();
                for (int i = 0; i < size; i += 32) {
                    print("int _asm_flag_");
                    print(Integer.toString(i / 32));
                    println(" = 0;");
                }
                for (int i2 = 0; i2 < size; i2++) {
                    FieldInfo fieldInfo = arrayList.get(i2);
                    Class<?> fieldClass = fieldInfo.getFieldClass();
                    if (fieldClass == Boolean.TYPE) {
                        print("boolean ");
                        printFieldVarName(fieldInfo);
                        println(" = false;");
                    } else if (fieldClass == Byte.TYPE || fieldClass == Short.TYPE || fieldClass == Integer.TYPE || fieldClass == Long.TYPE || fieldClass == Float.TYPE || fieldClass == Double.TYPE) {
                        print(fieldClass.getSimpleName());
                        print(PPSLabelView.Code);
                        printFieldVarName(fieldInfo);
                        println(" = 0;");
                    } else if (fieldClass == String.class) {
                        print("String ");
                        printFieldVarName(fieldInfo);
                        println(";");
                        println("if (lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {");
                        print("\t");
                        printFieldVarName(fieldInfo);
                        println(" = lexer.stringDefaultValue();");
                        print("\t");
                        genSetFlag(i2);
                        println("} else {");
                        print("\t");
                        printFieldVarName(fieldInfo);
                        println(" = null;");
                        println(f.d);
                    } else {
                        printClassName(fieldClass);
                        print(PPSLabelView.Code);
                        printFieldVarName(fieldInfo);
                        print(" = null;");
                        println();
                    }
                }
                println("boolean endFlag = false, restFlag = false;");
                println();
                for (int i3 = 0; i3 < size; i3++) {
                    print("if ((!endFlag) && (!restFlag)) {");
                    incrementIndent();
                    println();
                    FieldInfo fieldInfo2 = arrayList.get(i3);
                    Class<?> fieldClass2 = fieldInfo2.getFieldClass();
                    Type fieldType = fieldInfo2.getFieldType();
                    if (fieldClass2 == Boolean.TYPE) {
                        printFieldVarName(fieldInfo2);
                        print(" = lexer.scanFieldBoolean(");
                        printFieldPrefix(fieldInfo2);
                        println(");");
                    } else if (fieldClass2 == Byte.TYPE || fieldClass2 == Short.TYPE || fieldClass2 == Integer.TYPE) {
                        printFieldVarName(fieldInfo2);
                        print(" = lexer.scanFieldInt(");
                        printFieldPrefix(fieldInfo2);
                        println(");");
                    } else if (fieldClass2 == Long.TYPE) {
                        printFieldVarName(fieldInfo2);
                        print(" = lexer.scanFieldLong(");
                        printFieldPrefix(fieldInfo2);
                        println(");");
                    } else if (fieldClass2 == Float.TYPE) {
                        printFieldVarName(fieldInfo2);
                        print(" = lexer.scanFieldFloat(");
                        printFieldPrefix(fieldInfo2);
                        println(");");
                    } else if (fieldClass2 == Double.TYPE) {
                        printFieldVarName(fieldInfo2);
                        print(" = lexer.scanFieldDouble(");
                        printFieldPrefix(fieldInfo2);
                        println(");");
                    } else if (fieldClass2 == String.class) {
                        printFieldVarName(fieldInfo2);
                        print(" = lexer.scanFieldString(");
                        printFieldPrefix(fieldInfo2);
                        println(");");
                    } else if (fieldClass2.isEnum()) {
                        print("String ");
                        printFieldVarEnumName(fieldInfo2);
                        print(" = lexer.scanFieldSymbol(");
                        printFieldPrefix(fieldInfo2);
                        println(", parser.getSymbolTable());");
                        print("if (");
                        printFieldVarEnumName(fieldInfo2);
                        println(" == null) {");
                        print("\t");
                        printFieldVarName(fieldInfo2);
                        print(" = ");
                        printClassName(fieldClass2);
                        print(".valueOf(");
                        printFieldVarEnumName(fieldInfo2);
                        println(");");
                        println(f.d);
                    } else if (Collection.class.isAssignableFrom(fieldClass2)) {
                        Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(fieldType);
                        if (collectionItemClass == String.class) {
                            printFieldVarName(fieldInfo2);
                            print(" = (");
                            printClassName(fieldClass2);
                            print(") lexer.scanFieldStringArray(");
                            printFieldPrefix(fieldInfo2);
                            print(", ");
                            printClassName(fieldClass2);
                            print(".class);");
                            println();
                        } else {
                            genDeserialzeList(fieldInfo2, i3, collectionItemClass);
                            if (i3 == size - 1) {
                                genEndCheck();
                            }
                        }
                    } else {
                        genDeserialzeObject(fieldInfo2, i3);
                        if (i3 == size - 1) {
                            genEndCheck();
                        }
                    }
                    println("if(lexer.matchStat > 0) {");
                    print("\t");
                    genSetFlag(i3);
                    println("\tmatchedCount++;");
                    println(f.d);
                    println("if(lexer.matchStat == JSONLexerBase.NOT_MATCH) {");
                    println("\trestFlag = true;");
                    println(f.d);
                    println("if(lexer.matchStat != JSONLexerBase.END) {");
                    println("\tendFlag = true;");
                    println(f.d);
                    decrementIndent();
                    println();
                    println(f.d);
                }
                genBatchSet(arrayList, true);
                println();
                println("if (restFlag) {");
                println("\treturn super.parseRest(parser, type, fieldName, instance);");
                println(f.d);
                println();
                print("return instance;");
                println();
                decrementIndent();
                println();
                print(f.d);
                return;
            }
            FieldInfo next = it.next();
            Class<?> fieldClass3 = next.getFieldClass();
            Type fieldType2 = next.getFieldType();
            if (fieldClass3 == Character.TYPE) {
                return;
            }
            if (Collection.class.isAssignableFrom(fieldClass3) && (!(fieldType2 instanceof ParameterizedType) || !(((ParameterizedType) fieldType2).getActualTypeArguments()[0] instanceof Class))) {
                return;
            }
        }
    }

    public void genDeserialzeList(FieldInfo fieldInfo, int i, Class<?> cls) throws IOException {
        print("if (lexer.matchField(");
        printFieldPrefix(fieldInfo);
        print(")) {");
        println();
        print("\t");
        genSetFlag(i);
        println("\tif (lexer.token() == JSONToken.NULL) {");
        println("\t\tlexer.nextToken(JSONToken.COMMA);");
        println("\t} else {");
        println("\t\tif (lexer.token() == JSONToken.LBRACKET) {");
        print("\t\t\tif(");
        printListFieldItemDeser(fieldInfo);
        print(" == null) {");
        println();
        print("\t\t\t\t");
        printListFieldItemDeser(fieldInfo);
        print(" = parser.getConfig().getDeserializer(");
        printClassName(cls);
        print(".class);");
        println();
        print("\t\t\t}");
        println();
        print("\t\t\tfinal int fastMatchToken = ");
        printListFieldItemDeser(fieldInfo);
        print(".getFastMatchToken();");
        println();
        println("\t\t\tlexer.nextToken(fastMatchToken);");
        print("\t\t\t");
        printFieldVarName(fieldInfo);
        print(" = ");
        Class<?> fieldClass = fieldInfo.getFieldClass();
        if (fieldClass.isAssignableFrom(ArrayList.class)) {
            print("new java.util.ArrayList();");
        } else if (fieldClass.isAssignableFrom(LinkedList.class)) {
            print("new java.util.LinkedList();");
        } else if (fieldClass.isAssignableFrom(HashSet.class)) {
            print("new java.util.HashSet();");
        } else if (fieldClass.isAssignableFrom(TreeSet.class)) {
            print("new java.util.TreeSet();");
        } else {
            print("new ");
            printClassName(fieldClass);
            print("();");
        }
        println();
        println("\t\t\tParseContext listContext = parser.getContext();");
        print("\t\t\tparser.setContext(");
        printFieldVarName(fieldInfo);
        print(", \"");
        print(fieldInfo.getName());
        print("\");");
        println();
        println();
        println("\t\t\tfor(int i = 0; ;++i) {");
        println("\t\t\t\tif (lexer.token() == JSONToken.RBRACKET) {");
        println("\t\t\t\t\tbreak;");
        println("\t\t\t\t}");
        print("\t\t\t\t");
        printClassName(cls);
        print(" itemValue = ");
        printListFieldItemDeser(fieldInfo);
        print(".deserialze(parser, ");
        printListFieldItemType(fieldInfo);
        println(", i);");
        print("\t\t\t\t");
        printFieldVarName(fieldInfo);
        println(".add(itemValue);");
        print("\t\t\t\tparser.checkListResolve(");
        printFieldVarName(fieldInfo);
        println(");");
        println("\t\t\t\tif (lexer.token() == JSONToken.COMMA) {");
        println("\t\t\t\t\tlexer.nextToken(fastMatchToken);");
        println("\t\t\t\t}");
        println("\t\t\t}");
        println("\t\t\tparser.setContext(listContext);");
        println("\t\t\tif (lexer.token() != JSONToken.RBRACKET) {");
        println("\t\t\t\trestFlag = true;");
        println("\t\t\t}");
        println("\t\t\tlexer.nextToken(JSONToken.COMMA);");
        println();
        println("\t\t} else {");
        println("\t\t\trestFlag = true;");
        println("\t\t}");
        println("\t}");
        println(f.d);
    }

    public void genDeserialzeObject(FieldInfo fieldInfo, int i) throws IOException {
        print("if (lexer.matchField(");
        printFieldPrefix(fieldInfo);
        print(")) {");
        println();
        print("\t");
        genSetFlag(i);
        println("\tmatchedCount++;");
        print("if (");
        printFieldDeser(fieldInfo);
        print(" == null) {");
        println();
        print("\t");
        printFieldDeser(fieldInfo);
        print(" = parser.getConfig().getDeserializer(");
        printClassName(fieldInfo.getFieldClass());
        println(".class);");
        println(f.d);
        print("\t");
        printFieldDeser(fieldInfo);
        print(".deserialze(parser, ");
        if (fieldInfo.getFieldType() instanceof Class) {
            printClassName(fieldInfo.getFieldClass());
            print(".class");
        } else {
            print("getFieldType(\"");
            println(fieldInfo.getName());
            print("\")");
        }
        print(",\"");
        print(fieldInfo.getName());
        println("\");");
        println("\tif(parser.getResolveStatus() == DefaultJSONParser.NeedToResolve) {");
        println("\t\tResolveTask resolveTask = parser.getLastResolveTask();");
        println("\t\tresolveTask.setOwnerContext(parser.getContext());");
        print("\t\tresolveTask.setFieldDeserializer(this.getFieldDeserializer(\"");
        print(fieldInfo.getName());
        println("\"));");
        println("\t\tparser.setResolveStatus(DefaultJSONParser.NONE);");
        println("\t}");
        println(f.d);
    }
}
