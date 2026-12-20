package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class q0 implements Comparable {
    public final int AAWjF6fH;
    public final u0 ADIKda;
    public final int ETXmI;
    public PoseTrack_d2cKHXQx K9OlLG;
    public final r0 LyrUgTu;
    public final String QVd7WzeM;
    public boolean VqSO4Lt;
    public f0 qLct9R1Ik;
    public final tmR69jjw0 rGxYDgGQl;
    public UI_ktUO5n5xH rj2oTU;
    public Integer wZgCypW;
    public final Object yzolvGg;

    public q0(int i, String str, r0 r0Var) {
        Uri parse;
        String host;
        this.ADIKda = u0.ezDzCv6 ? new u0() : null;
        this.yzolvGg = new Object();
        int i2 = 0;
        this.VqSO4Lt = false;
        this.qLct9R1Ik = null;
        this.AAWjF6fH = i;
        this.QVd7WzeM = str;
        this.LyrUgTu = r0Var;
        tmR69jjw0 tmr69jjw0 = new tmR69jjw0(5);
        tmr69jjw0.whjgU = 2500;
        this.rGxYDgGQl = tmr69jjw0;
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (host = parse.getHost()) != null) {
            i2 = host.hashCode();
        }
        this.ETXmI = i2;
    }

    public final void AAWjF6fH(dFMsijD dfmsijd) {
        UI_ktUO5n5xH ktuo5n5xh;
        List list;
        synchronized (this.yzolvGg) {
            ktuo5n5xh = this.rj2oTU;
        }
        if (ktuo5n5xh != null) {
            f0 f0Var = (f0) dfmsijd.QVd7WzeM;
            if (f0Var != null) {
                if (f0Var.l844Z >= System.currentTimeMillis()) {
                    String ul9uLJUM = ul9uLJUM();
                    synchronized (ktuo5n5xh) {
                        list = (List) ((HashMap) ktuo5n5xh.AAWjF6fH).remove(ul9uLJUM);
                    }
                    if (list != null) {
                        if (v0.f6rOkeW) {
                            v0.f6rOkeW("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), ul9uLJUM);
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((UI_uv0) ktuo5n5xh.yzolvGg).QVd7WzeM((q0) it.next(), dfmsijd, null);
                        }
                        return;
                    }
                    return;
                }
            }
            ktuo5n5xh.ETXmI(this);
        }
    }

    public abstract void ADIKda(Object obj);

    public final boolean HFMOOd6dn() {
        boolean Ads_z;
        synchronized (this.yzolvGg) {
            Ads_z = this.VqSO4Lt;
        }
        return Ads_z;
    }

    public final void QVd7WzeM() {
        UI_ktUO5n5xH ktuo5n5xh;
        synchronized (this.yzolvGg) {
            ktuo5n5xh = this.rj2oTU;
        }
        if (ktuo5n5xh != null) {
            ktuo5n5xh.ETXmI(this);
        }
    }

    public byte[] UgSSdblux() {
        return null;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.wZgCypW.intValue() - ((q0) obj).wZgCypW.intValue();
    }

    public final void ezDzCv6() {
        PoseTrack_d2cKHXQx d2ckhxqx = this.K9OlLG;
        if (d2ckhxqx != null) {
            d2ckhxqx.AAWjF6fH();
        }
    }

    public final void f6rOkeW(String str) {
        if (u0.ezDzCv6) {
            this.ADIKda.f6rOkeW(Thread.currentThread().getId(), str);
        }
    }

    public Map l844Z() {
        return Collections.EMPTY_MAP;
    }

    public abstract dFMsijD pCMOplmOO(m0 m0Var);

    public final String toString() {
        String valueOf = String.valueOf(Integer.toHexString(this.ETXmI));
        synchronized (this.yzolvGg) {
        }
        Integer num = this.wZgCypW;
        String str = this.QVd7WzeM;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(num).length();
        String concat = "0x".concat(valueOf);
        StringBuilder sb = new StringBuilder(concat.length() + length + 5 + 8 + length2);
        x81uH1X.O6GpiiET(sb, "[ ] ", str, " ", concat);
        sb.append(" NORMAL ");
        sb.append(num);
        return sb.toString();
    }

    public final String ul9uLJUM() {
        int i = this.AAWjF6fH;
        String str = this.QVd7WzeM;
        if (i == 0) {
            return str;
        }
        String num = Integer.toString(1);
        return lwH0w.LyrUgTu(num, "-", str, new StringBuilder(String.valueOf(num).length() + 1 + String.valueOf(str).length()));
    }

    public final void whjgU(String str) {
        PoseTrack_d2cKHXQx d2ckhxqx = this.K9OlLG;
        if (d2ckhxqx != null) {
            HashSet hashSet = (HashSet) d2ckhxqx.ezDzCv6;
            synchronized (hashSet) {
                hashSet.remove(this);
            }
            ArrayList arrayList = (ArrayList) d2ckhxqx.f6rOkeW;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            d2ckhxqx.AAWjF6fH();
        }
        if (u0.ezDzCv6) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new q0KJGIhJB(this, str, id));
                return;
            }
            u0 u0Var = this.ADIKda;
            u0Var.f6rOkeW(id, str);
            u0Var.whjgU(toString());
        }
    }
}
