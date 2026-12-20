package dev.palettelab;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/** Invisible helper: runs a system file/photo picker for the docked panel and hands the result back. */
public class PickerActivity extends Activity {
    public interface Callback { void onResult(int req, int res, Intent data); }

    private static Callback pending;
    private int req;

    public static void launch(Activity host, Intent pick, int req, Callback cb) {
        pending = cb;
        Intent i = new Intent(host, PickerActivity.class);
        i.putExtra("pick", pick);
        i.putExtra("req", req);
        host.startActivity(i);
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        req = getIntent().getIntExtra("req", 0);
        if (b == null) {
            try {
                startActivityForResult((Intent) getIntent().getParcelableExtra("pick"), req);
            } catch (Throwable t) { pending = null; finish(); }
        }
    }

    @Override protected void onActivityResult(int r, int res, Intent data) {
        super.onActivityResult(r, res, data);
        Callback c = pending;
        pending = null;
        try { if (c != null) c.onResult(r, res, data); } finally { finish(); }
    }
}
