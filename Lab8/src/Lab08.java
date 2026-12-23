import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lab08 {

    public static void main(String[] args) {


        Comparator<String> shortlex = new ShortLex();
        System.out.println("shortlex(b, abc): " + shortlex.compare("b", "abc"));   // ติดลบ (สั้นกว่ามาก่อน)
        System.out.println("shortlex(abc, b): " + shortlex.compare("abc", "b"));   // บวก
        System.out.println("shortlex(ab, AB): " + shortlex.compare("ab", "AB"));   // 0 (ไม่สนตัวพิมพ์)
        System.out.println("shortlex(abc, Zed): " + shortlex.compare("abc", "Zed")); // ติดลบ (a มาก่อน z)

        List<String> words = new ArrayList<>();
        words.add("abc");
        words.add("b");
        words.add("Zed");
        words.add("a");
        words.add("ab");
        Collections.sort(words, shortlex);
        System.out.println("sorted words: " + words);      // [a, b, ab, abc, Zed]


        MySet<Integer> mine = new MySet<>();
        mine.add(1);
        mine.add(2);
        mine.add(3);

        Set<Integer> java = new HashSet<>();
        java.add(3);
        java.add(2);
        java.add(1);

        System.out.println("mine.equals(java): " + mine.equals(java));             // true
        System.out.println("java.equals(mine): " + java.equals(mine));             // true
        System.out.println("hashCode mine: " + mine.hashCode());                   // 6
        System.out.println("hashCode java: " + java.hashCode());                   // 6
        System.out.println("same hash: " + (mine.hashCode() == java.hashCode()));  // true

        java.add(4);
        System.out.println("after java.add(4)");
        System.out.println("mine.equals(java): " + mine.equals(java));             // false
        System.out.println("java.equals(mine): " + java.equals(mine));             // false
        System.out.println("mine.equals(null): " + mine.equals(null));             // false
        System.out.println("mine.equals(\"x\"): " + mine.equals("x"));             // false

        Object[] arr = mine.toArray();
        System.out.println("toArray length: " + arr.length);                       // 3
        Integer[] arr2 = mine.toArray(new Integer[0]);
        System.out.println("toArray(Integer[]) length: " + arr2.length);           // 3


        Comparator<Integer> natural = new Comparator<Integer>() {
            @Override public int compare(Integer a, Integer b) {
                return Integer.compare(a, b);
            }
        };
        Comparator<Set<Integer>> setCmp = MySet.setComparator(natural);

        MySet<Integer> a = new MySet<>();
        a.add(1); a.add(2);
        MySet<Integer> b = new MySet<>();
        b.add(3);
        Set<Integer> c = new HashSet<>();
        c.add(1); c.add(2); c.add(3);
        MySet<Integer> d = new MySet<>();
        d.add(2); d.add(3);
        Set<Integer> e = new HashSet<>();
        e.add(1); e.add(3);

        System.out.println("compare({1,2},{1,3}): " + setCmp.compare(a, e));       // -1
        System.out.println("compare({1,3},{1,2}): " + setCmp.compare(e, a));       // 1
        System.out.println("compare({1,2,3},{1,2,3}): " + setCmp.compare(c, c));   // 0

        MySet<Integer> a2 = new MySet<>();
        a2.add(2); a2.add(1);
        System.out.println("compare({1,2} mine, {2,1} mine): " + setCmp.compare(a, a2)); // 0

        List<Set<Integer>> sets = new ArrayList<>();
        sets.add(a);   // {1,2}
        sets.add(b);   // {3}
        sets.add(c);   // {1,2,3}
        sets.add(d);   // {2,3}
        sets.add(e);   // {1,3}

        Collections.sort(sets, setCmp);
        System.out.println("sorted (natural): " + sets);   // [[1, 2, 3], [1, 2], [1, 3], [2, 3], [3]]

        // เรียงกลับด้านโดยกลับ comparator ของสมาชิก
        Comparator<Set<Integer>> reverseCmp = MySet.setComparator(Collections.reverseOrder(natural));
        Collections.sort(sets, reverseCmp);
        System.out.println("sorted (reversed): " + sets); // [[1, 2, 3], [2, 3], [1, 3], [3], [1, 2]]


        MySet<String> s1 = new MySet<>();
        s1.add("a"); s1.add("bb");
        Set<String> s2 = new HashSet<>();
        s2.add("ccc");
        MySet<String> s3 = new MySet<>();
        s3.add("a"); s3.add("b");

        List<Set<String>> strSets = new ArrayList<>();
        strSets.add(s1);
        strSets.add(s2);
        strSets.add(s3);
        Collections.sort(strSets, MySet.setComparator(shortlex));
        System.out.println("sorted (shortlex): " + strSets); // [[a, b], [bb, a], [ccc]]
    }
}