package defpackage;

import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_c30 implements h30, y71, xe, wy, UI_jt0, rh0, ga0, zMWLs {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ UI_c30(ty1 ty1Var, i42 i42Var, dt1 dt1Var) {
        this.ADIKda = 12;
        this.AAWjF6fH = i42Var;
    }

    @Override // defpackage.rh0
    public void AAWjF6fH(xy xyVar) {
        vx vxVar = (vx) xyVar;
        tl0 tl0Var = (tl0) this.AAWjF6fH;
        synchronized (tl0Var) {
            try {
                vx vxVar2 = tl0Var.rj2oTU;
                if (vxVar2 != null) {
                    vxVar2.ul9uLJUM();
                }
                tl0Var.rj2oTU = vxVar;
                UI_zs zsVar = vxVar.ETXmI;
                if (zsVar != null) {
                    zsVar.hnbcH(tl0Var);
                }
                tl0Var.LyrUgTu.whjgU(new Ads_wx(vxVar, tl0Var, tl0Var.LyrUgTu, tl0Var.K9OlLG));
                vxVar.f6rOkeW();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ADIKda(EnumMap enumMap, long j) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", "start_preload");
        f6rOkeW.kYyJL6z("sp_ts", Long.toString(j));
        f6rOkeW.kYyJL6z("pv", "1");
        for (PIWWIs pIWWIs : enumMap.keySet()) {
            String valueOf = String.valueOf(pIWWIs.name().toLowerCase(Locale.ENGLISH));
            f6rOkeW.kYyJL6z(valueOf.concat("_count"), Integer.toString(((Integer) enumMap.get(pIWWIs)).intValue()));
        }
        f6rOkeW.nccOKIk2y();
    }

    @Override // defpackage.xe
    public JSONObject ETXmI() {
        return null;
    }

    @Override // defpackage.zMWLs
    public Object HFMOOd6dn(w42 w42Var) {
        MediaCodec_wx1 wx1Var = (MediaCodec_wx1) this.AAWjF6fH;
        if (!w42Var.AAWjF6fH() && !w42Var.ul9uLJUM) {
            Exception HFMOOd6dn = w42Var.HFMOOd6dn();
            if (HFMOOd6dn instanceof TXjpR0) {
                int i = ((TXjpR0) HFMOOd6dn).ADIKda.ADIKda;
                if (i == 43001 || i == 43002 || i == 43003 || i == 17) {
                    return ((GLRender_lv1) wx1Var.AAWjF6fH).ul9uLJUM();
                }
                if (i == 43000) {
                    return PoseTrack_RG1xsfDXV.LyrUgTu(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (i == 15) {
                    return PoseTrack_RG1xsfDXV.LyrUgTu(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return w42Var;
    }

    public void K9OlLG(long j, long j2, long j3, long j4, long j5) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", "iic");
        f6rOkeW.kYyJL6z("pat", Long.toString(j));
        f6rOkeW.kYyJL6z("bot", Long.toString(j2));
        f6rOkeW.kYyJL6z("cim", Long.toString(j3));
        f6rOkeW.kYyJL6z("mbot", Long.toString(j4));
        f6rOkeW.kYyJL6z("mim", Long.toString(j5));
        f6rOkeW.nccOKIk2y();
    }

    public void LyrUgTu(long j, int i, int i2, String str, fr0 fr0Var, String str2) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("ppla_ts", Long.toString(j));
        f6rOkeW.kYyJL6z("ad_format", fr0Var.f6rOkeW());
        f6rOkeW.kYyJL6z("ad_unit_id", fr0Var.f6rOkeW);
        f6rOkeW.kYyJL6z("pid", fr0Var.ezDzCv6);
        f6rOkeW.kYyJL6z("max_ads", Integer.toString(i));
        f6rOkeW.kYyJL6z("cache_size", Integer.toString(i2));
        f6rOkeW.kYyJL6z("action", "poll_ad");
        if (str != null) {
            f6rOkeW.kYyJL6z("gqi", str);
        }
        f6rOkeW.kYyJL6z("pv", str2);
        f6rOkeW.nccOKIk2y();
    }

    public void QVd7WzeM(int i, int i2, long j, Long l, String str, fr0 fr0Var, String str2) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("plaac_ts", Long.toString(j));
        f6rOkeW.kYyJL6z("max_ads", Integer.toString(i));
        f6rOkeW.kYyJL6z("cache_size", Integer.toString(i2));
        f6rOkeW.kYyJL6z("action", "is_ad_available");
        if (fr0Var != null) {
            f6rOkeW.kYyJL6z("ad_unit_id", fr0Var.f6rOkeW);
            f6rOkeW.kYyJL6z("pid", fr0Var.ezDzCv6);
            f6rOkeW.kYyJL6z("ad_format", fr0Var.f6rOkeW());
        }
        if (l != null) {
            f6rOkeW.kYyJL6z("plaay_ts", Long.toString(l.longValue()));
        }
        if (str != null) {
            f6rOkeW.kYyJL6z("gqi", str);
        }
        f6rOkeW.kYyJL6z("pv", str2);
        f6rOkeW.nccOKIk2y();
    }

    @Override // defpackage.UI_jt0
    /* renamed from: UgSSdblux, reason: collision with other method in class */
    public void mo10UgSSdblux() {
        jv jvVar = (jv) this.AAWjF6fH;
        ((p10) jvVar.qLct9R1Ik.ul9uLJUM()).wZgCypW();
        d40 d40Var = (d40) jvVar.kYyJL6z.ul9uLJUM();
        synchronized (d40Var) {
            d40Var.jjkMY231E(un.rGxYDgGQl);
        }
    }

    public void VqSO4Lt(String str, long j, String str2, String str3, PIWWIs pIWWIs, int i, int i2, int i3) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", str);
        f6rOkeW.kYyJL6z("pat", Long.toString(j));
        f6rOkeW.kYyJL6z("ad_format", pIWWIs.name().toLowerCase(Locale.ENGLISH));
        f6rOkeW.kYyJL6z("max_ads", Integer.toString(i));
        f6rOkeW.kYyJL6z("cache_size", Integer.toString(i2));
        f6rOkeW.kYyJL6z("pas", Integer.toString(i3));
        f6rOkeW.kYyJL6z("pv", "2");
        f6rOkeW.kYyJL6z("ad_unit_id", str3);
        f6rOkeW.kYyJL6z("pid", str2);
        f6rOkeW.nccOKIk2y();
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HFHAhMtLz)).booleanValue()) {
            h32.YjE2wtb2.pCMOplmOO.l844Z("omid native display exp", th);
        }
    }

    public void ezDzCv6(int i, long j, fr0 fr0Var, String str) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", "start_preload");
        f6rOkeW.kYyJL6z("sp_ts", Long.toString(j));
        f6rOkeW.kYyJL6z("ad_format", fr0Var.f6rOkeW());
        f6rOkeW.kYyJL6z("ad_unit_id", fr0Var.f6rOkeW);
        f6rOkeW.kYyJL6z("pid", fr0Var.ezDzCv6);
        f6rOkeW.kYyJL6z("max_ads", Integer.toString(i));
        f6rOkeW.kYyJL6z("pv", str);
        f6rOkeW.nccOKIk2y();
    }

    @Override // defpackage.xe, defpackage.rh0
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public void mo11f6rOkeW() {
        switch (this.ADIKda) {
            case 2:
                UI_o50 o50Var = ((UI_t70) this.AAWjF6fH).ETXmI;
                if (o50Var != null) {
                    synchronized (o50Var) {
                        o50Var.LyrUgTu.lfEweIeJ("_videoMediaView");
                    }
                    return;
                }
                return;
            case 3:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xOB9v)).booleanValue()) {
                    Analytics_xm f6rOkeW = ((da0) ((UI_SfPYoFu) this.AAWjF6fH).ETXmI).f6rOkeW();
                    f6rOkeW.kYyJL6z("action", "ptard");
                    f6rOkeW.kYyJL6z("ptard", "r");
                    f6rOkeW.nccOKIk2y();
                    return;
                }
                return;
            default:
                tl0 tl0Var = (tl0) this.AAWjF6fH;
                synchronized (tl0Var) {
                    tl0Var.rj2oTU = null;
                }
                return;
        }
    }

    public void l844Z(RemoteException remoteException) {
        ((UI_SfPYoFu) this.AAWjF6fH).u7AVZt5();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pmP4T3)).booleanValue()) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("Preconnect Remote", remoteException);
        }
    }

    public void pCMOplmOO(Object obj, Object... objArr) {
        List asList = Arrays.asList(objArr);
        boolean Ads_z = true;
        if (obj == null) {
            Iterator it = asList.iterator();
            StringBuilder sb = new StringBuilder("[");
            while (it.hasNext()) {
                if (!Ads_z) {
                    sb.append(", ");
                }
                sb.append(it.next());
                Ads_z = false;
            }
            sb.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb.toString()));
        }
        Iterator it2 = asList.iterator();
        if (it2.hasNext()) {
            u31 u31Var = (u31) this.AAWjF6fH;
            if (u31Var == null) {
                u31Var = new u31();
                u31Var.yzolvGg = Math.min(Math.max(3, 1), 1073741823);
                this.AAWjF6fH = u31Var;
            }
            a41 a41Var = (a41) u31Var.get(obj);
            if (a41Var == null) {
                a41Var = n41.rGxYDgGQl(asList instanceof Set ? Math.max(4, ((Set) asList).size()) : 4);
                u31 u31Var2 = (u31) this.AAWjF6fH;
                if (u31Var2 == null) {
                    u31Var2 = new u31();
                    u31Var2.yzolvGg = Math.min(Math.max(3, 1), 1073741823);
                    this.AAWjF6fH = u31Var2;
                }
                u31Var2.put(obj, a41Var);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                PoseTrack_WFQv2VwP.YjE2wtb2(obj, next);
                a41Var.ezDzCv6(next);
            }
        }
    }

    public void qLct9R1Ik(String str, String str2, long j, int i, int i2, String str3, fr0 fr0Var, String str4) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z(str2, Long.toString(j));
        if (fr0Var != null) {
            f6rOkeW.kYyJL6z("ad_unit_id", fr0Var.f6rOkeW);
            f6rOkeW.kYyJL6z("ad_format", fr0Var.f6rOkeW());
            f6rOkeW.kYyJL6z("pid", fr0Var.ezDzCv6);
        }
        f6rOkeW.kYyJL6z("action", str);
        if (str3 != null) {
            f6rOkeW.kYyJL6z("gqi", str3);
        }
        if (i >= 0) {
            f6rOkeW.kYyJL6z("max_ads", Integer.toString(i));
        }
        if (i2 >= 0) {
            f6rOkeW.kYyJL6z("cache_size", Integer.toString(i2));
        }
        f6rOkeW.kYyJL6z("pv", str4);
        f6rOkeW.nccOKIk2y();
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        pq pqVar;
        UI_o50 o50Var = (UI_o50) this.AAWjF6fH;
        UI_u50 u50Var = o50Var.yzolvGg;
        UI_zs zsVar = (UI_zs) obj;
        synchronized (u50Var) {
            u50Var.QVd7WzeM = zsVar;
        }
        UI_u50 u50Var2 = o50Var.yzolvGg;
        synchronized (u50Var2) {
            pqVar = u50Var2.LyrUgTu;
        }
        le0 l844Z = o50Var.l844Z("Google", true);
        if (l844Z != null && pqVar != null) {
            pqVar.f6rOkeW(l844Z);
        } else if (pqVar != null) {
            pqVar.cancel(false);
        }
    }

    public void rj2oTU(String str, long j, String str2, String str3, PIWWIs pIWWIs, int i, int i2, int i3, int i4, int i5) {
        Analytics_xm f6rOkeW = ((da0) this.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", str);
        f6rOkeW.kYyJL6z("pat", Long.toString(j));
        f6rOkeW.kYyJL6z("pid", str2);
        f6rOkeW.kYyJL6z("ad_unit_id", str3);
        f6rOkeW.kYyJL6z("max_ads", Integer.toString(i));
        f6rOkeW.kYyJL6z("cache_size", Integer.toString(i2));
        f6rOkeW.kYyJL6z("tpcnt", Integer.toString(i4));
        f6rOkeW.kYyJL6z("mpl", Integer.toString(i5));
        if (pIWWIs != null) {
            f6rOkeW.kYyJL6z("ad_format", pIWWIs.name().toLowerCase(Locale.ENGLISH));
        }
        if (i3 > 0) {
            f6rOkeW.kYyJL6z("nptr", Integer.toString(i3));
        }
        f6rOkeW.nccOKIk2y();
    }

    @Override // defpackage.UI_jt0
    /* renamed from: ul9uLJUM */
    public void mo309ul9uLJUM() {
        ((f10) ((jv) this.AAWjF6fH).v1apS.ul9uLJUM()).qKXwb9();
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 0:
                ((e30) obj).ul9uLJUM((nb) this.AAWjF6fH);
                break;
            case 10:
                ((w3) obj).nRQYckxJL((zi) this.AAWjF6fH);
                break;
            case 11:
                int i = MLInfer_gw1.OR3ZV9Ue;
                int i2 = ((dy1) this.AAWjF6fH).LyrUgTu;
                ((w3) obj).ADIKda();
                break;
            default:
                ((wy1) obj).l844Z((i42) this.AAWjF6fH);
                break;
        }
    }

    @Override // defpackage.xe
    public void whjgU(MotionEvent motionEvent) {
    }

    @Override // defpackage.UI_jt0
    public void yzolvGg(View view) {
    }

    public /* synthetic */ UI_c30(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_c30() {
        this.ADIKda = 9;
    }

    public UI_c30(l10 l10Var, jv jvVar) {
        this.ADIKda = 5;
        this.AAWjF6fH = jvVar;
    }

    @Override // defpackage.xe
    public JSONObject UgSSdblux() {
        return null;
    }

    @Override // defpackage.wy
    public /* synthetic */ x90 f6rOkeW() {
        return ((UI_zs) this.AAWjF6fH).HFMOOd6dn();
    }
}
