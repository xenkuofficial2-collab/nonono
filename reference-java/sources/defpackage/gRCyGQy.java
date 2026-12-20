package defpackage;

import android.content.Context;
import android.os.Trace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class gRCyGQy {
    public static final float[] v1apS = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public boolean AAWjF6fH;
    public final HashSet ADIKda;
    public final JAvXTOIr7 ETXmI;
    public GLRender_XYqayj HFMOOd6dn;
    public GLRender_DoSOwRon K9OlLG;
    public final HashMap LyrUgTu;
    public GLRender_W3hUxZ O6GpiiET;
    public final HashMap QVd7WzeM;
    public GLRender_DoSOwRon UgSSdblux;
    public final HashMap VqSO4Lt;
    public final xPgZWIjS ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public final GLRender_Yh9SB1 l844Z;
    public final HashMap pCMOplmOO;
    public GLRender_DoSOwRon qLct9R1Ik;
    public GLRender_xEafzJ rGxYDgGQl;
    public GLRender_DoSOwRon rj2oTU;
    public final tw5kSC8X ul9uLJUM;
    public GLRender_DoSOwRon wZgCypW;
    public final GLRender_iAknp whjgU;
    public final HashSet yzolvGg;

    public gRCyGQy(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xPgZWIjS xpgzwijs, tw5kSC8X tw5ksc8x, GLRender_Yh9SB1 yh9SB1) {
        iaknp.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = iaknp;
        this.ezDzCv6 = xpgzwijs;
        this.ul9uLJUM = tw5ksc8x;
        this.l844Z = yh9SB1;
        this.pCMOplmOO = new HashMap();
        this.ADIKda = new HashSet();
        this.QVd7WzeM = new HashMap();
        this.ETXmI = new JAvXTOIr7();
        this.yzolvGg = new HashSet();
        this.LyrUgTu = new HashMap();
        this.VqSO4Lt = new HashMap();
    }

    public final GLRender_MQETX f6rOkeW(String str, int i, Rq51cP rq51cP, String str2, dLG4I dlg4i) {
        Object qTFpCLH;
        Object mqetx;
        Object qTFpCLH2;
        str.getClass();
        rq51cP.getClass();
        String str3 = rq51cP.f6rOkeW;
        String wG8XtF = EffectDef_merbN6e.wG8XtF(str, str3, i, str2);
        HashMap hashMap = this.pCMOplmOO;
        boolean containsKey = hashMap.containsKey(wG8XtF);
        GLRender_Yh9SB1 yh9SB1 = this.l844Z;
        HashSet hashSet = this.ADIKda;
        if (containsKey) {
            if (this.AAWjF6fH && hashSet.contains(wG8XtF)) {
                yh9SB1.jFnKp(null, "model effect shader");
            }
            return (GLRender_MQETX) hashMap.get(wG8XtF);
        }
        prCs5 prcs5 = (prCs5) this.QVd7WzeM.remove(wG8XtF);
        boolean f6rOkeW = tw5kSC8X.f6rOkeW();
        xPgZWIjS xpgzwijs = this.ezDzCv6;
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        if (f6rOkeW) {
            Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:fxLink:".concat(wG8XtF)));
            try {
                if (prcs5 != null) {
                    try {
                        mqetx = new GLRender_MQETX(this, eif65dcy.f6rOkeW(prcs5));
                    } catch (Throwable th) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th);
                    }
                    Trace.endSection();
                } else {
                    String ezDzCv6 = xpgzwijs.ezDzCv6(i, str, str3);
                    if (ezDzCv6 == null) {
                        mqetx = null;
                        Trace.endSection();
                    } else {
                        try {
                            qTFpCLH2 = new GLRender_MQETX(this, eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y((String) dlg4i.invoke(ezDzCv6))));
                        } catch (Throwable th2) {
                            qTFpCLH2 = new DataModel_QTFpCLH(th2);
                        }
                        mqetx = qTFpCLH2;
                        Trace.endSection();
                    }
                }
            } catch (Throwable th3) {
                Trace.endSection();
                throw th3;
            }
        } else if (prcs5 != null) {
            try {
                mqetx = new GLRender_MQETX(this, eif65dcy.f6rOkeW(prcs5));
            } catch (Throwable th4) {
                qTFpCLH = new DataModel_QTFpCLH(th4);
            }
        } else {
            String ezDzCv62 = xpgzwijs.ezDzCv6(i, str, str3);
            if (ezDzCv62 == null) {
                mqetx = null;
            } else {
                try {
                    qTFpCLH = new GLRender_MQETX(this, eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y((String) dlg4i.invoke(ezDzCv62))));
                } catch (Throwable th5) {
                    qTFpCLH = new DataModel_QTFpCLH(th5);
                }
                mqetx = qTFpCLH;
            }
        }
        if (DataModel_YFwOZ.f6rOkeW(mqetx) != null) {
            hashSet.add(wG8XtF);
        }
        if (mqetx instanceof DataModel_QTFpCLH) {
            mqetx = null;
        }
        GLRender_MQETX mqetx2 = (GLRender_MQETX) mqetx;
        hashMap.put(wG8XtF, mqetx2);
        if (this.AAWjF6fH && hashSet.contains(wG8XtF)) {
            yh9SB1.jFnKp(null, "model effect shader");
        }
        return mqetx2;
    }

    public final ArrayList whjgU(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            for (Object obj : list) {
                if (obj instanceof wZSTQrWb) {
                    wZSTQrWb wzstqrwb = (wZSTQrWb) obj;
                    ObpsH obpsH = wzstqrwb.f6rOkeW;
                    String str = obpsH.O6GpiiET;
                    String str2 = obpsH.f6rOkeW;
                    if (EffectDef_kpF3wsvz.efpUr(str, "")) {
                        HashMap hashMap = this.LyrUgTu;
                        ObpsH obpsH2 = (ObpsH) hashMap.get(str2);
                        if (obpsH2 == null) {
                            ConcurrentHashMap concurrentHashMap = GmKBXCKW.f6rOkeW;
                            Context context = this.ezDzCv6.AAWjF6fH;
                            String str3 = obpsH.O6GpiiET;
                            String str4 = (str3 != null && (!str3.equals("") || ((str3 = GmKBXCKW.ezDzCv6(context, str2, obpsH.l844Z.size(), str3)) != null && str3.length() > 0))) ? str3 : null;
                            if (str4 != null) {
                                obpsH2 = ObpsH.f6rOkeW(wzstqrwb.f6rOkeW, null, null, null, null, null, null, null, null, str4, null, null, 133169151);
                                hashMap.put(str2, obpsH2);
                            }
                        }
                        obj = new wZSTQrWb(obpsH2, wzstqrwb.whjgU, null);
                    } else {
                        continue;
                    }
                }
                arrayList.add(obj);
            }
            return arrayList;
        }
        return null;
    }
}
