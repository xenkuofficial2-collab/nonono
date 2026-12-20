package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/* loaded from: classes2.dex */
public final class uJBfz2bD implements hKeKKE8J, n54HmY39p {
    public long AAWjF6fH;
    public long ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    public uJBfz2bD(long j) {
        PoseTrack_ATPsxy9L.QsFrG(((uvAWn) this.QVd7WzeM) == null);
        this.ADIKda = j;
        this.AAWjF6fH = j + 65536;
    }

    public static uJBfz2bD efpUr(GLRender_NOXDWhz nOXDWhz, byte[] bArr, boolean Ads_z) {
        nOXDWhz.O6GpiiET();
        ((s2) nOXDWhz.AAWjF6fH).ezDzCv6.QVd7WzeM = b2.l844Z(bArr);
        List list = (List) nOXDWhz.kYyJL6z(Optional.empty());
        long longValue = ((Long) list.get(0)).longValue();
        long longValue2 = ((Long) list.get(1)).longValue();
        long longValue3 = ((Long) list.get(2)).longValue();
        nOXDWhz.nccOKIk2y(longValue, Optional.empty());
        byte[] rDKpR1 = EffectDef_swMCD5Wa.rDKpR1();
        String HFMOOd6dn = d61.ul9uLJUM.HFMOOd6dn(rDKpR1.length, rDKpR1);
        int length = HFMOOd6dn.length();
        String str = true != Ads_z ? "" : "-s";
        String LyrUgTu = lwH0w.LyrUgTu("3.960507516.", HFMOOd6dn, str, new StringBuilder(str.length() + length + 12));
        uJBfz2bD ujbfz2bd = new uJBfz2bD();
        ujbfz2bd.QVd7WzeM = nOXDWhz;
        ujbfz2bd.ADIKda = longValue2;
        ujbfz2bd.AAWjF6fH = longValue3;
        ujbfz2bd.ETXmI = LyrUgTu;
        return ujbfz2bd;
    }

    public void AAWjF6fH(int i, int i2, long j, Object obj) {
        long j2 = this.ADIKda;
        dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ETXmI;
        long j3 = i2 | (i << 32);
        jIEQ0dm jieq0dm = (jIEQ0dm) linkedHashMap.remove(Long.valueOf(j3));
        if (jieq0dm != null) {
            this.AAWjF6fH -= jieq0dm.whjgU;
            dlg4i.invoke(jieq0dm.f6rOkeW);
        }
        if (j > j2 || j <= 0) {
            dlg4i.invoke(obj);
            return;
        }
        while (this.AAWjF6fH > j2 - j) {
            Set entrySet = linkedHashMap.entrySet();
            entrySet.getClass();
            Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(entrySet);
            vMWSEP5G.getClass();
            Map.Entry entry = (Map.Entry) vMWSEP5G;
            linkedHashMap.remove(entry.getKey());
            this.AAWjF6fH -= ((jIEQ0dm) entry.getValue()).whjgU;
            dlg4i.invoke(((jIEQ0dm) entry.getValue()).f6rOkeW);
        }
        linkedHashMap.put(Long.valueOf(j3), new jIEQ0dm(obj, j));
        this.AAWjF6fH += j;
    }

    public String ADIKda(int i) {
        int u7AVZt5 = u7AVZt5();
        byte[] ETXmI = ETXmI(u7AVZt5, 255L, "name");
        int i2 = u7AVZt5 + 1;
        qLct9R1Ik(((((i2 + i) - 1) / i) * i) - i2);
        char[] cArr = new char[u7AVZt5];
        for (int i3 = 0; i3 < u7AVZt5; i3++) {
            cArr[i3] = (char) (ETXmI[i3] & 255);
        }
        return new String(cArr);
    }

    public byte[] ETXmI(long j, long j2, String str) {
        if (j <= j2) {
            K9OlLG(j, str);
            int i = (int) j;
            byte[] bArr = new byte[i];
            yzolvGg(i, bArr);
            return bArr;
        }
        throw new keeKZkM(XD4qzL8.wZgCypW, str + " too large: " + j);
    }

    @Override // defpackage.hKeKKE8J
    public long HFMOOd6dn(Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return Long.MAX_VALUE;
    }

    public void K9OlLG(long j, String str) {
        if (j < 0 || j > this.ADIKda - this.AAWjF6fH) {
            throw new keeKZkM(XD4qzL8.wZgCypW, str + ": " + j + " bytes past the end");
        }
    }

    public int LjzdkTaiR() {
        byte[] bArr = (byte[]) this.ETXmI;
        yzolvGg(2, bArr);
        return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
    }

