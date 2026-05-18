package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.CollectionResolveFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ListResolveFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.MapResolveFieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DefaultJSONParser extends AbstractJSONParser implements Closeable {
    public static final int NONE = 0;
    public static final int NeedToResolve = 1;
    public static final int TypeNameRedirect = 2;
    private static final Set<Class<?>> primitiveClasses;
    protected ParserConfig config;
    protected ParseContext context;
    private ParseContext[] contextArray;
    private int contextArrayIndex;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    private List<ExtraProcessor> extraProcessors;
    private List<ExtraTypeProvider> extraTypeProviders;
    protected final Object input;
    protected final JSONLexer lexer;
    private int resolveStatus;
    private List<ResolveTask> resolveTaskList;
    protected final SymbolTable symbolTable;

    public static class ResolveTask {
        private final ParseContext context;
        private FieldDeserializer fieldDeserializer;
        private ParseContext ownerContext;
        private final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }

        public ParseContext getContext() {
            return this.context;
        }

        public FieldDeserializer getFieldDeserializer() {
            return this.fieldDeserializer;
        }

        public ParseContext getOwnerContext() {
            return this.ownerContext;
        }

        public String getReferenceValue() {
            return this.referenceValue;
        }

        public void setFieldDeserializer(FieldDeserializer fieldDeserializer) {
            this.fieldDeserializer = fieldDeserializer;
        }

        public void setOwnerContext(ParseContext parseContext) {
            this.ownerContext = parseContext;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        primitiveClasses = hashSet;
        hashSet.add(Boolean.TYPE);
        hashSet.add(Byte.TYPE);
        hashSet.add(Short.TYPE);
        hashSet.add(Integer.TYPE);
        hashSet.add(Long.TYPE);
        hashSet.add(Float.TYPE);
        hashSet.add(Double.TYPE);
        hashSet.add(Boolean.class);
        hashSet.add(Byte.class);
        hashSet.add(Short.class);
        hashSet.add(Integer.class);
        hashSet.add(Long.class);
        hashSet.add(Float.class);
        hashSet.add(Double.class);
        hashSet.add(BigInteger.class);
        hashSet.add(BigDecimal.class);
        hashSet.add(String.class);
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
    }

    private void addContext(ParseContext parseContext) {
        int i = this.contextArrayIndex;
        this.contextArrayIndex = i + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (i >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        this.contextArray[i] = parseContext;
    }

    public final void accept(int i) {
        JSONLexer lexer = getLexer();
        if (lexer.token() == i) {
            lexer.nextToken();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(lexer.token()));
    }

    public void acceptType(String str) {
        JSONLexer jSONLexer = this.lexer;
        jSONLexer.nextTokenWithColon();
        if (jSONLexer.token() != 4) {
            throw new JSONException("type not match error");
        }
        if (!str.equals(jSONLexer.stringVal())) {
            throw new JSONException("type not match error");
        }
        jSONLexer.nextToken();
        if (jSONLexer.token() == 16) {
            jSONLexer.nextToken();
        }
    }

    public void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    public void checkListResolve(Collection collection) {
        if (this.resolveStatus == 1) {
            if (!(collection instanceof List)) {
                ResolveTask lastResolveTask = getLastResolveTask();
                lastResolveTask.setFieldDeserializer(new CollectionResolveFieldDeserializer(this, collection));
                lastResolveTask.setOwnerContext(this.context);
                setResolveStatus(0);
                return;
            }
            int size = collection.size() - 1;
            ResolveTask lastResolveTask2 = getLastResolveTask();
            lastResolveTask2.setFieldDeserializer(new ListResolveFieldDeserializer(this, (List) collection, size));
            lastResolveTask2.setOwnerContext(this.context);
            setResolveStatus(0);
        }
    }

    public void checkMapResolve(Map map, String str) {
        if (this.resolveStatus == 1) {
            MapResolveFieldDeserializer mapResolveFieldDeserializer = new MapResolveFieldDeserializer(map, str);
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.setFieldDeserializer(mapResolveFieldDeserializer);
            lastResolveTask.setOwnerContext(this.context);
            setResolveStatus(0);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer lexer = getLexer();
        try {
            if (isEnabled(Feature.AutoCloseSource) && lexer.token() != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.name(lexer.token()));
            }
        } finally {
            lexer.close();
        }
    }

    public void config(Feature feature, boolean z) {
        getLexer().config(feature, z);
    }

    public ParserConfig getConfig() {
        return this.config;
    }

    public ParseContext getContext() {
        return this.context;
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            this.dateFormat = new SimpleDateFormat(this.dateFormatPattern);
        }
        return this.dateFormat;
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraProcessor> getExtraProcessorsDirect() {
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public List<ExtraTypeProvider> getExtraTypeProvidersDirect() {
        return this.extraTypeProviders;
    }

    public String getInput() {
        Object obj = this.input;
        return obj instanceof char[] ? new String((char[]) obj) : obj.toString();
    }

    public ResolveTask getLastResolveTask() {
        return this.resolveTaskList.get(r0.size() - 1);
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public Object getObject(String str) {
        for (int i = 0; i < this.contextArrayIndex; i++) {
            if (str.equals(this.contextArray[i].getPath())) {
                return this.contextArray[i].getObject();
            }
        }
        return null;
    }

    public int getResolveStatus() {
        return this.resolveStatus;
    }

    public List<ResolveTask> getResolveTaskList() {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        return this.resolveTaskList;
    }

    public List<ResolveTask> getResolveTaskListDirect() {
        return this.resolveTaskList;
    }

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public void handleResovleTask(Object obj) {
        List<ResolveTask> list = this.resolveTaskList;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveTask resolveTask = this.resolveTaskList.get(i);
            FieldDeserializer fieldDeserializer = resolveTask.getFieldDeserializer();
            if (fieldDeserializer != null) {
                Object object = resolveTask.getOwnerContext() != null ? resolveTask.getOwnerContext().getObject() : null;
                String referenceValue = resolveTask.getReferenceValue();
                fieldDeserializer.setValue(object, referenceValue.startsWith("$") ? getObject(referenceValue) : resolveTask.getContext().getObject());
            }
        }
    }

    public boolean isEnabled(Feature feature) {
        return getLexer().isEnabled(feature);
    }

    public Object parse() {
        return parse(null);
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public Object parseArrayWithType(Type type) {
        if (this.lexer.token() == 8) {
            this.lexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length != 1) {
            throw new JSONException("not support type " + type);
        }
        Type type2 = actualTypeArguments[0];
        if (type2 instanceof Class) {
            ArrayList arrayList = new ArrayList();
            parseArray((Class<?>) type2, (Collection) arrayList);
            return arrayList;
        }
        if (type2 instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type2;
            Type type3 = wildcardType.getUpperBounds()[0];
            if (!Object.class.equals(type3)) {
                ArrayList arrayList2 = new ArrayList();
                parseArray((Class<?>) type3, (Collection) arrayList2);
                return arrayList2;
            }
            if (wildcardType.getLowerBounds().length == 0) {
                return parse();
            }
            throw new JSONException("not support type : " + type);
        }
        if (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 1) {
                throw new JSONException("not support : " + typeVariable);
            }
            Type type4 = bounds[0];
            if (type4 instanceof Class) {
                ArrayList arrayList3 = new ArrayList();
                parseArray((Class<?>) type4, (Collection) arrayList3);
                return arrayList3;
            }
        }
        if (type2 instanceof ParameterizedType) {
            ArrayList arrayList4 = new ArrayList();
            parseArray((ParameterizedType) type2, arrayList4);
            return arrayList4;
        }
        throw new JSONException("TODO : " + type);
    }

    public Object parseKey() {
        if (this.lexer.token() != 18) {
            return parse(null);
        }
        String stringVal = this.lexer.stringVal();
        this.lexer.nextToken(16);
        return stringVal;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x01c8, code lost:
    
        r3.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01d1, code lost:
    
        if (r3.token() != 13) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x01d3, code lost:
    
        r3.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x01d6, code lost:
    
        r0 = r17.config.getDeserializer(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x01de, code lost:
    
        if ((r0 instanceof com.alibaba.fastjson.parser.deserializer.ASMJavaBeanDeserializer) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x01e0, code lost:
    
        r0 = ((com.alibaba.fastjson.parser.deserializer.ASMJavaBeanDeserializer) r0).createInstance(r17, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x01f5, code lost:
    
        if (r0 != null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x01f9, code lost:
    
        if (r6 != java.lang.Cloneable.class) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x01fb, code lost:
    
        r0 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0201, code lost:
    
        r0 = r6.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0208, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x01eb, code lost:
    
        if ((r0 instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x01ed, code lost:
    
        r0 = ((com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) r0).createInstance(r17, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x01f4, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x01e7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0210, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0211, code lost:
    
        setResolveStatus(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0217, code lost:
    
        if (r17.context == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x021b, code lost:
    
        if ((r19 instanceof java.lang.Integer) != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x021d, code lost:
    
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x022d, code lost:
    
        return r17.config.getDeserializer(r6).deserialze(r17, r6, r19);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0195 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:14:0x0046, B:17:0x0059, B:21:0x0078, B:25:0x0195, B:26:0x019b, B:28:0x01a8, B:184:0x01b0, B:186:0x01be, B:189:0x01c8, B:191:0x01d3, B:193:0x01d6, B:195:0x01e0, B:199:0x01fb, B:200:0x0201, B:203:0x01e9, B:205:0x01ed, B:209:0x0209, B:210:0x0210, B:211:0x0211, B:213:0x0219, B:215:0x021d, B:216:0x0220, B:33:0x0232, B:36:0x023a, B:38:0x0244, B:40:0x0253, B:42:0x0259, B:44:0x0265, B:47:0x026a, B:49:0x0270, B:50:0x02d5, B:52:0x02db, B:55:0x02e4, B:56:0x02e9, B:59:0x027b, B:61:0x0283, B:63:0x028d, B:64:0x0292, B:65:0x029e, B:68:0x02a7, B:70:0x02ad, B:72:0x02b2, B:74:0x02b8, B:75:0x02bd, B:76:0x02c9, B:77:0x02ea, B:78:0x0308, B:80:0x030b, B:81:0x030f, B:86:0x031c, B:89:0x0326, B:91:0x0335, B:93:0x0340, B:94:0x0348, B:95:0x034b, B:96:0x0375, B:98:0x037e, B:105:0x0387, B:108:0x0397, B:109:0x03b5, B:113:0x0359, B:115:0x0363, B:116:0x0372, B:117:0x0368, B:122:0x03ba, B:131:0x03d0, B:124:0x03d7, B:128:0x03e1, B:129:0x03e6, B:136:0x03eb, B:138:0x03f0, B:141:0x03fd, B:143:0x040a, B:144:0x0410, B:147:0x0418, B:148:0x041b, B:150:0x0428, B:152:0x0435, B:153:0x0438, B:163:0x0440, B:155:0x044a, B:158:0x0454, B:160:0x0459, B:161:0x0473, B:166:0x0430, B:169:0x0474, B:171:0x0481, B:172:0x0485, B:180:0x0490, B:174:0x0497, B:177:0x04a3, B:178:0x04c1, B:221:0x008a, B:222:0x00a8, B:280:0x00ab, B:226:0x00bc, B:228:0x00c4, B:232:0x00d4, B:233:0x00ec, B:235:0x00ed, B:236:0x00f2, B:243:0x0103, B:245:0x0110, B:247:0x011b, B:251:0x0123, B:252:0x0141, B:253:0x0116, B:261:0x014b, B:263:0x0153, B:267:0x0164, B:268:0x0184, B:270:0x0185, B:271:0x018a, B:272:0x018b, B:274:0x04c2, B:275:0x04c7, B:277:0x04c8, B:278:0x04cd), top: B:13:0x0046, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x030b A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:14:0x0046, B:17:0x0059, B:21:0x0078, B:25:0x0195, B:26:0x019b, B:28:0x01a8, B:184:0x01b0, B:186:0x01be, B:189:0x01c8, B:191:0x01d3, B:193:0x01d6, B:195:0x01e0, B:199:0x01fb, B:200:0x0201, B:203:0x01e9, B:205:0x01ed, B:209:0x0209, B:210:0x0210, B:211:0x0211, B:213:0x0219, B:215:0x021d, B:216:0x0220, B:33:0x0232, B:36:0x023a, B:38:0x0244, B:40:0x0253, B:42:0x0259, B:44:0x0265, B:47:0x026a, B:49:0x0270, B:50:0x02d5, B:52:0x02db, B:55:0x02e4, B:56:0x02e9, B:59:0x027b, B:61:0x0283, B:63:0x028d, B:64:0x0292, B:65:0x029e, B:68:0x02a7, B:70:0x02ad, B:72:0x02b2, B:74:0x02b8, B:75:0x02bd, B:76:0x02c9, B:77:0x02ea, B:78:0x0308, B:80:0x030b, B:81:0x030f, B:86:0x031c, B:89:0x0326, B:91:0x0335, B:93:0x0340, B:94:0x0348, B:95:0x034b, B:96:0x0375, B:98:0x037e, B:105:0x0387, B:108:0x0397, B:109:0x03b5, B:113:0x0359, B:115:0x0363, B:116:0x0372, B:117:0x0368, B:122:0x03ba, B:131:0x03d0, B:124:0x03d7, B:128:0x03e1, B:129:0x03e6, B:136:0x03eb, B:138:0x03f0, B:141:0x03fd, B:143:0x040a, B:144:0x0410, B:147:0x0418, B:148:0x041b, B:150:0x0428, B:152:0x0435, B:153:0x0438, B:163:0x0440, B:155:0x044a, B:158:0x0454, B:160:0x0459, B:161:0x0473, B:166:0x0430, B:169:0x0474, B:171:0x0481, B:172:0x0485, B:180:0x0490, B:174:0x0497, B:177:0x04a3, B:178:0x04c1, B:221:0x008a, B:222:0x00a8, B:280:0x00ab, B:226:0x00bc, B:228:0x00c4, B:232:0x00d4, B:233:0x00ec, B:235:0x00ed, B:236:0x00f2, B:243:0x0103, B:245:0x0110, B:247:0x011b, B:251:0x0123, B:252:0x0141, B:253:0x0116, B:261:0x014b, B:263:0x0153, B:267:0x0164, B:268:0x0184, B:270:0x0185, B:271:0x018a, B:272:0x018b, B:274:0x04c2, B:275:0x04c7, B:277:0x04c8, B:278:0x04cd), top: B:13:0x0046, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0326 A[Catch: all -> 0x0064, TRY_ENTER, TryCatch #0 {all -> 0x0064, blocks: (B:14:0x0046, B:17:0x0059, B:21:0x0078, B:25:0x0195, B:26:0x019b, B:28:0x01a8, B:184:0x01b0, B:186:0x01be, B:189:0x01c8, B:191:0x01d3, B:193:0x01d6, B:195:0x01e0, B:199:0x01fb, B:200:0x0201, B:203:0x01e9, B:205:0x01ed, B:209:0x0209, B:210:0x0210, B:211:0x0211, B:213:0x0219, B:215:0x021d, B:216:0x0220, B:33:0x0232, B:36:0x023a, B:38:0x0244, B:40:0x0253, B:42:0x0259, B:44:0x0265, B:47:0x026a, B:49:0x0270, B:50:0x02d5, B:52:0x02db, B:55:0x02e4, B:56:0x02e9, B:59:0x027b, B:61:0x0283, B:63:0x028d, B:64:0x0292, B:65:0x029e, B:68:0x02a7, B:70:0x02ad, B:72:0x02b2, B:74:0x02b8, B:75:0x02bd, B:76:0x02c9, B:77:0x02ea, B:78:0x0308, B:80:0x030b, B:81:0x030f, B:86:0x031c, B:89:0x0326, B:91:0x0335, B:93:0x0340, B:94:0x0348, B:95:0x034b, B:96:0x0375, B:98:0x037e, B:105:0x0387, B:108:0x0397, B:109:0x03b5, B:113:0x0359, B:115:0x0363, B:116:0x0372, B:117:0x0368, B:122:0x03ba, B:131:0x03d0, B:124:0x03d7, B:128:0x03e1, B:129:0x03e6, B:136:0x03eb, B:138:0x03f0, B:141:0x03fd, B:143:0x040a, B:144:0x0410, B:147:0x0418, B:148:0x041b, B:150:0x0428, B:152:0x0435, B:153:0x0438, B:163:0x0440, B:155:0x044a, B:158:0x0454, B:160:0x0459, B:161:0x0473, B:166:0x0430, B:169:0x0474, B:171:0x0481, B:172:0x0485, B:180:0x0490, B:174:0x0497, B:177:0x04a3, B:178:0x04c1, B:221:0x008a, B:222:0x00a8, B:280:0x00ab, B:226:0x00bc, B:228:0x00c4, B:232:0x00d4, B:233:0x00ec, B:235:0x00ed, B:236:0x00f2, B:243:0x0103, B:245:0x0110, B:247:0x011b, B:251:0x0123, B:252:0x0141, B:253:0x0116, B:261:0x014b, B:263:0x0153, B:267:0x0164, B:268:0x0184, B:270:0x0185, B:271:0x018a, B:272:0x018b, B:274:0x04c2, B:275:0x04c7, B:277:0x04c8, B:278:0x04cd), top: B:13:0x0046, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x037e A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:14:0x0046, B:17:0x0059, B:21:0x0078, B:25:0x0195, B:26:0x019b, B:28:0x01a8, B:184:0x01b0, B:186:0x01be, B:189:0x01c8, B:191:0x01d3, B:193:0x01d6, B:195:0x01e0, B:199:0x01fb, B:200:0x0201, B:203:0x01e9, B:205:0x01ed, B:209:0x0209, B:210:0x0210, B:211:0x0211, B:213:0x0219, B:215:0x021d, B:216:0x0220, B:33:0x0232, B:36:0x023a, B:38:0x0244, B:40:0x0253, B:42:0x0259, B:44:0x0265, B:47:0x026a, B:49:0x0270, B:50:0x02d5, B:52:0x02db, B:55:0x02e4, B:56:0x02e9, B:59:0x027b, B:61:0x0283, B:63:0x028d, B:64:0x0292, B:65:0x029e, B:68:0x02a7, B:70:0x02ad, B:72:0x02b2, B:74:0x02b8, B:75:0x02bd, B:76:0x02c9, B:77:0x02ea, B:78:0x0308, B:80:0x030b, B:81:0x030f, B:86:0x031c, B:89:0x0326, B:91:0x0335, B:93:0x0340, B:94:0x0348, B:95:0x034b, B:96:0x0375, B:98:0x037e, B:105:0x0387, B:108:0x0397, B:109:0x03b5, B:113:0x0359, B:115:0x0363, B:116:0x0372, B:117:0x0368, B:122:0x03ba, B:131:0x03d0, B:124:0x03d7, B:128:0x03e1, B:129:0x03e6, B:136:0x03eb, B:138:0x03f0, B:141:0x03fd, B:143:0x040a, B:144:0x0410, B:147:0x0418, B:148:0x041b, B:150:0x0428, B:152:0x0435, B:153:0x0438, B:163:0x0440, B:155:0x044a, B:158:0x0454, B:160:0x0459, B:161:0x0473, B:166:0x0430, B:169:0x0474, B:171:0x0481, B:172:0x0485, B:180:0x0490, B:174:0x0497, B:177:0x04a3, B:178:0x04c1, B:221:0x008a, B:222:0x00a8, B:280:0x00ab, B:226:0x00bc, B:228:0x00c4, B:232:0x00d4, B:233:0x00ec, B:235:0x00ed, B:236:0x00f2, B:243:0x0103, B:245:0x0110, B:247:0x011b, B:251:0x0123, B:252:0x0141, B:253:0x0116, B:261:0x014b, B:263:0x0153, B:267:0x0164, B:268:0x0184, B:270:0x0185, B:271:0x018a, B:272:0x018b, B:274:0x04c2, B:275:0x04c7, B:277:0x04c8, B:278:0x04cd), top: B:13:0x0046, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object parseObject(java.util.Map r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseObject(java.util.Map, java.lang.Object):java.lang.Object");
    }

    public void popContext() {
        if (isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = this.context.getParentContext();
        ParseContext[] parseContextArr = this.contextArray;
        int i = this.contextArrayIndex;
        parseContextArr[i - 1] = null;
        this.contextArrayIndex = i - 1;
    }

    public void setConfig(ParserConfig parserConfig) {
        this.config = parserConfig;
    }

    public void setContext(ParseContext parseContext) {
        if (isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = parseContext;
    }

    public void setDateFomrat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public void setResolveStatus(int i) {
        this.resolveStatus = i;
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(str, new JSONScanner(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public Object parse(Object obj) {
        JSONLexer lexer = getLexer();
        int i = lexer.token();
        if (i == 2) {
            Number integerValue = lexer.integerValue();
            lexer.nextToken();
            return integerValue;
        }
        if (i == 3) {
            Number decimalValue = lexer.decimalValue(isEnabled(Feature.UseBigDecimal));
            lexer.nextToken();
            return decimalValue;
        }
        if (i == 4) {
            String stringVal = lexer.stringVal();
            lexer.nextToken(16);
            if (lexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                JSONScanner jSONScanner = new JSONScanner(stringVal);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch()) {
                        return jSONScanner.getCalendar().getTime();
                    }
                } finally {
                    jSONScanner.close();
                }
            }
            return stringVal;
        }
        if (i == 12) {
            return parseObject(new JSONObject(isEnabled(Feature.OrderedField)), obj);
        }
        if (i == 14) {
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            return jSONArray;
        }
        switch (i) {
            case 6:
                lexer.nextToken();
                return Boolean.TRUE;
            case 7:
                lexer.nextToken();
                return Boolean.FALSE;
            case 8:
                lexer.nextToken();
                return null;
            case 9:
                lexer.nextToken(18);
                if (lexer.token() != 18) {
                    throw new JSONException("syntax error");
                }
                lexer.nextToken(10);
                accept(10);
                long longValue = lexer.integerValue().longValue();
                accept(2);
                accept(11);
                return new Date(longValue);
            default:
                switch (i) {
                    case 20:
                        if (lexer.isBlankInput()) {
                            return null;
                        }
                        throw new JSONException("unterminated json string, pos " + lexer.getBufferPosition());
                    case 21:
                        lexer.nextToken();
                        HashSet hashSet = new HashSet();
                        parseArray(hashSet, obj);
                        return hashSet;
                    case 22:
                        lexer.nextToken();
                        TreeSet treeSet = new TreeSet();
                        parseArray(treeSet, obj);
                        return treeSet;
                    case 23:
                        lexer.nextToken();
                        return null;
                    default:
                        throw new JSONException("syntax error, pos " + lexer.getBufferPosition());
                }
        }
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i) {
        this(str, new JSONScanner(str, i), parserConfig);
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public ParseContext setContext(Object obj, Object obj2) {
        if (isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        return setContext(this.context, obj, obj2);
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig parserConfig, int i2) {
        this(cArr, new JSONScanner(cArr, i, i2), parserConfig);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.getGlobalInstance());
    }

    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer deserializer;
        if (this.lexer.token() == 21 || this.lexer.token() == 22) {
            this.lexer.nextToken();
        }
        if (this.lexer.token() == 14) {
            if (Integer.TYPE == type) {
                deserializer = IntegerCodec.instance;
                this.lexer.nextToken(2);
            } else if (String.class == type) {
                deserializer = StringCodec.instance;
                this.lexer.nextToken(4);
            } else {
                deserializer = this.config.getDeserializer(type);
                this.lexer.nextToken(deserializer.getFastMatchToken());
            }
            ParseContext context = getContext();
            setContext(collection, obj);
            int i = 0;
            while (true) {
                try {
                    if (isEnabled(Feature.AllowArbitraryCommas)) {
                        while (this.lexer.token() == 16) {
                            this.lexer.nextToken();
                        }
                    }
                    if (this.lexer.token() == 15) {
                        setContext(context);
                        this.lexer.nextToken(16);
                        return;
                    }
                    Object obj2 = null;
                    if (Integer.TYPE == type) {
                        collection.add(IntegerCodec.instance.deserialze(this, null, null));
                    } else if (String.class == type) {
                        if (this.lexer.token() == 4) {
                            obj2 = this.lexer.stringVal();
                            this.lexer.nextToken(16);
                        } else {
                            Object parse = parse();
                            if (parse != null) {
                                obj2 = parse.toString();
                            }
                        }
                        collection.add(obj2);
                    } else {
                        if (this.lexer.token() == 8) {
                            this.lexer.nextToken();
                        } else {
                            obj2 = deserializer.deserialze(this, type, Integer.valueOf(i));
                        }
                        collection.add(obj2);
                        checkListResolve(collection);
                    }
                    if (this.lexer.token() == 16) {
                        this.lexer.nextToken(deserializer.getFastMatchToken());
                    }
                    i++;
                } catch (Throwable th) {
                    setContext(context);
                    throw th;
                }
            }
        } else {
            throw new JSONException("exepct '[', but " + JSONToken.name(this.lexer.token()));
        }
    }

    public ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        ParseContext parseContext2 = new ParseContext(parseContext, obj, obj2);
        this.context = parseContext2;
        addContext(parseContext2);
        return this.context;
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this((Object) null, jSONLexer, parserConfig);
    }

    public final void accept(int i, int i2) {
        JSONLexer lexer = getLexer();
        if (lexer.token() == i) {
            lexer.nextToken(i2);
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(lexer.token()));
    }

    public DefaultJSONParser(Object obj, JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArray = new ParseContext[8];
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.lexer = jSONLexer;
        this.input = obj;
        this.config = parserConfig;
        this.symbolTable = parserConfig.getSymbolTable();
        jSONLexer.nextToken(12);
    }

    public Object[] parseArray(Type[] typeArr) {
        Object cast;
        Class<?> cls;
        boolean z;
        int i = 8;
        if (this.lexer.token() == 8) {
            this.lexer.nextToken(16);
            return null;
        }
        int i2 = 14;
        if (this.lexer.token() == 14) {
            Object[] objArr = new Object[typeArr.length];
            if (typeArr.length == 0) {
                this.lexer.nextToken(15);
                if (this.lexer.token() == 15) {
                    this.lexer.nextToken(16);
                    return new Object[0];
                }
                throw new JSONException("syntax error");
            }
            this.lexer.nextToken(2);
            int i3 = 0;
            while (i3 < typeArr.length) {
                if (this.lexer.token() == i) {
                    this.lexer.nextToken(16);
                    cast = null;
                } else {
                    Type type = typeArr[i3];
                    if (type != Integer.TYPE && type != Integer.class) {
                        if (type == String.class) {
                            if (this.lexer.token() == 4) {
                                cast = this.lexer.stringVal();
                                this.lexer.nextToken(16);
                            } else {
                                cast = TypeUtils.cast(parse(), type, this.config);
                            }
                        } else {
                            if (i3 == typeArr.length - 1 && (type instanceof Class)) {
                                Class cls2 = (Class) type;
                                z = cls2.isArray();
                                cls = cls2.getComponentType();
                            } else {
                                cls = null;
                                z = false;
                            }
                            if (z && this.lexer.token() != i2) {
                                ArrayList arrayList = new ArrayList();
                                ObjectDeserializer deserializer = this.config.getDeserializer(cls);
                                int fastMatchToken = deserializer.getFastMatchToken();
                                if (this.lexer.token() != 15) {
                                    while (true) {
                                        arrayList.add(deserializer.deserialze(this, type, null));
                                        if (this.lexer.token() != 16) {
                                            break;
                                        }
                                        this.lexer.nextToken(fastMatchToken);
                                    }
                                    if (this.lexer.token() != 15) {
                                        throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
                                    }
                                }
                                cast = TypeUtils.cast(arrayList, type, this.config);
                            } else {
                                cast = this.config.getDeserializer(type).deserialze(this, type, null);
                            }
                        }
                    } else if (this.lexer.token() == 2) {
                        cast = Integer.valueOf(this.lexer.intValue());
                        this.lexer.nextToken(16);
                    } else {
                        cast = TypeUtils.cast(parse(), type, this.config);
                    }
                }
                objArr[i3] = cast;
                if (this.lexer.token() == 15) {
                    break;
                }
                if (this.lexer.token() == 16) {
                    if (i3 == typeArr.length - 1) {
                        this.lexer.nextToken(15);
                    } else {
                        this.lexer.nextToken(2);
                    }
                    i3++;
                    i = 8;
                    i2 = 14;
                } else {
                    throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
                }
            }
            if (this.lexer.token() == 15) {
                this.lexer.nextToken(16);
                return objArr;
            }
            throw new JSONException("syntax error");
        }
        throw new JSONException("syntax error : " + this.lexer.tokenName());
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Boolean] */
    public final void parseArray(Collection collection, Object obj) {
        Number number;
        Number decimalValue;
        JSONLexer lexer = getLexer();
        if (lexer.token() == 21 || lexer.token() == 22) {
            lexer.nextToken();
        }
        if (lexer.token() == 14) {
            lexer.nextToken(4);
            ParseContext context = getContext();
            setContext(collection, obj);
            int i = 0;
            while (true) {
                try {
                    if (isEnabled(Feature.AllowArbitraryCommas)) {
                        while (lexer.token() == 16) {
                            lexer.nextToken();
                        }
                    }
                    int i2 = lexer.token();
                    if (i2 == 2) {
                        Number integerValue = lexer.integerValue();
                        lexer.nextToken(16);
                        number = integerValue;
                    } else if (i2 == 3) {
                        if (lexer.isEnabled(Feature.UseBigDecimal)) {
                            decimalValue = lexer.decimalValue(true);
                        } else {
                            decimalValue = lexer.decimalValue(false);
                        }
                        number = decimalValue;
                        lexer.nextToken(16);
                    } else if (i2 == 4) {
                        String stringVal = lexer.stringVal();
                        lexer.nextToken(16);
                        number = stringVal;
                        if (lexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                            JSONScanner jSONScanner = new JSONScanner(stringVal);
                            Number number2 = stringVal;
                            if (jSONScanner.scanISO8601DateIfMatch()) {
                                number2 = jSONScanner.getCalendar().getTime();
                            }
                            jSONScanner.close();
                            number = number2;
                        }
                    } else if (i2 == 6) {
                        ?? r8 = Boolean.TRUE;
                        lexer.nextToken(16);
                        number = r8;
                    } else if (i2 != 7) {
                        number = null;
                        number = null;
                        if (i2 == 8) {
                            lexer.nextToken(4);
                        } else if (i2 == 12) {
                            number = parseObject(new JSONObject(isEnabled(Feature.OrderedField)), Integer.valueOf(i));
                        } else {
                            if (i2 == 20) {
                                throw new JSONException("unclosed jsonArray");
                            }
                            if (i2 == 23) {
                                lexer.nextToken(4);
                            } else if (i2 == 14) {
                                Collection jSONArray = new JSONArray();
                                parseArray(jSONArray, Integer.valueOf(i));
                                number = jSONArray;
                            } else if (i2 != 15) {
                                number = parse();
                            } else {
                                lexer.nextToken(16);
                                setContext(context);
                                return;
                            }
                        }
                    } else {
                        ?? r82 = Boolean.FALSE;
                        lexer.nextToken(16);
                        number = r82;
                    }
                    collection.add(number);
                    checkListResolve(collection);
                    if (lexer.token() == 16) {
                        lexer.nextToken(4);
                    }
                    i++;
                } catch (Throwable th) {
                    setContext(context);
                    throw th;
                }
            }
        } else {
            throw new JSONException("syntax error, expect [, actual " + JSONToken.name(lexer.token()) + ", pos " + lexer.pos());
        }
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject((Type) cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type type) {
        if (this.lexer.token() == 8) {
            this.lexer.nextToken();
            return null;
        }
        if (this.lexer.token() == 4) {
            type = TypeUtils.unwrap(type);
            if (type == byte[].class) {
                T t = (T) this.lexer.bytesValue();
                this.lexer.nextToken();
                return t;
            }
            if (type == char[].class) {
                String stringVal = this.lexer.stringVal();
                this.lexer.nextToken();
                return (T) stringVal.toCharArray();
            }
        }
        try {
            return (T) this.config.getDeserializer(type).deserialze(this, type, null);
        } catch (JSONException e) {
            throw e;
        } catch (Throwable th) {
            throw new JSONException(th.getMessage(), th);
        }
    }

    public void parseObject(Object obj) {
        Object deserialze;
        Class<?> cls = obj.getClass();
        Map<String, FieldDeserializer> fieldDeserializers = this.config.getFieldDeserializers(cls);
        if (this.lexer.token() != 12 && this.lexer.token() != 16) {
            throw new JSONException("syntax error, expect {, actual " + this.lexer.tokenName());
        }
        while (true) {
            String scanSymbol = this.lexer.scanSymbol(this.symbolTable);
            if (scanSymbol == null) {
                if (this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                } else if (this.lexer.token() == 16 && isEnabled(Feature.AllowArbitraryCommas)) {
                }
            }
            FieldDeserializer fieldDeserializer = fieldDeserializers.get(scanSymbol);
            if (fieldDeserializer == null && scanSymbol != null) {
                Iterator<Map.Entry<String, FieldDeserializer>> it = fieldDeserializers.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, FieldDeserializer> next = it.next();
                    if (scanSymbol.equalsIgnoreCase(next.getKey())) {
                        fieldDeserializer = next.getValue();
                        break;
                    }
                }
            }
            if (fieldDeserializer == null) {
                if (isEnabled(Feature.IgnoreNotMatch)) {
                    this.lexer.nextTokenWithColon();
                    parse();
                    if (this.lexer.token() == 13) {
                        this.lexer.nextToken();
                        return;
                    }
                } else {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + scanSymbol);
                }
            } else {
                Class<?> fieldClass = fieldDeserializer.getFieldClass();
                Type fieldType = fieldDeserializer.getFieldType();
                if (fieldClass == Integer.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    deserialze = IntegerCodec.instance.deserialze(this, fieldType, null);
                } else if (fieldClass == String.class) {
                    this.lexer.nextTokenWithColon(4);
                    deserialze = StringCodec.deserialze(this);
                } else if (fieldClass == Long.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    deserialze = LongCodec.instance.deserialze(this, fieldType, null);
                } else {
                    ObjectDeserializer deserializer = this.config.getDeserializer(fieldClass, fieldType);
                    this.lexer.nextTokenWithColon(deserializer.getFastMatchToken());
                    deserialze = deserializer.deserialze(this, fieldType, null);
                }
                fieldDeserializer.setValue(obj, deserialze);
                if (this.lexer.token() != 16 && this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                }
            }
        }
    }

    public Object parseObject(Map map) {
        return parseObject(map, null);
    }

    public JSONObject parseObject() {
        return (JSONObject) parseObject((Map) new JSONObject(isEnabled(Feature.OrderedField)));
    }
}
