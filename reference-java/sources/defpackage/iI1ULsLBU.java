package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class iI1ULsLBU implements Iterable {
    public xuyhRKMr AAWjF6fH;
    public xuyhRKMr ADIKda;
    public final WeakHashMap QVd7WzeM = new WeakHashMap();
    public int ETXmI = 0;

    public Object UgSSdblux(Object obj) {
        xuyhRKMr l844Z = l844Z(obj);
        if (l844Z == null) {
            return null;
        }
        this.ETXmI--;
        WeakHashMap weakHashMap = this.QVd7WzeM;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((VDCmgC6Pk) it.next()).f6rOkeW(l844Z);
            }
        }
        xuyhRKMr xuyhrkmr = l844Z.ETXmI;
        xuyhRKMr xuyhrkmr2 = l844Z.QVd7WzeM;
        if (xuyhrkmr != null) {
            xuyhrkmr.QVd7WzeM = xuyhrkmr2;
        } else {
            this.ADIKda = xuyhrkmr2;
        }
        xuyhRKMr xuyhrkmr3 = l844Z.QVd7WzeM;
        if (xuyhrkmr3 != null) {
            xuyhrkmr3.ETXmI = xuyhrkmr;
        } else {
            this.AAWjF6fH = xuyhrkmr;
        }
        l844Z.QVd7WzeM = null;
        l844Z.ETXmI = null;
        return l844Z.AAWjF6fH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((defpackage.jyhbUyLBI) UI_r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iI1ULsLBU)) {
            return false;
        }
        iI1ULsLBU ii1ulslbu = (iI1ULsLBU) obj;
        if (this.ETXmI != ii1ulslbu.ETXmI) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = ii1ulslbu.iterator();
        while (true) {
            jyhbUyLBI jyhbuylbi = (jyhbUyLBI) it;
            if (!jyhbuylbi.hasNext()) {
                break;
            }
            jyhbUyLBI jyhbuylbi2 = (jyhbUyLBI) it2;
            if (!jyhbuylbi2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) jyhbuylbi.next();
            Object next = jyhbuylbi2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            jyhbUyLBI jyhbuylbi = (jyhbUyLBI) it;
            if (!jyhbuylbi.hasNext()) {
                return i;
            }
            i += ((Map.Entry) jyhbuylbi.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        jyhbUyLBI jyhbuylbi = new jyhbUyLBI(this.ADIKda, this.AAWjF6fH, 0);
        this.QVd7WzeM.put(jyhbuylbi, Boolean.FALSE);
        return jyhbuylbi;
    }

    public xuyhRKMr l844Z(Object obj) {
        xuyhRKMr xuyhrkmr = this.ADIKda;
        while (xuyhrkmr != null && !xuyhrkmr.ADIKda.equals(obj)) {
            xuyhrkmr = xuyhrkmr.QVd7WzeM;
        }
        return xuyhrkmr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            jyhbUyLBI jyhbuylbi = (jyhbUyLBI) it;
            if (!jyhbuylbi.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) jyhbuylbi.next()).toString());
            if (jyhbuylbi.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
