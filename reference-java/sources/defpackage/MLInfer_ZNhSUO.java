package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Trace;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.mediapipe.framework.PacketListCallback;
import com.google.mediapipe.tasks.core.OutputHandler;
import com.google.mediapipe.tasks.core.TaskRunner;
import com.google.mediapipe.tasks.core.logging.TasksStatsLogger;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.NodeVisitor;
import org.mozilla.javascript.optimizer.OptRuntime;

/* loaded from: classes2.dex */
public final /* synthetic */ class MLInfer_ZNhSUO implements l3RCqHWn, Ko0TMs, zMWLs, ContextAction, ZNNyVyLl, hi8xrz, PacketListCallback, JMynTU3J, NodeVisitor {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ MLInfer_ZNhSUO(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        Ynvd67L ynvd67L = (Ynvd67L) this.AAWjF6fH;
        ilvUW61U ilvuw61u = (ilvUW61U) this.QVd7WzeM;
        synchronized (ynvd67L) {
            ynvd67L.ezDzCv6 = PoseTrack_RG1xsfDXV.wZgCypW(ilvuw61u);
        }
        return PoseTrack_RG1xsfDXV.wZgCypW(ilvuw61u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x005e, code lost:
    
        if (r12 != null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0060, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x006f, code lost:
    
        if (r12 == null) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #18 {all -> 0x0075, blocks: (B:41:0x003f, B:44:0x0042, B:45:0x0043, B:53:0x0060, B:63:0x006a, B:61:0x006d, B:73:0x0079, B:75:0x00e7, B:77:0x00eb, B:80:0x00ee, B:84:0x00f2, B:79:0x00ec), top: B:4:0x001b, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15, types: [Net_tKiDvJSY] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [w42] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [java.Ads_io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v53, types: [java.Ads_io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v64 */
    @Override // defpackage.zMWLs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object HFMOOd6dn(w42 w42Var) {
        InputStream inputStream;
        Integer num;
        ?? r10;
        qWG4ljV qwg4ljv;
        int responseCode;
        InputStream inputStream2;
        switch (this.ADIKda) {
            case 2:
                Net_bTOPMZH btopmzh = (Net_bTOPMZH) this.AAWjF6fH;
                Date date = (Date) this.QVd7WzeM;
                if (w42Var.AAWjF6fH()) {
                    bCaxHSD bcaxhsd = (bCaxHSD) btopmzh.wZgCypW;
                    synchronized (bcaxhsd.whjgU) {
                        bcaxhsd.f6rOkeW.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
                    }
                } else {
                    Exception HFMOOd6dn = w42Var.HFMOOd6dn();
                    if (HFMOOd6dn != null) {
                        boolean Ads_z = HFMOOd6dn instanceof v35M3Cb3;
                        bCaxHSD bcaxhsd2 = (bCaxHSD) btopmzh.wZgCypW;
                        Object obj = bcaxhsd2.whjgU;
                        if (Ads_z) {
                            synchronized (obj) {
                                bcaxhsd2.f6rOkeW.edit().putInt("last_fetch_status", 2).apply();
                            }
                        } else {
                            synchronized (obj) {
                                bcaxhsd2.f6rOkeW.edit().putInt("last_fetch_status", 1).apply();
                            }
                        }
                    }
                }
                return w42Var;
            case 3:
                return ((Net_bTOPMZH) this.AAWjF6fH).HFMOOd6dn(w42Var, 0L, (HashMap) this.QVd7WzeM);
            default:
                ?? r0 = (Net_tKiDvJSY) this.AAWjF6fH;
                ?? r13 = (w42) this.QVd7WzeM;
                W5H5um5N w5H5um5N = r0.wZgCypW;
                InputStream inputStream3 = null;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        inputStream3 = r13;
                        num = r10;
                        r0.whjgU(inputStream3, inputStream);
                        synchronized (r0) {
                            r0.whjgU = false;
                            if (r0.l844Z || (num != null && !Net_tKiDvJSY.ul9uLJUM(num.intValue()))) {
                                r1 = false;
                            }
                            if (r1) {
                                w5H5um5N.getClass();
                                r0.QVd7WzeM(new Date(System.currentTimeMillis()));
                            }
                            if (r1 || num.intValue() == 200) {
                                r0.pCMOplmOO();
                            } else {
                                String format = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num);
                                if (num.intValue() == 403) {
                                    format = Net_tKiDvJSY.UgSSdblux(r0.UgSSdblux.getErrorStream());
                                }
                                r0.HFMOOd6dn(new qWG4ljV(num.intValue(), 0, format));
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                    r13 = 0;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                    num = null;
                    r0.whjgU(inputStream3, inputStream);
                    synchronized (r0) {
                    }
                }
                if (!r13.AAWjF6fH()) {
                    throw new IOException(r13.HFMOOd6dn());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) r13.pCMOplmOO();
                r0.UgSSdblux = httpURLConnection;
                r13 = httpURLConnection.getInputStream();
                try {
                    inputStream = r0.UgSSdblux.getErrorStream();
                    try {
                        responseCode = r0.UgSSdblux.getResponseCode();
                        r10 = Integer.valueOf(responseCode);
                        if (responseCode == 200) {
                            try {
                                synchronized (r0) {
                                    r0.ezDzCv6 = 8;
                                }
                                r0.K9OlLG.l844Z(0, bCaxHSD.UgSSdblux);
                                MLInfer_uJAF4F AAWjF6fH = r0.AAWjF6fH(r0.UgSSdblux);
                                HttpURLConnection httpURLConnection2 = (HttpURLConnection) AAWjF6fH.QVd7WzeM;
                                if (httpURLConnection2 != null) {
                                    try {
                                        inputStream2 = httpURLConnection2.getInputStream();
                                        try {
                                            AAWjF6fH.pCMOplmOO(inputStream2);
                                            break;
                                        } catch (IOException unused2) {
                                            break;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (IOException unused3) {
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (IOException unused4) {
                                        inputStream2 = null;
                                        break;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        inputStream2 = null;
                                    }
                                }
                            } catch (IOException unused5) {
                                if (r0.l844Z) {
                                    synchronized (r0) {
                                        r0.ezDzCv6 = 8;
                                    }
                                }
                                r0.whjgU(r13, inputStream);
                                synchronized (r0) {
                                    r0.whjgU = false;
                                }
                                if (r0.l844Z || (r10 != 0 && !Net_tKiDvJSY.ul9uLJUM(r10.intValue()))) {
                                    r1 = false;
                                }
                                if (r1) {
                                    w5H5um5N.getClass();
                                    r0.QVd7WzeM(new Date(System.currentTimeMillis()));
                                }
                                if (!r1 && r10.intValue() != 200) {
                                    String format2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r10);
                                    if (r10.intValue() == 403) {
                                        format2 = Net_tKiDvJSY.UgSSdblux(r0.UgSSdblux.getErrorStream());
                                    }
                                    qwg4ljv = new qWG4ljV(r10.intValue(), 0, format2);
                                    r0.HFMOOd6dn(qwg4ljv);
                                    r0.UgSSdblux = null;
                                    return PoseTrack_RG1xsfDXV.wZgCypW(null);
                                }
                                r0.pCMOplmOO();
                                r0.UgSSdblux = null;
                                return PoseTrack_RG1xsfDXV.wZgCypW(null);
                            }
                        }
                        r0.whjgU(r13, inputStream);
                        synchronized (r0) {
                            r0.whjgU = false;
                        }
                        r1 = !r0.l844Z && Net_tKiDvJSY.ul9uLJUM(responseCode);
                        if (r1) {
                            w5H5um5N.getClass();
                            r0.QVd7WzeM(new Date(System.currentTimeMillis()));
                        }
                    } catch (IOException unused6) {
                        r10 = 0;
                    } catch (Throwable th5) {
                        th = th5;
                        r10 = 0;
                        inputStream3 = r13;
                        num = r10;
                        r0.whjgU(inputStream3, inputStream);
                        synchronized (r0) {
                        }
                    }
                } catch (IOException unused7) {
                    inputStream = null;
                    r13 = r13;
                    r10 = inputStream;
                    if (r0.l844Z) {
                    }
                    r0.whjgU(r13, inputStream);
                    synchronized (r0) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                    r10 = 0;
                }
                if (!r1 && responseCode != 200) {
                    String format3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r10);
                    if (responseCode == 403) {
                        format3 = Net_tKiDvJSY.UgSSdblux(r0.UgSSdblux.getErrorStream());
                    }
                    qwg4ljv = new qWG4ljV(responseCode, 0, format3);
                    r0.HFMOOd6dn(qwg4ljv);
                    r0.UgSSdblux = null;
                    return PoseTrack_RG1xsfDXV.wZgCypW(null);
                }
                r0.pCMOplmOO();
                r0.UgSSdblux = null;
                return PoseTrack_RG1xsfDXV.wZgCypW(null);
        }
    }

    @Override // defpackage.hi8xrz
    public Object apply(Object obj) {
        pcD6QGD1 pcd6qgd1 = (pcD6QGD1) this.AAWjF6fH;
        nq7dCf nq7dcf = (nq7dCf) this.QVd7WzeM;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        QjdIAv8m qjdIAv8m = pcd6qgd1.ETXmI;
        ArrayList ul9uLJUM = pcd6qgd1.ul9uLJUM(sQLiteDatabase, nq7dcf, qjdIAv8m.whjgU);
        for (lQsc9bML5 lqsc9bml5 : lQsc9bML5.values()) {
            if (lqsc9bml5 != nq7dcf.ezDzCv6) {
                int size = qjdIAv8m.whjgU - ul9uLJUM.size();
                if (size <= 0) {
                    break;
                }
                ul9uLJUM.addAll(pcd6qgd1.ul9uLJUM(sQLiteDatabase, nq7dcf.whjgU(lqsc9bml5), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < ul9uLJUM.size(); i++) {
            sb.append(((Hcyt6H) ul9uLJUM.get(i)).f6rOkeW);
            if (i < ul9uLJUM.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", ES6Iterator.VALUE_PROPERTY}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new Sm3ABET(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = ul9uLJUM.listIterator();
        while (listIterator.hasNext()) {
            Hcyt6H hcyt6H = (Hcyt6H) listIterator.next();
            long j2 = hcyt6H.f6rOkeW;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                wCoRN ezDzCv6 = hcyt6H.ezDzCv6.ezDzCv6();
                for (Sm3ABET sm3ABET : (Set) hashMap.get(Long.valueOf(j2))) {
                    ezDzCv6.ul9uLJUM(sm3ABET.f6rOkeW, sm3ABET.whjgU);
                }
                listIterator.set(new Hcyt6H(j2, hcyt6H.whjgU, ezDzCv6.l844Z()));
            }
        }
        return ul9uLJUM;
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        int i = this.ADIKda;
        Object obj = this.QVd7WzeM;
        String str = (String) this.AAWjF6fH;
        switch (i) {
            case 0:
                FUSQDn fUSQDn = (FUSQDn) obj;
                try {
                    Trace.beginSection(str);
                    return fUSQDn.UgSSdblux.ezDzCv6(t1Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) t1Var.f6rOkeW(Context.class);
                int i2 = ((Analytics_hLre3N) obj).ADIKda;
                String str2 = "";
                switch (i2) {
                    case 4:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            str2 = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                        break;
                    case 5:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            str2 = String.valueOf(applicationInfo2.minSdkVersion);
                            break;
                        }
                        break;
                    case 6:
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                    if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                        str2 = "embedded";
                                        break;
                                    }
                                } else {
                                    str2 = "auto";
                                    break;
                                }
                            } else {
                                str2 = "watch";
                                break;
                            }
                        } else {
                            str2 = "tv";
                            break;
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            str2 = FirebaseCommonRegistrar.f6rOkeW(installerPackageName);
                            break;
                        }
                        break;
                }
                return new mwBAfJ(str, str2);
        }
    }

    @Override // defpackage.JMynTU3J
    public Object l844Z() {
        int i = this.ADIKda;
        Object obj = this.QVd7WzeM;
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.AAWjF6fH;
        switch (i) {
            case 11:
                Iterable iterable = (Iterable) obj;
                pcD6QGD1 pcd6qgd1 = (pcD6QGD1) ujaf4f.ETXmI;
                pcd6qgd1.getClass();
                if (iterable.iterator().hasNext()) {
                    pcd6qgd1.f6rOkeW().compileStatement("DELETE FROM events WHERE _id in ".concat(pcD6QGD1.ADIKda(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((pcD6QGD1) ujaf4f.qLct9R1Ik).UgSSdblux(((Integer) r2.getValue()).intValue(), b2CIRsOe.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.mediapipe.framework.PacketListCallback
    public void process(List list) {
        TaskRunner.lambda$create$0((OutputHandler) this.AAWjF6fH, (TasksStatsLogger) this.QVd7WzeM, list);
    }

    @Override // org.mozilla.javascript.ContextAction
    public Object run(org.mozilla.javascript.Context context) {
        return OptRuntime.lambda$main$0((String[]) this.AAWjF6fH, (Script) this.QVd7WzeM, context);
    }

    @Override // defpackage.ZNNyVyLl
    public void ul9uLJUM(LBGuNyY lBGuNyY) {
        ZNNyVyLl zNNyVyLl = (ZNNyVyLl) this.AAWjF6fH;
        ZNNyVyLl zNNyVyLl2 = (ZNNyVyLl) this.QVd7WzeM;
        zNNyVyLl.ul9uLJUM(lBGuNyY);
        zNNyVyLl2.ul9uLJUM(lBGuNyY);
    }

    @Override // org.mozilla.javascript.ast.NodeVisitor
    public boolean visit(AstNode astNode) {
        AstNode astNode2 = (AstNode) this.AAWjF6fH;
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        if (astNode == astNode2) {
            return true;
        }
        Map map = D9sXKQ.f6rOkeW;
        astNode.getClass();
        if (!D9sXKQ.f6rOkeW(astNode)) {
            return true;
        }
        arrayList.add(astNode);
        return false;
    }
}
