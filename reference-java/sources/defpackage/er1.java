package defpackage;

import java.Ads_io.Closeable;
import java.Ads_io.EOFException;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public abstract class er1 implements Iterator, Closeable {
    public static final j1 wZgCypW = new j1("eof ", 1);
    public rr AAWjF6fH;
    public e1 ADIKda;
    public g1 QVd7WzeM = null;
    public long ETXmI = 0;
    public long yzolvGg = 0;
    public final ArrayList LyrUgTu = new ArrayList();

    static {
        PoseTrack_fr1.lfEweIeJ(er1.class);
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        g1 g1Var = this.QVd7WzeM;
        j1 j1Var = wZgCypW;
        if (g1Var == j1Var) {
            return false;
        }
        if (g1Var != null) {
            return true;
        }
        try {
            this.QVd7WzeM = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.QVd7WzeM = j1Var;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        int i = 0;
        while (true) {
            ArrayList arrayList = this.LyrUgTu;
            if (i >= arrayList.size()) {
                sb.append("]");
                return sb.toString();
            }
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((g1) arrayList.get(i)).toString());
            i++;
        }
    }

    @Override // java.util.Iterator
    /* renamed from: whjgU, reason: merged with bridge method [inline-methods] */
    public final g1 next() {
        g1 f6rOkeW;
        g1 g1Var = this.QVd7WzeM;
        if (g1Var != null && g1Var != wZgCypW) {
            this.QVd7WzeM = null;
            return g1Var;
        }
        rr rrVar = this.AAWjF6fH;
        if (rrVar == null || this.ETXmI >= this.yzolvGg) {
            this.QVd7WzeM = wZgCypW;
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        try {
            synchronized (rrVar) {
                this.AAWjF6fH.ADIKda.position((int) this.ETXmI);
                f6rOkeW = this.ADIKda.f6rOkeW(this.AAWjF6fH, this);
                this.ETXmI = this.AAWjF6fH.whjgU();
            }
            return f6rOkeW;
        } catch (EOFException unused) {
            Analytics_hLre3N.yzolvGg();
            return null;
        } catch (IOException unused2) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
    }
}
