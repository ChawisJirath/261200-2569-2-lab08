import java.util.Set;
import java.util.HashMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Comparator;

public class MySet<E> implements Set<E>{
    private final HashMap<E,Object> map=new HashMap<>();
    @Override public int size(){
        return map.size();
    }
    @Override public boolean isEmpty(){
        return map.isEmpty();
    }
    @Override public boolean contains(Object o){
        return map.containsKey(o);
    }
    @Override public boolean add(E element){
        return map.put(element,Boolean.TRUE)==null;
    }
    @Override public boolean remove(Object element){
        return map.remove(element)==Boolean.TRUE;
    }
    @Override public Iterator<E> iterator(){
        return map.keySet().iterator();
    }
    @Override public boolean containsAll(Collection<?> c){
//        for(Object o:c){
//            if(!map.containsKey(o)) return false;
//        }
//        return true;
        return map.keySet().containsAll(c);
    }
    @Override public boolean addAll(Collection<? extends E> c){
        boolean changed=false;
        for(E o:c){
            if(this.add(o)) changed=true;
        }
        return changed;
    }
    @Override public boolean removeAll(Collection<?> c){
//        boolean changed=false;
//        for(Object o:c){
//            if(this.remove(o)) changed=true;
//        }
//        return changed;
        return map.keySet().removeAll(c);
    }
    @Override public boolean retainAll(Collection<?> c){
//        boolean changed=false;
//        Iterator<E> it=map.keySet().iterator();
//        while(it.hasNext()){
//            E e=it.next();
//            if(!c.contains(e)){
//                it.remove();
//                changed=true;
//            }
//        }
//        return changed;
        return map.keySet().retainAll(c);
    }
    @Override public void clear(){
        map.clear();
    }
    @Override public Object[] toArray(){
        return map.keySet().toArray();
    }
    @Override public <T> T[] toArray(T[] a){
        return map.keySet().toArray(a);
    }
    @Override public String toString(){
        return map.keySet().toString();
    }
    @Override public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof Set)) return false;
        Set<?> other=(Set<?>) o;
        if(other.size()!=this.size()) return false;
        return this.containsAll(other);
    }
    @Override public int hashCode(){
        int h=0;
        for(E e:this.map.keySet()){
            if(e!=null) h+=e.hashCode();
        }
        return h;
    }
    public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp){
        return new Comparator<Set<E>>(){
            @Override public int compare(Set<E> a,Set<E> b){
                E min=null;
                boolean found=false;
                boolean inA=false;
                for(E obj:a){
                    if(!(b.contains(obj))&&(!found||cmp.compare(obj,min)<0)){
                        found=true; min=obj; inA=true;
                    }
                }
                for(E obj:b){
                    if(!(a.contains(obj))&&(!found||cmp.compare(obj,min)<0)){
                        found=true; min=obj; inA=false;
                    }
                }
                if(!found) return 0;
                else return inA?-1 :1;
            }
        };
    }

}