import com.google.common.collect.SingletonImmutableMapNew;
import com.google.common.collect.SingletonImmutableMap;
import com.google.common.collect.Entry;
import org.sosy_lab.sv_benchmarks.Verifier;


public class Main {
    public static void main(String[] args) {
        testConstructor1();
        testConstructor2();
        testGet();
        testContainsKey();
        testContainsValue();
        testHashCode();
    }

    public static void testConstructor1() {
        Object key = Verifier.nondetInt();
        Object val = Verifier.nondetInt();
        SingletonImmutableMap o = new SingletonImmutableMap(key, val);
        Verifier.assume(cex_harness(o));
        SingletonImmutableMapNew n = new SingletonImmutableMapNew(key, val);
        assert(check(o, n));
    }

    public static void testConstructor2() {
        Entry e = genRandomEntry(new Entry(Verifier.nondetInt(), Verifier.nondetInt()), Verifier.nondetBoolean());
        SingletonImmutableMap o = new SingletonImmutableMap(e);
        Verifier.assume(cex_harness(o));
        SingletonImmutableMapNew n = new SingletonImmutableMapNew(e);
        assert(check(o, n));
    }

    public static void testGet() {
        Integer o1 = Verifier.nondetInt();
        Integer o2 = Verifier.nondetInt();
        Object k = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Object v = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Entry e = genRandomEntry(new Entry(k, v), Verifier.nondetBoolean());
        SingletonImmutableMap o = new SingletonImmutableMap(null);
        SingletonImmutableMapNew n = new SingletonImmutableMapNew(null);
        o.VOLT_SingletonImmutableMapCons(e);
        n.VOLT_SingletonImmutableMapNewCons(k, v);
        Verifier.assume(check(o, n));
        Object k2 = genRandomObj(Verifier.nondetInt(), k, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Integer r1 = (Integer) o.get(k2);
        Verifier.assume(cex_harness(o));
        Integer r2 = (Integer) n.get(k2);
        assert(eqObjs(r1, r2));
    }

    public static void testContainsKey() {
        Object k = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Object v = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Entry e = genRandomEntry(new Entry(k, v), Verifier.nondetBoolean());
        SingletonImmutableMap o = new SingletonImmutableMap(null);
        SingletonImmutableMapNew n = new SingletonImmutableMapNew(null);
        o.VOLT_SingletonImmutableMapCons(e);
        n.VOLT_SingletonImmutableMapNewCons(k, v);
        Verifier.assume(check(o, n));
        Object k2 = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        boolean b1 = o.containsKey(k2);
        Verifier.assume(cex_harness(o));
        boolean b2 = n.containsKey(k2);
        assert(b1 == b2);
    }

    public static void testContainsValue() {
        Object k = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Object v = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Entry e = genRandomEntry(new Entry(k, v), Verifier.nondetBoolean());
        SingletonImmutableMap o = new SingletonImmutableMap(null);
        SingletonImmutableMapNew n = new SingletonImmutableMapNew(null);
        o.VOLT_SingletonImmutableMapCons(e);
        n.VOLT_SingletonImmutableMapNewCons(k, v);
        Verifier.assume(check(o, n));
        Object v2 = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        boolean b1 = o.containsValue(v2);
        Verifier.assume(cex_harness(o));
        boolean b2 = n.containsValue(v2);
        assert(b1 == b2);
    }

    public static void testHashCode() {
        Object k = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Object v = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Entry e = genRandomEntry(new Entry(k, v), Verifier.nondetBoolean());
        SingletonImmutableMap o = new SingletonImmutableMap(null);
        SingletonImmutableMapNew n = new SingletonImmutableMapNew(null);
        o.VOLT_SingletonImmutableMapCons(e);
        n.VOLT_SingletonImmutableMapNewCons(k, v);
        Verifier.assume(check(o, n));
        Object v2 = genRandomObj(Verifier.nondetInt(), v, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        int r1 = o.hashCode();
        Verifier.assume(cex_harness(o));
        int r2 = n.hashCode();
        assert(r1 == r2);
    }

    public static boolean cex_harness(SingletonImmutableMap o) {
        Object k = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Object v = genRandomObj(Verifier.nondetInt(), Verifier.nondetInt(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
        SingletonImmutableMapNew n = new SingletonImmutableMapNew();
        n.VOLT_SingletonImmutableMapNewCons(k, v);
        return check(o, n);
    }



    public static Entry genRandomEntry(Entry e, boolean b1) {
        if (b1) {
            return e;
        }
        return null;
    }

    public static Object genRandomObj(Object o1, Object o2, boolean b1, boolean b2) {
        if (b1) {
            return o1;
        }
        if (b2) {
            return o2;
        }
        return null;
    }


    public static boolean eqObjs(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o1 == o2) return true;
        return o1.equals(o2);
    }

    public static boolean check(SingletonImmutableMap o, SingletonImmutableMapNew n) {
        if (o.entry == null) return n.singleKey == null && n.singleValue == null;
        return eqObjs(o.entry.getKey(), n.singleKey) && eqObjs(o.entry.getValue(), n.singleValue);
    }
}