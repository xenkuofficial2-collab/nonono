package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import java.Ads_io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class Net_RFYrcIjg implements zMWLs, JMynTU3J, m6fd1, hi8xrz {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Net_RFYrcIjg(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zMWLs
    public Object HFMOOd6dn(w42 w42Var) {
        ilvUW61U ilvuw61u;
        int i = this.ADIKda;
        URL url = null;
        Object obj = this.ETXmI;
        Object obj2 = this.QVd7WzeM;
        Object obj3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                Net_tKiDvJSY tkidvjsy = (Net_tKiDvJSY) obj3;
                w42 w42Var2 = (w42) obj2;
                w42 w42Var3 = (w42) obj;
                if (!w42Var2.AAWjF6fH()) {
                    return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(w42Var2.HFMOOd6dn(), "Firebase Installations failed to get installation auth token for config update listener connection."));
                }
                if (!w42Var3.AAWjF6fH()) {
                    return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(w42Var3.HFMOOd6dn(), "Firebase Installations failed to get installation ID for config update listener connection."));
                }
                try {
                    try {
                        url = new URL(tkidvjsy.ezDzCv6(tkidvjsy.yzolvGg));
                    } catch (MalformedURLException unused) {
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    tkidvjsy.ADIKda(httpURLConnection, (String) w42Var3.pCMOplmOO(), ((UHTL4) w42Var2.pCMOplmOO()).f6rOkeW);
                    return PoseTrack_RG1xsfDXV.wZgCypW(httpURLConnection);
                } catch (IOException e) {
                    return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(e, "Failed to open HTTP stream connection"));
                }
            case 1:
                pvwaZB pvwazb = (pvwaZB) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                UI_uv0 uv0Var = (UI_uv0) obj;
                if (w42Var.AAWjF6fH()) {
                    pvwazb.ezDzCv6(w42Var.pCMOplmOO());
                } else if (w42Var.HFMOOd6dn() != null) {
                    pvwazb.whjgU(w42Var.HFMOOd6dn());
                } else if (atomicBoolean.getAndSet(true)) {
                    ((w42) ((g6) uv0Var.AAWjF6fH).AAWjF6fH).yzolvGg(null);
                }
                return PoseTrack_RG1xsfDXV.wZgCypW(null);
            default:
                Net_oej9VB3 oej9vb3 = (Net_oej9VB3) obj3;
                w42 w42Var4 = (w42) obj2;
                w42 w42Var5 = (w42) obj;
                if (!w42Var4.AAWjF6fH() || w42Var4.pCMOplmOO() == null) {
                    return PoseTrack_RG1xsfDXV.wZgCypW(Boolean.FALSE);
                }
                ilvUW61U ilvuw61u2 = (ilvUW61U) w42Var4.pCMOplmOO();
                return (w42Var5.AAWjF6fH() && (ilvuw61u = (ilvUW61U) w42Var5.pCMOplmOO()) != null && ilvuw61u2.ezDzCv6.equals(ilvuw61u.ezDzCv6)) ? PoseTrack_RG1xsfDXV.wZgCypW(Boolean.FALSE) : oej9vb3.ul9uLJUM.ul9uLJUM(ilvuw61u2).l844Z(oej9vb3.whjgU, new g0gSAS22c(oej9vb3, 0, 0 == true ? 1 : 0));
        }
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        UI_ktUO5n5xH ktuo5n5xh = (UI_ktUO5n5xH) this.AAWjF6fH;
        w42 w42Var = (w42) this.QVd7WzeM;
        DsgP5lr dsgP5lr = (DsgP5lr) this.ETXmI;
        try {
            ilvUW61U ilvuw61u = (ilvUW61U) w42Var.pCMOplmOO();
            if (ilvuw61u != null) {
                ((Executor) ktuo5n5xh.ETXmI).execute(new p9QMDCG(dsgP5lr, ((WorkMgr_UtE8I3HR0) ktuo5n5xh.QVd7WzeM).pCMOplmOO(ilvuw61u), 0));
            }
        } catch (B0iq3dAE unused) {
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // defpackage.hi8xrz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        pcD6QGD1 pcd6qgd1;
        String str;
        long insert;
        b2CIRsOe b2cirsoe;
        int i = this.ADIKda;
        String str2 = "bytes";
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        b2CIRsOe b2cirsoe2 = b2CIRsOe.CACHE_FULL;
        int i6 = 2;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        int i7 = 0;
        pcD6QGD1 pcd6qgd12 = (pcD6QGD1) this.AAWjF6fH;
        switch (i) {
            case 5:
                ArrayList arrayList = (ArrayList) obj3;
                nq7dCf nq7dcf = (nq7dCf) obj2;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    boolean Ads_z = cursor.getInt(7) != 0;
                    wCoRN wcorn = new wCoRN();
                    wcorn.VqSO4Lt = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        Analytics_hLre3N.HFMOOd6dn("Null transportName");
                        return null;
                    }
                    wcorn.AAWjF6fH = string;
                    wcorn.wZgCypW = Long.valueOf(cursor.getLong(i6));
                    wcorn.K9OlLG = Long.valueOf(cursor.getLong(3));
                    if (Ads_z) {
                        String string2 = cursor.getString(4);
                        wcorn.LyrUgTu = new ArnLv(string2 == null ? pcD6QGD1.LyrUgTu : new kXHpHa(string2), cursor.getBlob(5));
                        pcd6qgd1 = pcd6qgd12;
                        str = str2;
                    } else {
                        String string3 = cursor.getString(4);
                        kXHpHa kxhpha = string3 == null ? pcD6QGD1.LyrUgTu : new kXHpHa(string3);
                        Cursor query = pcd6qgd12.f6rOkeW().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int Ads_i8 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList2.add(blob);
                                Ads_i8 += blob.length;
                            }
                            byte[] bArr = new byte[Ads_i8];
                            int UI_i9 = 0;
                            int i10 = 0;
                            while (UI_i9 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(UI_i9);
                                pcD6QGD1 pcd6qgd13 = pcd6qgd12;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
                                i10 += bArr2.length;
                                UI_i9++;
                                pcd6qgd12 = pcd6qgd13;
                                str2 = str3;
                            }
                            pcd6qgd1 = pcd6qgd12;
                            str = str2;
                            query.close();
                            wcorn.LyrUgTu = new ArnLv(kxhpha, bArr);
                        } catch (Throwable th) {
                            query.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        wcorn.ETXmI = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        wcorn.yzolvGg = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        wcorn.QVd7WzeM = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        wcorn.qLct9R1Ik = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        wcorn.rj2oTU = cursor.getBlob(11);
                    }
                    arrayList.add(new Hcyt6H(j, nq7dcf, wcorn.l844Z()));
                    pcd6qgd12 = pcd6qgd1;
                    str2 = str;
                    i6 = 2;
                }
                return null;
            case 6:
                kaS2GEz kas2gez = (kaS2GEz) obj3;
                ArnLv arnLv = kas2gez.ezDzCv6;
                String str4 = kas2gez.f6rOkeW;
                nq7dCf nq7dcf2 = (nq7dCf) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = pcd6qgd12.f6rOkeW().compileStatement("PRAGMA page_size").simpleQueryForLong() * pcd6qgd12.f6rOkeW().compileStatement("PRAGMA page_count").simpleQueryForLong();
                QjdIAv8m qjdIAv8m = pcd6qgd12.ETXmI;
                if (simpleQueryForLong >= qjdIAv8m.f6rOkeW) {
                    pcd6qgd12.UgSSdblux(1L, b2cirsoe2, str4);
                    return -1L;
                }
                Long whjgU = pcD6QGD1.whjgU(sQLiteDatabase, nq7dcf2);
                if (whjgU != null) {
                    insert = whjgU.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", nq7dcf2.f6rOkeW);
                    contentValues.put("priority", Integer.valueOf(qiHTQ.f6rOkeW(nq7dcf2.ezDzCv6)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = nq7dcf2.whjgU;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i11 = qjdIAv8m.l844Z;
                byte[] bArr4 = arnLv.whjgU;
                boolean z2 = bArr4.length <= i11;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str4);
                contentValues2.put("timestamp_ms", Long.valueOf(kas2gez.ul9uLJUM));
                contentValues2.put("uptime_ms", Long.valueOf(kas2gez.l844Z));
                contentValues2.put("payload_encoding", arnLv.f6rOkeW.f6rOkeW);
                contentValues2.put("code", kas2gez.whjgU);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put("payload", z2 ? bArr4 : new byte[0]);
                contentValues2.put("product_id", kas2gez.HFMOOd6dn);
                contentValues2.put("pseudonymous_id", kas2gez.pCMOplmOO);
                contentValues2.put("experiment_ids_clear_blob", kas2gez.ADIKda);
                contentValues2.put("experiment_ids_encrypted_blob", kas2gez.AAWjF6fH);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z2) {
                    int ceil = (int) Math.ceil(bArr4.length / i11);
                    for (int i12 = 1; i12 <= ceil; i12++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr4, (i12 - 1) * i11, Math.min(i12 * i11, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i12));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(kas2gez.UgSSdblux).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put(ES6Iterator.VALUE_PROPERTY, (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            default:
                HashMap hashMap = (HashMap) obj3;
                UI_ktUO5n5xH ktuo5n5xh = (UI_ktUO5n5xH) obj2;
                ArrayList arrayList3 = (ArrayList) ktuo5n5xh.QVd7WzeM;
                Cursor cursor2 = (Cursor) obj;
                pcd6qgd12.getClass();
                while (cursor2.moveToNext()) {
                    String string4 = cursor2.getString(i7);
                    int i13 = cursor2.getInt(1);
                    b2CIRsOe b2cirsoe3 = b2CIRsOe.REASON_UNKNOWN;
                    if (i13 != 0) {
                        if (i13 == 1) {
                            b2cirsoe3 = b2CIRsOe.MESSAGE_TOO_OLD;
                        } else if (i13 == 2) {
                            b2cirsoe = b2cirsoe2;
                            long j2 = cursor2.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new InUyqu(j2, b2cirsoe));
                            i2 = 6;
                            i3 = 5;
                            i4 = 4;
                            i5 = 3;
                            i7 = 0;
                        } else if (i13 == i5) {
                            b2cirsoe3 = b2CIRsOe.PAYLOAD_TOO_BIG;
                        } else if (i13 == i4) {
                            b2cirsoe3 = b2CIRsOe.MAX_RETRIES_REACHED;
                        } else if (i13 == i3) {
                            b2cirsoe3 = b2CIRsOe.INVALID_PAYLOD;
                        } else if (i13 == i2) {
                            b2cirsoe3 = b2CIRsOe.SERVER_ERROR;
                        } else {
                            EffectDef_Vc02bE4.yzolvGg("SQLiteEventStore", "%n Net_is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i13));
                        }
                    }
                    b2cirsoe = b2cirsoe3;
                    long j22 = cursor2.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new InUyqu(j22, b2cirsoe));
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i14 = sGbP7FpVy.ezDzCv6;
                    new ArrayList();
                    arrayList3.add(new sGbP7FpVy((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long QVd7WzeM = pcd6qgd12.AAWjF6fH.QVd7WzeM();
                SQLiteDatabase f6rOkeW = pcd6qgd12.f6rOkeW();
                f6rOkeW.beginTransaction();
                try {
                    Cursor rawQuery = f6rOkeW.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        lP2rfLuF lp2rfluf = new lP2rfLuF(rawQuery.getLong(0), QVd7WzeM);
                        rawQuery.close();
                        f6rOkeW.setTransactionSuccessful();
                        f6rOkeW.endTransaction();
                        ktuo5n5xh.AAWjF6fH = lp2rfluf;
                        ktuo5n5xh.ETXmI = new oEKP0CDTp(new ailclD(pcd6qgd12.f6rOkeW().compileStatement("PRAGMA page_size").simpleQueryForLong() * pcd6qgd12.f6rOkeW().compileStatement("PRAGMA page_count").simpleQueryForLong(), QjdIAv8m.UgSSdblux.f6rOkeW));
                        ktuo5n5xh.yzolvGg = (String) pcd6qgd12.yzolvGg.get();
                        return new TinHsmT((lP2rfLuF) ktuo5n5xh.AAWjF6fH, Collections.unmodifiableList(arrayList3), (oEKP0CDTp) ktuo5n5xh.ETXmI, (String) ktuo5n5xh.yzolvGg);
                    } catch (Throwable th2) {
                        rawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    f6rOkeW.endTransaction();
                    throw th3;
                }
        }
    }

    @Override // defpackage.JMynTU3J
    public Object l844Z() {
        r6cqR2q r6cqr2q = (r6cqR2q) this.AAWjF6fH;
        nq7dCf nq7dcf = (nq7dCf) this.QVd7WzeM;
        kaS2GEz kas2gez = (kaS2GEz) this.ETXmI;
        pcD6QGD1 pcd6qgd1 = r6cqr2q.ul9uLJUM;
        pcd6qgd1.getClass();
        lQsc9bML5 lqsc9bml5 = nq7dcf.ezDzCv6;
        if (Log.isLoggable("TRuntime.".concat("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(lqsc9bml5);
        }
        ((Long) pcd6qgd1.ezDzCv6(new Net_RFYrcIjg(6, pcd6qgd1, kas2gez, nq7dcf))).getClass();
        r6cqr2q.f6rOkeW.wG8XtF(nq7dcf, 1, false);
        return null;
    }
}
