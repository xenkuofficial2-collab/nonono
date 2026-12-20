package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseBooleanArray;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public class GLRender_NOXDWhz implements rE0U8N, b5dEjDG7, ht0, y71, qo0 {
    public Object AAWjF6fH;
    public boolean ADIKda;

    public GLRender_NOXDWhz(int i) {
        boolean Ads_z = false;
        switch (i) {
            case 2:
                this.AAWjF6fH = new AtomicReference(null);
                break;
            case 6:
                bz8BEpgZV bz8bepgzv = new bz8BEpgZV(1);
                Graphics_eUIIUBuip euiiubuip = new Graphics_eUIIUBuip(23);
                kYvkGUN kyvkgun = new kYvkGUN(b2.whjgU, 0, new QU1NFV(Ads_z));
                kyvkgun.yzolvGg = euiiubuip;
                this.AAWjF6fH = new s2(bz8bepgzv, kyvkgun);
                this.ADIKda = false;
                break;
            case 11:
                this.AAWjF6fH = new SparseBooleanArray();
                break;
            default:
                String glGetString = GLES20.glGetString(7938);
                this.ADIKda = glGetString != null && FrFCZD.UhKhm3qDn(glGetString, "OpenGL ES 3.", false);
                this.AAWjF6fH = LQieKsISC.ADIKda;
                break;
        }
    }

    public void AAWjF6fH(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((tSE6O) obj).pCMOplmOO != null) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            tSE6O tse6o = (tSE6O) obj2;
            if (tse6o.whjgU != 0 || !linkedHashMap.containsKey(Integer.valueOf(tse6o.f6rOkeW))) {
                Analytics_hLre3N.wZgCypW("Original caller client Buffer required");
                return;
            }
        }
        this.AAWjF6fH = linkedHashMap;
    }

    @Override // defpackage.rE0U8N
    public Integer ADIKda() {
        if (this.ADIKda) {
            return Integer.valueOf(l844Z(36010, 1)[0]);
        }
        return null;
    }

    public void ETXmI(char c) {
        pv pvVar = (pv) this.AAWjF6fH;
        pvVar.whjgU(pvVar.AAWjF6fH, 1);
        char[] cArr = (char[]) pvVar.QVd7WzeM;
        int i = pvVar.AAWjF6fH;
        pvVar.AAWjF6fH = i + 1;
        cArr[i] = c;
    }

    @Override // defpackage.rE0U8N
    public boolean HFMOOd6dn(int i) {
        return GLES20.glIsEnabled(i);
    }

    public synchronized void K9OlLG() {
        this.ADIKda = true;
        ((AtomicReference) this.AAWjF6fH).set(null);
    }

    public void LjzdkTaiR(gv1 gv1Var) {
        if (this.ADIKda) {
            int i = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingLogger", 5);
        } else {
            try {
                ((Graphics_VfGLH9F) this.AAWjF6fH).K9OlLG(new Kuj6h(gv1Var, lQsc9bML5.ADIKda), new MLInfer_w0AmcI(29));
            } catch (Throwable unused) {
                int i2 = Billing_xl.f6rOkeW;
                Log.isLoggable("BillingLogger", 5);
            }
        }
    }

    public synchronized boolean LyrUgTu(Object obj) {
        if (this.ADIKda) {
            return false;
        }
        ((AtomicReference) this.AAWjF6fH).set(new DataModel_YFwOZ(obj));
        return true;
    }

    public void O6GpiiET() {
        s2 s2Var = (s2) this.AAWjF6fH;
        boolean Ads_z = this.ADIKda;
        String f6rOkeW = a2.f6rOkeW("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
        if (Ads_z) {
            return;
        }
        try {
            HashMap hashMap = r2.f6rOkeW;
            WorkMgr_w0 w0Var = new WorkMgr_w0(4, 24);
            w0Var.Nz1TwXGk(c2.ADIKda, w2.UgSSdblux(x1.rj2oTU));
            w0Var.Nz1TwXGk(c2.AAWjF6fH, Graphics_gYOzq72AO.efpUr(0L));
            w0Var.Nz1TwXGk(c2.QVd7WzeM, Graphics_gYOzq72AO.efpUr(1L));
            w0Var.Nz1TwXGk(c2.ETXmI, Graphics_gYOzq72AO.efpUr(2L));
            w0Var.Nz1TwXGk(c2.yzolvGg, Graphics_gYOzq72AO.efpUr(3L));
            w0Var.Nz1TwXGk(c2.LyrUgTu, Graphics_gYOzq72AO.efpUr(4L));
            w0Var.Nz1TwXGk(c2.wZgCypW, Graphics_gYOzq72AO.efpUr(7L));
            w0Var.Nz1TwXGk(c2.K9OlLG, Graphics_gYOzq72AO.efpUr(-1L));
            w0Var.Nz1TwXGk(c2.VqSO4Lt, Graphics_gYOzq72AO.efpUr(-2L));
            w0Var.Nz1TwXGk(c2.qLct9R1Ik, w2.UgSSdblux(w1.whjgU));
            w0Var.Nz1TwXGk(c2.rj2oTU, w2.UgSSdblux(w1.ul9uLJUM));
            w0Var.Nz1TwXGk(c2.rGxYDgGQl, w2.UgSSdblux(w1.AAWjF6fH));
            w0Var.Nz1TwXGk(c2.O6GpiiET, w2.UgSSdblux(w1.QVd7WzeM));
            w0Var.Nz1TwXGk(c2.v1apS, w2.UgSSdblux(w1.LyrUgTu));
            w0Var.Nz1TwXGk(c2.LjzdkTaiR, w2.UgSSdblux(x1.LyrUgTu));
            w0Var.Nz1TwXGk(c2.kYyJL6z, w2.UgSSdblux(w1.UgSSdblux));
            w0Var.Nz1TwXGk(c2.u7AVZt5, w2.UgSSdblux(w1.HFMOOd6dn));
            w0Var.Nz1TwXGk(c2.nccOKIk2y, w2.UgSSdblux(w1.pCMOplmOO));
            w0Var.Nz1TwXGk(c2.efpUr, w2.UgSSdblux(w1.ADIKda));
            w0Var.Nz1TwXGk(c2.wG8XtF, w2.UgSSdblux(x1.pCMOplmOO));
            w0Var.Nz1TwXGk(c2.YjE2wtb2, w2.UgSSdblux(x1.AAWjF6fH));
            w0Var.Nz1TwXGk(c2.JDp16, w2.UgSSdblux(w1.wZgCypW));
            w0Var.Nz1TwXGk(c2.rDKpR1, w2.UgSSdblux(w1.K9OlLG));
            w0Var.Nz1TwXGk(c2.lfEweIeJ, w2.UgSSdblux(w1.rj2oTU));
            w0Var.Nz1TwXGk(c2.j8bBm6Bc, w2.UgSSdblux(w1.rGxYDgGQl));
            w0Var.Nz1TwXGk(c2.Nz1TwXGk, w2.UgSSdblux(w1.O6GpiiET));
            w0Var.Nz1TwXGk(c2.IexGxNR, w2.UgSSdblux(w1.v1apS));
            w0Var.Nz1TwXGk(c2.BeCsUfuE, w2.UgSSdblux(x1.whjgU));
            w0Var.Nz1TwXGk(c2.jFnKp, w2.UgSSdblux(x1.ul9uLJUM));
            w0Var.Nz1TwXGk(c2.HyZdy, w2.UgSSdblux(x1.l844Z));
            w0Var.Nz1TwXGk(c2.DeqBrqJkz, w2.UgSSdblux(x1.UgSSdblux));
            w0Var.Nz1TwXGk(c2.nxY6Wnl, w2.UgSSdblux(x1.QVd7WzeM));
            w0Var.Nz1TwXGk(c2.vnhhF08tq, w2.UgSSdblux(x1.ETXmI));
            w0Var.Nz1TwXGk(c2.udFZ2CUi, w2.UgSSdblux(x1.K9OlLG));
            w0Var.Nz1TwXGk(c2.NypfFTf, w2.UgSSdblux(x1.VqSO4Lt));
            w0Var.Nz1TwXGk(c2.w1oFEcp8, w2.UgSSdblux(x1.O6GpiiET));
            w0Var.Nz1TwXGk(c2.UhKhm3qDn, w2.UgSSdblux(x1.v1apS));
            w0Var.Nz1TwXGk(c2.EdgpIq, w2.UgSSdblux(z1.whjgU));
            w0Var.Nz1TwXGk(c2.ABtCvv, w2.UgSSdblux(z1.ul9uLJUM));
            w0Var.Nz1TwXGk(c2.CaRhJh1, w2.UgSSdblux(z1.l844Z));
            w0Var.Nz1TwXGk(c2.A05T2PMh, w2.UgSSdblux(z1.AAWjF6fH));
            w0Var.Nz1TwXGk(c2.VIhQS3, w2.UgSSdblux(z1.QVd7WzeM));
            w0Var.Nz1TwXGk(c2.Je7HgT, w2.UgSSdblux(z1.LyrUgTu));
            w0Var.Nz1TwXGk(c2.nRQYckxJL, w2.UgSSdblux(z1.VqSO4Lt));
            w0Var.Nz1TwXGk(c2.vm8bbaTX, w2.UgSSdblux(w1.VqSO4Lt));
            w0Var.Nz1TwXGk(c2.QsFrG, w2.UgSSdblux(z1.ETXmI));
            w0Var.Nz1TwXGk(c2.rinpGNjq6, w2.UgSSdblux(w1.ETXmI));
            w0Var.Nz1TwXGk(c2.oi1me3gJ, w2.UgSSdblux(z1.HFMOOd6dn));
            w0Var.Nz1TwXGk(c2.tGbU5au, w2.UgSSdblux(z1.pCMOplmOO));
            w0Var.Nz1TwXGk(c2.wDcZsq, w2.UgSSdblux(x1.ADIKda));
            w0Var.Nz1TwXGk(c2.M2b6zB, w2.UgSSdblux(z1.K9OlLG));
            w0Var.Nz1TwXGk(c2.WfEYtijf, w2.UgSSdblux(x1.yzolvGg));
            w0Var.Nz1TwXGk(c2.nATouEU, w2.UgSSdblux(z1.wZgCypW));
            w0Var.Nz1TwXGk(c2.OR3ZV9Ue, w2.UgSSdblux(x1.ezDzCv6));
            w0Var.Nz1TwXGk(c2.JYycKj, w2.UgSSdblux(z1.ezDzCv6));
            w0Var.Nz1TwXGk(c2.RJNeFuOXC, w2.UgSSdblux(w1.qLct9R1Ik));
            w0Var.Nz1TwXGk(c2.krCyMP, w2.UgSSdblux(z1.yzolvGg));
            w0Var.Nz1TwXGk(c2.IlzY9q, w2.UgSSdblux(w1.l844Z));
            w0Var.Nz1TwXGk(c2.bZnQgG, w2.UgSSdblux(z1.UgSSdblux));
            w0Var.Nz1TwXGk(c2.ICM9sxe, w2.UgSSdblux(x1.rGxYDgGQl));
            w0Var.Nz1TwXGk(c2.tbvUv, w2.UgSSdblux(w1.ezDzCv6));
            w0Var.Nz1TwXGk(c2.y5Wb1RRUB, w2.UgSSdblux(z1.ADIKda));
            w0Var.Nz1TwXGk(c2.vMWSEP5G, w2.UgSSdblux(x1.wZgCypW));
            w0Var.Nz1TwXGk(c2.K54fJgGL, w2.UgSSdblux(w1.yzolvGg));
            w0Var.Nz1TwXGk(c2.fOimT, w2.UgSSdblux(x1.qLct9R1Ik));
            w0Var.Nz1TwXGk(c2.Jtx7w0m, w2.UgSSdblux(x1.HFMOOd6dn));
            r51 NypfFTf = w0Var.NypfFTf(true);
            for (long j = -1; j >= -82; j--) {
                c2 c2Var = (c2) hashMap.get(Long.valueOf(j));
                if (c2Var == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 36);
                    sb.append(f6rOkeW);
                    sb.append(j);
                    throw new FVZOGnye(sb.toString(), false);
                }
                s2Var.f6rOkeW.ul9uLJUM((w2) NypfFTf.get(c2Var));
            }
            for (int i = 82; i < 1159; i++) {
                s2Var.f6rOkeW.ul9uLJUM(w2.f6rOkeW(null));
            }
            this.ADIKda = true;
        } catch (l2 e) {
            throw new o1(n1.AAWjF6fH, e);
        }
    }

    public void QVd7WzeM() {
        this.ADIKda = false;
    }

    public void VqSO4Lt() {
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        int i = s90.whjgU;
        s90.ul9uLJUM("Failed to get signals bundle");
    }

    @Override // defpackage.rE0U8N
    public float[] ezDzCv6(int i, int i2) {
        float[] fArr = new float[i2];
        GLES20.glGetFloatv(i, fArr, 0);
        return fArr;
    }

    @Override // defpackage.ht0
    public Object f6rOkeW() {
        return HsdpDeepLinkServiceFactory.lambda$createInternal$0((Context) this.AAWjF6fH, this.ADIKda);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03f5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object kYyJL6z(Optional optional) {
        char c;
        long j;
        m1 m1Var;
        Object Ads_of;
        Optional optional2;
        long j2;
        s2 s2Var = (s2) this.AAWjF6fH;
        try {
            try {
                long j3 = 2;
                if (this.ADIKda) {
                    c = 0;
                    j = 2;
                } else {
                    String f6rOkeW = a2.f6rOkeW("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
                    try {
                        HashMap hashMap = r2.f6rOkeW;
                        WorkMgr_w0 w0Var = new WorkMgr_w0(24, (byte) 0);
                        w0Var.Nz1TwXGk(c2.ADIKda, w2.UgSSdblux(x1.rj2oTU));
                        w0Var.Nz1TwXGk(c2.AAWjF6fH, Graphics_gYOzq72AO.efpUr(0L));
                        w0Var.Nz1TwXGk(c2.QVd7WzeM, Graphics_gYOzq72AO.efpUr(1L));
                        w0Var.Nz1TwXGk(c2.ETXmI, Graphics_gYOzq72AO.efpUr(2L));
                        w0Var.Nz1TwXGk(c2.yzolvGg, Graphics_gYOzq72AO.efpUr(3L));
                        w0Var.Nz1TwXGk(c2.LyrUgTu, Graphics_gYOzq72AO.efpUr(4L));
                        w0Var.Nz1TwXGk(c2.wZgCypW, Graphics_gYOzq72AO.efpUr(7L));
                        c = 0;
                        w0Var.Nz1TwXGk(c2.K9OlLG, Graphics_gYOzq72AO.efpUr(-1L));
                        w0Var.Nz1TwXGk(c2.VqSO4Lt, Graphics_gYOzq72AO.efpUr(-2L));
                        w0Var.Nz1TwXGk(c2.qLct9R1Ik, w2.UgSSdblux(w1.whjgU));
                        w0Var.Nz1TwXGk(c2.rj2oTU, w2.UgSSdblux(w1.ul9uLJUM));
                        w0Var.Nz1TwXGk(c2.rGxYDgGQl, w2.UgSSdblux(w1.AAWjF6fH));
                        w0Var.Nz1TwXGk(c2.O6GpiiET, w2.UgSSdblux(w1.QVd7WzeM));
                        w0Var.Nz1TwXGk(c2.v1apS, w2.UgSSdblux(w1.LyrUgTu));
                        w0Var.Nz1TwXGk(c2.LjzdkTaiR, w2.UgSSdblux(x1.LyrUgTu));
                        w0Var.Nz1TwXGk(c2.kYyJL6z, w2.UgSSdblux(w1.UgSSdblux));
                        w0Var.Nz1TwXGk(c2.u7AVZt5, w2.UgSSdblux(w1.HFMOOd6dn));
                        w0Var.Nz1TwXGk(c2.nccOKIk2y, w2.UgSSdblux(w1.pCMOplmOO));
                        w0Var.Nz1TwXGk(c2.efpUr, w2.UgSSdblux(w1.ADIKda));
                        w0Var.Nz1TwXGk(c2.wG8XtF, w2.UgSSdblux(x1.pCMOplmOO));
                        w0Var.Nz1TwXGk(c2.YjE2wtb2, w2.UgSSdblux(x1.AAWjF6fH));
                        w0Var.Nz1TwXGk(c2.JDp16, w2.UgSSdblux(w1.wZgCypW));
                        w0Var.Nz1TwXGk(c2.rDKpR1, w2.UgSSdblux(w1.K9OlLG));
                        w0Var.Nz1TwXGk(c2.lfEweIeJ, w2.UgSSdblux(w1.rj2oTU));
                        w0Var.Nz1TwXGk(c2.j8bBm6Bc, w2.UgSSdblux(w1.rGxYDgGQl));
                        w0Var.Nz1TwXGk(c2.Nz1TwXGk, w2.UgSSdblux(w1.O6GpiiET));
                        w0Var.Nz1TwXGk(c2.IexGxNR, w2.UgSSdblux(w1.v1apS));
                        w0Var.Nz1TwXGk(c2.BeCsUfuE, w2.UgSSdblux(x1.whjgU));
                        w0Var.Nz1TwXGk(c2.jFnKp, w2.UgSSdblux(x1.ul9uLJUM));
                        w0Var.Nz1TwXGk(c2.HyZdy, w2.UgSSdblux(x1.l844Z));
                        w0Var.Nz1TwXGk(c2.DeqBrqJkz, w2.UgSSdblux(x1.UgSSdblux));
                        w0Var.Nz1TwXGk(c2.nxY6Wnl, w2.UgSSdblux(x1.QVd7WzeM));
                        w0Var.Nz1TwXGk(c2.vnhhF08tq, w2.UgSSdblux(x1.ETXmI));
                        w0Var.Nz1TwXGk(c2.udFZ2CUi, w2.UgSSdblux(x1.K9OlLG));
                        w0Var.Nz1TwXGk(c2.NypfFTf, w2.UgSSdblux(x1.VqSO4Lt));
                        w0Var.Nz1TwXGk(c2.w1oFEcp8, w2.UgSSdblux(x1.O6GpiiET));
                        w0Var.Nz1TwXGk(c2.UhKhm3qDn, w2.UgSSdblux(x1.v1apS));
                        w0Var.Nz1TwXGk(c2.EdgpIq, w2.UgSSdblux(z1.whjgU));
                        w0Var.Nz1TwXGk(c2.ABtCvv, w2.UgSSdblux(z1.ul9uLJUM));
                        w0Var.Nz1TwXGk(c2.CaRhJh1, w2.UgSSdblux(z1.l844Z));
                        w0Var.Nz1TwXGk(c2.A05T2PMh, w2.UgSSdblux(z1.AAWjF6fH));
                        w0Var.Nz1TwXGk(c2.VIhQS3, w2.UgSSdblux(z1.QVd7WzeM));
                        w0Var.Nz1TwXGk(c2.Je7HgT, w2.UgSSdblux(z1.LyrUgTu));
                        w0Var.Nz1TwXGk(c2.nRQYckxJL, w2.UgSSdblux(z1.VqSO4Lt));
                        w0Var.Nz1TwXGk(c2.vm8bbaTX, w2.UgSSdblux(w1.VqSO4Lt));
                        w0Var.Nz1TwXGk(c2.QsFrG, w2.UgSSdblux(z1.ETXmI));
                        w0Var.Nz1TwXGk(c2.rinpGNjq6, w2.UgSSdblux(w1.ETXmI));
                        w0Var.Nz1TwXGk(c2.oi1me3gJ, w2.UgSSdblux(z1.HFMOOd6dn));
                        w0Var.Nz1TwXGk(c2.tGbU5au, w2.UgSSdblux(z1.pCMOplmOO));
                        w0Var.Nz1TwXGk(c2.wDcZsq, w2.UgSSdblux(x1.ADIKda));
                        w0Var.Nz1TwXGk(c2.M2b6zB, w2.UgSSdblux(z1.K9OlLG));
                        w0Var.Nz1TwXGk(c2.WfEYtijf, w2.UgSSdblux(x1.yzolvGg));
                        w0Var.Nz1TwXGk(c2.nATouEU, w2.UgSSdblux(z1.wZgCypW));
                        w0Var.Nz1TwXGk(c2.OR3ZV9Ue, w2.UgSSdblux(x1.ezDzCv6));
                        w0Var.Nz1TwXGk(c2.JYycKj, w2.UgSSdblux(z1.ezDzCv6));
                        w0Var.Nz1TwXGk(c2.RJNeFuOXC, w2.UgSSdblux(w1.qLct9R1Ik));
                        w0Var.Nz1TwXGk(c2.krCyMP, w2.UgSSdblux(z1.yzolvGg));
                        w0Var.Nz1TwXGk(c2.IlzY9q, w2.UgSSdblux(w1.l844Z));
                        w0Var.Nz1TwXGk(c2.bZnQgG, w2.UgSSdblux(z1.UgSSdblux));
                        w0Var.Nz1TwXGk(c2.ICM9sxe, w2.UgSSdblux(x1.rGxYDgGQl));
                        w0Var.Nz1TwXGk(c2.tbvUv, w2.UgSSdblux(w1.ezDzCv6));
                        w0Var.Nz1TwXGk(c2.y5Wb1RRUB, w2.UgSSdblux(z1.ADIKda));
                        w0Var.Nz1TwXGk(c2.vMWSEP5G, w2.UgSSdblux(x1.wZgCypW));
                        w0Var.Nz1TwXGk(c2.K54fJgGL, w2.UgSSdblux(w1.yzolvGg));
                        w0Var.Nz1TwXGk(c2.fOimT, w2.UgSSdblux(x1.qLct9R1Ik));
                        w0Var.Nz1TwXGk(c2.Jtx7w0m, w2.UgSSdblux(x1.HFMOOd6dn));
                        r51 nxY6Wnl = w0Var.nxY6Wnl();
                        long j4 = -1;
                        while (j4 >= -82) {
                            long j5 = j3;
                            c2 c2Var = (c2) hashMap.get(Long.valueOf(j4));
                            if (c2Var == null) {
                                StringBuilder sb = new StringBuilder(String.valueOf(j4).length() + 36);
                                sb.append(f6rOkeW);
                                sb.append(j4);
                                throw new FVZOGnye(sb.toString(), 10);
                            }
                            s2Var.f6rOkeW.ul9uLJUM((w2) nxY6Wnl.get(c2Var));
                            j4--;
                            j3 = j5;
                        }
                        j = j3;
                        for (int i = 82; i < 1159; i++) {
                            s2Var.f6rOkeW.ul9uLJUM(w2.f6rOkeW(null));
                        }
                        this.ADIKda = true;
                    } catch (l2 e) {
                        throw new o1(n1.AAWjF6fH, e);
                    }
                }
                kYvkGUN kyvkgun = s2Var.ezDzCv6;
                try {
                    kYvkGUN kyvkgun2 = s2Var.ezDzCv6;
                    kyvkgun.HFMOOd6dn(0L);
                    kyvkgun.ETXmI = new QU1NFV(23);
                    String f6rOkeW2 = a2.f6rOkeW("Ake3rgkWMjm/WV6IwjgYPC5W5wzEVsBo");
                    String f6rOkeW3 = a2.f6rOkeW("Ake3rgkWMjm/WV6IwjgYPC5A+hHdWNcn1PY=");
                    try {
                        int yzolvGg = kyvkgun2.yzolvGg();
                        int i2 = ((yzolvGg & 65535) << 16) >> 16;
                        int i3 = (((yzolvGg >> 16) & 65535) << 16) >> 16;
                        if (i2 != -14426) {
                            throw new l1(f6rOkeW2.concat(String.format(a2.f6rOkeW("e1Hk+x0="), Short.valueOf((short) i2))));
                        }
                        if (i3 != 5) {
                            throw new l1(f6rOkeW3.concat(String.format(a2.f6rOkeW("e1Hk+x0="), Short.valueOf((short) i3))));
                        }
                        String f6rOkeW4 = a2.f6rOkeW("HkeprgsbOny5AEiU1TIfNmpVqAjMRcch17g1");
                        try {
                            int yzolvGg2 = kyvkgun2.yzolvGg();
                            if (yzolvGg2 != 1182321202) {
                                throw new l1(f6rOkeW4.concat(String.format(a2.f6rOkeW("e1Hk9x0="), Integer.valueOf(yzolvGg2))));
                            }
                            try {
                                int[] iArr = {kyvkgun2.yzolvGg()};
                                int[] iArr2 = k1.f6rOkeW;
                                Graphics_eUIIUBuip euiiubuip = (Graphics_eUIIUBuip) kyvkgun2.yzolvGg;
                                int i4 = iArr[c];
                                euiiubuip.getClass();
                                kyvkgun2.ETXmI = new WorkMgr_w0(new lPmhInb(i4, iArr2));
                                try {
                                    kyvkgun2.HFMOOd6dn(96L);
                                    l51 l51Var = u1.f6rOkeW;
                                    Optional.empty();
                                    optional.isPresent();
                                    w2 f6rOkeW5 = w2.f6rOkeW(null);
                                    bz8BEpgZV bz8bepgzv = s2Var.f6rOkeW;
                                    bz8bepgzv.ul9uLJUM(f6rOkeW5);
                                    bz8bepgzv.ul9uLJUM(w2.f6rOkeW(null));
                                    UI_ld9AgrP2i ld9agrp2i = s2Var.whjgU;
                                    ld9agrp2i.VqSO4Lt(0L, 0L, bz8bepgzv.whjgU);
                                    while (!((ArrayDeque) ld9agrp2i.AAWjF6fH).isEmpty()) {
                                        kYvkGUN kyvkgun3 = s2Var.ezDzCv6;
                                        long ADIKda = kyvkgun3.ADIKda();
                                        try {
                                            try {
                                                try {
                                                } catch (u2 unused) {
                                                    m1Var = m1.ETXmI;
                                                }
                                                try {
                                                    Ads_of = s2Var.f6rOkeW.UgSSdblux(kyvkgun3.ETXmI()).K9OlLG().apply(s2Var);
                                                } catch (Throwable unused2) {
                                                    m1Var = m1.JDp16;
                                                    Ads_of = Optional.Ads_of(m1Var);
                                                    optional2 = (Optional) Ads_of;
                                                    if (optional2.isPresent()) {
                                                    }
                                                }
                                            } catch (k2 unused3) {
                                                m1Var = m1.QVd7WzeM;
                                            }
                                        } catch (f2 unused4) {
                                            m1Var = m1.wDcZsq;
                                        }
                                        optional2 = (Optional) Ads_of;
                                        if (optional2.isPresent()) {
                                            if (!u1.f6rOkeW.contains(optional2.get())) {
                                                throw new o1(n1.K9OlLG, (m1) optional2.get(), ADIKda);
                                            }
                                            Object obj = optional2.get();
                                            long ADIKda2 = s2Var.ezDzCv6.ADIKda();
                                            do {
                                                try {
                                                    j2 = s2Var.whjgU.O6GpiiET().ezDzCv6;
                                                    Optional f6rOkeW6 = s2Var.f6rOkeW();
                                                    if (f6rOkeW6.isPresent() && f6rOkeW6.get() == m1.rDKpR1) {
                                                        throw new o1(n1.K9OlLG, (m1) obj, ADIKda2);
                                                    }
                                                    if (f6rOkeW6.isPresent()) {
                                                        throw new o1(n1.K9OlLG, (m1) f6rOkeW6.get(), ADIKda2);
                                                    }
                                                } catch (j2 unused5) {
                                                    throw new o1(n1.K9OlLG, (m1) obj, ADIKda2);
                                                }
                                            } while (j2 != j);
                                        }
                                    }
                                    try {
                                        bz8BEpgZV bz8bepgzv2 = s2Var.f6rOkeW;
                                        w2 l844Z = bz8bepgzv2.l844Z();
                                        bz8bepgzv2.l844Z();
                                        return l844Z.pCMOplmOO();
                                    } catch (k2 e2) {
                                        throw new o1(n1.LyrUgTu, e2);
                                    } catch (u2 e3) {
                                        throw new o1(n1.wZgCypW, e3);
                                    }
                                } catch (e2 e4) {
                                    e = e4;
                                    throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                                } catch (f2 e5) {
                                    e = e5;
                                    throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                                }
                            } catch (f2 PoseTrack_e6) {
                                throw new o1(n1.yzolvGg, PoseTrack_e6);
                            }
                        } catch (f2 e7) {
                            throw new l1(a2.f6rOkeW("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e7);
                        }
                    } catch (f2 e8) {
                        throw new l1(a2.f6rOkeW("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), e8);
                    }
                } catch (e2 e9) {
                    e = e9;
                    throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                } catch (f2 e10) {
                    e = e10;
                    throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                }
            } catch (i2 UI_e11) {
                throw new o1(n1.ETXmI, UI_e11);
            }
        } catch (l2 e12) {
            throw new o1(n1.QVd7WzeM, e12);
        }
    }

    @Override // defpackage.rE0U8N
    public int[] l844Z(int i, int i2) {
        int[] iArr = new int[i2];
        GLES20.glGetIntegerv(i, iArr, 0);
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object nccOKIk2y(long j, Optional optional) {
        m1 m1Var;
        Object Ads_of;
        Optional optional2;
        long j2;
        s2 s2Var = (s2) this.AAWjF6fH;
        try {
            if (!this.ADIKda) {
                O6GpiiET();
            }
            kYvkGUN kyvkgun = s2Var.ezDzCv6;
            try {
                kYvkGUN kyvkgun2 = s2Var.ezDzCv6;
                kyvkgun.HFMOOd6dn(0L);
                kyvkgun.ETXmI = new QU1NFV(false);
                try {
                    int yzolvGg = kyvkgun2.yzolvGg();
                    int i = ((yzolvGg & 65535) << 16) >> 16;
                    int i2 = (((yzolvGg >> 16) & 65535) << 16) >> 16;
                    if (i != -14426) {
                        throw new l1(a2.f6rOkeW("Ake3rgkWMjm/WV6IwjgYPC5W5wzEVsBo").concat(String.format(a2.f6rOkeW("e1Hk+x0="), Short.valueOf((short) i))));
                    }
                    if (i2 != 5) {
                        throw new l1(a2.f6rOkeW("Ake3rgkWMjm/WV6IwjgYPC5A+hHdWNcn1PY=").concat(String.format(a2.f6rOkeW("e1Hk+x0="), Short.valueOf((short) i2))));
                    }
                    int i3 = 9;
                    int[] iArr = {171029949, 1356422403, 1913211838, 215266853, 506454572, 1309457854, 56236614, 1696779465, 30245415};
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int i7 = iArr[3];
                    int QVd7WzeM = (iArr[7] % 30245415) ^ cJndfciT.QVd7WzeM((i5 & (~i4)) | i6, (i4 & i7) | iArr[4], iArr[5], iArr[6]);
                    try {
                        int yzolvGg2 = kyvkgun2.yzolvGg();
                        if (yzolvGg2 != QVd7WzeM) {
                            throw new l1(a2.f6rOkeW("HkeprgsbOny5AEiU1TIfNmpVqAjMRcch17g1").concat(String.format(a2.f6rOkeW("e1Hk9x0="), Integer.valueOf(yzolvGg2))));
                        }
                        try {
                            int[] iArr2 = {kyvkgun2.yzolvGg()};
                            int[] iArr3 = k1.f6rOkeW;
                            Graphics_eUIIUBuip euiiubuip = (Graphics_eUIIUBuip) kyvkgun2.yzolvGg;
                            int Ads_i8 = iArr2[0];
                            euiiubuip.getClass();
                            kyvkgun2.ETXmI = new WorkMgr_w0(new lPmhInb(Ads_i8, iArr3));
                            try {
                                kyvkgun2.HFMOOd6dn(j);
                                l51 l51Var = u1.f6rOkeW;
                                Optional.empty();
                                Object f6rOkeW = true != optional.isPresent() ? w2.f6rOkeW(null) : optional.get();
                                w2 HFMOOd6dn = f6rOkeW instanceof w2 ? (w2) f6rOkeW : w2.HFMOOd6dn(f6rOkeW);
                                bz8BEpgZV bz8bepgzv = s2Var.f6rOkeW;
                                bz8bepgzv.ul9uLJUM(HFMOOd6dn);
                                bz8bepgzv.ul9uLJUM(w2.f6rOkeW(null));
                                UI_ld9AgrP2i ld9agrp2i = s2Var.whjgU;
                                ld9agrp2i.VqSO4Lt(0L, 0L, bz8bepgzv.whjgU);
                                while (!((ArrayDeque) ld9agrp2i.AAWjF6fH).isEmpty()) {
                                    kYvkGUN kyvkgun3 = s2Var.ezDzCv6;
                                    long ADIKda = kyvkgun3.ADIKda();
                                    try {
                                        try {
                                            try {
                                            } catch (u2 unused) {
                                                m1Var = m1.ETXmI;
                                            }
                                            try {
                                                Ads_of = s2Var.f6rOkeW.UgSSdblux(kyvkgun3.ETXmI()).K9OlLG().apply(s2Var);
                                            } catch (Throwable unused2) {
                                                m1Var = m1.JDp16;
                                                Ads_of = Optional.Ads_of(m1Var);
                                                optional2 = (Optional) Ads_of;
                                                if (optional2.isPresent()) {
                                                }
                                            }
                                        } catch (k2 unused3) {
                                            m1Var = m1.QVd7WzeM;
                                        }
                                    } catch (f2 unused4) {
                                        m1Var = m1.wDcZsq;
                                    }
                                    optional2 = (Optional) Ads_of;
                                    if (optional2.isPresent()) {
                                        if (!u1.f6rOkeW.contains(optional2.get())) {
                                            throw new o1(n1.K9OlLG, (m1) optional2.get(), ADIKda);
                                        }
                                        Object obj = optional2.get();
                                        long[] jArr = new long[i3];
                                        // fill-array-data instruction
                                        jArr[0] = 1598171894;
                                        jArr[1] = 600979209;
                                        jArr[2] = 180618323;
                                        jArr[3] = 2704454472L;
                                        jArr[4] = 3601187955L;
                                        jArr[5] = 4055661621L;
                                        jArr[6] = 545343058;
                                        jArr[7] = 1815320763;
                                        jArr[8] = 988992210;
                                        long j3 = jArr[0];
                                        long j4 = jArr[1];
                                        long j5 = jArr[2];
                                        long j6 = jArr[3];
                                        long j7 = jArr[4];
                                        long j8 = jArr[5];
                                        long j9 = jArr[6];
                                        long j10 = jArr[7];
                                        UI_ld9AgrP2i ld9agrp2i2 = ld9agrp2i;
                                        long j11 = (((((~j3) & j4) | j5) + ((j3 & j6) | j7)) - j8) + j9;
                                        long j12 = j10 % 988992210;
                                        long ADIKda2 = s2Var.ezDzCv6.ADIKda();
                                        do {
                                            try {
                                                j2 = s2Var.whjgU.O6GpiiET().ezDzCv6;
                                                Optional f6rOkeW2 = s2Var.f6rOkeW();
                                                if (f6rOkeW2.isPresent() && f6rOkeW2.get() == m1.rDKpR1) {
                                                    throw new o1(n1.K9OlLG, (m1) obj, ADIKda2);
                                                }
                                                if (f6rOkeW2.isPresent()) {
                                                    throw new o1(n1.K9OlLG, (m1) f6rOkeW2.get(), ADIKda2);
                                                }
                                            } catch (j2 unused5) {
                                                throw new o1(n1.K9OlLG, (m1) obj, ADIKda2);
                                            }
                                        } while (j2 != (j11 ^ j12));
                                        ld9agrp2i = ld9agrp2i2;
                                        i3 = 9;
                                    }
                                }
                                try {
                                    bz8BEpgZV bz8bepgzv2 = s2Var.f6rOkeW;
                                    w2 l844Z = bz8bepgzv2.l844Z();
                                    bz8bepgzv2.l844Z();
                                    return l844Z.pCMOplmOO();
                                } catch (k2 e) {
                                    throw new o1(n1.LyrUgTu, e);
                                } catch (u2 e2) {
                                    throw new o1(n1.wZgCypW, e2);
                                }
                            } catch (e2 e3) {
                                e = e3;
                                throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                            } catch (f2 e4) {
                                e = e4;
                                throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
                            }
                        } catch (f2 e5) {
                            throw new o1(n1.yzolvGg, e5);
                        }
                    } catch (f2 PoseTrack_e6) {
                        throw new l1(a2.f6rOkeW("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), (Throwable) PoseTrack_e6);
                    }
                } catch (f2 e7) {
                    throw new l1(a2.f6rOkeW("BkCyvAwRMTm/WV6IwjgYPC5Y7R/NUsZm"), (Throwable) e7);
                }
            } catch (e2 e8) {
                e = e8;
                throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
            } catch (f2 e9) {
                e = e9;
                throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
            }
        } catch (i2 e10) {
            throw new o1(n1.ETXmI, e10);
        } catch (l2 UI_e11) {
            throw new o1(n1.QVd7WzeM, UI_e11);
        }
    }

    @Override // defpackage.rE0U8N
    public boolean pCMOplmOO(int i) {
        int[] iArr = new int[1];
        GLES20.glGetVertexAttribiv(i, 34338, iArr, 0);
        return iArr[0] != 0;
    }

    public void qLct9R1Ik() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo311rGxYDgGQl(Object obj) {
        List<String> list;
        List asList;
        int i;
        wb wbVar;
        vd0 vd0Var = (vd0) this.AAWjF6fH;
        Bundle bundle = (Bundle) obj;
        if (((ms1) vd0Var.whjgU).rGxYDgGQl()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (obj2 instanceof List) {
            asList = (List) obj2;
        } else {
            if (!(obj2 instanceof String[])) {
                list = Collections.EMPTY_LIST;
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    switch (str.hashCode()) {
                        case -1396342996:
                            if (str.equals("banner")) {
                                wbVar = wb.BANNER;
                                break;
                            }
                            wbVar = wb.AD_FORMAT_TYPE_UNSPECIFIED;
                            break;
                        case -1052618729:
                            if (str.equals("native")) {
                                wbVar = wb.NATIVE_APP_INSTALL;
                                break;
                            }
                            wbVar = wb.AD_FORMAT_TYPE_UNSPECIFIED;
                            break;
                        case -239580146:
                            if (str.equals("rewarded")) {
                                wbVar = wb.REWARD_BASED_VIDEO_AD;
                                break;
                            }
                            wbVar = wb.AD_FORMAT_TYPE_UNSPECIFIED;
                            break;
                        case 604727084:
                            if (str.equals("interstitial")) {
                                wbVar = wb.INTERSTITIAL;
                                break;
                            }
                            wbVar = wb.AD_FORMAT_TYPE_UNSPECIFIED;
                            break;
                        default:
                            wbVar = wb.AD_FORMAT_TYPE_UNSPECIFIED;
                            break;
                    }
                    arrayList.add(wbVar);
                }
                ta taVar = (ta) vd0.ADIKda.get(Graphics_lc1.nccOKIk2y("network", Graphics_lc1.nccOKIk2y("device", bundle)).getInt("active_network_state", -1), ta.UNSPECIFIED);
                na nccOKIk2y = oa.nccOKIk2y();
                i = bundle.getInt("cnt", -2);
                int i2 = bundle.getInt("gnt", 0);
                int i3 = 2;
                if (i != -1) {
                    vd0Var.pCMOplmOO = 2;
                } else {
                    vd0Var.pCMOplmOO = 1;
                    if (i == 0) {
                        nccOKIk2y.whjgU();
                        ((oa) nccOKIk2y.AAWjF6fH).efpUr(2);
                    } else if (i != 1) {
                        nccOKIk2y.whjgU();
                        ((oa) nccOKIk2y.AAWjF6fH).efpUr(1);
                    } else {
                        nccOKIk2y.whjgU();
                        ((oa) nccOKIk2y.AAWjF6fH).efpUr(3);
                    }
                    switch (i2) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i3 = 3;
                            break;
                        case 13:
                            i3 = 4;
                            break;
                        default:
                            i3 = 1;
                            break;
                    }
                    nccOKIk2y.whjgU();
                    ((oa) nccOKIk2y.AAWjF6fH).wG8XtF(i3);
                }
                oa oaVar = (oa) nccOKIk2y.ezDzCv6();
                boolean Ads_z = this.ADIKda;
                UI_iu0 iu0Var = new UI_iu0();
                iu0Var.AAWjF6fH = this;
                iu0Var.ADIKda = Ads_z;
                iu0Var.QVd7WzeM = arrayList;
                iu0Var.ETXmI = oaVar;
                iu0Var.yzolvGg = taVar;
                ((WorkMgr_UtE8I3HR0) vd0Var.ezDzCv6).qLct9R1Ik(iu0Var);
            }
            asList = Arrays.asList((String[]) obj2);
        }
        ArrayList arrayList2 = new ArrayList(asList.size());
        for (Object obj3 : asList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        list = Collections.unmodifiableList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        while (r1.hasNext()) {
        }
        ta taVar2 = (ta) vd0.ADIKda.get(Graphics_lc1.nccOKIk2y("network", Graphics_lc1.nccOKIk2y("device", bundle)).getInt("active_network_state", -1), ta.UNSPECIFIED);
        na nccOKIk2y2 = oa.nccOKIk2y();
        i = bundle.getInt("cnt", -2);
        int i22 = bundle.getInt("gnt", 0);
        int i32 = 2;
        if (i != -1) {
        }
        oa oaVar2 = (oa) nccOKIk2y2.ezDzCv6();
        boolean z2 = this.ADIKda;
        UI_iu0 iu0Var2 = new UI_iu0();
        iu0Var2.AAWjF6fH = this;
        iu0Var2.ADIKda = z2;
        iu0Var2.QVd7WzeM = arrayList3;
        iu0Var2.ETXmI = oaVar2;
        iu0Var2.yzolvGg = taVar2;
        ((WorkMgr_UtE8I3HR0) vd0Var.ezDzCv6).qLct9R1Ik(iu0Var2);
    }

    public s71 rj2oTU(Callable callable, Executor executor) {
        s71 s71Var = new s71((h41) this.AAWjF6fH, this.ADIKda, false);
        s71Var.kYyJL6z = new r71(s71Var, callable, executor);
        s71Var.LjzdkTaiR();
        return s71Var;
    }

    public e22 u7AVZt5() {
        PoseTrack_ATPsxy9L.QsFrG(!this.ADIKda);
        this.ADIKda = true;
        return new e22((SparseBooleanArray) this.AAWjF6fH);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.rE0U8N
    public void ul9uLJUM(String str, int[] iArr, float[] fArr) {
        iArr.getClass();
        fArr.getClass();
        switch (str.hashCode()) {
            case -2084006071:
                if (str.equals("blendFunction")) {
                    GLES20.glBlendFuncSeparate(iArr[0], iArr[1], iArr[2], iArr[3]);
                    return;
                }
                break;
            case -1983940066:
                if (str.equals("bindTexture")) {
                    GLES20.glBindTexture(iArr[0], iArr[1]);
                    return;
                }
                break;
            case -1930626307:
                if (str.equals("useProgram")) {
                    GLES20.glUseProgram(iArr[0]);
                    return;
                }
                break;
            case -1684983877:
                if (str.equals("depthFunction")) {
                    GLES20.glDepthFunc(iArr[0]);
                    return;
                }
                break;
            case -1298848381:
                if (str.equals("enable")) {
                    GLES20.glEnable(iArr[0]);
                    return;
                }
                break;
            case -1260404122:
                if (str.equals("uploadIndices")) {
                    ShortBuffer asShortBuffer = ByteBuffer.allocateDirect(iArr.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
                    for (int i : iArr) {
                        asShortBuffer.put((short) i);
                    }
                    asShortBuffer.position(0);
                    GLES20.glBufferData(34963, iArr.length * 2, asShortBuffer, 35040);
                    return;
                }
                break;
            case -1141797682:
                if (str.equals("textureParameter")) {
                    GLES20.glTexParameteri(3553, iArr[0], iArr[1]);
                    return;
                }
                break;
            case -1124806093:
                if (str.equals("bindRenderbuffer")) {
                    GLES20.glBindRenderbuffer(36161, iArr[0]);
                    return;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    GLES20.glUniformMatrix4fv(iArr[0], 1, false, fArr, 0);
                    return;
                }
                break;
            case -1045133883:
                if (str.equals("checkFramebuffer")) {
                    if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                        return;
                    }
                    Analytics_xd5R7wH.UgSSdblux("Model framebuffer incomplete");
                    return;
                }
                break;
            case -908189716:
                if (str.equals("scalar")) {
                    GLES20.glUniform1f(iArr[0], fArr[0]);
                    return;
                }
                break;
            case -835006885:
                if (str.equals("drawElements")) {
                    GLES20.glDrawElements(4, iArr[0], 5123, 0);
                    return;
                }
                break;
            case -776859778:
                if (str.equals("attachDepth")) {
                    GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr[0]);
                    return;
                }
                break;
            case -758812394:
                if (str.equals("clearColor")) {
                    GLES20.glClearColor(fArr[0], fArr[1], fArr[2], fArr[3]);
                    return;
                }
                break;
            case -758182794:
                if (str.equals("clearDepth")) {
                    GLES20.glClearDepthf(fArr[0]);
                    return;
                }
                break;
            case -686019505:
                if (str.equals("depthMask")) {
                    GLES20.glDepthMask(iArr[0] != 0);
                    return;
                }
                break;
            case -610910598:
                if (str.equals("bindReadFramebuffer")) {
                    GLES20.glBindFramebuffer(36008, iArr[0]);
                    return;
                }
                break;
            case -542383648:
                if (str.equals("checkError")) {
                    if (GLES20.glGetError() == 0) {
                        return;
                    }
                    Analytics_xd5R7wH.UgSSdblux("Model GL error");
                    return;
                }
                break;
            case -182059464:
                if (str.equals("depthStorage")) {
                    GLES20.glRenderbufferStorage(36161, 33189, iArr[0], iArr[1]);
                    return;
                }
                break;
            case -60546192:
                if (str.equals("bindFramebuffer")) {
                    GLES20.glBindFramebuffer(36160, iArr[0]);
                    return;
                }
                break;
            case 28591105:
                if (str.equals("attributePointer")) {
                    if (fArr.length == 0) {
                        GLES20.glVertexAttribPointer(iArr[0], iArr[1], iArr[2], iArr[3] != 0, iArr[4], iArr[5]);
                        return;
                    } else {
                        int i2 = iArr[0];
                        GLES20.glVertexAttribPointer(i2, iArr[1], iArr[2], iArr[3] != 0, iArr[4], (Buffer) P70L5.EdgpIq(Integer.valueOf(i2), (Map) this.AAWjF6fH));
                        return;
                    }
                }
                break;
            case 94746189:
                if (str.equals("clear")) {
                    GLES20.glClear(iArr[0]);
                    return;
                }
                break;
            case 127331366:
                if (str.equals("frontFace")) {
                    GLES20.glFrontFace(iArr[0]);
                    return;
                }
                break;
            case 135696436:
                if (str.equals("drawStrip")) {
                    GLES20.glDrawArrays(5, 0, iArr[0]);
                    return;
                }
                break;
            case 212844602:
                if (str.equals("depthRange")) {
                    GLES20.glDepthRangef(fArr[0], fArr[1]);
                    return;
                }
                break;
            case 337790801:
                if (str.equals("vector4")) {
                    GLES20.glUniform4fv(iArr[0], 1, fArr, 0);
                    return;
                }
                break;
            case 397149935:
                if (str.equals("cullFace")) {
                    GLES20.glCullFace(iArr[0]);
                    return;
                }
                break;
            case 404734685:
                if (str.equals("bindBuffer")) {
                    GLES20.glBindBuffer(iArr[0], iArr[1]);
                    return;
                }
                break;
            case 534847712:
                if (str.equals("textureStorage")) {
                    GLES20.glTexImage2D(3553, 0, 6408, iArr[0], iArr[1], 0, 6408, 5121, null);
                    return;
                }
                break;
            case 1196685478:
                if (str.equals("viewport")) {
                    GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
                    return;
                }
                break;
            case 1411660477:
                if (str.equals("blendEquation")) {
                    GLES20.glBlendEquationSeparate(iArr[0], iArr[1]);
                    return;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    GLES20.glDisable(iArr[0]);
                    return;
                }
                break;
            case 1697717045:
                if (str.equals("activeTexture")) {
                    GLES20.glActiveTexture(iArr[0]);
                    return;
                }
                break;
            case 1777364116:
                if (str.equals("disableAttribute")) {
                    GLES20.glDisableVertexAttribArray(iArr[0]);
                    return;
                }
                break;
            case 1777420570:
                if (str.equals("uploadVertices")) {
                    FloatBuffer put = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr);
                    put.position(0);
                    GLES20.glBufferData(34962, fArr.length * 4, put, 35040);
                    return;
                }
                break;
            case 1864843272:
                if (str.equals("sampler")) {
                    GLES20.glUniform1i(iArr[0], iArr[1]);
                    return;
                }
                break;
            case 1980711151:
                if (str.equals("colorMask")) {
                    GLES20.glColorMask(iArr[0] != 0, iArr[1] != 0, iArr[2] != 0, iArr[3] != 0);
                    return;
                }
                break;
            case 2083727449:
                if (str.equals("enableAttribute")) {
                    GLES20.glEnableVertexAttribArray(iArr[0]);
                    return;
                }
                break;
            case 2084624150:
                if (str.equals("attachTexture")) {
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[0], 0);
                    return;
                }
                break;
        }
        throw new IllegalStateException("Unknown model GL operation ".concat(str).toString());
    }

    public void v1apS(int i) {
        PoseTrack_ATPsxy9L.QsFrG(!this.ADIKda);
        ((SparseBooleanArray) this.AAWjF6fH).append(i, true);
    }

    @Override // defpackage.qo0
    public Object wZgCypW(Object obj) {
        long j;
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.AAWjF6fH;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (this.ADIKda) {
            ((Context) sfPYoFu.QVd7WzeM).deleteDatabase("OfflineUpload.db");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor query = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
        while (query.moveToNext()) {
            try {
                arrayList.add(ra.nxY6Wnl(query.getBlob(query.getColumnIndexOrThrow("serialized_proto_data"))));
            } catch (pn1 e) {
                int i = s90.whjgU;
                s90.ul9uLJUM("Unable to deserialize proto from offline signals database:");
                s90.ul9uLJUM(e.getMessage());
            }
        }
        query.close();
        Context context = (Context) sfPYoFu.QVd7WzeM;
        sa nccOKIk2y = ua.nccOKIk2y();
        String packageName = context.getPackageName();
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).JDp16(packageName);
        String str = Build.MODEL;
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).rDKpR1();
        int HyZdy = EffectDef_SzY3wFc.HyZdy(sQLiteDatabase, 0);
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).wG8XtF(HyZdy);
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).efpUr(arrayList);
        int HyZdy2 = EffectDef_SzY3wFc.HyZdy(sQLiteDatabase, 1);
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).YjE2wtb2(HyZdy2);
        int HyZdy3 = EffectDef_SzY3wFc.HyZdy(sQLiteDatabase, 3);
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).j8bBm6Bc(HyZdy3);
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).wDcZsq(currentTimeMillis);
        Cursor udFZ2CUi = EffectDef_SzY3wFc.udFZ2CUi(sQLiteDatabase, 2);
        if (udFZ2CUi.getCount() > 0) {
            udFZ2CUi.moveToNext();
            j = udFZ2CUi.getLong(udFZ2CUi.getColumnIndexOrThrow(ES6Iterator.VALUE_PROPERTY));
        } else {
            j = 0;
        }
        udFZ2CUi.close();
        nccOKIk2y.whjgU();
        ((ua) nccOKIk2y.AAWjF6fH).lfEweIeJ(j);
        ua uaVar = (ua) nccOKIk2y.ezDzCv6();
        int size = arrayList.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ra raVar = (ra) arrayList.get(i2);
            if (raVar.DeqBrqJkz() == 2 && raVar.HyZdy() > j2) {
                j2 = raVar.HyZdy();
            }
        }
        if (j2 != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(ES6Iterator.VALUE_PROPERTY, Long.valueOf(j2));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
        }
        ja jaVar = (ja) sfPYoFu.AAWjF6fH;
        synchronized (jaVar) {
            if (jaVar.ezDzCv6) {
                try {
                    fc fcVar = jaVar.whjgU;
                    fcVar.whjgU();
                    ((gc) fcVar.AAWjF6fH).j8bBm6Bc(uaVar);
                } catch (NullPointerException e2) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e2);
                }
            }
            vQk05GH vqk05gh = (vQk05GH) sfPYoFu.ETXmI;
            ab efpUr = bb.efpUr();
            int i3 = vqk05gh.AAWjF6fH;
            efpUr.whjgU();
            ((bb) efpUr.AAWjF6fH).wG8XtF(i3);
            int i4 = vqk05gh.QVd7WzeM;
            efpUr.whjgU();
            ((bb) efpUr.AAWjF6fH).YjE2wtb2(i4);
            int i5 = true != vqk05gh.ETXmI ? 2 : 0;
            efpUr.whjgU();
            ((bb) efpUr.AAWjF6fH).nccOKIk2y(i5);
            bb bbVar = (bb) efpUr.ezDzCv6();
            synchronized (jaVar) {
                if (jaVar.ezDzCv6) {
                    try {
                        fc fcVar2 = jaVar.whjgU;
                        cc ccVar = (cc) ((gc) fcVar2.AAWjF6fH).nccOKIk2y().VqSO4Lt();
                        ccVar.whjgU();
                        ((dc) ccVar.AAWjF6fH).wG8XtF(bbVar);
                        fcVar2.whjgU();
                        ((gc) fcVar2.AAWjF6fH).rDKpR1((dc) ccVar.ezDzCv6());
                    } catch (NullPointerException e3) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e3);
                    }
                }
            }
        }
        jaVar.whjgU(10004);
        sQLiteDatabase.delete("offline_signal_contents", null, null);
        EffectDef_SzY3wFc.NypfFTf(sQLiteDatabase, "failed_requests");
        EffectDef_SzY3wFc.NypfFTf(sQLiteDatabase, "total_requests");
        EffectDef_SzY3wFc.NypfFTf(sQLiteDatabase, "completed_requests");
        return null;
    }

    @Override // defpackage.b5dEjDG7
    public void whjgU(kXRO8 kxro8, int i) {
        StringBuilder sb = (StringBuilder) this.AAWjF6fH;
        if (this.ADIKda) {
            this.ADIKda = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public void yzolvGg(String str) {
        int i;
        str.getClass();
        pv pvVar = (pv) this.AAWjF6fH;
        pvVar.whjgU(pvVar.AAWjF6fH, str.length() + 2);
        char[] cArr = (char[]) pvVar.QVd7WzeM;
        int i2 = pvVar.AAWjF6fH;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = GbDu6x.whjgU;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    pvVar.whjgU(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = GbDu6x.whjgU;
                    if (charAt < bArr2.length) {
                        byte Ads_b = bArr2[charAt];
                        if (Ads_b == 0) {
                            i = i5 + 1;
                            ((char[]) pvVar.QVd7WzeM)[i5] = charAt;
                        } else {
                            if (Ads_b == 1) {
                                String str2 = GbDu6x.f6rOkeW[charAt];
                                str2.getClass();
                                pvVar.whjgU(i5, str2.length());
                                str2.getChars(0, str2.length(), (char[]) pvVar.QVd7WzeM, i5);
                                int length3 = str2.length() + i5;
                                pvVar.AAWjF6fH = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = (char[]) pvVar.QVd7WzeM;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) Ads_b;
                                i5 += 2;
                                pvVar.AAWjF6fH = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        ((char[]) pvVar.QVd7WzeM)[i5] = charAt;
                    }
                    i5 = i;
                }
                pvVar.whjgU(i5, 1);
                ((char[]) pvVar.QVd7WzeM)[i5] = '\"';
                pvVar.AAWjF6fH = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        pvVar.AAWjF6fH = i4 + 1;
    }

    public /* synthetic */ GLRender_NOXDWhz(Object obj, boolean Ads_z) {
        this.AAWjF6fH = obj;
        this.ADIKda = Ads_z;
    }

    public /* synthetic */ GLRender_NOXDWhz(Object obj) {
        this.AAWjF6fH = obj;
        this.ADIKda = true;
    }
}
