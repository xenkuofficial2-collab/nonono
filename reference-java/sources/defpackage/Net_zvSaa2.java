package defpackage;

import android.net.Uri;
import java.Ads_io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class Net_zvSaa2 extends Thread {
    public final /* synthetic */ HashMap ADIKda;

    public Net_zvSaa2(HashMap hashMap) {
        this.ADIKda = hashMap;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Uri.Builder buildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        HashMap hashMap = this.ADIKda;
        for (String str : hashMap.keySet()) {
            buildUpon.appendQueryParameter(str, (String) hashMap.get(str));
        }
        String uri = buildUpon.build().toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri).openConnection();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    new StringBuilder(String.valueOf(uri).length() + 65);
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e) {
            e = e;
            String message = e.getMessage();
            new StringBuilder(String.valueOf(message).length() + String.valueOf(uri).length() + 27);
        } catch (IndexOutOfBoundsException e2) {
            String message2 = e2.getMessage();
            new StringBuilder(String.valueOf(message2).length() + String.valueOf(uri).length() + 32);
        } catch (RuntimeException e3) {
            e = e3;
            String message3 = e.getMessage();
            new StringBuilder(String.valueOf(message3).length() + String.valueOf(uri).length() + 27);
        }
    }
}
