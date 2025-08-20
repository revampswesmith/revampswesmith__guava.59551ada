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

public class SingletonImmutableMap<K, V> {

    public Entry<K, V> entry;

    public SingletonImmutableMap(K singleKey, V singleValue) {
        this.entry = new Entry(singleKey, singleValue);
    }

    public void VOLT_SingletonImmutableMapCons(Entry<K, V> e) {
        this.entry = e;
    }

    public SingletonImmutableMap(Entry<K, V> entry) {
        this.entry = entry;
    }

    public V get(Object key) {
        if (entry == null) return null;
        if (entry.getKey() == null) return null;
        return entry.getKey().equals(key) ? entry.getValue() : null;
    }
    public int size() {
        return 1;
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean containsKey(Object key) {
        if (entry == null) return false;
        if (entry.getKey() == null) return false;
        return entry.getKey().equals(key);
    }

    public boolean containsValue(Object value) {
        if (entry == null) return false;
        if (entry.getValue() == null) return false;
        return entry.getValue().equals(value);
    }

    boolean isPartialView() {
        return false;
    }

    private Entry<K, V> entry() {
        if (this.entry != null) {
            return new Entry<>(entry.getKey(), entry.getValue());
        }
        return null;
    }

    public int hashCode() {
        if (entry == null) return -1;
        if (entry.getKey() == null) return -1;
        if (entry.getValue() == null) return -1;
        return entry.getKey().hashCode() ^ entry.getValue().hashCode();
    }

    @Override
    public String toString() {
        return "entry: " + (entry == null ? "null" : entry.toString());
    }
}