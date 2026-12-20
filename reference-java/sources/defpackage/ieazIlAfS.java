package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ieazIlAfS implements Runnable {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ ieazIlAfS(int i, int i2, long j, Object obj) {
        this.ADIKda = i2;
        this.ETXmI = obj;
        this.AAWjF6fH = i;
        this.QVd7WzeM = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.ADIKda) {
            case 0:
                final MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.ETXmI;
                int i = this.AAWjF6fH;
                final long j = this.QVd7WzeM;
                synchronized (ujaf4f) {
                    final int i2 = i - 1;
                    final w42 pCMOplmOO = ((Net_bTOPMZH) ujaf4f.ETXmI).pCMOplmOO(3 - i2);
                    final w42 whjgU = ((Ynvd67L) ujaf4f.yzolvGg).whjgU();
                    PoseTrack_RG1xsfDXV.v1apS(pCMOplmOO, whjgU).UgSSdblux((ScheduledExecutorService) ujaf4f.wZgCypW, new zMWLs() { // from class: xfBY6cN
                        @Override // defpackage.zMWLs
                        public final Object HFMOOd6dn(w42 w42Var) {
                            Boolean valueOf;
                            MLInfer_uJAF4F ujaf4f2 = MLInfer_uJAF4F.this;
                            w42 w42Var2 = pCMOplmOO;
                            w42 w42Var3 = whjgU;
                            long j2 = j;
                            int i3 = i2;
                            if (!w42Var2.AAWjF6fH()) {
                                return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(w42Var2.HFMOOd6dn(), "Failed to auto-fetch config update."));
                            }
                            if (!w42Var3.AAWjF6fH()) {
                                return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(w42Var3.HFMOOd6dn(), "Failed to get activated config for auto-fetch"));
                            }
                            YziMe yziMe = (YziMe) w42Var2.pCMOplmOO();
                            ilvUW61U ilvuw61u = (ilvUW61U) w42Var3.pCMOplmOO();
                            ilvUW61U ilvuw61u2 = yziMe.whjgU;
                            if (ilvuw61u2 != null) {
                                valueOf = Boolean.valueOf(ilvuw61u2.UgSSdblux >= j2);
                            } else {
                                valueOf = Boolean.valueOf(yziMe.f6rOkeW == 1);
                            }
                            if (!valueOf.booleanValue()) {
                                ujaf4f2.f6rOkeW(i3, j2);
                                return PoseTrack_RG1xsfDXV.wZgCypW(null);
                            }
                            if (yziMe.whjgU == null) {
                                return PoseTrack_RG1xsfDXV.wZgCypW(null);
                            }
                            if (ilvuw61u == null) {
                                ilvuw61u = ilvUW61U.ul9uLJUM().f6rOkeW();
                            }
                            ilvUW61U ilvuw61u3 = yziMe.whjgU;
                            JSONObject jSONObject = ilvuw61u.l844Z;
                            JSONObject jSONObject2 = ilvuw61u3.f6rOkeW;
                            JSONObject jSONObject3 = ilvuw61u3.whjgU;
                            JSONObject jSONObject4 = ilvuw61u3.l844Z;
                            JSONObject jSONObject5 = ilvUW61U.f6rOkeW(new JSONObject(jSONObject2.toString())).whjgU;
                            HashMap ezDzCv6 = ilvuw61u.ezDzCv6();
                            HashMap ezDzCv62 = ilvuw61u3.ezDzCv6();
                            HashMap whjgU2 = ilvuw61u.whjgU();
                            HashMap whjgU3 = ilvuw61u3.whjgU();
                            HashSet hashSet = new HashSet();
                            JSONObject jSONObject6 = ilvuw61u.whjgU;
                            Iterator<String> keys = jSONObject6.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                if (!jSONObject3.has(next)) {
                                    hashSet.add(next);
                                } else if (!jSONObject6.get(next).equals(jSONObject3.get(next))) {
                                    hashSet.add(next);
                                } else if ((jSONObject.has(next) && !jSONObject4.has(next)) || (!jSONObject.has(next) && jSONObject4.has(next))) {
                                    hashSet.add(next);
                                } else if (jSONObject.has(next) && jSONObject4.has(next) && !jSONObject.getJSONObject(next).toString().equals(jSONObject4.getJSONObject(next).toString())) {
                                    hashSet.add(next);
                                } else if (ezDzCv6.containsKey(next) != ezDzCv62.containsKey(next)) {
                                    hashSet.add(next);
                                } else if (ezDzCv6.containsKey(next) && ezDzCv62.containsKey(next) && !((Map) ezDzCv6.get(next)).equals(ezDzCv62.get(next))) {
                                    hashSet.add(next);
                                } else if (whjgU2.containsKey(next) != whjgU3.containsKey(next)) {
                                    hashSet.add(next);
                                } else if (whjgU3.containsKey(next) && whjgU2.containsKey(next) && !((JSONObject) whjgU3.get(next)).toString().equals(((JSONObject) whjgU2.get(next)).toString())) {
                                    hashSet.add(next);
                                } else {
                                    jSONObject5.remove(next);
                                }
                            }
                            Iterator<String> keys2 = jSONObject5.keys();
                            while (keys2.hasNext()) {
                                hashSet.add(keys2.next());
                            }
                            if (hashSet.isEmpty()) {
                                return PoseTrack_RG1xsfDXV.wZgCypW(null);
                            }
                            rp0RJlml rp0rjlml = new rp0RJlml(hashSet);
                            synchronized (ujaf4f2) {
                                Iterator it = ((LinkedHashSet) ujaf4f2.AAWjF6fH).iterator();
                                while (it.hasNext()) {
                                    ((q2XPLm) it.next()).whjgU(rp0rjlml);
                                }
                            }
                            return PoseTrack_RG1xsfDXV.wZgCypW(null);
                        }
                    });
                }
                return;
            default:
                MediaCodec_khwFzL khwfzl = (MediaCodec_khwFzL) this.ETXmI;
                int i3 = this.AAWjF6fH;
                long j2 = this.QVd7WzeM;
                khwfzl.getClass();
                String str = to0.f6rOkeW;
                MLInfer_a02 a02Var = ((su1) khwfzl.QVd7WzeM).ADIKda.u7AVZt5;
                ty1 v1apS = a02Var.v1apS((w52) a02Var.ul9uLJUM.yzolvGg);
                a02Var.rj2oTU(v1apS, 1018, new yvIgG(v1apS, i3, j2));
                return;
        }
    }
}
