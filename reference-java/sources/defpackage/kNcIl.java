package defpackage;

import android.graphics.Path;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class kNcIl implements Iterator, ySPXLQfd {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object QVd7WzeM;

    public kNcIl(OEaAD oEaAD, tkc1Zgxs3 tkc1zgxs3) {
        this.ADIKda = 0;
        this.AAWjF6fH = new float[8];
        Path path = oEaAD.f6rOkeW;
        int ordinal = tkc1zgxs3.ordinal();
        int i = 1;
        if (ordinal != 0) {
            if (ordinal != 1) {
                Analytics_hLre3N.ADIKda();
                throw null;
            }
            i = 2;
        }
        this.QVd7WzeM = new ud8CnKI6V(path, i);
    }

    public d0DZJ f6rOkeW() {
        wMRje wmrje;
        float[] fArr = (float[]) this.AAWjF6fH;
        if (fArr.length < 8) {
            return GJTmsI.f6rOkeW;
        }
        ud8CnKI6V ud8cnki6v = (ud8CnKI6V) this.QVd7WzeM;
        ud8cnki6v.getClass();
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(((vwHbJsYu) ud8cnki6v.AAWjF6fH).whjgU(fArr));
        wMRje wmrje2 = wMRje.ETXmI;
        wMRje wmrje3 = wMRje.LyrUgTu;
        wMRje wmrje4 = wMRje.wZgCypW;
        switch (YjE2wtb2) {
            case 0:
                wmrje = wMRje.ADIKda;
                break;
            case 1:
                wmrje = wMRje.AAWjF6fH;
                break;
            case 2:
                wmrje = wMRje.QVd7WzeM;
                break;
            case 3:
                wmrje = wmrje2;
                break;
            case 4:
                wmrje = wMRje.yzolvGg;
                break;
            case 5:
                wmrje = wmrje3;
                break;
            case 6:
                wmrje = wmrje4;
                break;
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
        if (wmrje == wmrje4) {
            return GJTmsI.f6rOkeW;
        }
        if (wmrje == wmrje3) {
            return GJTmsI.whjgU;
        }
        int ordinal = wmrje.ordinal();
        return new d0DZJ(wmrje, ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? new float[0] : new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]} : new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]} : new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]} : new float[]{fArr[0], fArr[1], fArr[2], fArr[3]} : new float[]{fArr[0], fArr[1]}, wmrje == wmrje2 ? fArr[6] : TimelineKeyframeEngine.ezDzCv6);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.ADIKda) {
            case 0:
                return ((vwHbJsYu) ((ud8CnKI6V) this.QVd7WzeM).AAWjF6fH).f6rOkeW();
            default:
                return ((Iterator) this.AAWjF6fH).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.ADIKda) {
            case 0:
                return f6rOkeW();
            default:
                return ((dLG4I) ((ZkrBfa) this.QVd7WzeM).ezDzCv6).invoke(((Iterator) this.AAWjF6fH).next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.ADIKda) {
            case 0:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
        }
    }

    public kNcIl(ZkrBfa zkrBfa) {
        this.ADIKda = 1;
        this.QVd7WzeM = zkrBfa;
        this.AAWjF6fH = ((A62Q2y) zkrBfa.whjgU).iterator();
    }
}