    public long LyrUgTu(long j) {
        long j2 = this.AAWjF6fH;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.ADIKda;
        long j5 = j3 / j4;
        return (((I6jEBWk) this.ETXmI) == I6jEBWk.ADIKda || j5 % 2 == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP O6GpiiET(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return ((a3nCR) this.QVd7WzeM).O6GpiiET(LyrUgTu(j), dr4CJZP, dr4CJZP2, wZgCypW(j, dr4CJZP, dr4CJZP3, dr4CJZP2));
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP QVd7WzeM(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return ((a3nCR) this.QVd7WzeM).QVd7WzeM(LyrUgTu(j), dr4CJZP, dr4CJZP2, wZgCypW(j, dr4CJZP, dr4CJZP3, dr4CJZP2));
    }

    @Override // defpackage.n54HmY39p
    public q9tsaq UgSSdblux() {
        PoseTrack_ATPsxy9L.QsFrG(this.ADIKda != -1);
        return new jv67WtL((mezNKc) this.QVd7WzeM, this.ADIKda, 0);
    }

    public void ezDzCv6() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ETXmI;
        Collection values = linkedHashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((dLG4I) this.QVd7WzeM).invoke(((jIEQ0dm) it.next()).f6rOkeW);
        }
        linkedHashMap.clear();
        this.AAWjF6fH = 0L;
    }

    public String f6rOkeW() {
        byte[] bArr = (byte[]) this.ETXmI;
        yzolvGg(4, bArr);
        char[] cArr = new char[4];
        for (int i = 0; i < 4; i++) {
            cArr[i] = (char) (bArr[i] & 255);
        }
        return new String(cArr);
    }

    public long kYyJL6z() {
        return ul9uLJUM() & 4294967295L;
    }

    @Override // defpackage.n54HmY39p
    public long l844Z(wxsYeFdA7 wxsyefda7) {
        long j = this.AAWjF6fH;
        if (j < 0) {
            return -1L;
        }
        this.AAWjF6fH = -1L;
        return -(j + 2);
    }

    public String nccOKIk2y() {
        long kYyJL6z = kYyJL6z();
        K9OlLG(2 * kYyJL6z, "unicode string");
        int i = (int) kYyJL6z;
        StringBuilder sb = new StringBuilder(i <= 4096 ? i : 4096);
        for (int i2 = 0; i2 < i; i2++) {
            char LjzdkTaiR = (char) LjzdkTaiR();
            if (LjzdkTaiR != 0) {
                sb.append(LjzdkTaiR);
            }
        }
        return sb.toString();
    }

    @Override // defpackage.n54HmY39p
    public void pCMOplmOO(long j) {
        long[] jArr = (long[]) ((AssetMgmt_rZXh6A5) this.ETXmI).ADIKda;
        this.AAWjF6fH = jArr[to0.rj2oTU(jArr, j, true)];
    }

    public void qLct9R1Ik(long j) {
        fxxTPcTzQ fxxtpctzq = (fxxTPcTzQ) this.QVd7WzeM;
        K9OlLG(j, "skip");
        long j2 = j;
        while (j2 > 0) {
            long skip = fxxtpctzq.skip(j2);
            if (skip > 0) {
                j2 -= skip;
            } else {
                if (fxxtpctzq.read((byte[]) this.ETXmI, 0, 1) <= 0) {
                    throw new keeKZkM(XD4qzL8.wZgCypW, "unexpected end Ads_of file");
                }
                j2--;
            }
        }
        this.AAWjF6fH += j;
    }

    public void rGxYDgGQl(long j) {
        long j2 = this.AAWjF6fH;
        if (j < j2) {
            throw new keeKZkM(XD4qzL8.wZgCypW, "section overlaps the previous one");
        }
        qLct9R1Ik(j - j2);
    }

    public int u7AVZt5() {
        byte[] bArr = (byte[]) this.ETXmI;
        yzolvGg(1, bArr);
        return bArr[0] & 255;
    }

    public int ul9uLJUM() {
        byte[] bArr = (byte[]) this.ETXmI;
        yzolvGg(4, bArr);
        return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
    }

    public Dr4CJZP wZgCypW(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        long j2 = this.AAWjF6fH;
        long j3 = j + j2;
        long j4 = this.ADIKda;
        return j3 > j4 ? ((a3nCR) this.QVd7WzeM).QVd7WzeM(j4 - j2, dr4CJZP, dr4CJZP3, dr4CJZP2) : dr4CJZP2;
    }

    @Override // defpackage.hKeKKE8J
    public boolean whjgU() {
        return true;
    }

    public void yzolvGg(int i, byte[] bArr) {
        bArr.getClass();
        long j = i;
        K9OlLG(j, "read");
        int i2 = 0;
        while (i2 < i) {
            int read = ((fxxTPcTzQ) this.QVd7WzeM).read(bArr, i2, i - i2);
            if (read <= 0) {
                throw new keeKZkM(XD4qzL8.wZgCypW, "unexpected end Ads_of file");
            }
            i2 += read;
        }
        this.AAWjF6fH += j;
    }

    public uJBfz2bD(String str, byte[] bArr, long j, long j2) {
        this.QVd7WzeM = str;
        this.ETXmI = bArr;
        this.ADIKda = j;
        this.AAWjF6fH = j2;
    }

    public uJBfz2bD(long j, dLG4I dlg4i) {
        this.ADIKda = j;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = new LinkedHashMap();
    }

    public uJBfz2bD(fxxTPcTzQ fxxtpctzq, long j) {
        this.QVd7WzeM = fxxtpctzq;
        this.ADIKda = j;
        this.ETXmI = new byte[8];
    }
}
