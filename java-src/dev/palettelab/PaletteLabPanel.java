package dev.palettelab;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

public class PaletteLabPanel extends ContextThemeWrapper implements PickerActivity.Callback {
    private final Activity host;
    private View rootView;
    public PaletteLabPanel(Activity host) { super(host, android.R.style.Theme_Material); this.host = host; }
    public Activity host() { return host; }
    private static final int REQ_SAVE = 1, REQ_PHOTO = 2, REQ_IMPORT = 3;
    private static final int BG = 0xFF101114, SURF = 0xFF1B1C20, SURF2 = 0xFF26272D, TXT = 0xFFEDEDED, DIM = 0xFF9A9CA5;
    private static final int MAX_SAVED = 200;
    private static final Charset UTF8 = Charset.forName("UTF-8");

    private final Handler ui = new Handler();
    private SharedPreferences prefs;

    // state (mirrors palette.html)
    private String base = "#e53935";
    private List<PaletteCore.Palette> all = new ArrayList<PaletteCore.Palette>();
    private String mood = "All";
    private int size = 0, shown = 40, sel = 0, pv = 0;
    private List<String> cur = new ArrayList<String>(Arrays.asList("#e53935", "#fb8c00", "#fdd835", "#43a047", "#1e88e5"));
    private List<List<String>> saved = new ArrayList<List<String>>();
    private int accent = 0xFFE53935, onAccent = Color.WHITE;
    private int genSeq = 0;
    private boolean packReady = false, busy = false, setting = false;
    private final Map<String, List<PaletteCore.Palette>> cache = new LinkedHashMap<String, List<PaletteCore.Palette>>() {
        @Override protected boolean removeEldestEntry(Map.Entry<String, List<PaletteCore.Palette>> e) { return size() > 6; }
    };

    // views
    private FrameLayout content;
    private View[] pages = new View[3];
    private TextView[] tabs = new TextView[3];
    private View baseSwatch;
    private EditText hexField;
    private ImageView photo;
    private LinearLayout moodRow, sizeRow;
    private TextView countText, moreBtn;
    private ListView discoverList, savedList;
    private RowAdapter discoverAdapter, savedAdapter;
    private LinearLayout swatchRow;
    private EditText editHex;
    private SeekBar sbL, sbC, sbH;
    private TextView starBtn, pvName;
    private PreviewView preview;
    private int page = 0;
    private byte[] pendingBytes;

    private float dp(float v) { return v * getResources().getDisplayMetrics().density; }
    private int dpi(float v) { return (int) (dp(v) + .5f); }

    public View create() {
        prefs = getSharedPreferences("palettelab", MODE_PRIVATE);
        loadSaved();
        String sb = prefs.getString("base", null);
        if (sb != null && PaletteCore.validHex(sb)) base = sb;
        buildUi();
        applyBaseVisuals();
        showPage(0);
        new Thread(new Runnable() {
            public void run() {
                try {
                    InputStream in = getAssets().open("palettes_pack.txt");
                    ByteArrayOutputStream bo = new ByteArrayOutputStream();
                    byte[] buf = new byte[16384]; int r;
                    while ((r = in.read(buf)) > 0) bo.write(buf, 0, r);
                    in.close();
                    PaletteCore.loadPack(new String(bo.toByteArray(), UTF8));
                } catch (Throwable t) { /* generated palettes still work without the pack */ }
                ui.post(new Runnable() { public void run() { packReady = true; requestGen(true, 0); } });
            }
        }).start();
        return rootView;
    }

    // ================= UI construction =================
    private GradientDrawable rr(int color, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    private TextView pill(String t, boolean on, View.OnClickListener l) {
        TextView v = new TextView(this);
        v.setText(t);
        v.setTextSize(14);
        v.setGravity(Gravity.CENTER);
        v.setPadding(dpi(14), dpi(10), dpi(14), dpi(10));
        v.setMinHeight(dpi(44));
        stylePill(v, on);
        v.setOnClickListener(l);
        return v;
    }

    private void stylePill(TextView v, boolean on) {
        v.setBackground(rr(on ? accent : SURF2, 22));
        v.setTextColor(on ? onAccent : TXT);
    }

    private LinearLayout.LayoutParams lp(int w, int h, float weight, int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h, weight);
        p.setMargins(dpi(l), dpi(t), dpi(r), dpi(b));
        return p;
    }

