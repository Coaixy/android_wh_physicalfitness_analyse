package se.emilsjolander.stickylistheaders;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class DistinctMultiHashMap<TKey, TItemValue> {
    private IDMapper<TKey, TItemValue> mIDMapper;
    LinkedHashMap<Object, List<TItemValue>> mKeyToValuesMap;
    LinkedHashMap<Object, TKey> mValueToKeyIndexer;

    public interface IDMapper<TKey, TItemValue> {
        TKey keyIdToKey(Object keyId);

        Object keyToKeyId(TKey key);

        TItemValue valueIdToValue(Object valueId);

        Object valueToValueId(TItemValue value);
    }

    public DistinctMultiHashMap() {
        this(new IDMapper<TKey, TItemValue>() { // from class: se.emilsjolander.stickylistheaders.DistinctMultiHashMap.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // se.emilsjolander.stickylistheaders.DistinctMultiHashMap.IDMapper
            public TKey keyIdToKey(Object keyId) {
                return keyId;
            }

            @Override // se.emilsjolander.stickylistheaders.DistinctMultiHashMap.IDMapper
            public Object keyToKeyId(TKey key) {
                return key;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // se.emilsjolander.stickylistheaders.DistinctMultiHashMap.IDMapper
            public TItemValue valueIdToValue(Object valueId) {
                return valueId;
            }

            @Override // se.emilsjolander.stickylistheaders.DistinctMultiHashMap.IDMapper
            public Object valueToValueId(TItemValue value) {
                return value;
            }
        });
    }

    public void add(TKey key, TItemValue value) {
        Object keyToKeyId = this.mIDMapper.keyToKeyId(key);
        if (this.mKeyToValuesMap.get(keyToKeyId) == null) {
            this.mKeyToValuesMap.put(keyToKeyId, new ArrayList());
        }
        TKey key2 = getKey(value);
        if (key2 != null) {
            this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(key2)).remove(value);
        }
        this.mValueToKeyIndexer.put(this.mIDMapper.valueToValueId(value), key);
        if (containsValue(this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(key)), value)) {
            return;
        }
        this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(key)).add(value);
    }

    public void clear() {
        this.mValueToKeyIndexer.clear();
        this.mKeyToValuesMap.clear();
    }

    public void clearValues() {
        for (Map.Entry<Object, List<TItemValue>> entry : entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().clear();
            }
        }
        this.mValueToKeyIndexer.clear();
    }

    public boolean containsValue(List<TItemValue> list, TItemValue value) {
        Iterator<TItemValue> it = list.iterator();
        while (it.hasNext()) {
            if (this.mIDMapper.valueToValueId(it.next()).equals(this.mIDMapper.valueToValueId(value))) {
                return true;
            }
        }
        return false;
    }

    public Set<Map.Entry<Object, List<TItemValue>>> entrySet() {
        return this.mKeyToValuesMap.entrySet();
    }

    public List<TItemValue> get(TKey key) {
        return this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(key));
    }

    public TKey getKey(TItemValue value) {
        return this.mValueToKeyIndexer.get(this.mIDMapper.valueToValueId(value));
    }

    public TItemValue getValueByPosition(int position) {
        Object[] array = this.mValueToKeyIndexer.keySet().toArray();
        if (position > array.length) {
            throw new IndexOutOfBoundsException();
        }
        return this.mIDMapper.valueIdToValue(array[position]);
    }

    public void removeKey(TKey key) {
        if (this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(key)) != null) {
            Iterator<TItemValue> it = this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(key)).iterator();
            while (it.hasNext()) {
                this.mValueToKeyIndexer.remove(this.mIDMapper.valueToValueId(it.next()));
            }
            this.mKeyToValuesMap.remove(this.mIDMapper.keyToKeyId(key));
        }
    }

    public void removeValue(TItemValue value) {
        List<TItemValue> list;
        if (getKey(value) != null && (list = this.mKeyToValuesMap.get(this.mIDMapper.keyToKeyId(getKey(value)))) != null) {
            list.remove(value);
        }
        this.mValueToKeyIndexer.remove(this.mIDMapper.valueToValueId(value));
    }

    public Set<Map.Entry<Object, TKey>> reverseEntrySet() {
        return this.mValueToKeyIndexer.entrySet();
    }

    public int size() {
        return this.mKeyToValuesMap.size();
    }

    public int valuesSize() {
        return this.mValueToKeyIndexer.size();
    }

    public DistinctMultiHashMap(IDMapper<TKey, TItemValue> idMapper) {
        this.mKeyToValuesMap = new LinkedHashMap<>();
        this.mValueToKeyIndexer = new LinkedHashMap<>();
        this.mIDMapper = idMapper;
    }
}
