/*
 * Copyright (C) 2008 The Guava Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.common.collect;

/**
 * Implementation of {@link ImmutableMap} with exactly one entry.
 *
 * @author Jesse Wilson
 * @author Kevin Bourrillion
 */

public class SingletonImmutableMapNew<K, V> {

    public K singleKey;
    public V singleValue;

    public SingletonImmutableMapNew() {
        singleKey = null;
        singleValue = null;
    }

    public SingletonImmutableMapNew(K singleKey, V singleValue) {
        this.singleKey = singleKey;
        this.singleValue = singleValue;
    }

    public SingletonImmutableMapNew(Entry<K, V> entry) {
        if (entry == null)
            return;
        this.singleKey = entry.getKey();
        this.singleValue = entry.getValue();
    }

    public void VOLT_SingletonImmutableMapNewCons(K singleKey, V singleValue) {
        this.singleKey = singleKey;
        this.singleValue = singleValue;
    }

    public V get(Object key) {
        if (singleKey == null) return null;
        return singleKey.equals(key) ? singleValue : null;
    }


    public int size() {
        return 1;
    }

    private Entry<K, V> entry() {
        if (singleKey == null && singleValue == null)
            return null;
        return new Entry<>(singleKey, singleValue);
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean containsKey(Object key) {
        if (singleKey == null) return false;
        return singleKey.equals(key);
    }

    public boolean containsValue(Object value) {
        if (singleValue == null) return false;
        return singleValue.equals(value);
    }

    boolean isPartialView() {
        return false;
    }


    public int hashCode() {
        if (singleKey == null) return -1;
        if (singleValue == null) return -1;
        return singleKey.hashCode() ^ singleValue.hashCode();
    }

    @Override
    public String toString() {
        String key = singleKey == null ? "null" : singleKey.toString();
        String value = singleValue == null ? "null" : singleValue.toString();
        return "key=" + key + ", value=" + value;
    }
}