    private TextView label(String t, int color, float sp) {
        TextView v = new TextView(this);
        v.setText(t); v.setTextColor(color); v.setTextSize(sp);
        return v;
    }

    private void buildUi() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout bar = new LinearLayout(this);
        bar.setBackgroundColor(SURF);
        String[] names = {"Discover", "Editor", "Saved"};
        for (int i = 0; i < 3; i++) {
            final int idx = i;
            TextView t = new TextView(this);
            t.setText(names[i]); t.setGravity(Gravity.CENTER); t.setTextSize(14);
            t.setMinHeight(dpi(52));
            t.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { showPage(idx); } });
            tabs[i] = t;
            bar.addView(t, new LinearLayout.LayoutParams(0, -2, 1));
        }
        root.addView(bar, new LinearLayout.LayoutParams(-1, -2));
        pages[0] = buildDiscover();
        pages[1] = buildEditor();
        pages[2] = buildSaved();
        for (View p : pages) content.addView(p, new FrameLayout.LayoutParams(-1, -1));
        rootView = root;
    }

    private View buildDiscover() {
        LinearLayout h = new LinearLayout(this);
        h.setOrientation(LinearLayout.VERTICAL);
        h.setPadding(dpi(16), dpi(16), dpi(16), dpi(4));
        h.addView(label("Palette Lab", TXT, 26));
        h.addView(label("Pick one color. Get palettes that contain it.", DIM, 14), lp(-2, -2, 0, 0, 2, 0, 12));

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        baseSwatch = new View(this);
        row.addView(baseSwatch, lp(dpi(48), dpi(48), 0, 0, 0, 10, 0));
        hexField = new EditText(this);
        hexField.setSingleLine(true); hexField.setTextColor(TXT); hexField.setTextSize(18);
        hexField.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        hexField.setBackground(rr(SURF2, 10));
        hexField.setPadding(dpi(12), dpi(8), dpi(12), dpi(8));
        hexField.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable e) {
                if (setting) return;
                String v = e.toString().trim();
                if (v.startsWith("#")) v = v.substring(1);
                if (v.length() == 6 || v.length() == 3) {
                    if (v.length() == 3) { StringBuilder sb = new StringBuilder(); for (char ch : v.toCharArray()) sb.append(ch).append(ch); v = sb.toString(); }
                    if (PaletteCore.validHex("#" + v)) setBase("#" + v, false);
                }
            }
        });
        row.addView(hexField, new LinearLayout.LayoutParams(0, dpi(48), 1));
        row.addView(pill("Photo", false, new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("image/*");
                PickerActivity.launch(host, i, REQ_PHOTO, PaletteLabPanel.this);
            }
        }), lp(-2, dpi(48), 0, 8, 0, 0, 0));
        h.addView(row);

        h.addView(label("Quick pick", DIM, 12), lp(-2, -2, 0, 0, 12, 0, 0));
        final SeekBar hue = seek(360), sat = seek(100), val = seek(100);
        SeekBar.OnSeekBarChangeListener ql = new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
            public void onProgressChanged(SeekBar s, int p, boolean user) {
                if (!user) return;
                int c = Color.HSVToColor(new float[]{hue.getProgress(), sat.getProgress() / 100f, val.getProgress() / 100f});
                setBase(String.format("#%06x", c & 0xFFFFFF), true);
            }
        };
        hue.setOnSeekBarChangeListener(ql); sat.setOnSeekBarChangeListener(ql); val.setOnSeekBarChangeListener(ql);
        sat.setProgress(75); val.setProgress(90);
        h.addView(hue); h.addView(sat); h.addView(val);

        photo = new ImageView(this);
        photo.setAdjustViewBounds(true); photo.setMaxHeight(dpi(260)); photo.setVisibility(View.GONE);
        photo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        photo.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_DOWN || e.getAction() == MotionEvent.ACTION_MOVE) samplePhoto(e.getX(), e.getY());
                return true;
            }
        });
        h.addView(photo, lp(-1, -2, 0, 0, 10, 0, 0));

        HorizontalScrollView ms = new HorizontalScrollView(this);
        ms.setHorizontalScrollBarEnabled(false);
        moodRow = new LinearLayout(this);
        ms.addView(moodRow);
        h.addView(ms, lp(-1, -2, 0, 0, 12, 0, 0));
        sizeRow = new LinearLayout(this);
        h.addView(sizeRow, lp(-1, -2, 0, 0, 6, 0, 0));
        countText = label("", DIM, 12);
        h.addView(countText, lp(-2, -2, 0, 0, 10, 0, 6));

        discoverList = new ListView(this);
        discoverList.setDivider(null);
        discoverList.setBackgroundColor(BG);
        discoverList.addHeaderView(h, null, false);
        moreBtn = pill("Show more", false, new View.OnClickListener() { public void onClick(View v) { shown += 60; refreshDiscover(); } });
        FrameLayout foot = new FrameLayout(this);
        foot.setPadding(dpi(16), dpi(8), dpi(16), dpi(16));
        foot.addView(moreBtn);
        discoverList.addFooterView(foot, null, false);
        discoverAdapter = new RowAdapter();
        discoverList.setAdapter(discoverAdapter);
        discoverList.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            public void onItemClick(android.widget.AdapterView<?> p, View v, int pos, long id) {
                int i = pos - discoverList.getHeaderViewsCount();
                if (i >= 0 && i < discoverAdapter.rows.size()) { openInEditor(Arrays.asList(discoverAdapter.rows.get(i).cols)); }
            }
        });
        drawChips();
        return discoverList;
    }

    private SeekBar seek(int max) {
        SeekBar s = new SeekBar(this);
        s.setMax(max);
        return s;
    }

    private View buildEditor() {
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dpi(16), dpi(16), dpi(16), dpi(24));
        sv.addView(c);
        c.addView(label("Editor", TXT, 24));
        swatchRow = new LinearLayout(this);
        c.addView(swatchRow, lp(-1, dpi(84), 0, 0, 10, 0, 8));

        LinearLayout acts = new LinearLayout(this);
        acts.addView(pill("\u25C0", false, new View.OnClickListener() {
            public void onClick(View v) { if (sel > 0) { String t = cur.get(sel - 1); cur.set(sel - 1, cur.get(sel)); cur.set(sel, t); sel--; drawEditor(); } }
        }), lp(dpi(56), -2, 0, 0, 0, 8, 0));
        acts.addView(pill("\u25B6", false, new View.OnClickListener() {
            public void onClick(View v) { if (sel < cur.size() - 1) { String t = cur.get(sel + 1); cur.set(sel + 1, cur.get(sel)); cur.set(sel, t); sel++; drawEditor(); } }
        }), lp(dpi(56), -2, 0, 0, 0, 8, 0));
        starBtn = pill("\u2606 Save", false, new View.OnClickListener() { public void onClick(View v) { toggleSaved(); } });
        acts.addView(starBtn, lp(-2, -2, 0, 8, 0, 0, 0));
        c.addView(acts);

        editHex = new EditText(this);
        editHex.setSingleLine(true); editHex.setTextColor(TXT); editHex.setTextSize(16);
        editHex.setBackground(rr(SURF2, 10)); editHex.setPadding(dpi(12), dpi(8), dpi(12), dpi(8));
        editHex.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        editHex.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int d) {}
            public void onTextChanged(CharSequence s, int a, int b, int d) {}
            public void afterTextChanged(Editable e) {
                if (setting) return;
                String v = e.toString().trim();
                if (PaletteCore.validHex(v)) { cur.set(sel, v.toLowerCase()); drawEditorLight(); }
            }
        });
        c.addView(editHex, lp(-1, dpi(48), 0, 0, 10, 0, 0));
        c.addView(label("Lightness", DIM, 12), lp(-2, -2, 0, 0, 10, 0, 0));
        sbL = seek(1000); c.addView(sbL);
        c.addView(label("Saturation", DIM, 12));
        sbC = seek(1000); c.addView(sbC);
        c.addView(label("Hue", DIM, 12));
        sbH = seek(1000); c.addView(sbH);
        SeekBar.OnSeekBarChangeListener l = new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
            public void onProgressChanged(SeekBar s, int p, boolean user) {
                if (!user) return;
                double L = .05 + .93 * sbL.getProgress() / 1000.0, C = .37 * sbC.getProgress() / 1000.0, H = 360.0 * sbH.getProgress() / 1000.0;
                cur.set(sel, PaletteCore.r2h(PaletteCore.l2r(L, C, H)));
                drawEditorLight();
            }
        };
        sbL.setOnSeekBarChangeListener(l); sbC.setOnSeekBarChangeListener(l); sbH.setOnSeekBarChangeListener(l);

        c.addView(label("Preview", DIM, 12), lp(-2, -2, 0, 0, 16, 0, 4));
        preview = new PreviewView(this);
        c.addView(preview, lp(-1, dpi(190), 0, 0, 0, 0, 0));
        LinearLayout pr = new LinearLayout(this);
        pr.setGravity(Gravity.CENTER_VERTICAL);
        pr.addView(pill("\u25C0", false, new View.OnClickListener() { public void onClick(View v) { pv = (pv + PreviewView.COUNT - 1) % PreviewView.COUNT; drawEditorLight(); } }), lp(dpi(56), -2, 0, 0, 0, 8, 0));
        pvName = label("", DIM, 13); pvName.setGravity(Gravity.CENTER);
        pr.addView(pvName, new LinearLayout.LayoutParams(0, -2, 1));
        pr.addView(pill("\u25B6", false, new View.OnClickListener() { public void onClick(View v) { pv = (pv + 1) % PreviewView.COUNT; drawEditorLight(); } }), lp(dpi(56), -2, 0, 8, 0, 0, 0));
        c.addView(pr, lp(-1, -2, 0, 0, 6, 0, 0));

        c.addView(label("Export", DIM, 12), lp(-2, -2, 0, 0, 16, 0, 4));
        LinearLayout e1 = new LinearLayout(this), e2 = new LinearLayout(this);
        e1.addView(pill("HEX", false, new View.OnClickListener() { public void onClick(View v) { copy(PaletteCore.exportHex(cur)); } }), lp(0, -2, 1, 0, 0, 6, 0));
        e1.addView(pill("CSS", false, new View.OnClickListener() { public void onClick(View v) { copy(PaletteCore.exportCss(cur)); } }), lp(0, -2, 1, 0, 0, 6, 0));
        e1.addView(pill("After Effects", false, new View.OnClickListener() { public void onClick(View v) { copy(PaletteCore.exportAeScript(cur)); } }), lp(0, -2, 1.6f, 0, 0, 0, 0));
        e2.addView(pill("Save .ase", false, new View.OnClickListener() { public void onClick(View v) { saveFile("application/octet-stream", "palette.ase", PaletteCore.exportAse(cur)); } }), lp(0, -2, 1, 0, 0, 6, 0));
        e2.addView(pill("Save PNG", false, new View.OnClickListener() { public void onClick(View v) { saveFile("image/png", "palette.png", pngBytes()); } }), lp(0, -2, 1, 0, 0, 0, 0));
        c.addView(e1, lp(-1, -2, 0, 0, 0, 0, 6));
        c.addView(e2);
        return sv;
    }

    private View buildSaved() {
        LinearLayout h = new LinearLayout(this);
        h.setOrientation(LinearLayout.VERTICAL);
        h.setPadding(dpi(16), dpi(16), dpi(16), dpi(8));
        h.addView(label("Saved", TXT, 24));
        h.addView(label("Tap to open. Long-press to delete. Up to " + MAX_SAVED + ".", DIM, 13), lp(-2, -2, 0, 0, 2, 0, 10));
        LinearLayout r = new LinearLayout(this);
        r.addView(pill("Export JSON", false, new View.OnClickListener() {
            public void onClick(View v) { saveFile("application/json", "saved-palettes.json", savedJson().getBytes(UTF8)); }
        }), lp(0, -2, 1, 0, 0, 6, 0));
        r.addView(pill("Import JSON", false, new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("*/*");
                PickerActivity.launch(host, i, REQ_IMPORT, PaletteLabPanel.this);
            }
        }), lp(0, -2, 1, 0, 0, 6, 0));
        r.addView(pill("About", false, new View.OnClickListener() { public void onClick(View v) { showAbout(); } }), lp(0, -2, 1, 0, 0, 0, 0));
        h.addView(r);
        savedList = new ListView(this);
        savedList.setDivider(null);
        savedList.setBackgroundColor(BG);
        savedList.addHeaderView(h, null, false);
        savedAdapter = new RowAdapter();
        savedList.setAdapter(savedAdapter);
        savedList.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            public void onItemClick(android.widget.AdapterView<?> p, View v, int pos, long id) {
                int i = pos - savedList.getHeaderViewsCount();
                if (i >= 0 && i < saved.size()) openInEditor(saved.get(i));
            }
        });
        savedList.setOnItemLongClickListener(new android.widget.AdapterView.OnItemLongClickListener() {
            public boolean onItemLongClick(android.widget.AdapterView<?> p, View v, int pos, long id) {
                final int i = pos - savedList.getHeaderViewsCount();
                if (i < 0 || i >= saved.size()) return true;
                new AlertDialog.Builder(PaletteLabPanel.this).setMessage("Delete this palette?")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Delete", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(android.content.DialogInterface d, int w) { saved.remove(i); persistSaved(); refreshSaved(); drawEditorLight(); }
                    }).show();
                return true;
            }
        });
        return savedList;
    }

    // ================= pages / state =================
    private void showPage(int i) {
        page = i;
        for (int k = 0; k < 3; k++) {
            pages[k].setVisibility(k == i ? View.VISIBLE : View.GONE);
            tabs[k].setTextColor(k == i ? accent : DIM);
            tabs[k].setTypeface(null, k == i ? Typeface.BOLD : Typeface.NORMAL);
        }
        if (i == 1) drawEditor();
        if (i == 2) refreshSaved();
    }

    /** Returns true if it consumed Back (went from a sub-tab to Discover). */
    public boolean handleBack() { if (page != 0) { showPage(0); return true; } return false; }

    private void openInEditor(List<String> cols) {
        cur = new ArrayList<String>(cols);
        sel = 0;
        showPage(1);
    }

    private void applyBaseVisuals() {
        try { accent = Color.parseColor(base); } catch (Exception e) { accent = 0xFFE53935; }
        onAccent = PaletteCore.inkIsBlack(base) ? Color.BLACK : Color.WHITE;
        if (baseSwatch != null) baseSwatch.setBackground(rr(accent, 12));
        setting = true; hexField.setText(base.toUpperCase()); setting = false;
        for (int k = 0; k < 3; k++) if (tabs[k] != null) tabs[k].setTextColor(k == page ? accent : DIM);
        drawChips();
    }

    /** fromSlider: keep typing/sliding responsive; palette generation is debounced and runs off the UI thread. */
    private void setBase(String h, boolean fromSlider) {
        if (!PaletteCore.validHex(h)) return;
        base = h.toLowerCase();
        prefs.edit().putString("base", base).apply();
        applyBaseVisuals();
        requestGen(true, 120);
    }

    private void requestGen(final boolean resetCurrent, long delayMs) {
        if (!packReady) return;
        final int seq = ++genSeq;
        final String b = base;
        ui.postDelayed(new Runnable() {
            public void run() {
                if (seq != genSeq) return;
                List<PaletteCore.Palette> hit = cache.get(b);
                if (hit != null) { applyGen(hit, resetCurrent); return; }
                busy = true;
                new Thread(new Runnable() {
                    public void run() {
                        final List<PaletteCore.Palette> res = PaletteCore.gen(b);
                        ui.post(new Runnable() {
                            public void run() {
                                cache.put(b, res);
                                busy = false;
                                if (seq == genSeq) applyGen(res, resetCurrent);
                            }
                        });
                    }
                }).start();
            }
        }, delayMs);
    }

    private void applyGen(List<PaletteCore.Palette> res, boolean resetCurrent) {
        all = res;
        shown = 40;
        if (resetCurrent && !res.isEmpty()) { cur = new ArrayList<String>(Arrays.asList(res.get(0).cols)); sel = 0; }
        refreshDiscover();
        if (page == 1) drawEditor();
    }

    private List<PaletteCore.Palette> filtered() {
        List<PaletteCore.Palette> out = new ArrayList<PaletteCore.Palette>();
        for (PaletteCore.Palette p : all) {
            if (size != 0 && p.n != size) continue;
            if (mood.equals("All") || (mood.equals("Easy to read") ? p.readable : p.mood.equals(mood))) out.add(p);
        }
        return out;
    }

    private void refreshDiscover() {
        List<PaletteCore.Palette> f = filtered();
        countText.setText(f.size() + " palettes, closest to your color first (every one includes your exact color)");
        List<Row> rows = new ArrayList<Row>();
        for (int i = 0; i < Math.min(shown, f.size()); i++) rows.add(new Row(f.get(i).name, f.get(i).cols));
        discoverAdapter.rows = rows;
        discoverAdapter.notifyDataSetChanged();
        moreBtn.setVisibility(f.size() > shown ? View.VISIBLE : View.GONE);
    }

    private void drawChips() {
        if (moodRow == null) return;
        moodRow.removeAllViews(); sizeRow.removeAllViews();
        for (final String m : PaletteCore.MOODS) {
            moodRow.addView(pill(m, m.equals(mood), new View.OnClickListener() {
                public void onClick(View v) { mood = m; shown = 40; drawChips(); refreshDiscover(); }
            }), lp(-2, -2, 0, 0, 0, 6, 0));
        }
        int[] sizes = {0, 4, 5, 6};
        for (final int s : sizes) {
            sizeRow.addView(pill(s == 0 ? "Any size" : s + " colors", s == size, new View.OnClickListener() {
                public void onClick(View v) { size = s; shown = 40; drawChips(); refreshDiscover(); }
            }), lp(-2, -2, 0, 0, 0, 6, 0));
        }
    }

    private void drawEditor() {
        if (sel >= cur.size()) sel = cur.size() - 1;
        swatchRow.removeAllViews();
        for (int i = 0; i < cur.size(); i++) {
            final int idx = i;
            TextView t = new TextView(this);
            String hex = cur.get(i);
            t.setText(String.valueOf(i + 1));
            t.setGravity(Gravity.CENTER);
            t.setTextSize(16);
            t.setTextColor(PaletteCore.inkIsBlack(hex) ? Color.BLACK : Color.WHITE);
            GradientDrawable g = rr(Color.parseColor(hex), 10);
            if (i == sel) g.setStroke(dpi(3), TXT);
            t.setBackground(g);
            t.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { sel = idx; drawEditor(); } });
            swatchRow.addView(t, lp(0, -1, 1, 2, 0, 2, 0));
        }
        syncControls();
        drawEditorLight();
    }

    private void syncControls() {
        double[] lch = PaletteCore.r2l(PaletteCore.h2r(cur.get(sel)));
        setting = true;
        sbL.setProgress((int) Math.round(Math.max(0, Math.min(1, (lch[0] - .05) / .93)) * 1000));
        sbC.setProgress((int) Math.round(Math.max(0, Math.min(1, lch[1] / .37)) * 1000));
        sbH.setProgress((int) Math.round(lch[2] / 360.0 * 1000));
        editHex.setText(cur.get(sel).toUpperCase());
        setting = false;
    }

    /** Cheap refresh used while dragging a slider: only the swatch, preview and labels change. */
    private void drawEditorLight() {
        if (swatchRow == null) return;
        if (sel < swatchRow.getChildCount()) {
            TextView t = (TextView) swatchRow.getChildAt(sel);
            GradientDrawable g = rr(Color.parseColor(cur.get(sel)), 10);
            g.setStroke(dpi(3), TXT);
            t.setBackground(g);
            t.setTextColor(PaletteCore.inkIsBlack(cur.get(sel)) ? Color.BLACK : Color.WHITE);
        }
        if (!editHex.hasFocus()) { setting = true; editHex.setText(cur.get(sel).toUpperCase()); setting = false; }
        preview.set(cur, pv);
        pvName.setText(PreviewView.NAMES[pv]);
        starBtn.setText(isSaved() ? "\u2605 Saved" : "\u2606 Save");
    }

    private boolean isSaved() {
        for (List<String> s : saved) if (s.equals(cur)) return true;
        return false;
    }

    private void toggleSaved() {
        for (int i = 0; i < saved.size(); i++) if (saved.get(i).equals(cur)) { saved.remove(i); persistSaved(); drawEditorLight(); return; }
        saved.add(0, new ArrayList<String>(cur));
        while (saved.size() > MAX_SAVED) saved.remove(saved.size() - 1);
        persistSaved();
        drawEditorLight();
    }

    private void refreshSaved() {
        List<Row> rows = new ArrayList<Row>();
        for (List<String> s : saved) rows.add(new Row(s.size() + " colors", s.toArray(new String[0])));
        savedAdapter.rows = rows;
        savedAdapter.notifyDataSetChanged();
    }

    // ================= persistence =================
    private String savedJson() {
        JSONArray a = new JSONArray();
        for (List<String> s : saved) { JSONArray b = new JSONArray(); for (String h : s) b.put(h); a.put(b); }
        return a.toString();
    }

    private void persistSaved() { prefs.edit().putString("saved", savedJson()).apply(); }

    private void loadSaved() {
        saved.clear();
        mergeSaved(prefs.getString("saved", "[]"), false);
    }

    /** Import validates every entry: array of arrays of #rrggbb strings. */
    private boolean mergeSaved(String json, boolean prepend) {
        try {
            JSONArray a = new JSONArray(json);
            List<List<String>> in = new ArrayList<List<String>>();
            for (int i = 0; i < a.length(); i++) {
                JSONArray b = a.optJSONArray(i);
                if (b == null || b.length() == 0) continue;
                List<String> one = new ArrayList<String>();
                boolean ok = true;
                for (int j = 0; j < b.length(); j++) {
                    String h = b.optString(j, "");
                    if (!PaletteCore.validHex(h)) { ok = false; break; }
                    one.add(h.toLowerCase());
                }
                if (ok) in.add(one);
            }
            if (prepend) { in.addAll(saved); saved = in; } else saved.addAll(in);
            while (saved.size() > MAX_SAVED) saved.remove(saved.size() - 1);
            return true;
        } catch (Exception e) { return false; }
    }

    // ================= files / clipboard / photo =================
    private void copy(String text) {
        ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("palette", text));
        Toast.makeText(this, "Copied", Toast.LENGTH_SHORT).show();
    }

    private void saveFile(String mime, String name, byte[] data) {
        pendingBytes = data;
        Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE); i.setType(mime); i.putExtra(Intent.EXTRA_TITLE, name);
        PickerActivity.launch(host, i, REQ_SAVE, PaletteLabPanel.this);
    }

    private byte[] pngBytes() {
        int n = cur.size();
        Bitmap bm = Bitmap.createBitmap(n * 240, 240, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bm);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setTextSize(22); p.setTypeface(Typeface.DEFAULT_BOLD);
        for (int i = 0; i < n; i++) {
            String hex = cur.get(i);
            p.setColor(Color.parseColor(hex));
            c.drawRect(i * 240, 0, i * 240 + 240, 240, p);
            p.setColor(PaletteCore.inkIsBlack(hex) ? Color.BLACK : Color.WHITE);
            c.drawText(hex.toUpperCase(), i * 240 + 16, 222, p);
        }
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.PNG, 100, bo);
        return bo.toByteArray();
    }

    public void onResult(int req, int res, Intent data) {
        if (res != Activity.RESULT_OK || data == null || data.getData() == null) return;
        Uri u = data.getData();
        try {
            if (req == REQ_SAVE && pendingBytes != null) {
                OutputStream o = getContentResolver().openOutputStream(u);
                o.write(pendingBytes); o.close(); pendingBytes = null;
                Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
            } else if (req == REQ_PHOTO) {
                loadPhoto(u);
            } else if (req == REQ_IMPORT) {
                InputStream in = getContentResolver().openInputStream(u);
                ByteArrayOutputStream bo = new ByteArrayOutputStream();
                byte[] buf = new byte[8192]; int r;
                while ((r = in.read(buf)) > 0) bo.write(buf, 0, r);
                in.close();
                boolean ok = mergeSaved(new String(bo.toByteArray(), UTF8), true);
                if (ok) { persistSaved(); refreshSaved(); }
                Toast.makeText(this, ok ? "Imported" : "Not a valid file", Toast.LENGTH_SHORT).show();
            }
        } catch (Throwable t) {
            Toast.makeText(this, "That didn't work: " + t.getClass().getSimpleName(), Toast.LENGTH_LONG).show();
        }
    }

    private Bitmap photoBmp;

    /** Used by the dock: shows a snapshot of the editor so a colour can be tapped out of it. */
    public void useBitmap(Bitmap b) {
        if (b == null) return;
        photoBmp = b;
        photo.setImageBitmap(b);
        photo.setVisibility(View.VISIBLE);
        showPage(0);
        Toast.makeText(this, "Tap the editor snapshot to pick a color", Toast.LENGTH_SHORT).show();
    }

    private void loadPhoto(Uri u) throws Exception {
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inJustDecodeBounds = true;
        InputStream in = getContentResolver().openInputStream(u);
        BitmapFactory.decodeStream(in, null, o); in.close();
        int s = 1;
        while (o.outWidth / s > 1200 || o.outHeight / s > 1200) s *= 2;
        o = new BitmapFactory.Options(); o.inSampleSize = s;
        in = getContentResolver().openInputStream(u);
        photoBmp = BitmapFactory.decodeStream(in, null, o); in.close();
        if (photoBmp == null) throw new Exception("decode");
        photo.setImageBitmap(photoBmp);
        photo.setVisibility(View.VISIBLE);
        Toast.makeText(this, "Tap the photo to pick a color", Toast.LENGTH_SHORT).show();
    }

    /** Averages a 5x5 block, like the web version's tap-to-sample. */
    private void samplePhoto(float x, float y) {
        if (photoBmp == null) return;
        Matrix inv = new Matrix();
        if (!photo.getImageMatrix().invert(inv)) return;
        float[] pt = {x - photo.getPaddingLeft(), y - photo.getPaddingTop()};
        inv.mapPoints(pt);
        int px = Math.round(pt[0]), py = Math.round(pt[1]);
        if (px < 0 || py < 0 || px >= photoBmp.getWidth() || py >= photoBmp.getHeight()) return;
        int x0 = Math.max(0, Math.min(photoBmp.getWidth() - 5, px - 2)), y0 = Math.max(0, Math.min(photoBmp.getHeight() - 5, py - 2));
        int[] px25 = new int[25];
        photoBmp.getPixels(px25, 0, 5, x0, y0, 5, 5);
        int r = 0, g = 0, b = 0;
        for (int c : px25) { r += Color.red(c); g += Color.green(c); b += Color.blue(c); }
        setBase(PaletteCore.r2h(new int[]{Math.round(r / 25f), Math.round(g / 25f), Math.round(b / 25f)}), false);
    }

    private void showAbout() {
        String t = "Palette Lab generates palettes from one color using OKLCH color math.\n\n"
            + "Published palettes included:\n"
            + "\u2022 Wada Sanzo colour combinations, via mattdesl/dictionary-of-colour-combinations (MIT)\n"
            + "\u2022 MetBrewer (CC0)\n"
            + "\u2022 ColorBrewer (Apache-2.0)\n"
            + "\u2022 brand-colors (MIT)\n"
            + "\u2022 Tinted Theming schemes (MIT)\n\n"
            + "Brand colors belong to their owners; no company is affiliated.";
        new AlertDialog.Builder(this).setTitle("About & credits").setMessage(t).setPositiveButton("OK", null).show();
    }

    // ================= list rows =================
    private static class Row {
        final String name; final String[] cols;
        Row(String n, String[] c) { name = n; cols = c; }
    }

    private class RowAdapter extends BaseAdapter {
        List<Row> rows = new ArrayList<Row>();
        public int getCount() { return rows.size(); }
        public Object getItem(int i) { return rows.get(i); }
        public long getItemId(int i) { return i; }
        public View getView(int i, View v, ViewGroup parent) {
            LinearLayout box; StripView sv; TextView tv;
            if (v == null) {
                box = new LinearLayout(PaletteLabPanel.this);
                box.setOrientation(LinearLayout.VERTICAL);
                box.setPadding(dpi(16), dpi(5), dpi(16), dpi(5));
                sv = new StripView(PaletteLabPanel.this);
                box.addView(sv, new LinearLayout.LayoutParams(-1, dpi(54)));
                tv = new TextView(PaletteLabPanel.this);
                tv.setTextColor(DIM); tv.setTextSize(11);
                box.addView(tv, lp(-2, -2, 0, 4, 2, 0, 0));
                box.setTag(new Object[]{sv, tv});
            } else {
                box = (LinearLayout) v;
            }
            Object[] tag = (Object[]) box.getTag();
            sv = (StripView) tag[0]; tv = (TextView) tag[1];
            Row r = rows.get(i);
            sv.setColors(r.cols);
            tv.setText(r.name);
            return box;
        }
    }
}
