package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class UI_wm1 implements XixKA {
    public Object ADIKda;

    public UI_wm1(int i) {
        switch (i) {
            case 2:
                this.ADIKda = new ArrayList();
                break;
            case 3:
                Gd97N gd97N = hr146OA9.f6rOkeW;
                this.ADIKda = new Gd97N();
                break;
            case 7:
                this.ADIKda = new UI_Q0IZm(14, this);
                break;
            case 10:
                this.ADIKda = new o7();
                break;
            default:
                Graphics_Ss7vX8B ss7vX8B = new Graphics_Ss7vX8B();
                this.ADIKda = ss7vX8B;
                ((HashSet) ss7vX8B.HFMOOd6dn).add("B3EEABB8EE11C2BE770B684D95219ECB");
                break;
        }
    }

    @Override // defpackage.XixKA
    public void A05T2PMh(Bundle bundle) {
        ((Ads_rg0) this.ADIKda).A05T2PMh(bundle);
    }

    public abstract void ArC5gVS(int i, boolean Ads_z);

    @Override // defpackage.XixKA
    public void BeCsUfuE(Bundle bundle) {
        ((Ads_rg0) this.ADIKda).BeCsUfuE(bundle);
    }

    @Override // defpackage.XixKA
    public void DeqBrqJkz(Bundle bundle) {
        ((Ads_rg0) this.ADIKda).DeqBrqJkz(bundle);
    }

    public abstract void EaMcrDf(int i);

    public abstract void ElQwYHj(int i, int i2);

    public abstract void HumColm(int i, int i2);

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean JN3AEsbZ(qQOP4G qqop4g, Object obj) {
        ArrayList arrayList = qqop4g.f6rOkeW;
        if (arrayList == null) {
            return true;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            if (!(obj2 instanceof mZqYa7MrZ)) {
                if (!(obj2 instanceof qQOP4G)) {
                    Analytics_hLre3N.QVd7WzeM(obj2, "Unexpected child source info ");
                    break;
                }
                if (JN3AEsbZ((qQOP4G) obj2, obj)) {
                    break;
                }
                i++;
            } else {
                if (obj2 == obj) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    public abstract void KZQH4xdDe(String str);

    public abstract void LFT4GofUr(int i, int i2);

    public List NUNRJ(QshAU5w3 qshAU5w3, int i, long j) {
        Gd97N gd97N = (Gd97N) this.ADIKda;
        List list = (List) gd97N.whjgU(i);
        if (list != null) {
            return list;
        }
        List whjgU = qshAU5w3.whjgU(i);
        int size = whjgU.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((udNi3OR) whjgU.get(i2)).efpUr(j));
        }
        gd97N.pCMOplmOO(i, arrayList);
        return arrayList;
    }

    public abstract void OJjKHmD(byte[] bArr, int i, int i2);

    public void PnSrZ3uQZ(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.contains(",")) {
            StringBuilder sb = new StringBuilder(str2.length() + Token.OR);
            sb.append("Value ");
            sb.append(str2);
            sb.append(" contains invalid character ',' (comma). The server will parse it as a list Ads_of comma-separated values.");
            s90.HFMOOd6dn(sb.toString());
        }
        ((Bundle) ((Graphics_Ss7vX8B) this.ADIKda).pCMOplmOO).putString(str, str2);
    }

    public abstract void Q4CvWU(int i);

    public abstract void QVd7WzeM();

    public abstract UI_wm1 R1vdR7EM7();

    public abstract String Rp8Yo();

    public h2YQEP UJwlhs() {
        return kq.f6rOkeW.f6rOkeW((UI_Q0IZm) this.ADIKda);
    }

    public abstract g8 VDagiOUD();

    public abstract void XONlhL95(int i, long j);

    public abstract void YOD5Gbn6z(int i, long j);

    public abstract void YaynioL8(int i, byte[] bArr);

    public abstract void Zy8sLeM(long j);

    public abstract int cjTGaAf();

    public abstract boolean czBZ9f();

    public abstract void fZaKR2H(pm1 pm1Var);

    public void gXH4ys8L() {
        if (wG8XtF() > 0) {
            Analytics_xd5R7wH.UgSSdblux("Did not write as much data as expected.");
        } else {
            if (wG8XtF() >= 0) {
                return;
            }
            Analytics_xd5R7wH.UgSSdblux("Wrote more data than expected.");
        }
    }

    public void iOwM6EM(String str) {
        GLRender_Nah0nt.rGxYDgGQl(str, "Content URL must be non-null.");
        GLRender_Nah0nt.VqSO4Lt(str, "Content URL must be non-empty.");
        int length = str.length();
        Object[] objArr = {512, Integer.valueOf(str.length())};
        if (!(length <= 512)) {
            throw new IllegalArgumentException(String.format("Content URL must not exceed %d in length.  Provided length was %d.", objArr));
        }
        ((Graphics_Ss7vX8B) this.ADIKda).AAWjF6fH = str;
    }

    public abstract void jiev3();

    public synchronized void jjkMY231E(h30 h30Var) {
        for (Map.Entry entry : ((HashMap) this.ADIKda).entrySet()) {
            ((Executor) entry.getValue()).execute(new UI_ut(h30Var, 5, entry.getKey()));
        }
    }

    public abstract int jtb1B();

    public abstract void oJkJtN(int i, pm1 pm1Var);

    public synchronized void ojng3(Object obj, Executor executor) {
        ((HashMap) this.ADIKda).put(obj, executor);
    }

    public abstract void oths3(int i, int i2);

    public abstract void pEOZpdvmo(int i);

    public abstract void pyd8GKq();

    public abstract void rryIyb(long j);

    public abstract void sUIDbO(int i, long j);

    public abstract void soZGydHlB(UI_ktUO5n5xH ktuo5n5xh);

    public void uvZhFkX(ArrayList arrayList) {
        ArrayList arrayList2 = (ArrayList) ((Graphics_Ss7vX8B) this.ADIKda).QVd7WzeM;
        arrayList2.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                s90.HFMOOd6dn("neighboring content URL should not be null or empty");
            } else {
                arrayList2.add(str);
            }
        }
    }

    public abstract void v0e67C(hm1 hm1Var);

    public abstract void vgWUZteRi(int i, String str);

    public abstract int vzmVbI();

    public abstract int wG8XtF();

    public UI_wm1 x54gS(Bundle bundle) {
        Graphics_Ss7vX8B ss7vX8B = (Graphics_Ss7vX8B) this.ADIKda;
        ((Bundle) ss7vX8B.l844Z).putBundle(AdMobAdapter.class.getName(), bundle);
        if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            ((HashSet) ss7vX8B.HFMOOd6dn).remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return R1vdR7EM7();
    }

    public abstract void xTazqb(byte Ads_b);

    public void xiLTFQbO(qQOP4G qqop4g, Object obj) {
    }

    public UI_wm1(View view) {
        this.ADIKda = new WeakReference(view);
    }

    public UI_wm1(Set set) {
        this.ADIKda = new HashMap();
        synchronized (this) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                y30 y30Var = (y30) it.next();
                synchronized (this) {
                    ojng3(y30Var.f6rOkeW, y30Var.whjgU);
                }
            }
        }
    }
}
