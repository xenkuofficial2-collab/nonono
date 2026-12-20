package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class XnahOE implements ruJt8t, Set, ySPXLQfd {
    public final Q7qeeeH2N AAWjF6fH;
    public final Q7qeeeH2N ADIKda;

    public XnahOE(Q7qeeeH2N q7qeeeH2N) {
        q7qeeeH2N.getClass();
        this.ADIKda = q7qeeeH2N;
        this.AAWjF6fH = q7qeeeH2N;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.AAWjF6fH.f6rOkeW(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        Q7qeeeH2N q7qeeeH2N = this.AAWjF6fH;
        q7qeeeH2N.getClass();
        int i = q7qeeeH2N.HFMOOd6dn;
        for (Object obj : collection) {
            int ul9uLJUM = q7qeeeH2N.ul9uLJUM(obj);
            q7qeeeH2N.whjgU[ul9uLJUM] = obj;
            long[] jArr = q7qeeeH2N.ezDzCv6;
            int i2 = q7qeeeH2N.ul9uLJUM;
            jArr[ul9uLJUM] = (i2 & 2147483647L) | 4611686016279904256L;
            if (i2 != Integer.MAX_VALUE) {
                jArr[i2] = ((ul9uLJUM & 2147483647L) << 31) | (jArr[i2] & (-4611686016279904257L));
            }
            q7qeeeH2N.ul9uLJUM = ul9uLJUM;
            if (q7qeeeH2N.l844Z == Integer.MAX_VALUE) {
                q7qeeeH2N.l844Z = ul9uLJUM;
            }
        }
        return i != q7qeeeH2N.HFMOOd6dn;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.AAWjF6fH.whjgU();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.ADIKda.ezDzCv6(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.ADIKda.ezDzCv6(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || XnahOE.class != obj.getClass()) {
            return false;
        }
        return EffectDef_kpF3wsvz.efpUr(this.ADIKda, ((XnahOE) obj).ADIKda);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.ADIKda.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.ADIKda.HFMOOd6dn == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new W4jPN9(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.AAWjF6fH.HFMOOd6dn(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        r18 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008d, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        r15 = -1;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean removeAll(Collection collection) {
        int i;
        int i2;
        collection.getClass();
        Q7qeeeH2N q7qeeeH2N = this.AAWjF6fH;
        q7qeeeH2N.getClass();
        int i3 = q7qeeeH2N.HFMOOd6dn;
        Iterator it = collection.iterator();
        while (true) {
            int i4 = 1;
            int i5 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int hashCode = (next != null ? next.hashCode() : 0) * (-862048943);
            int i6 = hashCode ^ (hashCode << 16);
            int i7 = i6 & Token.WITH;
            int Ads_i8 = q7qeeeH2N.UgSSdblux;
            int UI_i9 = (i6 >>> 7) & Ads_i8;
            while (true) {
                long[] jArr = q7qeeeH2N.f6rOkeW;
                int i10 = UI_i9 >> 3;
                int i11 = (UI_i9 & 7) << 3;
                long j = ((jArr[i10 + i4] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
                long j2 = (i7 * 72340172838076673L) ^ j;
                long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j3 == 0) {
                        break;
                    }
                    i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + UI_i9) & Ads_i8;
                    int i12 = i4;
                    if (EffectDef_kpF3wsvz.efpUr(q7qeeeH2N.whjgU[i2], next)) {
                        break;
                    }
                    j3 &= j3 - 1;
                    i4 = i12;
                }
                i5 += 8;
                UI_i9 = (UI_i9 + i5) & Ads_i8;
                i4 = i;
            }
            if (i2 >= 0) {
                q7qeeeH2N.pCMOplmOO(i2);
            }
        }
        return i3 != q7qeeeH2N.HFMOOd6dn;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        return this.AAWjF6fH.ADIKda(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.ADIKda.HFMOOd6dn;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return EffectDef_ZbzY8.HyZdy(this, objArr);
    }

    public final String toString() {
        return this.ADIKda.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return EffectDef_ZbzY8.jFnKp(this);
    }
}
