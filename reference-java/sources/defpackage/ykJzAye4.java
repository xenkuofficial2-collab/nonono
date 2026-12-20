package defpackage;

import java.Ads_io.File;
import java.util.ArrayDeque;

/* loaded from: classes2.dex */
public final class ykJzAye4 extends xBFta {
    public final /* synthetic */ ZkrBfa ETXmI;
    public final ArrayDeque QVd7WzeM;

    public ykJzAye4(ZkrBfa zkrBfa) {
        this.ETXmI = zkrBfa;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.QVd7WzeM = arrayDeque;
        File file = (File) zkrBfa.whjgU;
        if (file.isDirectory()) {
            arrayDeque.push(whjgU(file));
        } else if (file.isFile()) {
            arrayDeque.push(new yNGHk(file));
        } else {
            this.ADIKda = 2;
        }
    }

    @Override // defpackage.xBFta
    public final void f6rOkeW() {
        File file;
        File f6rOkeW;
        while (true) {
            ArrayDeque arrayDeque = this.QVd7WzeM;
            cJl6HI cjl6hi = (cJl6HI) arrayDeque.peek();
            if (cjl6hi == null) {
                file = null;
                break;
            }
            f6rOkeW = cjl6hi.f6rOkeW();
            if (f6rOkeW == null) {
                arrayDeque.pop();
            } else if (f6rOkeW.equals(cjl6hi.f6rOkeW) || !f6rOkeW.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(whjgU(f6rOkeW));
            }
        }
        file = f6rOkeW;
        if (file == null) {
            this.ADIKda = 2;
        } else {
            this.AAWjF6fH = file;
            this.ADIKda = 1;
        }
    }

    public final NYuvr whjgU(File file) {
        int ordinal = ((Pqvv0NZ) this.ETXmI.ezDzCv6).ordinal();
        if (ordinal == 0) {
            return new P4p0K2OD(file);
        }
        if (ordinal == 1) {
            return new j2tdxe9(file);
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }
}
