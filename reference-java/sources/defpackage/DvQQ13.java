package defpackage;

import java.Ads_io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class DvQQ13 extends ml5g8EE implements dLG4I {
    public Serializable AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public final /* synthetic */ gJtZui6 K9OlLG;
    public int LyrUgTu;
    public Object QVd7WzeM;
    public final /* synthetic */ Graphics_hp VqSO4Lt;
    public int wZgCypW;
    public Iterator yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public DvQQ13(gJtZui6 gjtzui6, Graphics_hp hpVar, Skjdi skjdi) {
        super(1, skjdi);
        this.K9OlLG = gjtzui6;
        this.VqSO4Lt = hpVar;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Skjdi skjdi) {
        return new DvQQ13(this.K9OlLG, this.VqSO4Lt, skjdi);
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        return ((DvQQ13) create((Skjdi) obj)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex iIKfq5vsI;
        DataModel_TXEfk3 tXEfk3;
        DataModel_EyVXRY eyVXRY;
        DataModel_EyVXRY eyVXRY2;
        Iterator it;
        Mutex mutex;
        DataModel_TXEfk3 tXEfk32;
        DataModel_EyVXRY eyVXRY3;
        MLaHk mLaHk;
        IIKfq5vsI iIKfq5vsI2;
        DataModel_EyVXRY eyVXRY4;
        DataModel_TXEfk3 tXEfk33;
        Object obj2;
        int hashCode;
        Object whjgU;
        Object obj3;
        int i = this.wZgCypW;
        Graphics_hp hpVar = this.VqSO4Lt;
        gJtZui6 gjtzui6 = this.K9OlLG;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            iIKfq5vsI = new IIKfq5vsI();
            tXEfk3 = new DataModel_TXEfk3();
            eyVXRY = new DataModel_EyVXRY();
            this.ADIKda = iIKfq5vsI;
            this.AAWjF6fH = tXEfk3;
            this.QVd7WzeM = eyVXRY;
            this.ETXmI = eyVXRY;
            this.wZgCypW = 1;
            obj = gJtZui6.UgSSdblux(gjtzui6, true, this);
            if (obj != chvqd) {
                eyVXRY2 = eyVXRY;
            }
            return chvqd;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.LyrUgTu;
                    obj3 = this.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return new r2SHe6(obj3, hashCode, ((Number) obj).intValue());
                }
                Object obj4 = (Mutex) this.QVd7WzeM;
                eyVXRY4 = (DataModel_EyVXRY) this.AAWjF6fH;
                tXEfk33 = (DataModel_TXEfk3) this.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                obj2 = obj4;
                try {
                    tXEfk33.ADIKda = true;
                    ((IIKfq5vsI) obj2).pCMOplmOO(null);
                    Object obj5 = eyVXRY4.ADIKda;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    mRDEOdekU HFMOOd6dn = gjtzui6.HFMOOd6dn();
                    this.ADIKda = obj5;
                    this.AAWjF6fH = null;
                    this.QVd7WzeM = null;
                    this.LyrUgTu = hashCode;
                    this.wZgCypW = 4;
                    whjgU = HFMOOd6dn.whjgU(this);
                    if (whjgU != chvqd) {
                        obj = whjgU;
                        obj3 = obj5;
                        return new r2SHe6(obj3, hashCode, ((Number) obj).intValue());
                    }
                    return chvqd;
                } catch (Throwable th) {
                    ((IIKfq5vsI) obj2).pCMOplmOO(null);
                    throw th;
                }
            }
            it = this.yzolvGg;
            mLaHk = (MLaHk) this.ETXmI;
            eyVXRY3 = (DataModel_EyVXRY) this.QVd7WzeM;
            tXEfk32 = (DataModel_TXEfk3) this.AAWjF6fH;
            mutex = (Mutex) this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            while (it.hasNext()) {
                HZG6iE9 hZG6iE9 = (HZG6iE9) it.next();
                this.ADIKda = mutex;
                this.AAWjF6fH = tXEfk32;
                this.QVd7WzeM = eyVXRY3;
                this.ETXmI = mLaHk;
                this.yzolvGg = it;
                this.wZgCypW = 2;
                if (hZG6iE9.invoke(mLaHk, this) == chvqd) {
                    break;
                }
            }
            eyVXRY2 = eyVXRY3;
            tXEfk3 = tXEfk32;
            iIKfq5vsI = mutex;
            hpVar.ETXmI = null;
            this.ADIKda = tXEfk3;
            this.AAWjF6fH = eyVXRY2;
            this.QVd7WzeM = iIKfq5vsI;
            this.ETXmI = null;
            this.yzolvGg = null;
            this.wZgCypW = 3;
            iIKfq5vsI2 = (IIKfq5vsI) iIKfq5vsI;
            if (iIKfq5vsI2.l844Z(this) != chvqd) {
                eyVXRY4 = eyVXRY2;
                tXEfk33 = tXEfk3;
                obj2 = iIKfq5vsI2;
                tXEfk33.ADIKda = true;
                ((IIKfq5vsI) obj2).pCMOplmOO(null);
                Object obj52 = eyVXRY4.ADIKda;
                if (obj52 == null) {
                }
                mRDEOdekU HFMOOd6dn2 = gjtzui6.HFMOOd6dn();
                this.ADIKda = obj52;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.LyrUgTu = hashCode;
                this.wZgCypW = 4;
                whjgU = HFMOOd6dn2.whjgU(this);
                if (whjgU != chvqd) {
                }
            }
            return chvqd;
        }
        eyVXRY = (DataModel_EyVXRY) this.ETXmI;
        eyVXRY2 = (DataModel_EyVXRY) this.QVd7WzeM;
        tXEfk3 = (DataModel_TXEfk3) this.AAWjF6fH;
        iIKfq5vsI = (Mutex) this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        eyVXRY.ADIKda = ((r2SHe6) obj).whjgU;
        MLaHk mLaHk2 = new MLaHk(iIKfq5vsI, tXEfk3, eyVXRY2, gjtzui6);
        List list = (List) hpVar.ETXmI;
        if (list != null) {
            it = list.iterator();
            mutex = iIKfq5vsI;
            tXEfk32 = tXEfk3;
            eyVXRY3 = eyVXRY2;
            mLaHk = mLaHk2;
            while (it.hasNext()) {
            }
            eyVXRY2 = eyVXRY3;
            tXEfk3 = tXEfk32;
            iIKfq5vsI = mutex;
        }
        hpVar.ETXmI = null;
        this.ADIKda = tXEfk3;
        this.AAWjF6fH = eyVXRY2;
        this.QVd7WzeM = iIKfq5vsI;
        this.ETXmI = null;
        this.yzolvGg = null;
        this.wZgCypW = 3;
        iIKfq5vsI2 = (IIKfq5vsI) iIKfq5vsI;
        if (iIKfq5vsI2.l844Z(this) != chvqd) {
        }
        return chvqd;
    }
}
