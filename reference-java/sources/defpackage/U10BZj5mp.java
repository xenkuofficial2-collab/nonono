package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class U10BZj5mp implements Iterator, ySPXLQfd {
    public final Iterator AAWjF6fH;
    public final jAL4kp1Rj ADIKda;
    public Map.Entry ETXmI;
    public final /* synthetic */ int LyrUgTu;
    public int QVd7WzeM;
    public Map.Entry yzolvGg;

    public U10BZj5mp(jAL4kp1Rj jal4kp1rj, Iterator it, int i) {
        this.LyrUgTu = i;
        this.ADIKda = jal4kp1rj;
        this.AAWjF6fH = it;
        this.QVd7WzeM = jal4kp1rj.whjgU().ul9uLJUM;
        f6rOkeW();
    }

    public final void f6rOkeW() {
        this.ETXmI = this.yzolvGg;
        Iterator it = this.AAWjF6fH;
        this.yzolvGg = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.yzolvGg != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.LyrUgTu) {
            case 0:
                f6rOkeW();
                if (this.ETXmI == null) {
                    Analytics_xd5R7wH.ADIKda();
                    break;
                } else {
                    break;
                }
            case 1:
                Map.Entry entry = this.yzolvGg;
                if (entry == null) {
                    Analytics_xd5R7wH.ADIKda();
                    break;
                } else {
                    f6rOkeW();
                    break;
                }
            default:
                Map.Entry entry2 = this.yzolvGg;
                if (entry2 == null) {
                    Analytics_xd5R7wH.ADIKda();
                    break;
                } else {
                    f6rOkeW();
                    break;
                }
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        jAL4kp1Rj jal4kp1rj = this.ADIKda;
        if (jal4kp1rj.whjgU().ul9uLJUM != this.QVd7WzeM) {
            Analytics_xd5R7wH.HFMOOd6dn();
            return;
        }
        Map.Entry entry = this.ETXmI;
        if (entry == null) {
            Analytics_xd5R7wH.ADIKda();
            return;
        }
        jal4kp1rj.remove(entry.getKey());
        this.ETXmI = null;
        this.QVd7WzeM = jal4kp1rj.whjgU().ul9uLJUM;
    }
}
