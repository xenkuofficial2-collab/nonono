package defpackage;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public class h31 extends c31 implements SortedMap {
    public final /* synthetic */ DataModel_i51 LyrUgTu;
    public SortedSet yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public h31(DataModel_i51 i51Var, SortedMap sortedMap) {
        super(i51Var, sortedMap);
        Objects.requireNonNull(i51Var);
        this.LyrUgTu = i51Var;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return ul9uLJUM().comparator();
    }

    @Override // defpackage.c31, java.util.AbstractMap, java.util.Map
    /* renamed from: ezDzCv6, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.yzolvGg;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet whjgU = whjgU();
        this.yzolvGg = whjgU;
        return whjgU;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return ul9uLJUM().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new h31(this.LyrUgTu, ul9uLJUM().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return ul9uLJUM().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new h31(this.LyrUgTu, ul9uLJUM().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new h31(this.LyrUgTu, ul9uLJUM().tailMap(obj));
    }

    public SortedMap ul9uLJUM() {
        return (SortedMap) this.QVd7WzeM;
    }

    public SortedSet whjgU() {
        return new i31(this.LyrUgTu, ul9uLJUM());
    }
}
