package defpackage;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class GLRender_bc9lbTAx {
    public XsqtT4 AAWjF6fH;
    public final WorkMgr_w0 ADIKda;
    public final float[] ETXmI;
    public final HashSet HFMOOd6dn;
    public final float[] LyrUgTu;
    public int QVd7WzeM;
    public final HashMap UgSSdblux;
    public final eGjgeh4 ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public final GLRender_iAknp l844Z;
    public int pCMOplmOO;
    public final zwBsJ4Ra ul9uLJUM;
    public String wZgCypW;
    public final tw5kSC8X whjgU;
    public final float[] yzolvGg;

    public GLRender_bc9lbTAx(GLRender_eiF65DCY eif65dcy, tw5kSC8X tw5ksc8x, eGjgeh4 egjgeh4, zwBsJ4Ra zwbsj4ra) {
        eif65dcy.getClass();
        tw5ksc8x.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = tw5ksc8x;
        this.ezDzCv6 = egjgeh4;
        this.ul9uLJUM = zwbsj4ra;
        this.l844Z = eif65dcy.f6rOkeW;
        this.UgSSdblux = new HashMap();
        this.HFMOOd6dn = new HashSet();
        this.ADIKda = new WorkMgr_w0(new PoseTrack_XWtVkYo(21, this), 3);
        this.ETXmI = new float[32];
        this.yzolvGg = new float[32];
        this.LyrUgTu = new float[24];
    }

    public static final void ADIKda(GLRender_bc9lbTAx bc9lbtax, DataModel_xFIPftT xfipftt, ArrayList arrayList, String str, dLG4I dlg4i) {
        bc9lbtax.wZgCypW = null;
        int i = xfipftt.ADIKda;
        XsqtT4 xsqtT4 = bc9lbtax.AAWjF6fH;
        if (xsqtT4 == null) {
            Analytics_xd5R7wH.UgSSdblux("Required value was null.");
            return;
        }
        int[] iArr = xsqtT4.f6rOkeW;
        int i2 = iArr[0];
        if (i == i2) {
            if (xsqtT4 == null) {
                Analytics_xd5R7wH.UgSSdblux("Required value was null.");
                return;
            }
            i2 = iArr[1];
        } else if (xsqtT4 == null) {
            Analytics_xd5R7wH.UgSSdblux("Required value was null.");
            return;
        }
        boolean booleanValue = ((Boolean) dlg4i.invoke(Integer.valueOf(i2))).booleanValue();
        int ul9uLJUM = bc9lbtax.ul9uLJUM();
        if (booleanValue && ul9uLJUM == 0) {
            xfipftt.ADIKda = i2;
            return;
        }
        if (!booleanValue) {
            String str2 = bc9lbtax.wZgCypW;
            if (str2 == null) {
                str2 = "skipped";
            }
            arrayList.add(str + ": " + str2);
            return;
        }
        EffectDef_ahYTF0COw.u7AVZt5(16);
        String num = Integer.toString(ul9uLJUM, 16);
        num.getClass();
        bc9lbtax.QVd7WzeM("gl:" + str + ":" + ul9uLJUM, "scene " + str + " raised GL error 0x" + num + "; stage skipped");
        EffectDef_ahYTF0COw.u7AVZt5(16);
        String num2 = Integer.toString(ul9uLJUM, 16);
        num2.getClass();
        arrayList.add(str + ": GL error 0x" + num2);
    }

    public final GLRender_jHcWGXEij AAWjF6fH(OeH2scV0n oeH2scV0n, String str) {
        GLRender_jHcWGXEij jhcwgxeij;
        HashMap hashMap = this.UgSSdblux;
        if (hashMap.containsKey(str)) {
            GLRender_jHcWGXEij jhcwgxeij2 = (GLRender_jHcWGXEij) hashMap.get(str);
            if (jhcwgxeij2 == null && this.wZgCypW == null) {
                this.wZgCypW = H6OWkXZ5h.VqSO4Lt("scene post '", str, "' does not link on this GPU");
            }
            return jhcwgxeij2;
        }
        try {
            jhcwgxeij = new GLRender_jHcWGXEij(this, this.f6rOkeW.whjgU(UzkGu.whjgU, (String) oeH2scV0n.f6rOkeW()));
        } catch (RuntimeException e) {
            QVd7WzeM("link:".concat(str), H6OWkXZ5h.rj2oTU("scene post '", str, "' unavailable on this GPU: ", e.getMessage()));
            jhcwgxeij = null;
        }
        hashMap.put(str, jhcwgxeij);
        if (jhcwgxeij == null && this.wZgCypW == null) {
            this.wZgCypW = H6OWkXZ5h.VqSO4Lt("scene post '", str, "' does not link on this GPU");
        }
        return jhcwgxeij;
    }

    public final int[] HFMOOd6dn() {
        XsqtT4 xsqtT4 = this.AAWjF6fH;
        if (xsqtT4 != null) {
            return xsqtT4.whjgU;
        }
        Analytics_xd5R7wH.UgSSdblux("Required value was null.");
        return null;
    }

    public final void QVd7WzeM(String str, String str2) {
        if (this.HFMOOd6dn.add(str)) {
            this.whjgU.getClass();
        }
    }

    public final void UgSSdblux(String str, String str2) {
        QVd7WzeM(str, str2);
        if (this.wZgCypW == null) {
            this.wZgCypW = str2;
        }
    }

    public final void ezDzCv6() {
        this.AAWjF6fH = null;
        this.ADIKda.HFMOOd6dn();
        int i = this.QVd7WzeM;
        if (i != 0) {
            this.ul9uLJUM.invoke(Integer.valueOf(i));
            this.QVd7WzeM = 0;
        }
        int i2 = this.pCMOplmOO;
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        if (i2 != 0) {
            eif65dcy.getClass();
            GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
            this.pCMOplmOO = 0;
        }
        HashMap hashMap = this.UgSSdblux;
        Collection<GLRender_jHcWGXEij> values = hashMap.values();
        values.getClass();
        for (GLRender_jHcWGXEij jhcwgxeij : values) {
            if (jhcwgxeij != null) {
                int i3 = jhcwgxeij.f6rOkeW;
                eif65dcy.getClass();
                GLES20.glDeleteProgram(i3);
            }
        }
        hashMap.clear();
    }

    public final int f6rOkeW(int i, int i2) {
        ul9uLJUM();
        int intValue = ((Number) this.ezDzCv6.invoke(Integer.valueOf(i), Integer.valueOf(i2))).intValue();
        if (intValue == 0) {
            return 0;
        }
        int ul9uLJUM = ul9uLJUM();
        if (ul9uLJUM == 0) {
            return intValue;
        }
        this.ul9uLJUM.invoke(Integer.valueOf(intValue));
        ul9uLJUM();
        StringBuilder sb = new StringBuilder("alloc:");
        sb.append(i);
        String pCMOplmOO = x81uH1X.pCMOplmOO(i2, ul9uLJUM, "x", ":", sb);
        EffectDef_ahYTF0COw.u7AVZt5(16);
        String num = Integer.toString(ul9uLJUM, 16);
        num.getClass();
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("scene post: ", "x", i, " target failed (GL error 0x", i2);
        qLct9R1Ik.append(num);
        qLct9R1Ik.append(")");
        QVd7WzeM(pCMOplmOO, qLct9R1Ik.toString());
        return 0;
    }

    public final boolean l844Z(int[] iArr, DataModel_yluye[] yluyeVarArr, int i, DataModel_yluye yluyeVar) {
        Object obj = yluyeVar.ADIKda;
        if (iArr[i] != 0 && EffectDef_kpF3wsvz.efpUr(yluyeVarArr[i], yluyeVar)) {
            return true;
        }
        int i2 = iArr[i];
        if (i2 != 0) {
            this.ul9uLJUM.invoke(Integer.valueOf(i2));
        }
        Object obj2 = yluyeVar.AAWjF6fH;
        int f6rOkeW = f6rOkeW(((Number) obj).intValue(), ((Number) obj2).intValue());
        iArr[i] = f6rOkeW;
        yluyeVarArr[i] = f6rOkeW != 0 ? yluyeVar : null;
        if (f6rOkeW != 0) {
            return true;
        }
        UgSSdblux("level:" + yluyeVar, "scene bloom: Ads_no " + obj + "x" + obj2 + " level; bloom skipped");
        return false;
    }

    public final int[] pCMOplmOO() {
        XsqtT4 xsqtT4 = this.AAWjF6fH;
        if (xsqtT4 != null) {
            return xsqtT4.ul9uLJUM;
        }
        Analytics_xd5R7wH.UgSSdblux("Required value was null.");
        return null;
    }

    public final int ul9uLJUM() {
        int i = 0;
        for (int i2 = 0; i2 < 16; i2++) {
            this.f6rOkeW.getClass();
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (i == 0) {
                i = glGetError;
            }
        }
        return i;
    }

    public final void whjgU(GLRender_jHcWGXEij jhcwgxeij, String str, int i, int i2) {
        GLRender_iAknp iaknp = this.l844Z;
        iaknp.f6rOkeW(i);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i2);
        int f6rOkeW = jhcwgxeij.f6rOkeW(str);
        iaknp.getClass();
        GLES20.glUniform1i(f6rOkeW, i);
    }
}
