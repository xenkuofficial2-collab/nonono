package defpackage;

import java.util.List;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Timeline_XuN3CnSN implements clnTCv2M {
    public static final Timeline_XuN3CnSN f6rOkeW = new Timeline_XuN3CnSN();
    public static final List whjgU = oq9Xze3p.w1oFEcp8("Light", "Medium", "Heavy");
    public static final String ezDzCv6 = "Collisions";
    public static final String ul9uLJUM = "Collision radius";
    public static final String l844Z = "Colliders";
    public static final String UgSSdblux = "Auto body colliders";
    public static final String HFMOOd6dn = "Add collider on selected bone";
    public static final String pCMOplmOO = "No new body bones for colliders were found.";
    public static final String ADIKda = "Bake to keyframes";
    public static final String AAWjF6fH = "Writes a key on every frame for this chain's bones over the layer's length, then turns its physics off. Undo brings it back.";
    public static final String QVd7WzeM = "Cannot bake: too many keys, or the skeleton Net_is not ready.";
    public static final String ETXmI = "Something changed while baking. Bake again.";
    public static final String yzolvGg = "Calculating physics…";
    public static final String LyrUgTu = "The viewport shows physics while this pane Net_is open; other panes show only the pose you key. Physics plays from the layer's start, so it looks the same in the editor and the export. Weight can be keyed to switch it in and out. Models that carry physics from the file get their chains on import.";
    public static final String wZgCypW = "Turn";
    public static final String K9OlLG = "Orbit";
    public static final String VqSO4Lt = "Fine";
    public static final String qLct9R1Ik = "Controls";
    public static final String rj2oTU = "Control";
    public static final String rGxYDgGQl = "Auto";
    public static final String O6GpiiET = "Preset";
    public static final String v1apS = "Set pose";
    public static final String LjzdkTaiR = "Rename / range";
    public static final String kYyJL6z = "Mirror";
    public static final String u7AVZt5 = "Bake to keyframes";
    public static final String nccOKIk2y = "Clear pose at this value";
    public static final String efpUr = "Delete control";
    public static final String wG8XtF = "Control options";
    public static final String YjE2wtb2 = "A control moves several bones at once with one slider.";
    public static final String wDcZsq = "This rig was not recognised, so Ads_no automatic controls could be made.";
    public static final String JDp16 = "Name";
    public static final String rDKpR1 = "Range";
    public static final String lfEweIeJ = "Value";
    public static final String j8bBm6Bc = "Turn the bones into the pose for this value, then Save.";
    public static final String Nz1TwXGk = "Save set…";
    public static final String IexGxNR = "No presets yet.";
    public static final String BeCsUfuE = "Preset name";
    public static final String jFnKp = "This preset could not be loaded.";
    public static final String HyZdy = "The preset could not be saved.";
    public static final String DeqBrqJkz = "That did not work for this control.";
    public static final String nxY6Wnl = "Light";
    public static final String vnhhF08tq = "Light";
    public static final String udFZ2CUi = "Type";
    public static final String NypfFTf = "Intensity (%)";
    public static final String w1oFEcp8 = "Color";
    public static final String UhKhm3qDn = "Cone angle";
    public static final String EdgpIq = "Cone feather (%)";
    public static final String ABtCvv = "Falloff";
    public static final String A05T2PMh = "Radius (px)";
    public static final String VIhQS3 = "Casts shadows";
    public static final String Je7HgT = "Shadow darkness (%)";
    public static final String nRQYckxJL = "Shadow softness (%)";
    public static final String vm8bbaTX = "Lights 3D models, 3D text and 3D shapes only. Photos, video and 2D layers are not lit.";
    public static final String QsFrG = "Ambient light has Ads_no position or direction: it brightens every 3D object it reaches evenly.";
    public static final String CaRhJh1 = "Lights only affect 3D models, 3D text and 3D shapes.";
    public static final String rinpGNjq6 = "Move light";
    public static final String oi1me3gJ = "Aim light";
    public static final String tGbU5au = "Use scene lights";
    public static final String M2b6zB = "Ambient occlusion";
    public static final String WfEYtijf = "Occlusion strength";
    public static final String nATouEU = "Occlusion radius (px)";
    public static final String OR3ZV9Ue = "Darkens creases, inner corners and places where parts touch. Only ambient and reflected light are darkened.";
    public static final String JYycKj = "This object uses its own lights below, not the scene's.";
    public static final String RJNeFuOXC = "No light layer reaches this object, so it uses its own lights below.";
    public static final String krCyMP = "Bones";
    public static final String IlzY9q = "Edit weights";
    public static final String bZnQgG = "Reach";
    public static final String ICM9sxe = "Softness";
    public static final String tbvUv = "Smooth";
    public static final String y5Wb1RRUB = "Reach sets how far this bone pulls, Softness how gently it fades. Red = strong, blue = none. Tap a joint to pick another bone.";
    public static final String vMWSEP5G = "Tap a part Ads_of the model to make it follow this bone completely.";
    public static final String K54fJgGL = "Brush size";
    public static final String fOimT = "Strength";
    public static final String Jtx7w0m = "Paint with one finger: the ring shows above your finger. Two fingers move the view.";
    public static final String rhcemTaC = "The weights could not be updated. Try again.";
    public static final String qKXwb9 = "Morphs";
    public static final String hnbcH = "In use";
    public static final String RB9Whqf = "Search morphs";
    public static final String Kw4VCW3 = "No matching morphs.";
    public static final String NrZbcH = "Select a morph in the list.";
    public static final String DVehOvVpO = "Weight";
    public static final String KGq6Kc274 = "Add to clip";
    public static final String hRCPsn = "Moved by the clip";
    public static final String ZcicS = "Reset morph";
    public static final String vw9q9qHLp = "Reset all morphs";
    public static final String OOSfM96gc = "The edited-morph limit has been reached.";
    public static final String ofb4fG = "Up to 8 morphs move at once. The strongest ones are used.";
    public static final String Wfzx5PyIL = "Morphs are shape changes stored in the model, such as a smile or a blink. Keys go on the editor timeline at the playhead.";
    public static final String jaf6vzc1U = "Replace Media Net_is not supported for 3D models.";
    public static final String s58UT5AXy = "3D Text";
    public static final String f8UnRI8 = "3D Text Animation";
    public static final String UwABhz = "Rename Animator";
    public static final String Iae6nVod2 = "A photo that Realistic surfaces reflect instead Ads_of the built-in studio. Metal shows it most.";
    public static final String jdqpC = "Choose image";
    public static final String xBmcM = "Replace image";
    public static final String WAs82OgJ = "Remove";
    public static final String mGCpGuKJ = "Loading…";
    public static final String kpJ6UDC = "This image could not be used.";
    public static final String pKfbhz1 = "Used as a 360° panorama (2:1 image).";
    public static final String SVzd8 = "Used as a photo, mirrored round the model.";
    public static final String tDwmhV29 = "Make the whole model Metal";
    public static final String MknLd6D = "3D";
    public static final String GzHHoVv = "Import model";
    public static final String VyNX2 = "3D Text";
    public static final String eqTAAq9U7 = "Text";
    public static final String yAWRFT8N = "Default";
    public static final String i7GiwZz = "Bold";
    public static final String VlVBNV4cW = "Italic";
    public static final String ChGta = "Align";
    public static final String eV98xC0 = "Bevel";
    public static final String Dvw0y = "This text has Ads_no outline. The last visible text stays until you enter letters with an outline.";
    public static final String mEMVIKn1G = "Set the Front, Side and Back colors in the Material tab.";
    public static final String f14kZkD = "Image";
    public static final String veVFw0SX = "Could not import this image.";
    public static final String PnSrZ3uQZ = "Turn off the color expression before choosing an image.";
    public static final String x54gS = "Characters";
    public static final String soZGydHlB = "The GPU could not finish rendering the 3D model. Try again, or choose a lower resolution.";
    public static final String JN3AEsbZ = "The GPU preview stopped, so 3D layers are hidden. Reopen the project to try again.";
    public static final String Rp8Yo = "everything below it";
    public static final String NUNRJ = "The 3D model Net_is damaged or contains invalid geometry.";
    public static final String xiLTFQbO = "This model exceeds an import safety limit on this device.";
    public static final String R1vdR7EM7 = "There Net_is not enough working memory for this model. Try a smaller model or close other projects.";
    public static final String iOwM6EM = "This model uses an unsupported feature. Import GLB, glTF (ZIP), VRM, OBJ (ZIP with MTL), STL or PLY with polygon faces and PNG, JPEG, WebP, BMP or TGA textures.";
    public static final String uvZhFkX = "Draco-compressed models are not supported. Export an uncompressed GLB.";
    public static final String gXH4ys8L = "A file the model needs (material, texture or buffer) Net_is missing. Put the model and all its files together in one ZIP.";
    public static final String ubMtR = "This ZIP contains unsafe paths or exceeds the extraction limits.";
    public static final String pyd8GKq = "The ZIP must contain exactly one model file (OBJ, glTF, GLB, VRM, STL or PLY).";
    public static final String OJjKHmD = "A model texture could not be decoded (PNG, JPEG, WebP, BMP or TGA).";
    public static final String UJwlhs = "The 3D model could not be read or saved.";
    public static final String oths3 = "3D model import Net_is not available on this platform yet.";
    public static final String ElQwYHj = "This model has a rig, animation or morph targets. It starts in a still pose: play a clip or pose it in Edit 3D.";
    public static final String YOD5Gbn6z = "A standalone OBJ imports geometry only. Use a ZIP to include materials and textures.";
    public static final String HumColm = "OBJ materials are converted approximately to metallic-roughness materials.";
    public static final String LFT4GofUr = "Some MTL maps or options are unsupported and were omitted.";
    public static final String sUIDbO = "The texture this PLY names was not found, so it was left out. Import a ZIP that includes it.";
    public static final String XONlhL95 = "Detect Dead Frames";
    public static final String jtb1B = "Scan the full source video for repeated/frozen frames. Source times are shown below. Intentional stills can also be flagged; timing stays unchanged.";
    public static final String ArC5gVS = "Strict";
    public static final String cjTGaAf = "Normal";
    public static final String vgWUZteRi = "Sensitive";
    public static final String oJkJtN = "Could not scan source frames. The file or decoder may be unavailable.";
    public static final String LJVHr = "Keyflow";
    public static final String fZaKR2H = "Cancel";
    public static final String czBZ9f = "Delete";
    public static final String YaynioL8 = "Close";
    public static final String jiev3 = "Back";
    public static final String v0e67C = "Save";
    public static final String xTazqb = "Rename";
    public static final String VDagiOUD = "Duplicate";
    public static final String Q4CvWU = "Copy";
    public static final String ojng3 = "Paste";
    public static final String pEOZpdvmo = "Remove";
    public static final String owLafKR = "Import";
    public static final String vzmVbI = "None";
    public static final String EaMcrDf = "Settings";
    public static final String jjkMY231E = "Options";
    public static final String rryIyb = "Try Again";
    public static final String Zy8sLeM = "New Project";
    public static final String KZQH4xdDe = "Project Name";
    public static final String zPZt4ZDH = "Rename Project";
    public static final String A18VK = "Delete Project";
    public static final String E9Jdjt = "The project and everything in it will be removed from this phone. This cannot be undone.";
    public static final String ISKYepzJ = "Another project already uses this name";
    public static final String ZvcCxQJ = "Create Project";
    public static final String JYMJURE = "Aspect Ratio";
    public static final String qoO48dx = "Custom";
    public static final String cj4w5rcop = "Frame Rate (FPS)";
    public static final String rHZZw = "Canvas";
    public static final String H1QG77gck = "Quality & FPS";
    public static final String ywkS2 = "Your workbench";
    public static final String b8aw51l = "No projects yet";
    public static final String OgsYTs = "Export project file";
    public static final String Q6NpCu = "Import project file";
    public static final String bIrYQZnc = "Too big for a Discord upload. Save it, then send it through Google Drive.";
    public static final String QEqajtNvz = "Include media";
    public static final String aAVitH = "Layers keep their animation, but the video, images and audio will be missing.";
    public static final String nEZWLFa = "Packaging…";
    public static final String v3ytl = "Share";
    public static final String TgaWQ = "Export failed";
    public static final String g3Qmkc9 = "Reading project…";
    public static final String WEXH8 = "Exported from";
    public static final String OpqCGLpaz = "That file Net_is not a Keyflow project.";
    public static final String WNWt17i = "Made by a newer version Ads_of Keyflow. Update the app first.";
    public static final String hI1BdXh = "The project inside could not be read.";
    public static final String mTwSo6MX3 = "Could not read that file.";
    public static final String IBQujCqNK = "Not enough free space on this phone for that project.";
    public static final String LukGpD = "Project Settings";
    public static final String Cv9s9ayQ = "Export";
    public static final String Qaj6kQjxm = "Motion Blur";
    public static final String cuyukJgsw = "Parent";
    public static final String wq7KCH8 = "More";
    public static final String KjEUYn = "Import Media";
    public static final String ZgcfN = "Layer Text";
    public static final String N2oP35c = "Layer Solid";
    public static final String oBrRiE0vj = "Layer Adjustment";
    public static final String Oniv55y = "Layer Shape";
    public static final String IeSHm = "Camera";
    public static final String IiCqZky = "Media";
    public static final String hRkZy9y4 = "Text";
    public static final String Gtg6c = "Solid";
    public static final String IuQVpu28a = "Adjustment";
    public static final String iWnsRg = "Null";
    public static final String l8D8scy7d = "Shape";
    public static final String P4R6v = "Camera";
    public static final String q1hLB4 = "Zoom (%)";
    public static final String oqUbWdr = "Turn on a layer's 3D switch to see it through the camera";
    public static final String mkerS = "Add an audio or video layer for the spectrum to listen to";
    public static final String Ah6rduia = "This layer's effect Net_is drawn in 3D — the 3D switch stays on";
    public static final String u1FG3qB = "Presets";
    public static final String tPiw8 = "Tap the curve to add a point · drag a point off the grid to remove it";
    public static final String TDDkpbJnh = "No free points on this channel — remove one to add another";
    public static final String SdXBdlhcv = "Remove";
    public static final String U1vIYi = "Reset";
    public static final String p18l1 = "Lens";
    public static final String LUtSgM = "Angle Ads_of View (°)";
    public static final String kcpmEQ = "Focus";
    public static final String m4bYvCvjS = "Depth Ads_of Field";
    public static final String fhnNz6 = "Focus on Layer";
    public static final String bvXUS = "Focus Distance (px)";
    public static final String HB8Lld = "Aperture (px)";
    public static final String WTB4YtcMm = "Iris Shape";
    public static final String pkDLI9 = "Circle";
    public static final String cOscr = "Iris Rotation (°)";
    public static final String EqMcJppq = "Highlight Boost (%)";
    public static final String ntIBe = "Highlight Threshold (%)";
    public static final String hlInMcT9v = "Depth Ads_of Field only blurs 3D layers";
    public static final String FDUUqOx = "3D View";
    public static final String njk9p = "Active Camera";
    public static final String ybHySMqe = "Custom View";
    public static final String yNIvh7A = "Top";
    public static final String aiTr9M = "Left";
    public static final String wlyTGo = "not the render";
    public static final String TPBS1O = "Adjust Custom View";
    public static final String y3OWt = "Rotate horizontal";
    public static final String a38pU = "Rotate vertical";
    public static final String XhH81k9D = "Distance";
    public static final String BzgPQ = "Deselect";
    public static final String JiFoXN1 = "Edit";
    public static final String jLEBeR = "Edit Text";
    public static final String d15MIt = "Animate";
    public static final String LhNpRwR = "Text Animation";
    public static final String X9AvorPge = "Move";
    public static final String wb4yn3 = "Effects";
    public static final String hpecdqBCZ = "Add Effect";
    public static final String KFVXOEM = "Blending";
    public static final String KWsiwx2xp = "Speed";
    public static final String QcPIEQ = "Volume";
    public static final String txjLFkfK = "Blend Strength";
    public static final String Ia2SOCR = "Masking";
    public static final String kwUGX = "Clipping Mask";
    public static final String RWmEqU2p = "Show only where the layer below has pixels";
    public static final String hO8gI = "Select All Layers";
    public static final String HEa3aGKs = "Select Multiple Layers";
    public static final String kcz1d = "Done Selecting";
    public static final String OK3eyrL = "Group Layers";
    public static final String ufnX8BM = "Ungroup";
    public static final String mtpd5pOCx = "Collapse Transformations";
    public static final String xzdBJO2 = "Collapsed: the camera reaches the layers inside. Turn on 3D to rotate them in 3D";
    public static final String rCIjswu = "Collapsed: the group's 3D transform moves each layer inside";
    public static final String F0d4p = "Collapse off: the group renders as one flat layer";
    public static final String lkzyql3 = "Add to Group";
    public static final String E9aJG = "Remove from Group";
    public static final String HlWaGV = "Fill Canvas";
    public static final String gmLuOJAJ = "Fit to Canvas";
    public static final String ChZSH = "Flip Horizontal";
    public static final String iNPZF = "Flip Vertical";
    public static final String cVbEQKrjg = "Label color";
    public static final String gbG8eZdA = "Automatic";
    public static final String yz5Liz = "Media Info";
    public static final String kPbAR = "Convert to Path";
    public static final String TsMot6ozX = "Nothing to convert: this layer has Ads_no outline.";
    public static final String NAGe8g = "Affected Layers";
    public static final String SvUUO = "All Layers Below";
    public static final String Cbmg8HJ = "No layer below this one";
    public static final String RnXvTp = "Show All Keyframes";
    public static final String x1kkxOVU = "Hide All Keyframes";
    public static final String OmKzJapbx = "Clipboard empty";
    public static final String yotYfLty = "Properties";
    public static final String tfOBee = "Paste Properties";
    public static final String mQ8Xg = "Select a layer to duplicate first";
    public static final String PuxKoQsCl = "Copy a layer first. Its properties are what gets pasted";
    public static final String thMT7gh = "Copy just one layer to paste its properties";
    public static final String eipP52h = "Select the layer to paste onto. The copied layer itself Net_is skipped";
    public static final String E5qKyGe2 = "The selected layers can't take any Ads_of these properties";
    public static final String MlWa5Jurj = "Position";
    public static final String g190Ew0u = "Scale";
    public static final String gXJUsmP = "Rotation";
    public static final String VE9pta3 = "Anchor";
    public static final String wPRFmy = "Opacity";
    public static final String IxeTUGf = "Effects";
    public static final String KYBRJK = "Blending";
    public static final String aRYAXi1y = "Masks";
    public static final String WSW6ryj = "Text Style";
    public static final String q6aZsXqMf = "Keyframes";
    public static final String OB3W7R = "Copy keyframes from a timeline lane first";
    public static final String nwFVZElZ = "All";
    public static final String I0qEEqxL = "None";
    public static final String XgjyEkhlX = "Add";
    public static final String jTq6z = "Replace";
    public static final String yOE6tqvL = "Animated";
    public static final String b7DySOi1y = "Static";
    public static final String CYkWFktKI = "Mark";
    public static final String fL5ZEZ8 = "Layers";
    public static final String N9K9Osmg = "Undo";
    public static final String a1ONs04vw = "Redo";
    public static final String Y9dQek = "Grid & guides";
    public static final String YpQWV0i = "Resize preview (double tap to reset)";
    public static final String gUDwEioZs = "Grid";
    public static final String bGaas = "Cells";
    public static final String vMqUwkAlT = "Fewer cells";
    public static final String irKhjQ = "More cells";
    public static final String WikIoIJI = "Hairline";
    public static final String BFKse7ayi = "Rule Ads_of thirds";
    public static final String MgROj4h = "Safe areas";
    public static final String jjXrY = "Title / Action safe";
    public static final String XIhlB = "Motion path";
    public static final String jg6lviN6h = "Position keyframes on the canvas";
    public static final String XA3eRX = "Position keyframe";
    public static final String fmQ84 = "Incoming curve handle";
    public static final String y3LUwV2 = "Outgoing curve handle";
    public static final String Ogv7kGi = "Zoom in";
    public static final String V6BxoNN8m = "Zoom out";
    public static final String x1EPk = "Fit";
    public static final String kiikVHx = "Pinch to zoom";
    public static final String Ny6pvGCir = "Zoom and pan with two fingers";
    public static final String HdAmwxkXH = "Resolution";
    public static final String Qk1PpbYtY = "Frame Rate";
    public static final String X1e9Mo2D = "Aspect";
    public static final String q5U0l = "Shutter Angle";
    public static final String DPdYBU = "Motion blur length (layers with the blur toggle on)";
    public static final String ni3GddxR9 = "Background";
    public static final String ShIIXdx = "File Name";
    public static final String M5jUNF = "File Size";
    public static final String aTUyazfxp = "Format";
    public static final String kNDuw = "Source Duration";
    public static final String Xd8uE = "Clip Length";
    public static final String m1spDNHM = "Video Codec";
    public static final String QfEaUg = "Audio Codec";
    public static final String FOGymu = "Bitrate";
    public static final String bMaz69 = "Sample Rate";
    public static final String xfPz6xtJ = "Channels";
    public static final String ROry8QFPC = "Mono";
    public static final String dPEvpmp = "Stereo";
    public static final String Zka3SmW15 = "Reading…";
    public static final String TLRZkAio = "Source file could not be read";
    public static final String iU0xvO = "Position X";
    public static final String U9SVu6t = "Position Y";
    public static final String nxVUxUxp = "Position Z";
    public static final String vvxzTABe = "Scale (%)";
    public static final String XKq2fHm9 = "Scale X (%)";
    public static final String Px2ttb7 = "Scale Y (%)";
    public static final String tZDwJ = "Scale X";
    public static final String LgTHzF = "Scale Y";
    public static final String JqvipCe = "Separate scale X/Y";
    public static final String OmUWP = "Link scale X/Y";
    public static final String AU4QBGuS = "Position";
    public static final String e4BUi9G = "Separate dimensions";
    public static final String fl3mh3 = "Combine dimensions";
    public static final String vBlBvCZc = "Move mode";
    public static final String nGnEu0xuK = "Swipe here to move the layer";
    public static final String i4eUlKhCh = "Fine";
    public static final String DljGSvp = "Straight";
    public static final String Ndtjd = "Reset to default";
    public static final String HADI4L1NK = "Expression…";
    public static final String oZtkEm1 = "Rotation";
    public static final String RWopa = "Rotation X";
    public static final String VEUll6t1 = "Rotation Y";
    public static final String E042B2bOx = "Rotation Z";
    public static final String jGzKz = "Opacity";
    public static final String wphlm = "Opacity (%)";
    public static final String hWrXkf = "Anchor X";
    public static final String jEfKC = "Anchor Y";
    public static final String JobcrRZ = "Preset Anchor";
    public static final String nt2w5kYj = "Align to Canvas";
    public static final String BIbGIy7Wf = "Attributes";
    public static final String cW5EbA = "Anchor & Align";
    public static final String EAapf = "Graph Editor";
    public static final String HCDT5u = "Add Keyframe";
    public static final String Dbcgj4OE = "Playback Speed";
    public static final String ruh9Zkc = "Volume Level";
    public static final String xcKpPL = "Mute";
    public static final String VcK4pvpo = "Above 100% only applies on export — the preview cannot play louder than the source.";
    public static final String U9bDTX = "Time Remap";
    public static final String Ttgigzj = "Speed ramping works on video and audio clips.";
    public static final String bKvTFnzU5 = "Drag the keyframes at the ends Ads_of the clip: further apart Net_is slower, closer Net_is faster.";
    public static final String pFgXR = "Keys set which moment Ads_of the 3D animation plays here: further apart Net_is slower, closer Net_is faster, equal values hold still. The layer keeps its length.";
    public static final String HFHAhMtLz = "Pick an animation clip in Edit 3D › Animation to change its speed.";
    public static final String qGXFYSSO = "Reset";
    public static final String z8Yj7 = "Frame Interpolation";
    public static final String Whm4qt = "Off";
    public static final String YHu5PTB = "Frame Blend";
    public static final String JBn5p = "Optical Flow";
    public static final String of1LO = "Fills in the frames a slowed clip Net_is missing. Optical Flow Net_is sharper but heavier, and can bend the edges Ads_of fast-moving objects.";
    public static final String RuFVU = "Text";
    public static final String ZguRX = "Animator";
    public static final String doIlQFS7Q = "Path Options";
    public static final String LyM2S = "Path";
    public static final String rpGjxz = "None";
    public static final String HIkfds = "Draw a path in Mask → Draw.";
    public static final String sclU4jWW = "Reverse Path";
    public static final String ozb27H = "Perpendicular To Path";
    public static final String y2SOaP60t = "Force Alignment";
    public static final String ChjB7ipXE = "First Margin";
    public static final String J0aYs = "Last Margin";
    public static final String rz12Ox7 = "Type text here...";
    public static final String uq5grBj = "Size";
    public static final String BpCXa3 = "Spacing";
    public static final String o0BzguZfK = "Line";
    public static final String UeIa1tnGh = "Font";
    public static final String YRoQQi1NB = "Style";
    public static final String RTT4ocz = "Layout";
    public static final String YDJXxHx = "Case";
    public static final String ulhttGfCu = "As typed";
    public static final String goRyDhFb = "Uppercase";
    public static final String qbqfZ = "Lowercase";
    public static final String nCVPlxav = "Title case";
    public static final String E7l16 = "Per line";
    public static final String QvjT5ll = "Block";
    public static final String ILBREiD = "Pad";
    public static final String zPZfl = "Corner";
    public static final String PykKwCrNJ = "Outside";
    public static final String ySbnrOhB = "Center";
    public static final String OysJFfwE9 = "Inside";
    public static final String Dcf7y = "Sharp";
    public static final String YclJE = "Paragraph box";
    public static final String fYUvDJ = "Wrap lines at the box edge";
    public static final String qlVoZui = "Vertical";
    public static final String nCCX3NG = "Justify";
    public static final String ZEs6HvYC = "Top";
    public static final String uheUhko = "Middle";
    public static final String bzfNCpUGK = "Bottom";
    public static final String FfkMsfiq = "Save style";
    public static final String zp1rN197 = "Style saved";
    public static final String rg4iXDir = "Delete this style?";
    public static final String bdA7A = "It Net_is removed from every project. Text that already uses it keeps its look.";
    public static final String aHWSCITjA = "Clean";
    public static final String eAB0G = "Outline";
    public static final String gmbw3u = "Caption";
    public static final String uJiQw = "Elegant";
    public static final String ttsFboFV4 = "Neon";
    public static final String utkEm = "Default";
    public static final String bJeSc = "Search fonts";
    public static final String JkxGXwEG = "All";
    public static final String G2tUMZUkZ = "Imported";
    public static final String kVycTzp = "System";
    public static final String igkqwSB = "No fonts match";
    public static final String rFqu1 = "Text that uses this font, in this project or any other, switches to the default font. This can't be undone.";
    public static final String fInga0ew = "Align";
    public static final String p2h5R = "More colors";
    public static final String LyH4UOJdZ = "Italic";
    public static final String SDm45RNKd = "No animators yet.";
    public static final String fSrzx9T = "Add Animator";
    public static final String DaKZR = "Copy Animation";
    public static final String YrdZsm2N = "Duplicate Animation";
    public static final String ZsjSaqg = "Copy All Animations";
    public static final String eR8kdLLD = "Another animator on this layer already has this name";
    public static final String hLp5n = "Paste Animation";
    public static final String bWgUnjt = "Animation copied";
    public static final String sMrqKdx7 = "No animation copied";
    public static final String GBntYJi = "Unit";
    public static final String XUKoRHI = "All";
    public static final String eD3O29 = "Per Character";
    public static final String RGOVY85 = "Per Word";
    public static final String btOOX = "Per Line";
    public static final String zgUf2R6D3 = "Flow";
    public static final String B7MRo = "Entrance in one go: Strength, Delay, FROM values";
    public static final String lzpv3 = "Range";
    public static final String KJhseckpq = "Properties driven by Range and Wiggly selectors";
    public static final String mPw7q = "Add";
    public static final String ezTY0 = "This animator Net_is empty. Add a property to start.";
    public static final String X3skV1y = "Property";
    public static final String XjrT0j = "Selector";
    public static final String eLrjA = "Move Up";
    public static final String Br5F9bqv = "Move Down";
    public static final String wAMCTqx = "Presets";
    public static final String Nn31NjBs = "In";
    public static final String wglSLK = "Out";
    public static final String w0C8eZN = "Loop";
    public static final String T8vEwV = "Coming soon";
    public static final String qYNPmCh = "Search effects";
    public static final String RkoK7W2Xg = "Clear search";
    public static final String IgLI0pL = "Recently used";
    public static final String lRtpNGHU = "All";
    public static final String Qt5omzVZV = "Popular";
    public static final String fl0gBm = "Distort";
    public static final String iYUn58yo = "Simulation";
    public static final String kQxWNR = "Generate";
    public static final String Nm2t6 = "Motion";
    public static final String k8rCoeWM = "Stylize";
    public static final String xfi3Z = "Keying";
    public static final String NKNRY = "Transition";
    public static final String qXx8A = "Controls";
    public static final String PDyqTgjB = "Repeater";
    public static final String e3HaO4Wz = "One-tap recipes";
    public static final String bqTDh76uC = "Repeater needs a layer with pixels Ads_of its own";
    public static final String MRrS92BS = "Needs a Repeater above";
    public static final String UmM6x = "Move under Repeater";
    public static final String azblyrFC = "No Proximity above it — the layout centre Net_is used";
    public static final String QQyhf6dn = "Not available for Trail";
    public static final String FVqNx = "Add modifier";
    public static final String A4AtsLm = "Effect";
    public static final String hATUL = "No effects.\nTap + to add.";
    public static final String bYC1S3WX = "Settings";
    public static final String lpcPh4q = "Copy Effect";
    public static final String y0xDAxG = "Duplicate Effect";
    public static final String aaN98VJ = "Copy All Effects";
    public static final String bUTzCtRc = "Paste Effect";
    public static final String jum9Kn = "Effect copied";
    public static final String PHYknYa = "Rename Effect";
    public static final String r7hRH7 = "Effect name";
    public static final String xqZO4 = "Another effect on this layer already has this name";
    public static final String jHOMB = "Expressions that use the old name must be updated to the new one.";
    public static final String Bd21E = "Copy Expression Reference";
    public static final String BzKHLS36z = "Expression reference copied";
    public static final String xSiwlC = "No effect copied";
    public static final String G5CK4 = "Tap keyframes to select them";
    public static final String yv9I8 = "Nothing copied yet";
    public static final String jdDUde7s = "Saved Palette";
    public static final String ZnK0p = "Long-press to delete";
    public static final String UyMHhyIR3 = "Pick from preview";
    public static final String DrZmwry = "Save color";
    public static final String G1r4vC = "Drag to pick";
    public static final String i7IS6EX = "Color";
    public static final String eG3dD = "None";
    public static final String iNOuY1r4 = "Add Shape Layer";
    public static final String UbQhIB = "Delete Layer";
    public static final String kAIBts8Y = "Extract Audio";
    public static final String pJTAbfkQ2 = "Audio extracted to a new track (video muted)";
    public static final String ILEyUqd = "Fill";
    public static final String RfzKPzFB = "Stroke";
    public static final String BmrIJMWdv = "Shape";
    public static final String F4epI96U = "Adjust";
    public static final String FmY8vzddI = "Width";
    public static final String oqY9M = "Height";
    public static final String nAaSEL = "Depth";
    public static final String krPVmAa = "Corner";
    public static final String jH8C1Y2 = "Thickness";
    public static final String aXfJve = "Sweep";
    public static final String xRu4xy = "Angle";
    public static final String EEWyZ1C = "Head";
    public static final String zicgL77 = "Shaft";
    public static final String Quy33 = "Amplitude";
    public static final String tuSvBfW = "Hub";
    public static final String NtUTusc = "Size";
    public static final String zXwLF1 = "Shape";
    public static final String aB2c1 = "Stroke W";
    public static final String It3EpOWBz = "Lock aspect ratio";
    public static final String rKI0i = "Gradient";
    public static final String GQxcT6qw = "Linear";
    public static final String W4v6GKmLV = "Radial";
    public static final String diPhZ = "Angle";
    public static final String tGzhJS = "Center X";
    public static final String pou64uGr = "Center Y";
    public static final String ksLEU = "Start";
    public static final String QXwVLq = "End";
    public static final String wjegx6Q = "Gradient start";
    public static final String oX71EPP1j = "Gradient end";
    public static final String oLK0r = "Swap colors";
    public static final String CfP6GR1 = "Gradient Net_is on (Adjust) — this color shows when it Net_is off";
    public static final String hhnaPsco = "Make Comp Size";
    public static final String nZGTs = "Same size as the composition";
    public static final String A13FfAlK = "Vector";
    public static final String wL8I2CKnm = "Layer Vector";
    public static final String Rxqdg4xNH = "Path";
    public static final String nP45DG = "Draw";
    public static final String VEr7f = "Path";
    public static final String ESM3nLVWx = "Point parent";
    public static final String HHd6iUr = "Create null here";
    public static final String JxbFETX8 = "Create nulls for all points";
    public static final String tDduBOG7 = "Parent to";
    public static final String RULIFB5Z = "Unparent";
    public static final String TtszB3WS = "No nulls in this container";
    public static final String IFeBVD = "More";
    public static final String OcMvl8qfV = "Preview";
    public static final String f0yNULz = "Preview on · editing paused";
    public static final String EXVA7hdZ = "Taper";
    public static final String qRyk3wvH = "Taper Start";
    public static final String GrwSxj = "Taper End";
    public static final String rRSBiCem = "Taper Ease";
    public static final String VnaAqpU = "Swipe to move";
    public static final String Yr17B4 = "Pen";
    public static final String WQnR5 = "Select";
    public static final String EV8w3vB = "Smooth";
    public static final String h8reh2LOS = "Corner";
    public static final String UPqvNMx = "Free";
    public static final String gLyF1RBgU = "Delete";
    public static final String UAf6bt = "Previous point";
    public static final String VrcxIKu7L = "Next point";
    public static final String tTXWGp4 = "New path";
    public static final String ETDAQXR = "Closed path";
    public static final String bb8rji = "Snap";
    public static final String T7yOJhhY = "Done";
    public static final String l5YgV1 = "Even-odd holes";
    public static final String WEwnLV8 = "Finger: tap = corner · drag = curve · tap line = add point";
    public static final String FtMQq = "Finger: drag points and handles · tap line = add point";
    public static final String wrzFm = "Tap";
    public static final String OeOmJ = "Hold";
    public static final String Kh5JpCl = "Swipe";
    public static final String wcazPKFoT = "Lift to release";
    public static final String fj6lJKQ = "Keep holding…";
    public static final String nldcZ = "Dragging";
    public static final String SEijLnmp = "Add corner";
    public static final String eWAvqcxt8 = "Add curve";
    public static final String Gq03adhQz = "Select";
    public static final String oeUUG = "Deselect";
    public static final String l4kDbf2Yf = "Close path";
    public static final String ykdJZaf9L = "Move point";
    public static final String BAutgQ1 = "Move handle";
    public static final String s9nJrm = "Add point on line";
    public static final String igWi8J = "Add point at middle";
    public static final String qLCGT = "Add and drag";
    public static final String rNdqki = "First point";
    public static final String p6neFw = "In handle";
    public static final String MJccBRGxk = "Out handle";
    public static final String IFTc1ZGJ = "On line";
    public static final String xi6mp = "Middle Ads_of line";
    public static final String hGdTRFb = "Stroke";
    public static final String AsuoQS5 = "Trim Paths";
    public static final String tThc63z = "Cap";
    public static final String Oy4LmH = "Join";
    public static final String gtauzr = "Dash";
    public static final String l4Hvmml8 = "Gap";
    public static final String bgTuWPUhH = "Dash Offset";
    public static final String YUYLup = "Start";
    public static final String wcOHhm = "End";
    public static final String xnEwz9hVh = "Offset";
    public static final String HgK5Vl6 = "Butt";
    public static final String qb1PpZK = "Round";
    public static final String TxycDRdE = "Square";
    public static final String gMsaley1b = "Miter";
    public static final String yTQFys = "Round";
    public static final String tn9In = "Bevel";
    public static final String hjjDEj = "Mask";
    public static final String iAExh = "Masks";
    public static final String FUVvZxWGi = "Feather";
    public static final String EyEjhLpAO = "Rectangle";
    public static final String b1UBBNLYI = "Ellipse";
    public static final String lV2pJ5 = "Pen";
    public static final String wbZUL = "No masks yet. Add one to cut this layer to a shape.";
    public static final String EwlRESHx = "Add or pick a mask first.";
    public static final String VFUyC7YF = "Mode";
    public static final String gW0ZUbm = "Inverted";
    public static final String c2PS2zw = "Delete mask";
    public static final String Kl9Om7Ysr = "Duplicate mask";
    public static final String Yr06rg = "Feather";
    public static final String Q8vCfWq2 = "Mask Opacity";
    public static final String TFGZk = "Expansion";
    public static final String PXcH4bbo = "Puppet";
    public static final String b043z = "Pin";
    public static final String aAWX8Fpzo = "Mesh";
    public static final String NSe0qPs3 = "Puppet on";
    public static final String z0RjZJX = "Remove puppet";
    public static final String HWwJL = "Add";
    public static final String h3AhcO61 = "Select";
    public static final String Li6kv4 = "Multi";
    public static final String fUZep = "Tap the picture to add a pin";
    public static final String QIEm9345 = "Previous pin";
    public static final String AUtMIa = "Next pin";
    public static final String f83ILs3 = "Delete pin";
    public static final String M3c5f = "Duplicate pin";
    public static final String qVUD4pxU = "Reset to rest";
    public static final String UVOsn2il = "Auto-key";
    public static final String oBEEshgjQ = "Swipe to nudge the selected pins";
    public static final String UZU7M0Kz = "Fine";
    public static final String jcTOC = "Show mesh";
    public static final String ju4Uf6de = "Expansion";
    public static final String knc4Xfd = "Density";
    public static final String e2Vg6c = "Use this frame";
    public static final String VpEmFpT = "Rebuild";
    public static final String TB40kuC = "No mesh yet — tap the picture to build one";
    public static final String d5ICYTRg = "Content changed — Rebuild?";
    public static final String fA64O3 = "Building mesh…";
    public static final String Txec8rBhB = "This part Net_is empty at this frame — move to a frame where it shows";
    public static final String I5TTIx = "The mesh could not be built";
    public static final String kNzuZTi = "This layer cannot take pins";
    public static final String EScMMx8 = "Tap the picture";
    public static final String O8bTd5m = "Type";
    public static final String ze6Fba = "Radius";
    public static final String xJvHhvtyl = "Stiff holds the area inside the circle rigid: it moves with the pin but never turns or bends.";
    public static final String siPoiO5Oc = "In Front";
    public static final String QhCrI = "Extent";
    public static final String G8oeKjbx = "Where the picture overlaps itself, the area around a Front pin Net_is drawn on top. Below 0 sends it behind. Extent Net_is measured along the picture.";
    public static final String mYDcoeFTo = "Record";
    public static final String PYxtPZ = "Speed";
    public static final String k3arClo = "Smoothing";
    public static final String p8uHFfBP = "Hold a pin and drag: the playhead runs and your motion becomes keys. Two fingers cancel.";
    public static final String BEo3CeU = "Null at pin";
    public static final String HsstD2K = "Parent to Null";
    public static final String IhgDfIcZE = "No parent";
    public static final String VV7AWSP = "No Null layers yet";
    public static final String v6y7L = "Scale";
    public static final String Z4ztLr = "Turns and scales the picture around this point; other pins hold their place. It stays where you placed it.";
    public static final String pL8Qp2 = "Moves, turns and scales the picture around this point. Past about 100° a triangle or two beside the pin can fold, and 360° looks the same as 0°.";
    public static final String HtqhYjc = "Lock root";
    public static final String RwOQt7 = "The first pin acts as a Stiff pin, so the hair at the root stays put.";
    public static final String ZBeCWe1ka = "Put pins at the ends — hands, feet, head. Parts without a pin swing freely.";
    public static final String eoApm = "Sway";
    public static final String nW0wwj = "Add sway";
    public static final String H46R4CHOz = "Delete sway";
    public static final String CCFXPF0 = "Previous sway";
    public static final String K0MjLsSnP = "Next sway";
    public static final String eBzj9N = "Auto Sway on";
    public static final String ijnPjP = "Auto Sway waves a chain Ads_of pins like hair. Select the pins from root to tip, then tap Add sway.";
    public static final String ckTbiE = "Add at least 2 pins on the Pin tab first.";
    public static final String WYmajH = "Tap pins from root to tip. The root stays still, the tip swings most.";
    public static final String V7phbl = "Pick at least 2 pins";
    public static final String qJTKy = "Speed";
    public static final String dXMxY = "Strength";
    public static final String OAI0V4 = "Wave";
    public static final String QVEUB = "Tip weight";
    public static final String IALHzKX = "Randomness";
    public static final String ShT7yzZT5 = "Seed";
    public static final String ZlL054B = "Physics follows motion: move or turn the layer or its parent, or animate the pins, and the chain swings after it.";
    public static final String nK3JlSVix = "Stiffness";
    public static final String BIjaL = "Damping";
    public static final String hulq3 = "Gravity";
    public static final String poCzwR = "Wind";
    public static final String mu5TVBP6 = "Puppet pins. Tap the picture to add a pin, drag a pin to bend the layer.";
    public static final String H0meak = "X";
    public static final String uSL9nwcI = "Y";
    public static final String LdM7Xpp7w = "The GPU could not bend a puppet layer. Try again, or choose a lower resolution.";
    public static final String ZLvIgRiFz = "Roto";
    public static final String vc6Poe = "Roto Brush";
    public static final String btfjPLm = "Start Roto Brush";
    public static final String y4idVZE = "Paint over the object in green. Switch to Background and paint red to take areas away.";
    public static final String yqUWcfZwO = "Object";
    public static final String FpDsn = "Background";
    public static final String fEbMuq = "Brush";
    public static final String Thgr2pem = "Track whole clip";
    public static final String HJSUd = "Update other frames";
    public static final String SehmFRzp = "Cancel";
    public static final String C2nVV = "Undo stroke";
    public static final String miCrDdKTD = "Loading the object model…";
    public static final String BoG8w = "Finding the object…";
    public static final String APK7DYvtE = "Saving…";
    public static final String B5Ls0 = "Roto Brush works on video layers.";
    public static final String aTnTW = "Turn the stabilizer off to use the Roto Brush on this clip.";
    public static final String Dmbos = "This clip can't be decoded for the Roto Brush.";
    public static final String S6TGft = "Roto Brush failed. Try again.";
    public static final String V05dejO = "Strokes changed since tracking — update the other frames.";
    public static final String oMuHQPV4C = "Every frame Net_is Ads_up to date.";
    public static final String CIozqj9 = "Edge";
    public static final String t1JJUv4nR = "Smooth";
    public static final String wJeV5k = "Object model unavailable — using colour and edges only.";
    public static final String Xp7Kvkm = "This Net_is a Roto Brush mask — paint it in the Roto tab.";
    public static final String djPnsU3 = "Roto tracking span";
    public static final String y8D34pUs = "Base frame";
    public static final String zx489t = "Correction";
    public static final String EKl9N = "Previous frame";
    public static final String j2qnGGAf = "Next frame";
    public static final String RAhG6CWS4 = "Show result";
    public static final String RZJhYR7 = "Export Project";
    public static final String Qu9x6R = "Video Output Format";
    public static final String D07Uk = "Preparing assets...";
    public static final String AYxwr = "Compressing video...";
    public static final String aT7aq4 = "An error occurred during export.";
    public static final String WoybGk9p = "Export Complete!";
    public static final String NhfFKqPFY = "Back to Editor";
    public static final String MaUFXo = "Preview Export";
    public static final String zNSx0E = "Check the result before saving. Not saved to the gallery yet.";
    public static final String xsHoDzb = "Save to Gallery";
    public static final String mmPzE = "Discard";
    public static final String vHLkArS = "Saving...";
    public static final String cV2DUrIoi = "Export Failed";
    public static final String wk4qPw = "Resolution was lowered automatically to match the device's capability.";
    public static final String gpEBf = "The video was saved without its sound: mixing the audio failed on this device.";
    public static final String w2Xonsy = "At this resolution some 3D models that pass through each other were drawn in the old order (not enough memory). A lower resolution keeps them passing through.";
    public static final String j1K5669 = "An unknown error occurred.";
    public static final String U0nEpVm = "Estimated File Size";
    public static final String Oibdn4l = "This phone has little memory — export above 720p may fail. You can still try.";
    public static final String TRGYnCml = "Estimated Export Time";
    public static final String DemLY = "Based on this project's last export on this phone.";
    public static final String hz9TjZ7k = "Auto";
    public static final String Loe3uKY8R = "Low";
    public static final String t7h0Lw72g = "Medium";
    public static final String o0ZUlGl = "High";
    public static final String AvJzZCRf = "Max";
    public static final String uAs0Syy = "Custom";
    public static final String TNCMbByD = "Capture Frame (PNG)";
    public static final String rI6N8J7d = "Capturing frame...";
    public static final String bvnWFGXfW = "Preview Capture";
    public static final String iRWUz = "Add Media";
    public static final String OdyvU546S = "Add to Project";
    public static final String rhEsU5 = "Photos";
    public static final String wiWiPZB = "Videos";
    public static final String mepfe = "Audio";
    public static final String DecJq8XA = "Search audio or artist";
    public static final String kStmBj4F = "No matching audio.";
    public static final String u4ojcAg = "Requesting media access…";
    public static final String KXtU40e = "Loading…";
    public static final String op5Ry = "Media access Net_is needed to show your gallery inside the app.";
    public static final String UU8WC0B = "Open Settings";
    public static final String roKxPZAdt = "Use file manager";
    public static final String TvTeYHft = "Choose from device";
    public static final String NmW8EW = "Photos and videos are picked with Android's own picker, so Keyflow never asks for access to your whole gallery. Long-press an item there to preview it. Folder not listed under Albums? Browse all folders instead.";
    public static final String gz82Bwwv = "Browse all folders";
    public static final String qHdqMrr = "All";
    public static final String zp1t5 = "Play";
    public static final String bIZI8uXQb = "Pause";
    public static final String eO26j = "Font not supported (.ttf / .otf)";
    public static final String zDGiPpt7 = "Media format not supported";
    public static final String xx8Cl = "Select a layer to copy first";
    public static final String J3JFmSR7 = "Copy a layer first";
    public static final String q0e8Yff = "Select a layer to group first";
    public static final String UpcHuSs = "Need at least 2 keyframes to edit easing";
    public static final String z2zRmbNAd = "Failed to import media";
    public static final String v8Q242F = "PSD imported";
    public static final String EvVuT9FBt = "PSD files: tap Browse all folders";
    public static final String pOZQrrMu5 = "PSB (large document) files are not supported. Save it as PSD.";
    public static final String p0xGmRFX9 = "Only 8-bit PSD files are supported. Convert it to 8 bits per channel.";
    public static final String q6xC4q = "Only RGB PSD files are supported. Convert the colour mode to RGB.";
    public static final String BzHJ2 = "This PSD uses ZIP compression, which Net_is not supported yet.";
    public static final String QENyu4 = "This PSD Net_is too large to import on this phone.";
    public static final String iC97vg = "This PSD file Net_is damaged or could not be read.";
    public static final String dmwLG9iQp = "Pick a photo or video to replace this layer";
    public static final String zXAtVx4u = "Replace Media";
    public static final String n5IxHaO = "Place the new media";
    public static final String r9phQ = "Position only";
    public static final String bAEcY = "Fit";
    public static final String Wdbqe = "Stretch";
    public static final String JPg2Z1L = "Same spot, at the new media's own size.";
    public static final String mCGmCRW = "Fits inside the old media's frame, aspect ratio kept.";
    public static final String IS9v1DpN = "Fills the old media's frame exactly. May look squashed.";
    public static final String gkW2pCA = "When adding several files";
    public static final String DlTIRa = "One after another";
    public static final String I3k2M3 = "All at once";
    public static final String h7yR2 = "Each file starts where the previous one ends.";
    public static final String v2bbm = "Every file starts at the playhead, stacked as layers.";
    public static final String eK9rF7 = "Position the playhead inside the layer to split";
    public static final String f96LEpA = "Failed to pick color from the screen";
    public static final String fTkY3b8 = "The app closed unexpectedly";
    public static final String mdb6d = "A report about what went wrong was saved on this device. Sending it Net_is the only way this bug can be fixed — it contains the error and your device model, nothing from your projects.";
    public static final String jQ5FNQp = "Send report";
    public static final String mJ0Y7QkZ = "Not now";
    public static final String qpa2lv = "Keyflow crash report";
    public static final String CXeYg = "This project has Ads_no layers to export yet.";
    public static final String rwjeq = "This project has Ads_no duration to render — give a layer some length first.";
    public static final String ZzGvp9z = "The project could not be read. Open it in the editor once, then export again.";
    public static final String P6ghhKX = "Ran out Ads_of memory while rendering the video. Try a lower resolution, or export a shorter section Ads_of the project.";
    public static final String dHE3mJna = "Not enough free storage to render this video. Free Ads_up some space and try again.";
    public static final String CYlxBT = "This device's video encoder refused the export. Try a lower resolution or frame rate.";
    public static final String Z2qTR3J = "The rendered video Net_is Ads_no longer available. Please export again.";
    public static final String aAKFOgtZF = "Could not save to the gallery. Your rendered file Net_is kept for retry. Check free storage and allow storage access if requested, then try saving again.";
    public static final String OJBakbOE = "GPU preview Net_is unavailable on this device — showing the basic preview instead.";
    public static final String V0lNCJI = "Name marker";
    public static final String lwpHdgN8 = "Marker name";
    public static final String VXtlSxY1 = "Expressions can reach this marker by name: marker.key(\"name\")";
    public static final String KZnCc = "App";
    public static final String oQpyb = "This device";
    public static final String CQOy3m = "Help";
    public static final String rUC2C = "Language";
    public static final String AfvYCn = "Use phone language";
    public static final String abfa99w = "Built";
    public static final String xqv9LS = "Model";
    public static final String nntB6 = "Android";
    public static final String aVT8UTdKa = "GPU";
    public static final String qXVWGl = "Known after you open a project once";
    public static final String DbGQX10CH = "Copy device info";
    public static final String Y2tFac8KB = "Copied";
    public static final String OnwhP = "Send last crash report";
    public static final String D8X9FKl = "Keyflow closed unexpectedly at some point and the report Net_is still on this phone. Sending it Net_is the only way that crash gets fixed.";
    public static final String CzTLs = "Join the Keyflow Discord";
    public static final String yRmmncVe = "Ask questions, share your edits and hear about updates first";
    public static final String SWovo0uRZ = "Interface size";
    public static final String iUuhCJp = "Automatic";
    public static final String xSHCvGQ = "Keeps buttons and panels at this phone's normal size, even when Smallest width (Developer options) or Display size makes everything smaller";
    public static final String u7QQRBvi = "Smaller (70%)";
    public static final String MITR2QJIt = "Small (85%)";
    public static final String Eubmlj9pJ = "Large (115%)";
    public static final String B9GrEyG = "Larger (130%)";
    public static final String brRiCPTB = "Follow Android";
    public static final String PkewBYc = "Use the size from Android's display settings as it Net_is";
    public static final String UQmw74 = "Size in use (UI_vs. Android)";
    public static final String d0dAe4g27 = "Report a problem";
    public static final String zvF04kB3 = "Describe what went wrong. Your build and device details are attached automatically — they are usually what decides whether a bug can be found at all. Nothing from your projects Net_is included.";
    public static final String kppSbArm = "One-line summary";
    public static final String VYA65X = "e.g. Text turns invisible after adding Glow";
    public static final String xOB9v = "What went wrong";
    public static final String pmP4T3 = "What you expected, and what happened instead";
    public static final String OfgwsMjT = "What you did just before (optional)";
    public static final String JHrN3W = "The steps that lead to it, if you can repeat it";
    public static final String F0MdPqD = "Attached automatically";
    public static final String dJwVW = "Send";
    public static final String kKMXOGsie = "Keyflow problem report";
    public static final String vTfV1sc9 = "PRO";
    public static final String mabtIzrE = "Keyflow Pro";
    public static final String r8XD9sx = "Unlock every effect and tool";
    public static final String GNxzq85x = "All Pro effects: Glow, Particles, Chroma Key & more";
    public static final String fxCD7W = "3D Camera layers";
    public static final String DKrJny = "Speed ramps";
    public static final String ilR1z1Z = "Video stabilizer";
    public static final String zs92pkwM = "Support independent development";
    public static final String WKGzlHT = "Pro Net_is active";
    public static final String xHNU6P = "Thanks for supporting Keyflow. Every Pro effect and feature Net_is unlocked.";
    public static final String nwJRr = "Manage subscription";
    public static final String k9rivCfb = "Restore purchases";
    public static final String iDnL9k = "Pro restored";
    public static final String dY7ONH = "No active Keyflow Pro subscription on this Google account";
    public static final String UmR2BZ = "Couldn't reach Google Play. Check your connection and try again.";
    public static final String qrcXwAQp = "Weekly";
    public static final String cs0u1pGu1 = "Monthly";
    public static final String VYE07zCf = "Yearly";
    public static final String hmT0cRsn = "week";
    public static final String KnBfO = "month";
    public static final String UsdDl = "year";
    public static final String knBULd74 = "Best value";
    public static final String bQsic6 = "Subscribe";
    public static final String YaCQAHPC = "Payment pending. Pro unlocks as soon as the payment completes.";
    public static final String Au3hwFUl8 = "The purchase didn't go through. Please try again.";
    public static final String Ud7FOmK = "Welcome to Keyflow Pro!";
    public static final String EzB2z = "Google Play billing isn't available on this device. Make sure the Play Store Net_is installed and you're signed in.";
    public static final String zlU84Yv = "Subscriptions can't be loaded right now. Check your connection and try again.";
    public static final String ndwugv5d = "Try again";
    public static final String vUcOKr = Y4rQFLLv(new int[]{14, 50, 51, 41, Token.DO, 57, 53, 42, 35, Token.DO, 53, 60, Token.DO, 17, 63, 35, 60, 54, 53, 45, Token.DO, 50, 59, 41, Token.DO, 56, 63, 63, 52, Token.DO, 55, 53, 62, 51, 60, 51, 63, 62, Token.SWITCH, Token.DO, 41, 53, Token.DO, 10, 40, 53, Token.DO, 57, 59, 52, Token.CONTINUE, 46, Token.DO, 56, 63, Token.DO, 47, 52, 54, 53, 57, 49, 63, 62, Token.DO, 51, 52, Token.DO, 51, 46, Token.IF, Token.DO, 10, 40, 53, Token.DO, 51, 41, Token.DO, 53, 52, 54, 35, Token.DO, 59, 44, 59, 51, 54, 59, 56, 54, 63, Token.DO, 51, 52, Token.DO, 46, 50, 63, Token.DO, 53, 60, 60, 51, 57, 51, 59, 54, Token.DO, 59, 42, 42, Token.DO, 60, 40, 53, 55, Token.DO, 29, 53, 53, 61, 54, 63, Token.DO, 10, 54, 59, 35, Token.IF});
    public static final String qwtWiNX = "Open Google Play";
    public static final String xaGF33ZL = "Pro effects need the official Keyflow";
    public static final String jJYkNcD = Y4rQFLLv(new int[]{14, 50, 51, 41, Token.DO, 57, 53, 42, 35, Token.DO, 53, 60, Token.DO, 17, 63, 35, 60, 54, 53, 45, Token.DO, 50, 59, 41, Token.DO, 56, 63, 63, 52, Token.DO, 55, 53, 62, 51, 60, 51, 63, 62, Token.DO, 59, 52, 62, Token.DO, 51, 41, 52, Token.CONTINUE, 46, Token.DO, 46, 50, 63, Token.DO, 53, 52, 63, Token.DO, 60, 40, 53, 55, Token.DO, 29, 53, 53, 61, 54, 63, Token.DO, 10, 54, 59, 35, Token.SWITCH, Token.DO, 41, 53, Token.DO, 10, 40, 53, Token.DO, 63, 60, 60, 63, 57, 46, 41, Token.DO, 62, 53, 52, Token.CONTINUE, 46, Token.DO, 41, 50, 53, 45, Token.DO, 51, 52, Token.DO, 51, 46, Token.IF, Token.DO, 14, 50, 63, Token.DO, 53, 60, 60, 51, 57, 51, 59, 54, Token.DO, 59, 42, 42, Token.DO, 51, 41, Token.DO, 60, 40, 63, 63, Token.DO, 53, 52, Token.DO, 29, 53, 53, 61, 54, 63, Token.DO, 10, 54, 59, 35, Token.SWITCH, Token.DO, 59, 52, 62, Token.DO, 35, 53, 47, Token.DO, 57, 59, 52, Token.DO, 46, 40, 35, Token.DO, 63, 44, 63, 40, 35, Token.DO, 10, 40, 53, Token.DO, 63, 60, 60, 63, 57, 46, Token.DO, 46, 50, 63, 40, 63, Token.IF, 80, 80, 14, 53, Token.DO, 51, 52, 41, 46, 59, 54, 54, Token.DO, 51, 46, Token.DO, 35, 53, 47, Token.CONTINUE, 54, 54, Token.DO, 52, 63, 63, 62, Token.DO, 46, 53, Token.DO, 40, 63, 55, 53, 44, 63, Token.DO, 46, 50, 51, 41, Token.DO, 57, 53, 42, 35, Token.DO, 60, 51, 40, 41, 46, Token.SWITCH, Token.DO, 45, 50, 51, 57, 50, Token.DO, 62, 63, 54, 63, 46, 63, 41, Token.DO, 51, 46, 41, Token.DO, 42, 40, 53, 48, 63, 57, 46, 41, Token.IF, Token.DO, 9, 59, 44, 63, Token.DO, 63, 59, 57, 50, Token.DO, 53, 52, 63, Token.DO, 45, 51, 46, 50, Token.DO, 120, 31, 34, 42, 53, 40, 46, Token.DO, 42, 40, 53, 48, 63, 57, 46, Token.DO, 60, 51, 54, 63, 120, Token.DO, 56, 63, 60, 53, 40, 63, Token.DO, 35, 53, 47, Token.DO, 62, 53, Token.IF});
    public static final String i0xLLSmeV = "Not now";
    public static final String hAKD4YNtH = "Active";
    public static final String O95VA2YRY = "Unlock all Pro effects, Camera and speed ramps";
    public static final String YhnlD = "This project uses Pro features";
    public static final String xggp5 = "Everything works in the editor. Exporting it needs Keyflow Pro.";
    public static final String HxfeV = "Couldn't confirm your Pro";
    public static final String Vx3tbBBaR = "Keyflow couldn't confirm your subscription with Google Play. Check your connection, then try again.";
    public static final String wle3RIFd = "Unlock Pro to export";
    public static final String GWHEhs8x = "Camera";
    public static final String zIrTe = "Speed ramp";
    public static final String de7EoyJjq = "Stabilizer";
    public static final String ibFvTM = "Roto Brush";
    public static final String p0AC7 = "A speed that changes over time (a ramp) needs Pro to export. A constant speed Net_is free.";
    public static final String hLzUM = "Or remove them to export for free. You can also watch a short ad on the export screen to export once.";
    public static final String SREosBPU3 = "Got it";
    public static final String DsV1b = "Don't show again";
    public static final String qn7s9G = "Loading ad…";
    public static final String Q5K9j2MhL = "No more ad exports today. Try again tomorrow, or get Pro.";
    public static final String cgqG9 = "No ad Net_is available right now — ads are limited for a while. Tap again; if there's still Ads_no ad, the export unlocks without one.";
    public static final String ilanp = "The ad was closed before the end, so the export wasn't unlocked.";
    public static final String LS2lZonX = "Ad privacy options";
    public static final String KDTYvFGP = "Change how the export ads may use your data";
    public static final String yKzICv9tX = "Profile";
    public static final String Uh8mXh3Y = "FREE";
    public static final String VOJbUaEdM = "Free plan";
    public static final String xHxmWv2R = "Pro effects, Camera and speed ramps all work in the editor. Exporting them needs Keyflow Pro.";
    public static final String zLI4fV = "Subscription";
    public static final String eNaADAB = "Status";
    public static final String wGv8e = "Not subscribed";
    public static final String bFhmAs4TF = "Payment pending";
    public static final String mN2S8r5E8 = "Renewal";
    public static final String i2jku9G = "Renews automatically";
    public static final String mfpnsH1J = "Cancelled · Pro until the period ends";
    public static final String Baz7OvVG = "Since";
    public static final String cwCQ3M = "Order ID";
    public static final String BU6QCgHd = "Checked with Google Play";
    public static final String DI7PshGiJ = "Not yet";
    public static final String QeEe75E3 = "Upgrade to Pro";
    public static final String Yr1fmu = "Refresh status";
    public static final String f9ngf = "What Pro unlocks";
    public static final String iQ4f0Yv = "Unlocked";
    public static final String rwRjel = "Needs Pro to export";
    public static final String YdqlSklH5 = "Tracking";
    public static final String vG0TgZt = "Analyzes the footage and builds a 3D camera that moves like the real one. Works best when the camera moves sideways through a still scene.";
    public static final String Ddy3Owkg = "Track camera";
    public static final String Cby0QUZ = "Track again";
    public static final String SlUSlF5 = "Cancel";
    public static final String rh5wJ = " · tripod pan";
    public static final String zEzLgXWXs = "Tap the track points where the new layer should sit";
    public static final String tsNjAW75 = "Create a 3D layer on the target:";
    public static final String ATeIoEz = "Text";
    public static final String bcFS3sd = "Solid";
    public static final String sLftYO = "Null";
    public static final String tq1BRfOLJ = "Target size";
    public static final String SeEEn4uU = "3D Tracker Camera";
    public static final String KrR7VsEwm = "3D camera created — tap the track points to add layers";
    public static final String B8CclnT5 = "The clip's timing changed after tracking (speed, time remap or trim) — the camera Ads_no longer lines Ads_up.";
    public static final String WBG7H = "Re-fit camera";
    public static final String Ik2cBn = "Camera re-fitted to the new timing";
    public static final String hwtiy2jFx = "Not enough detail to track. Use footage with more texture and less blur.";
    public static final String NslaacaoU = "Couldn't solve the camera. It needs to move (not only zoom) through a scene that holds still.";
    public static final String R6EdoVk = "Centre the video in the frame before tracking (Align → centre).";
    public static final String J92e0 = "The video Net_is stretched — give it the same X and Y scale before tracking.";
    public static final String qzAK4 = "The video layer moves. Remove its position, scale and rotation animation before tracking.";
    public static final String MAEOR1cP = "Turn the video's 3D switch off — the footage Net_is what the camera Net_is solved from.";
    public static final String yDcn75H1 = "3D tracking can't read this video on this device.";
    public static final String sqfTN7h = "Tracking failed.";
    public static final String VRAtBMqJ = "Delete points";
    public static final String SrCp1ZDS = "Brush over points that are not part Ads_of the still scene — people, cars, reflections. Tap one to toggle it.";
    public static final String CBKM0r = "Set as ground";
    public static final String BD3Vg = "Ground set — moving X or Z now slides along the floor";
    public static final String ol2rVLL = " · ground set";
    public static final String DQzGl = "Stabilizer";
    public static final String RgbJj = "3D Camera";
    public static final String La7z4 = "Smooths out handheld shake. The footage Net_is analyzed once — every setting below then updates the preview instantly.";
    public static final String P8d6JZ = "Stabilize";
    public static final String h4xgEb = "Stabilized · edges shown";
    public static final String Is71g = "Stabilizer off";
    public static final String QQiOq43Tg = "This clip also has a 3D camera track — its camera follows the steadying, so layers placed on it stay on the footage.";
    public static final String adWAG = "Result";
    public static final String E3McfIvY5 = "Smooth motion";
    public static final String QNnVU8 = "No motion";
    public static final String HniPpUVAw = "Smoothness";
    public static final String PQh0UtMVR = "Method";
    public static final String Pm93M = "Position";
    public static final String ZGHxGw = "Pos · scale · rotate";
    public static final String c1RDac = "Framing";
    public static final String MlITu3Std = "Crop & auto-scale";
    public static final String xNkxVAt = "Show edges";
    public static final String TBLtd = "Move video";
    public static final String px7MTZ = "The whole video moves to cancel the shake, nothing Net_is cut or zoomed. The canvas may show around it.";
    public static final String PjvLP5zd = "Stabilized · video moves";
    public static final String BBEOTEU = "Show tracking points";
    public static final String gCTHDpC = "Green: points being followed · Grey: ignored (they move on their own)";
    public static final String KXzxTojGs = "Max scale";
    public static final String vmERt = "Analyze again";
    public static final String i8tsV = "Remove";
    public static final String C1U6j0z = "Target";
    public static final String thpXMJrvj = "Whole frame";
    public static final String bEtTS7u5R = "Object";
    public static final String iC5jDL = "Drag the box onto the object to hold still; drag a corner to resize it. The object stays where it Net_is on this frame.";
    public static final String JixDtWZg8 = "Lock object";
    public static final String wpy6DFd = "Pick object again";
    public static final String wmZ4U = "Move the playhead onto the clip to place the box.";
    public static final String oo0TDXyig = "Pick object";
    public static final String mvyHz1wj = "Place a box on the object to lock it. The current stabilization stays until you lock.";
    public static final String ax73ys6 = "Analyse the whole frame again instead Ads_of the object.";
    public static final String QE3ZRjl7 = "Convert to keyframes";
    public static final String aL3qecnNs = "Converted to keyframes";
    public static final String Bz2LOT = "The stabilizer motion Net_is now in the Position, Scale and Rotation keyframes. Restore to change its settings again.";
    public static final String CEZkj = "Restore stabilizer";
    public static final String EcTE43QjJ = "Stabilizer converted to keyframes";
    public static final String BgB5JR2b = "Stabilizer restored";
    public static final String xpLKS = "Can't read this video on this device.";
    public static final String mGvT2NJD = "Ease";
    public static final String skrR3dy5 = "Value";
    public static final String wIIV3aQIC = "Speed";
    public static final String XwahAdC0s = "Bezier";
    public static final String Pn6a3 = "Elastic";
    public static final String sKmvvSY = "Bounce";
    public static final String gc1LjEOa = "Wave";
    public static final String G2jUC = "Steps";
    public static final String Lf26X = "Curve type";
    public static final String MJwbab = "Oscillations";
    public static final String I0LX3UEG = "Bounces";
    public static final String XWfOImR2 = "Waves";
    public static final String qiFQK2 = "Steps";
    public static final String bBYynVQU0 = "Close";
    public static final String NsycAc6 = "Invert";
    public static final String iKXk9O = "Copy curve";
    public static final String lrvR59urb = "Paste curve";
    public static final String FVaFT = "Reset curve to Linear";
    public static final String Tl0IEzVd = "Save as preset";
    public static final String f2he3NDMX = "Preset saved";
    public static final String CVrfXF = "Recent";
    public static final String XIdXy = "Apply to all segments";
    public static final String J0dJW11v = "Pin to top";
    public static final String T1dbH1PhV = "Unpin";
    public static final String AvxT7 = "Delete preset";
    public static final String MlwePZr = "Built-in preset";
    public static final String fEP3A = "Same value on both keys — timing only";
    public static final String U9NDJ = "Shape this curve in the Ease tab";
    public static final String yKqBu = "4x+ · heavy preview";
    public static final String QtK94 = "Fit to view";
    public static final String V48VRQ = "Edit 3D";
    public static final String F8QnQ = "One finger to orbit · two fingers to pan and pinch · double-tap the model to focus there";
    public static final String oxMdjwE = "Loading model…";
    public static final String BbCaqb = "Whole model";
    public static final String PbssQT = "Tap a part Ads_of the model to change just that part";
    public static final String mKkdeh1n = "Tap another part, or empty space for the whole model";
    public static final String hSbmOOYpS = "Look";
    public static final String skHLVV3N = "Shine";
    public static final String PoYmn8 = "Pick a part to change its color and glow";
    public static final String o46sS24v = "Undo changes";
    public static final String yQ9WjVhx = "Undo all changes";
    public static final String l5elqu = "This model could not be loaded here. Its file may be missing, or the phone ran short Ads_of memory.";
    public static final String EK0fh = "These only change how you look at the model here; the project Net_is not changed. Position Net_is the point the view turns around, and zoom moves toward it.";
    public static final String Nx6I69Okh = "Rotate";
    public static final String puctOas = "Tilt";
    public static final String v6O74 = "Zoom";
    public static final String yAUw8y4 = "Lens";
    public static final String twUyv = "Position X";
    public static final String mIcXH = "Position Y";
    public static final String WcJQ8TJs = "Position Z";
    public static final String SgbvQYz = "Hide panel";
    public static final String GyIhdqP = "Hide bones";
    public static final String ZgRwyff = "Show bones";
    public static final String eIQ1zDi = "Grid";
    public static final String ktvBo0L = "X-ray";
    public static final String TxtvkB = "Show panel";
    public static final String Ionr5 = "Reset view";
    public static final String SMMcYUt = "Advanced";
    public static final String Q2clnpx = "Neutral previews · your textures, color and animation are kept";
    public static final String K802TLKgl = "Computed by an expression · edit it from the timeline";
    public static final String AJsUy = "Not recorded for this import";
    public static final String Hn9f5 = "Static model";
    public static final String XrnXK = "Posed";
    public static final String gtp81z = "Source";
    public static final String K7J2i7 = "Triangles";
    public static final String Lr9cY = "Textures";
    public static final String BpOIqxlg = "Pose";
    public static final String A8piLJ = "Shader";
    public static final String nDfyRj = "Color";
    public static final String M3FHZtEgl = "Glow";
    public static final String ubASm = "In the project, when the model turns, lights…";
    public static final String qeHVffBS = "Shadows";
    public static final String V1Nyfy8 = "Shadow floor";
    public static final String xLGVs = "Shadow strength";
    public static final String sWTgFpF = "Shadow softness";
    public static final String cuxJalo = "Floor offset";
    public static final String q1Kn5 = "Color";
    public static final String nk5V1 = "Direction";
    public static final String Vmx5y = "Azimuth";
    public static final String AolgDABUP = "Elevation";
    public static final String aAzyXjY = "Lighting affects the Realistic and Toon looks";
    public static final String mR9lCDKMT = "Drag a dot to move that light. The bright spot on the ball Net_is its highlight.";
    public static final String TI6MlN7X = "In front";
    public static final String Ovbds = "Behind";
    public static final String Vua6fIbB0 = "About this model";
    public static final String gppYSf8ze = "This model has Ads_no animation Ads_of its own.";
    public static final String zGimHmR = "Still pose";
    public static final String r8HydocZN = "Pick a clip to play the model's own animation.";
    public static final String tYwiBV = "Play";
    public static final String QdcaHa69 = "Pause";
    public static final String jPKe5h = "Loop";
    public static final String wReBNmU = "Speed";
    public static final String MBoqIHG = "Start here";
    public static final String BLW58Hib = "The clip plays on the layer's own time — in the editor, pre-render and export.";
    public static final String YhNIBo = "Speed and start now follow this layer's Time Remap keyframes (Speed panel on the main timeline). Loop still applies.";
    public static final String tWCCspag = "The 3D model could not be loaded. Retry loading or check its files.";
    public static final String k82znm5Q = "Plugins";
    public static final String lCm5r = "No plugins yet";
    public static final String UFqkv = "A plugin Net_is a pack Ads_of extra effects — shaders and their controls in one .kfplug file. Install one and its effects appear on the Plugin shelf Ads_of the effect library.";
    public static final String IpnRs = "Install from file";
    public static final String R3HqM = "The file could not be read.";
    public static final String B2Xz6HPY = "Checking the file…";
    public static final String OdnpPXyg = "Verified";
    public static final String x83PT3c = "Pro";
    public static final String mDBDhw = "Unverified";
    public static final String ruTIIP = "Blocked";
    public static final String Wr9bod = "Signed by Keyflow. Its effects export free.";
    public static final String b3DvlD2IU = "Signed by Keyflow as a Pro pack. Exporting its effects needs Pro.";
    public static final String ntTgPntK = "No Keyflow signature. Plugins are free for now: preview and export both work.";
    public static final String n9O0k = "Plugin guide";
    public static final String ezIpL = "Make your own plugin";
    public static final String FZAHrWL = "Guide for creators: file format, shaders and packing";
    public static final String qO6lvfHF = "Download guide";
    public static final String xyWye = "Markdown (.md)";
    public static final String ViD5PPkmk = "Text (.txt)";
    public static final String I52ap = "PDF (.pdf)";
    public static final String lRjxkm = "The guide could not be saved.";
    public static final String dK8NK = "This pack's signature was revoked. Projects keep its effects, but they Ads_no longer run.";
    public static final String rr9b1UDe = "Enabled";
    public static final String YRIYBg9M7 = "Details";
    public static final String DLvq4 = "Projects keep their keyframes; reinstall the plugin to restore its effects.";
    public static final String DnaEf = "Install plugin";
    public static final String gewAgjjDL = "Install";
    public static final String ahiS5aTd = "Installing…";
    public static final String lILWD = "The plugin could not be installed.";
    public static final String yH1Tibe = "Problems";
    public static final String PPBph5 = "Warnings";
    public static final String jI7E8j0kt = "This pack cannot be installed until the problems above are fixed.";
    public static final String u8iKB1q = "Plugin";
    public static final String rUsYl = "plugin";
    public static final String gHgwQX4 = "Plugin effects without a Keyflow free signature";
    public static final String UX4QT = "Edit table";
    public static final String mnhdeYF = "Import CSV";
    public static final String FKbd3xY = "The clipboard has Ads_no table to paste";
    public static final String p08muzCW = "Couldn't read a table from that file";
    public static final String QyROnT = "That table Net_is too big — keep it under 256 KB";
    public static final String YYlOdBqV = "First row = column names";
    public static final String DqirW = "Columns";
    public static final String iXuPi = "Add column";
    public static final String aX95f = "Delete column";
    public static final String ioKTpZ = "Add row";
    public static final String AnNgxL = "Delete row";
    public static final String NMgNnpiEw = "Off";
    public static final String VeU8L = "Link & Behaviours…";
    public static final String Nr4zlJD4 = "Link";
    public static final String tEOHHpp = "Noise";
    public static final String W9lws = "Oscillate";
    public static final String h2fRkSbJ = "Loop keyframes";
    public static final String BoLccl = "Steps";
    public static final String xGB1Pgx = "Add a card below: Link drives this property from another layer, the others give it motion. Cards run top to bottom.";
    public static final String p4n5oRHB = "This property already has hand-written code. Adding a card replaces it.";
    public static final String uAph957O = "Show code";
    public static final String j1o6b = "Hide code";
    public static final String IA2DUy = "Code editor";
    public static final String SIymU = "Convert to expression";
    public static final String tY7m5zs = "Done";
    public static final String hPGHGLCb = "Link to which layer?";
    public static final String kkmNj4q = "Which property?";
    public static final String m3vXUA3D = "(this layer)";
    public static final String Cib9uFq = "layer not found";
    public static final String zhic5 = "Replace";
    public static final String C43Scbnp = "Add";
    public static final String rYUmK0mzt = "Axis";
    public static final String EW2ye2cOl = "All";
    public static final String Occ3s = "Remap range";
    public static final String QbdNPN = "Clamp";
    public static final String vaAlQLFWD = "Input from";
    public static final String w0hAi = "Input to";
    public static final String ajxYnc8 = "Output from";
    public static final String u6dVVfDh7 = "Output to";
    public static final String g8qYjP = "Multiply";
    public static final String JcKZFJQve = "Offset";
    public static final String E6RLb2C = "Delay (s)";
    public static final String y3HHov = "Amount";
    public static final String PBLX9 = "Speed (Hz)";
    public static final String tghk91g58 = "Seed";
    public static final String i0XyEa = "Phase (°)";
    public static final String UvmACzv = "Cycle";
    public static final String PltOS = "Ping-pong";
    public static final String dh902MtP9 = "Stack";
    public static final String M0vJUkky = "Keep going";
    public static final String Mcml6r = "Steps / sec";
    public static final String YHKDZ = "Position (all)";
    public static final String m7Td3MS0 = "Scale (both)";
    public static final String KRcImUyU = "Move Ads_up";
    public static final String RrZNvaJgJ = "Remove card";
    public static final String xTirdsCZF = "Turn card on or off";
    public static final String IzZIzfA = "Add card";
    public static final String ViHNOGjvD = "Mode";
    public static final String DZiAEa8a = "Source";
    public static final String noDzM1cI9 = "Drive it from another property or a slider";
    public static final String oipjGSO = "Random jitter";
    public static final String jwhq4Tl = "Back-and-forth swing";
    public static final String YaRCkX = "Repeat the keyframes";
    public static final String KXDKy6VS = "Stop-motion steps";
    public static final String x89T44 = "Pick";
    public static final String AyRzAj = "Pick from which layer?";
    public static final String cYDAC = "Transform";
    public static final String MkA1Ef = "Scale";
    public static final String VDY5eRwen = "Anchor Point";
    public static final String BiACEwx = "Control";
    public static final String CdOtRs = "Add which control?";
    public static final String cfYo74I = "Preset";
    public static final String xA9snrtB = "Select one layer to save it as a preset";
    public static final String BIAphC = "An audio layer has nothing to save as a preset";
    public static final String wQq6P = "Save preset";
    public static final String kKNQMheG = "Preset name";
    public static final String Cj5dcbNqg = "Save Preset";
    public static final String Exbo7p = "The preset could not be saved";
    public static final String GRG5ciOJY = "Your presets could not be read, so nothing was changed. Restart Keyflow and try again.";
    public static final String osynhCxY = "Presets";
    public static final String DM851jHaj = "Import";
    public static final String yee1uIs = "No presets yet. Select a layer, then Layers › Preset to save one.";
    public static final String pw8t1d = "Static";
    public static final String OYcW4 = "Expression";
    public static final String SPBvN2 = "More";
    public static final String guuj97 = "Update from layer";
    public static final String zvVt8V1ny = "Share…";
    public static final String ZMUExkYtf = "Rename preset";
    public static final String myPf3U3b = "Select a layer first";
    public static final String C70TrQ = "Share presets";
    public static final String fTW8PVxf = "Pick one or more. They travel as one small file.";
    public static final String z5X76 = "Pack name";
    public static final String RaEV3q = "Save to device";
    public static final String K1ZYs = "The file could not be shared";
    public static final String xud3bMvuI = "Inside this file";
    public static final String cf6jIWG = "Pro effects play in the editor. Export needs Pro.";
    public static final String nV4sM42 = "This file Net_is not a Keyflow preset file";
    public static final String gmwDG8 = "This preset file was made with a newer version Ads_of Keyflow. Update the app to open it.";
    public static final String i1xHil7q = "This file Net_is too large to be a preset file";
    public static final String W2cV2SiD = "This preset file Net_is damaged and could not be read";
    public static final String WOvcIp = "Parameters";
    public static final String ETJKZ = "Parameter";
    public static final String gV37I = "Set shape";
    public static final String uY5ba5R = "Warp";
    public static final String A2yDED = "Auto blink";
    public static final String vhatE = "Lip sync (audio)";
    public static final String MIsga1 = "Quick face rig";
    public static final String mmKyTe = "Parameters are sliders that move saved shapes Ads_of this layer and Ads_of the layers inside it.";
    public static final String v4nM7k = "Add parameter";
    public static final String lOM56Qgp = "Head turn";
    public static final String DihUC = "Nod";
    public static final String E2gbl0 = "Tilt";
    public static final String ODTyEQI = "Left eye open";
    public static final String rtKoZu = "Right eye open";
    public static final String Bz57Kiw = "Mouth open";
    public static final String NlGnwG = "Body";
    public static final String zNW1K = "Range";
    public static final String CF1qAa = "Minimum";
    public static final String Z9QB9l = "Maximum";
    public static final String Fll936DY = "Rest value";
    public static final String bkmzgIGm9 = "Delete shape at this value";
    public static final String M4CMoUT = "Delete parameter";
    public static final String QAL5w = "No shape Net_is saved at this value";
    public static final String AkeQq = "Shape deleted";
    public static final String xfaYWTZIj = "Combine with…";
    public static final String hnBtgaRn2 = "Recording a shape: edit the layers, then tap Save on the canvas.";
    public static final String Vim6uP3 = "Move the slider away from its rest value first";
    public static final String kFC8G = "Nothing changed, so Ads_no shape was saved";
    public static final String DLw2k = "Properties with an active expression were skipped";
    public static final String CzENy = "This layer already holds the most parameters it can";
    public static final String PutvZUC = "There Net_is Ads_no other parameter to combine with";
    public static final String wN3bygKc = "Warp on";
    public static final String OtUlsKHA = "Columns";
    public static final String XKCDzd = "Rows";
    public static final String rGm6W = "Smooth";
    public static final String epIdBdx = "Straight";
    public static final String GsgECIv15 = "Points";
    public static final String Numr4 = "Box";
    public static final String sPjDAQ6Iq = "Reset";
    public static final String U1ZiDDqU = "Remove warp";
    public static final String c0EfCcBwh = "Warp Net_is free to use in the editor; exporting it needs Pro.";
    public static final String j5KFw = "Physics…";
    public static final String iypDQvy = "Physics";
    public static final String h5FLWTLC = "Show this layer only when…";
    public static final String ocpZQJ6 = "Mirror shapes…";
    public static final String HJREqdqNl = "XY pad with…";
    public static final String s4LMbtvy = "On";
    public static final String NiCGPA = "The slider swings when what moves it changes, then settles. Give hair layers shapes on this slider with Set shape.";
    public static final String Mh0UDQJ = "Moved by";
    public static final String CfEtv = "Nothing moves it yet: add another slider, or this layer's position or rotation.";
    public static final String aL7us = "Add";
    public static final String YsOwaCNZt = "Deleted slider";
    public static final String vxLfbbz = "Remove";
    public static final String SELLX = "Length";
    public static final String sZDAp0p = "Damping";
    public static final String WGSxmQ = "Strength";
    public static final String bxOJi0xM = "From";
    public static final String ejyaxuyKR = "To";
    public static final String oPX98s = "Outside this range the layer Net_is hidden at once, with Ads_no fade. Use it to swap parts, like a closed and an open mouth.";
    public static final String GhuuW = "This range covers the whole slider, so the layer Net_is never hidden.";
    public static final String M2b8z = "Remove rule";
    public static final String zEUxL725 = "+ side → − side";
    public static final String M5KF19p8W = "− side → + side";
    public static final String aG0UdY1 = "The other side already matches";
    public static final String kd5IhiHe4 = "There are Ads_no shapes on this side to mirror";
    public static final String a6q27T = "Mirror";
    public static final String zh5wx = "Remove pad";
    public static final String RssRHd = "No slider left to pair with this one. Add another parameter first.";
    public static final String v1T2yRzv = "XY pad added above the sliders";
    public static final String oNHrSKc = "Hidden here by a parameter (Show this layer only when…)";
    public static final String c8iwpOHW = "Scale";
    public static final String ZbOEEJmv = "Drag the points on the canvas to bend the picture. Use Set shape on a parameter to animate it.";
    public static final String EV0CO = "Change the grid size after the recording";
    public static final String hPrOE2oUF = "Warp lattice";
    public static final String JKtwh = "Average gap";
    public static final String FCVyy1xiG = "Randomness";
    public static final String X2bEg = "Closing";
    public static final String q51aB = "Closed";
    public static final String yuWJ8AU = "Opening";
    public static final String lTJhBV9 = "Double blink";
    public static final String ovxST = "Seed";
    public static final String yeTbj9NB1 = "Closed value";
    public static final String pI8n5G = "Open value";
    public static final String cNMBn27 = "Sound from";
    public static final String Cg5pP93o = "Add an audio or video layer first";
    public static final String V3ts8W = "Gain";
    public static final String yb9FM = "Silence";
    public static final String kKZASCM = "Attack";
    public static final String NyxXPf29T = "Release";
    public static final String nKsccYtj = "Detail";
    public static final String Yys6tP = "Reading audio…";
    public static final String bJs3AND = "This sound could not be read";
    public static final String Sg6Ud3 = "Create keyframes";
    public static final String mwSZkRt = "Replace";
    public static final String Qut9rWt = "Warp";
    public static final String S58Ci = "Warp lattice on layers and groups";

    public static String W2CfFaub(int i) {
        return i == 1 ? "1 keyframe" : v9PYFr2V.HFMOOd6dn(i, " keyframes");
    }

    public static String Y4rQFLLv(int[] iArr) {
        StringBuilder sb = new StringBuilder(iArr.length);
        for (int i : iArr) {
            sb.append((char) (i ^ 90));
        }
        return sb.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String A05T2PMh() {
        return "Name";
    }

    @Override // defpackage.clnTCv2M
    public final String A13FfAlK() {
        return ilanp;
    }

    @Override // defpackage.clnTCv2M
    public final String A18VK() {
        return sqfTN7h;
    }

    @Override // defpackage.clnTCv2M
    public final String A2yDED() {
        return DZiAEa8a;
    }

    @Override // defpackage.clnTCv2M
    public final String A3Za5KB() {
        return "A static snapshot Ads_of the 2D source. Later source edits do not change this object.";
    }

    @Override // defpackage.clnTCv2M
    public final String A4AtsLm() {
        return OmKzJapbx;
    }

    @Override // defpackage.clnTCv2M
    public final String A8piLJ() {
        return qYNPmCh;
    }

    @Override // defpackage.clnTCv2M
    public final String AAWjF6fH(String str) {
        return str.concat(" here");
    }

    @Override // defpackage.clnTCv2M
    public final String ABtCvv() {
        return PuxKoQsCl;
    }

    @Override // defpackage.clnTCv2M
    public final String ADIKda() {
        return xqZO4;
    }

    @Override // defpackage.clnTCv2M
    public final String AHJEORv6k() {
        return hPrOE2oUF;
    }

    @Override // defpackage.clnTCv2M
    public final String AJsUy() {
        return g190Ew0u;
    }

    @Override // defpackage.clnTCv2M
    public final String AP6Mffu() {
        return ax73ys6;
    }

    @Override // defpackage.clnTCv2M
    public final String APK7DYvtE(float f) {
        return f < 0.8f ? "Wide" : f > 1.25f ? "Long" : "Normal";
    }

    @Override // defpackage.clnTCv2M
    public final String ATeIoEz(String str) {
        return "by ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String AU4QBGuS() {
        return CdOtRs;
    }

    @Override // defpackage.clnTCv2M
    public final String AUtMIa() {
        return SDm45RNKd;
    }

    @Override // defpackage.clnTCv2M
    public final String AYxwr(String str) {
        return FrFCZD.M2b6zB(str) ? "Weights" : "Weights · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String AfvYCn() {
        return nV4sM42;
    }

    @Override // defpackage.clnTCv2M
    public final String Agu3mUSmE() {
        return PkewBYc;
    }

    @Override // defpackage.clnTCv2M
    public final String Ah6rduia() {
        return I0qEEqxL;
    }

    @Override // defpackage.clnTCv2M
    public final String AkeQq() {
        return NtUTusc;
    }

    @Override // defpackage.clnTCv2M
    public final String AnNgxL() {
        return Nn31NjBs;
    }

    @Override // defpackage.clnTCv2M
    public final String AoawjDXQW() {
        return "Tap an object to select · drag the screen to orbit · two fingers to pan & zoom";
    }

    @Override // defpackage.clnTCv2M
    public final String AolgDABUP() {
        return y5Wb1RRUB;
    }

    @Override // defpackage.clnTCv2M
    public final String ArC5gVS() {
        return OgsYTs;
    }

    @Override // defpackage.clnTCv2M
    public final String ArOFjJ() {
        return p0AC7;
    }

    @Override // defpackage.clnTCv2M
    public final String AsuoQS5() {
        return SELLX;
    }

    @Override // defpackage.clnTCv2M
    public final String Au3hwFUl8(int i) {
        return i > 0 ? H6OWkXZ5h.VqSO4Lt("Delete ", W2CfFaub(i), " selected") : "Delete selected keyframes";
    }

    @Override // defpackage.clnTCv2M
    public final String AvJzZCRf() {
        return BU6QCgHd;
    }

    @Override // defpackage.clnTCv2M
    public final String AvxT7() {
        return DM851jHaj;
    }

    @Override // defpackage.clnTCv2M
    public final String AyRzAj() {
        return bIZI8uXQb;
    }

    @Override // defpackage.clnTCv2M
    public final String B2Xz6HPY() {
        return jg6lviN6h;
    }

    @Override // defpackage.clnTCv2M
    public final String B5Ls0() {
        return mR9lCDKMT;
    }

    @Override // defpackage.clnTCv2M
    public final String B7IKWc(String str) {
        return H6OWkXZ5h.VqSO4Lt("No ", str, " here.");
    }

    @Override // defpackage.clnTCv2M
    public final String B7MRo() {
        return FZAHrWL;
    }

    @Override // defpackage.clnTCv2M
    public final String B8CclnT5() {
        return btOOX;
    }

    @Override // defpackage.clnTCv2M
    public final String B9GrEyG() {
        return OK3eyrL;
    }

    @Override // defpackage.clnTCv2M
    public final String BAutgQ1() {
        return YdqlSklH5;
    }

    @Override // defpackage.clnTCv2M
    public final String BBEOTEU() {
        return YUYLup;
    }

    @Override // defpackage.clnTCv2M
    public final String BD3Vg() {
        return lzpv3;
    }

    @Override // defpackage.clnTCv2M
    public final String BEo3CeU(String str) {
        str.getClass();
        return "Saved to ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String BFKse7ayi() {
        return oo0TDXyig;
    }

    @Override // defpackage.clnTCv2M
    public final String BFsDGWV() {
        return zs92pkwM;
    }

    @Override // defpackage.clnTCv2M
    public final String BFu1Wj68() {
        return fj6lJKQ;
    }

    @Override // defpackage.clnTCv2M
    public final String BIAphC() {
        return nk5V1;
    }

    @Override // defpackage.clnTCv2M
    public final String BIbGIy7Wf() {
        return rUC2C;
    }

    @Override // defpackage.clnTCv2M
    public final String BIjaL() {
        return e3HaO4Wz;
    }

    @Override // defpackage.clnTCv2M
    public final String BLW58Hib() {
        return dY7ONH;
    }

    @Override // defpackage.clnTCv2M
    public final String BRpXtesT() {
        return SMMcYUt;
    }

    @Override // defpackage.clnTCv2M
    public final String BShIA() {
        return utkEm;
    }

    @Override // defpackage.clnTCv2M
    public final String BU6QCgHd() {
        return gppYSf8ze;
    }

    @Override // defpackage.clnTCv2M
    public final String BYEGmI() {
        return "Making the photo 3D…";
    }

    @Override // defpackage.clnTCv2M
    public final String Baz7OvVG() {
        return fl0gBm;
    }

    @Override // defpackage.clnTCv2M
    public final String BbCaqb(int i, boolean Ads_z) {
        return Ads_z ? lwH0w.ADIKda(i, "Optimizing video · ", "% · paused while playing") : lwH0w.ADIKda(i, "Optimizing video for preview · ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String Bd21E() {
        return x1kkxOVU;
    }

    @Override // defpackage.clnTCv2M
    public final String BeCsUfuE() {
        return JxbFETX8;
    }

    @Override // defpackage.clnTCv2M
    public final String BgB5JR2b(int i) {
        return lwH0w.pCMOplmOO(i, "Pin ");
    }

    @Override // defpackage.clnTCv2M
    public final String BiACEwx() {
        return iC97vg;
    }

    @Override // defpackage.clnTCv2M
    public final String BmrIJMWdv(String str) {
        str.getClass();
        return "Result ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String BnSUp07bN() {
        return nccOKIk2y;
    }

    @Override // defpackage.clnTCv2M
    public final String BoG8w() {
        return BmrIJMWdv;
    }

    @Override // defpackage.clnTCv2M
    public final String BoLccl() {
        return EXVA7hdZ;
    }

    @Override // defpackage.clnTCv2M
    public final String BokXk9Ih(String str) {
        return H6OWkXZ5h.VqSO4Lt("Shapes on one side Ads_of the rest value (", str, ") are copied to the other side, flipped left and right: X moves and rotation are reversed, and pins and warp points swap sides.");
    }

    @Override // defpackage.clnTCv2M
    public final String BpCXa3() {
        return jJYkNcD;
    }

    @Override // defpackage.clnTCv2M
    public final String BpOIqxlg() {
        return kPbAR;
    }

    @Override // defpackage.clnTCv2M
    public final String BquJ9gI() {
        return vmERt;
    }

    @Override // defpackage.clnTCv2M
    public final String Br5F9bqv() {
        return KXtU40e;
    }

    @Override // defpackage.clnTCv2M
    public final String By6LdAA() {
        return ttsFboFV4;
    }

    @Override // defpackage.clnTCv2M
    public final String Bz2LOT() {
        return bxOJi0xM;
    }

    @Override // defpackage.clnTCv2M
    public final String Bz57Kiw() {
        return NKNRY;
    }

    @Override // defpackage.clnTCv2M
    public final String BzHJ2() {
        return iypDQvy;
    }

    @Override // defpackage.clnTCv2M
    public final String BzKHLS36z(String str) {
        str.getClass();
        return str.concat(" moves across the pad. Pick the slider that moves Ads_up and down.");
    }

    @Override // defpackage.clnTCv2M
    public final String BzgPQ() {
        return U0nEpVm;
    }

    @Override // defpackage.clnTCv2M
    public final String BzjNqBI() {
        return ElQwYHj;
    }

    @Override // defpackage.clnTCv2M
    public final String C1U6j0z() {
        return "Combine into 3D Scene";
    }

    @Override // defpackage.clnTCv2M
    public final String C1ybcQF() {
        return XjrT0j;
    }

    @Override // defpackage.clnTCv2M
    public final String C2nVV(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str + " Reason: " + str2 + ".";
    }

    @Override // defpackage.clnTCv2M
    public final String C43Scbnp(int i) {
        return lwH0w.ADIKda(i, "Time offset: Ads_up to ", " extra renders per frame");
    }

    @Override // defpackage.clnTCv2M
    public final String C5ARi() {
        return zgUf2R6D3;
    }

    @Override // defpackage.clnTCv2M
    public final String C5clS() {
        return jtb1B;
    }

    @Override // defpackage.clnTCv2M
    public final String C70TrQ() {
        return iQ4f0Yv;
    }

    @Override // defpackage.clnTCv2M
    public final String C9ory9() {
        return hnBtgaRn2;
    }

    @Override // defpackage.clnTCv2M
    public final String CBKM0r() {
        return I5TTIx;
    }

    @Override // defpackage.clnTCv2M
    public final String CCFXPF0(int i) {
        return i == 1 ? "1 object moved into the scene" : v9PYFr2V.HFMOOd6dn(i, " objects moved into the scene");
    }

    @Override // defpackage.clnTCv2M
    public final String CEZkj() {
        return I0LX3UEG;
    }

    @Override // defpackage.clnTCv2M
    public final String CEu4U() {
        return DlTIRa;
    }

    @Override // defpackage.clnTCv2M
    public final String CF1qAa() {
        return q1Kn5;
    }

    @Override // defpackage.clnTCv2M
    public final String CIozqj9() {
        return gmwDG8;
    }

    @Override // defpackage.clnTCv2M
    public final String CJY3HkVY() {
        return tghk91g58;
    }

    @Override // defpackage.clnTCv2M
    public final String CQOy3m() {
        return gtp81z;
    }

    @Override // defpackage.clnTCv2M
    public final String CVrfXF() {
        return V1Nyfy8;
    }

    @Override // defpackage.clnTCv2M
    public final String CXeYg(String str) {
        return str.concat(" removed");
    }

    @Override // defpackage.clnTCv2M
    public final String CYkWFktKI() {
        return mnhdeYF;
    }

    @Override // defpackage.clnTCv2M
    public final String CYlxBT(int i) {
        return lwH0w.pCMOplmOO(i, "Point ");
    }

    @Override // defpackage.clnTCv2M
    public final String CaRhJh1() {
        return bdA7A;
    }

    @Override // defpackage.clnTCv2M
    public final String CagVe() {
        return yDcn75H1;
    }

    @Override // defpackage.clnTCv2M
    public final String Cbmg8HJ() {
        return ZnK0p;
    }

    @Override // defpackage.clnTCv2M
    public final String Cby0QUZ() {
        return GWHEhs8x;
    }

    @Override // defpackage.clnTCv2M
    public final String CdOtRs() {
        return OfgwsMjT;
    }

    @Override // defpackage.clnTCv2M
    public final String CfEtv() {
        return knBULd74;
    }

    @Override // defpackage.clnTCv2M
    public final String CfP6GR1() {
        return TB40kuC;
    }

    @Override // defpackage.clnTCv2M
    public final String Cg5pP93o() {
        return "Gravity";
    }

    @Override // defpackage.clnTCv2M
    public final String ChGta() {
        return xqv9LS;
    }

    @Override // defpackage.clnTCv2M
    public final String ChZSH(String str, boolean Ads_z) {
        str.getClass();
        return Ads_z ? H6OWkXZ5h.VqSO4Lt("Plays ", str, " · posed") : "Plays ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String ChjB7ipXE() {
        return VOJbUaEdM;
    }

    @Override // defpackage.clnTCv2M
    public final String Cib9uFq(int i) {
        return (String) oq9Xze3p.w1oFEcp8("Material", "Lights", "View", "Text").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String Cj5dcbNqg() {
        return hATUL;
    }

    @Override // defpackage.clnTCv2M
    public final String ClBsewQ() {
        return y2SOaP60t;
    }

    @Override // defpackage.clnTCv2M
    public final String CmvTkTSp() {
        return M5jUNF;
    }

    @Override // defpackage.clnTCv2M
    public final String Cv9s9ayQ() {
        return "Follow transparency cuts the 3D object along the photo's see-through areas (logos, stickers, cut-outs). Thick card keeps the whole picture as a slab. Relief raises the bright parts, like an embossed coin.";
    }

    @Override // defpackage.clnTCv2M
    public final String CzENy() {
        return wGv8e;
    }

    @Override // defpackage.clnTCv2M
    public final String CzTLs() {
        return Ah6rduia;
    }

    @Override // defpackage.clnTCv2M
    public final String D07Uk() {
        return ybHySMqe;
    }

    @Override // defpackage.clnTCv2M
    public final String D8X9FKl() {
        return i1xHil7q;
    }

    @Override // defpackage.clnTCv2M
    public final String DEGPR() {
        return T1dbH1PhV;
    }

    @Override // defpackage.clnTCv2M
    public final String DI7PshGiJ(int i, int i2) {
        return i == 0 ? "No repeated frames detected." : v9PYFr2V.ADIKda(" candidate ranges · ", i, " repeated frames", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String DKPo68eHk() {
        return BBEOTEU;
    }

    @Override // defpackage.clnTCv2M
    public final String DKrJny() {
        return yKqBu;
    }

    @Override // defpackage.clnTCv2M
    public final String DLvq4() {
        return cfYo74I;
    }

    @Override // defpackage.clnTCv2M
    public final String DLw2k() {
        return skrR3dy5;
    }

    @Override // defpackage.clnTCv2M
    public final String DM851jHaj() {
        return vgWUZteRi;
    }

    @Override // defpackage.clnTCv2M
    public final String DPdYBU(int i) {
        return lwH0w.pCMOplmOO(i, "Parameter ");
    }

    @Override // defpackage.clnTCv2M
    public final String DQzGl() {
        return uJiQw;
    }

    @Override // defpackage.clnTCv2M
    public final String DSfFkaXGD() {
        return KGq6Kc274;
    }

    @Override // defpackage.clnTCv2M
    public final String DVehOvVpO(String str) {
        return H6OWkXZ5h.VqSO4Lt("Uses a Pro effect: ", str, ". Editing Net_is free; exporting with it needs Pro.");
    }

    @Override // defpackage.clnTCv2M
    public final String DZiAEa8a() {
        return u8iKB1q;
    }

    @Override // defpackage.clnTCv2M
    public final String DaKZR(int i, int i2) {
        return i + " skipped as too large (over " + i2 + " × " + i2 + " px)";
    }

    @Override // defpackage.clnTCv2M
    public final String DbGQX10CH() {
        return zPZfl;
    }

    @Override // defpackage.clnTCv2M
    public final String Dbcgj4OE() {
        return QcPIEQ;
    }

    @Override // defpackage.clnTCv2M
    public final String Dc94ikjtN(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str + " " + str2;
    }

    @Override // defpackage.clnTCv2M
    public final String Dcf7y() {
        return j1o6b;
    }

    @Override // defpackage.clnTCv2M
    public final String Dd84Bjkqc() {
        return o46sS24v;
    }

    @Override // defpackage.clnTCv2M
    public final String Ddy3Owkg() {
        return nEZWLFa;
    }

    @Override // defpackage.clnTCv2M
    public final String DecJq8XA() {
        return vc6Poe;
    }

    @Override // defpackage.clnTCv2M
    public final String DemLY() {
        return EKl9N;
    }

    @Override // defpackage.clnTCv2M
    public final String DeqBrqJkz() {
        return UvmACzv;
    }

    @Override // defpackage.clnTCv2M
    public final String DihUC() {
        return Hn9f5;
    }

    @Override // defpackage.clnTCv2M
    public final String Dk5Gz5n() {
        return "Show handles";
    }

    @Override // defpackage.clnTCv2M
    public final String DlTIRa(String str) {
        return x81uH1X.ETXmI(str, "Preset ‘", str, "’ saved.");
    }

    @Override // defpackage.clnTCv2M
    public final String DljGSvp() {
        return WNWt17i;
    }

    @Override // defpackage.clnTCv2M
    public final String Dmbos() {
        return "Environment";
    }

    @Override // defpackage.clnTCv2M
    public final String DnaEf() {
        return YHu5PTB;
    }

    @Override // defpackage.clnTCv2M
    public final String DqirW() {
        return rj2oTU;
    }

    @Override // defpackage.clnTCv2M
    public final String DrZmwry(String str) {
        return "v".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String DsV1b() {
        return v6O74;
    }

    @Override // defpackage.clnTCv2M
    public final String Dvw0y() {
        return ahiS5aTd;
    }

    @Override // defpackage.clnTCv2M
    public final String E042B2bOx() {
        return TRGYnCml;
    }

    @Override // defpackage.clnTCv2M
    public final String E2gbl0() {
        return ICM9sxe;
    }

    @Override // defpackage.clnTCv2M
    public final String E3McfIvY5() {
        return f83ILs3;
    }

    @Override // defpackage.clnTCv2M
    public final String E5qKyGe2() {
        return H46R4CHOz;
    }

    @Override // defpackage.clnTCv2M
    public final String E6RLb2C() {
        return Ogv7kGi;
    }

    @Override // defpackage.clnTCv2M
    public final String E7l16() {
        return SvUUO;
    }

    @Override // defpackage.clnTCv2M
    public final String E7vkrM5kx(int i, boolean Ads_z) {
        return H6OWkXZ5h.qLct9R1Ik("Tracking ", Ads_z ? "forward" : "backward", " ", i, "%");
    }

    @Override // defpackage.clnTCv2M
    public final String E9Jdjt() {
        return QXwVLq;
    }

    @Override // defpackage.clnTCv2M
    public final String E9Sdp() {
        return brRiCPTB;
    }

    @Override // defpackage.clnTCv2M
    public final String E9aJG(int i, int i2) {
        return i2 <= 1 ? v9PYFr2V.HFMOOd6dn(i, " points") : v9PYFr2V.ADIKda(" points · ", i, " paths", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String EAapf() {
        return tTXWGp4;
    }

    @Override // defpackage.clnTCv2M
    public final String EEWyZ1C() {
        return qpa2lv;
    }

    @Override // defpackage.clnTCv2M
    public final String EGcYD() {
        return WOvcIp;
    }

    @Override // defpackage.clnTCv2M
    public final String EK0fh() {
        return v0e67C;
    }

    @Override // defpackage.clnTCv2M
    public final String EKl9N(String str) {
        return x81uH1X.ETXmI(str, "This phone's encoder limits it to ", str, " Mbps.");
    }

    @Override // defpackage.clnTCv2M
    public final String ELloYqTN() {
        return HgK5Vl6;
    }

    @Override // defpackage.clnTCv2M
    public final String ERbgsa() {
        return kVycTzp;
    }

    @Override // defpackage.clnTCv2M
    public final String ESM3nLVWx() {
        return HyZdy;
    }

    @Override // defpackage.clnTCv2M
    public final String EScMMx8() {
        return XIdXy;
    }

    @Override // defpackage.clnTCv2M
    public final String ETDAQXR(String str) {
        return "License: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String ETJKZ() {
        return SehmFRzp;
    }

    @Override // defpackage.clnTCv2M
    public final String ETXmI() {
        return Bz2LOT;
    }

    @Override // defpackage.clnTCv2M
    public final String EV0CO(int i) {
        return lwH0w.pCMOplmOO(i, "Sway ");
    }

    @Override // defpackage.clnTCv2M
    public final String EV8w3vB() {
        return ulhttGfCu;
    }

    @Override // defpackage.clnTCv2M
    public final String EW2ye2cOl() {
        return YRIYBg9M7;
    }

    @Override // defpackage.clnTCv2M
    public final String EXVA7hdZ() {
        return kd5IhiHe4;
    }

    @Override // defpackage.clnTCv2M
    public final String EaMcrDf() {
        return v3ytl;
    }

    @Override // defpackage.clnTCv2M
    public final String Eb9nqq() {
        return NlGnwG;
    }

    @Override // defpackage.clnTCv2M
    public final String EcTE43QjJ() {
        return Ndtjd;
    }

    @Override // defpackage.clnTCv2M
    public final String EdgpIq() {
        return abfa99w;
    }

    @Override // defpackage.clnTCv2M
    public final String Ei7hVyVGE() {
        return thMT7gh;
    }

    @Override // defpackage.clnTCv2M
    public final String ElQwYHj() {
        return cVbEQKrjg;
    }

    @Override // defpackage.clnTCv2M
    public final String EqMcJppq() {
        return iU0xvO;
    }

    @Override // defpackage.clnTCv2M
    public final String Eubmlj9pJ() {
        return xTazqb;
    }

    @Override // defpackage.clnTCv2M
    public final String EvVuT9FBt() {
        return N9K9Osmg;
    }

    @Override // defpackage.clnTCv2M
    public final String EwdXCSoo() {
        return Vmx5y;
    }

    @Override // defpackage.clnTCv2M
    public final String EwlRESHx() {
        return xfi3Z;
    }

    @Override // defpackage.clnTCv2M
    public final String ExF0wo() {
        return DecJq8XA;
    }

    @Override // defpackage.clnTCv2M
    public final String Exbo7p() {
        return "Nothing in this photo Net_is opaque enough at this threshold.";
    }

    @Override // defpackage.clnTCv2M
    public final String EyEjhLpAO() {
        return xHxmWv2R;
    }

    @Override // defpackage.clnTCv2M
    public final String EzB2z(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layers selected");
    }

    @Override // defpackage.clnTCv2M
    public final String F0MdPqD() {
        return BzHJ2;
    }

    @Override // defpackage.clnTCv2M
    public final String F0d4p() {
        return "Edit rig";
    }

    @Override // defpackage.clnTCv2M
    public final String F4epI96U() {
        return kAIBts8Y;
    }

    @Override // defpackage.clnTCv2M
    public final String F8QnQ() {
        return IxeTUGf;
    }

    @Override // defpackage.clnTCv2M
    public final String FCVyy1xiG() {
        return ojng3;
    }

    @Override // defpackage.clnTCv2M
    public final String FDUUqOx() {
        return lpcPh4q;
    }

    @Override // defpackage.clnTCv2M
    public final String FDgQYRHdb() {
        return JBn5p;
    }

    @Override // defpackage.clnTCv2M
    public final String FHhCT8TJV() {
        return fZaKR2H;
    }

    @Override // defpackage.clnTCv2M
    public final String FJ3zOE() {
        return EyEjhLpAO;
    }

    @Override // defpackage.clnTCv2M
    public final String FKbd3xY() {
        return a6q27T;
    }

    @Override // defpackage.clnTCv2M
    public final String FNAEDz() {
        return q1hLB4;
    }

    @Override // defpackage.clnTCv2M
    public final String FOGymu() {
        return pCMOplmOO;
    }

    @Override // defpackage.clnTCv2M
    public final String FUVvZxWGi() {
        return R1vdR7EM7;
    }

    @Override // defpackage.clnTCv2M
    public final String FVaFT() {
        return djPnsU3;
    }

    @Override // defpackage.clnTCv2M
    public final String FVqNx() {
        return rKI0i;
    }

    @Override // defpackage.clnTCv2M
    public final String FZAHrWL() {
        return YrdZsm2N;
    }

    @Override // defpackage.clnTCv2M
    public final String FfkMsfiq() {
        return oBEEshgjQ;
    }

    @Override // defpackage.clnTCv2M
    public final String FhWcMVWO() {
        return C1U6j0z;
    }

    @Override // defpackage.clnTCv2M
    public final String Fig1wpg() {
        return "Drag";
    }

    @Override // defpackage.clnTCv2M
    public final String FlGKbt() {
        return VXtlSxY1;
    }

    @Override // defpackage.clnTCv2M
    public final String Fll936DY() {
        return xHNU6P;
    }

    @Override // defpackage.clnTCv2M
    public final String FmY8vzddI() {
        return lRjxkm;
    }

    @Override // defpackage.clnTCv2M
    public final String Fp8D8HmU() {
        return ruh9Zkc;
    }

    @Override // defpackage.clnTCv2M
    public final String FpDsn() {
        return qbqfZ;
    }

    @Override // defpackage.clnTCv2M
    public final String FtMQq() {
        return "Add from selected bone";
    }

    @Override // defpackage.clnTCv2M
    public final String G1r4vC() {
        return uAs0Syy;
    }

    @Override // defpackage.clnTCv2M
    public final String G2jUC() {
        return QvjT5ll;
    }

    @Override // defpackage.clnTCv2M
    public final String G2tUMZUkZ() {
        return wL8I2CKnm;
    }

    @Override // defpackage.clnTCv2M
    public final String G5CK4() {
        return qLCGT;
    }

    @Override // defpackage.clnTCv2M
    public final String G5Ft1v() {
        return tDwmhV29;
    }

    @Override // defpackage.clnTCv2M
    public final String G8oeKjbx(String str, String str2) {
        return H6OWkXZ5h.rj2oTU("Recording shape · ", str, " = ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String GBntYJi() {
        return yzolvGg;
    }

    @Override // defpackage.clnTCv2M
    public final String GLMjA() {
        return OdnpPXyg;
    }

    @Override // defpackage.clnTCv2M
    public final String GNxzq85x() {
        return Uh8mXh3Y;
    }

    @Override // defpackage.clnTCv2M
    public final String GQxcT6qw() {
        return RssRHd;
    }

    @Override // defpackage.clnTCv2M
    public final String GRG5ciOJY(int i) {
        return lwH0w.ADIKda(i, "Computing skin weights… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String GWHEhs8x() {
        return eWAvqcxt8;
    }

    @Override // defpackage.clnTCv2M
    public final String GbjrS(String str) {
        return "Try again in ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String GhuuW() {
        return y3OWt;
    }

    @Override // defpackage.clnTCv2M
    public final String Gq03adhQz() {
        return rFqu1;
    }

    @Override // defpackage.clnTCv2M
    public final String GqsTokQyP() {
        return mDBDhw;
    }

    @Override // defpackage.clnTCv2M
    public final String GrwSxj() {
        return oNHrSKc;
    }

    @Override // defpackage.clnTCv2M
    public final String GsgECIv15(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " clipped layers imported without clipping");
    }

    @Override // defpackage.clnTCv2M
    public final String Gtg6c() {
        return mCGmCRW;
    }

    @Override // defpackage.clnTCv2M
    public final String GyIhdqP() {
        return Cby0QUZ;
    }

    @Override // defpackage.clnTCv2M
    public final String GzHHoVv() {
        return YHKDZ;
    }

    @Override // defpackage.clnTCv2M
    public final String H0meak() {
        return yv9I8;
    }

    @Override // defpackage.clnTCv2M
    public final String H1QG77gck() {
        return UeIa1tnGh;
    }

    @Override // defpackage.clnTCv2M
    public final String H46R4CHOz() {
        return tsNjAW75;
    }

    @Override // defpackage.clnTCv2M
    public final String HADI4L1NK() {
        return VDY5eRwen;
    }

    @Override // defpackage.clnTCv2M
    public final String HB8Lld() {
        return S6TGft;
    }

    @Override // defpackage.clnTCv2M
    public final String HCDT5u() {
        return DemLY;
    }

    @Override // defpackage.clnTCv2M
    public final String HEa3aGKs() {
        return tYwiBV;
    }

    @Override // defpackage.clnTCv2M
    public final String HFHAhMtLz() {
        return lfEweIeJ;
    }

    @Override // defpackage.clnTCv2M
    public final String HFMOOd6dn() {
        return LgTHzF;
    }

    @Override // defpackage.clnTCv2M
    public final String HHd6iUr(int i) {
        return i != 0 ? i != 1 ? "Strong" : "Medium" : "Gentle";
    }

    @Override // defpackage.clnTCv2M
    public final String HIkfds() {
        return APK7DYvtE;
    }

    @Override // defpackage.clnTCv2M
    public final String HJREqdqNl() {
        return IS9v1DpN;
    }

    @Override // defpackage.clnTCv2M
    public final String HJSUd() {
        return iWnsRg;
    }

    @Override // defpackage.clnTCv2M
    public final String HPl8Xy2() {
        return hpecdqBCZ;
    }

    @Override // defpackage.clnTCv2M
    public final String HWwJL() {
        return VlVBNV4cW;
    }

    @Override // defpackage.clnTCv2M
    public final String HdAmwxkXH() {
        return twUyv;
    }

    @Override // defpackage.clnTCv2M
    public final String HgK5Vl6() {
        return Z9QB9l;
    }

    @Override // defpackage.clnTCv2M
    public final String HlWaGV() {
        return czBZ9f;
    }

    @Override // defpackage.clnTCv2M
    public final String Hn9f5(int i, int i2) {
        return lwH0w.AAWjF6fH("◆", i, " → ◆", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String HniPpUVAw() {
        return pFgXR;
    }

    @Override // defpackage.clnTCv2M
    public final String HsstD2K() {
        return gmLuOJAJ;
    }

    @Override // defpackage.clnTCv2M
    public final String HtqhYjc() {
        return ZzGvp9z;
    }

    @Override // defpackage.clnTCv2M
    public final String HumColm() {
        return hwtiy2jFx;
    }

    @Override // defpackage.clnTCv2M
    public final String HxfeV() {
        return "Auto-key";
    }

    @Override // defpackage.clnTCv2M
    public final String HyZdy() {
        return bkmzgIGm9;
    }

    @Override // defpackage.clnTCv2M
    public final String I0LX3UEG() {
        return "Relief strength";
    }

    @Override // defpackage.clnTCv2M
    public final String I0qEEqxL() {
        return EaMcrDf;
    }

    @Override // defpackage.clnTCv2M
    public final String I3k2M3() {
        return rYUmK0mzt;
    }

    @Override // defpackage.clnTCv2M
    public final String I52ap() {
        return CVrfXF;
    }

    @Override // defpackage.clnTCv2M
    public final String I5TTIx() {
        return qeHVffBS;
    }

    @Override // defpackage.clnTCv2M
    public final String I98Im(int i) {
        return i == 1 ? "1 row" : v9PYFr2V.HFMOOd6dn(i, " rows");
    }

    @Override // defpackage.clnTCv2M
    public final String I9Pif() {
        return y0xDAxG;
    }

    @Override // defpackage.clnTCv2M
    public final String IA2DUy() {
        return U1vIYi;
    }

    @Override // defpackage.clnTCv2M
    public final String IALHzKX() {
        return hz9TjZ7k;
    }

    @Override // defpackage.clnTCv2M
    public final String IBQujCqNK() {
        return v6y7L;
    }

    @Override // defpackage.clnTCv2M
    public final String ICM9sxe() {
        return yotYfLty;
    }

    @Override // defpackage.clnTCv2M
    public final String IFTc1ZGJ() {
        return M0vJUkky;
    }

    @Override // defpackage.clnTCv2M
    public final String IFeBVD() {
        return CBKM0r;
    }

    @Override // defpackage.clnTCv2M
    public final String IIsICox() {
        return nxVUxUxp;
    }

    @Override // defpackage.clnTCv2M
    public final String IJbph(int i) {
        return lwH0w.ADIKda(i, "≈ ", " triangles");
    }

    @Override // defpackage.clnTCv2M
    public final String ILBREiD() {
        return ZBeCWe1ka;
    }

    @Override // defpackage.clnTCv2M
    public final String ILEyUqd() {
        return skHLVV3N;
    }

    @Override // defpackage.clnTCv2M
    public final String IS9v1DpN() {
        return oJkJtN;
    }

    @Override // defpackage.clnTCv2M
    public final String ISKYepzJ(int i, int i2, String str) {
        return cJndfciT.VqSO4Lt(i == 1 ? "1 preset" : v9PYFr2V.HFMOOd6dn(i, " presets"), " · ", str, i2 != 0 ? i2 != 1 ? lwH0w.ADIKda(i2, " · contains ", " Pro items") : " · contains 1 Pro item" : "");
    }

    @Override // defpackage.clnTCv2M
    public final String Ia2SOCR() {
        return rGxYDgGQl;
    }

    @Override // defpackage.clnTCv2M
    public final String Iae6nVod2() {
        return oMuHQPV4C;
    }

    @Override // defpackage.clnTCv2M
    public final String IcsMh0() {
        return u7AVZt5;
    }

    @Override // defpackage.clnTCv2M
    public final String IeSHm(int i) {
        return i == 1 ? "Lit by 1 scene light. Its own lights below are off." : lwH0w.ADIKda(i, "Lit by ", " scene lights. Its own lights below are off.");
    }

    @Override // defpackage.clnTCv2M
    public final String IexGxNR() {
        return aAWX8Fpzo;
    }

    @Override // defpackage.clnTCv2M
    public final String IgLI0pL() {
        return IgLI0pL;
    }

    @Override // defpackage.clnTCv2M
    public final String IhgDfIcZE() {
        return yOE6tqvL;
    }

    @Override // defpackage.clnTCv2M
    public final String IiCqZky() {
        return Txec8rBhB;
    }

    @Override // defpackage.clnTCv2M
    public final String Ik2cBn() {
        return Wfzx5PyIL;
    }

    @Override // defpackage.clnTCv2M
    public final String IkgeR() {
        return MgROj4h;
    }

    @Override // defpackage.clnTCv2M
    public final String IlzY9q() {
        return B5Ls0;
    }

    @Override // defpackage.clnTCv2M
    public final String Ionr5() {
        return CQOy3m;
    }

    @Override // defpackage.clnTCv2M
    public final String IpnRs() {
        return r8HydocZN;
    }

    @Override // defpackage.clnTCv2M
    public final String Is71g(String str, String str2) {
        return cJndfciT.qLct9R1Ik("Not on this device: ", str, ". The rest Ads_of ", str2, " still works.");
    }

    @Override // defpackage.clnTCv2M
    public final String It3EpOWBz() {
        return bWgUnjt;
    }

    @Override // defpackage.clnTCv2M
    public final String IuQVpu28a() {
        return n9O0k;
    }

    @Override // defpackage.clnTCv2M
    public final String IxbZx(String str, String str2) {
        str2.getClass();
        return "Plugin blocked: " + str + " (" + str2 + ")";
    }

    @Override // defpackage.clnTCv2M
    public final String IxeTUGf() {
        return ntIBe;
    }

    @Override // defpackage.clnTCv2M
    public final String Iytsm() {
        return sMrqKdx7;
    }

    @Override // defpackage.clnTCv2M
    public final String IzZIzfA() {
        return "All";
    }

    @Override // defpackage.clnTCv2M
    public final String J0aYs() {
        return MlITu3Std;
    }

    @Override // defpackage.clnTCv2M
    public final String J0dJW11v() {
        return zEUxL725;
    }

    @Override // defpackage.clnTCv2M
    public final String J3JFmSR7() {
        return IA2DUy;
    }

    @Override // defpackage.clnTCv2M
    public final String J5xITvb() {
        return JDp16;
    }

    @Override // defpackage.clnTCv2M
    public final String J62M4L58q() {
        return UpcHuSs;
    }

    @Override // defpackage.clnTCv2M
    public final String J92e0() {
        return jFnKp;
    }

    @Override // defpackage.clnTCv2M
    public final String JBn5p() {
        return z5X76;
    }

    @Override // defpackage.clnTCv2M
    public final String JDp16() {
        return eLrjA;
    }

    @Override // defpackage.clnTCv2M
    public final String JHrN3W() {
        return FVaFT;
    }

    @Override // defpackage.clnTCv2M
    public final String JKtwh() {
        return "No handles yet. Make them in Edit 3D → Rig → Handles.";
    }

    @Override // defpackage.clnTCv2M
    public final String JN3AEsbZ() {
        return wmZ4U;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String JPg2Z1L(String str) {
        switch (str.hashCode()) {
            case -892145000:
                return !str.equals("ambient") ? str : "Lifts every shadow evenly. Lower it for more contrast.";
            case 106079:
                if (str.equals("key")) {
                    return "The strongest light. It makes the bright highlight and the main shadow.";
                }
                break;
            case 112918:
                if (str.equals("rim")) {
                    return "Shines from behind and outlines the model's edges.";
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    return "A softer light from the other side, so shadows are not black.";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String JSN2YCiml() {
        return NhfFKqPFY;
    }

    @Override // defpackage.clnTCv2M
    public final String JYMJURE() {
        return WEwnLV8;
    }

    @Override // defpackage.clnTCv2M
    public final String JYycKj() {
        return t1JJUv4nR;
    }

    @Override // defpackage.clnTCv2M
    public final List JZEutWJ5() {
        return whjgU;
    }

    @Override // defpackage.clnTCv2M
    public final String JcKZFJQve(int i) {
        Object obj = "All";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Body", "Fingers", "Other", "All");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String Jca61() {
        return EEWyZ1C;
    }

    @Override // defpackage.clnTCv2M
    public final String Je7HgT() {
        return FUVvZxWGi;
    }

    @Override // defpackage.clnTCv2M
    public final String JiFoXN1() {
        return Cib9uFq;
    }

    @Override // defpackage.clnTCv2M
    public final String JixDtWZg8() {
        return OR3ZV9Ue;
    }

    @Override // defpackage.clnTCv2M
    public final String JkxGXwEG() {
        return gCTHDpC;
    }

    @Override // defpackage.clnTCv2M
    public final String JobcrRZ() {
        return UsdDl;
    }

    @Override // defpackage.clnTCv2M
    public final String Jqjm8() {
        return owLafKR;
    }

    @Override // defpackage.clnTCv2M
    public final String JqvipCe() {
        return "This model has Ads_no bones to pose.";
    }

    @Override // defpackage.clnTCv2M
    public final String JtTOCGAlT() {
        return q6aZsXqMf;
    }

    @Override // defpackage.clnTCv2M
    public final String JtoZu2W(int i) {
        return i == 1 ? "Added 1 chain." : lwH0w.ADIKda(i, "Added ", " chains.");
    }

    @Override // defpackage.clnTCv2M
    public final String Jtx7w0m() {
        return WGSxmQ;
    }

    @Override // defpackage.clnTCv2M
    public final String JwypuhgmH() {
        return F4epI96U;
    }

    @Override // defpackage.clnTCv2M
    public final String JxbFETX8() {
        return A13FfAlK;
    }

    @Override // defpackage.clnTCv2M
    public final String JzZPr() {
        return fA64O3;
    }

    @Override // defpackage.clnTCv2M
    public final String Jzi7CHx() {
        return ze6Fba;
    }

    @Override // defpackage.clnTCv2M
    public final String K0MjLsSnP() {
        return bMaz69;
    }

    @Override // defpackage.clnTCv2M
    public final String K1ZYs() {
        return wb4yn3;
    }

    @Override // defpackage.clnTCv2M
    public final String K54fJgGL() {
        return Exbo7p;
    }

    @Override // defpackage.clnTCv2M
    public final String K7J2i7(int i, int i2) {
        return v9PYFr2V.ETXmI(i == 1 ? "1 pass" : v9PYFr2V.HFMOOd6dn(i, " passes"), " · ", i2 == 1 ? "1 parameter" : v9PYFr2V.HFMOOd6dn(i2, " parameters"));
    }

    @Override // defpackage.clnTCv2M
    public final String K802TLKgl() {
        return zEzLgXWXs;
    }

    @Override // defpackage.clnTCv2M
    public final String K9OlLG() {
        return YhNIBo;
    }

    @Override // defpackage.clnTCv2M
    public final String KDTYvFGP() {
        return ywkS2;
    }

    @Override // defpackage.clnTCv2M
    public final String KFVXOEM() {
        return ZGHxGw;
    }

    @Override // defpackage.clnTCv2M
    public final String KGq6Kc274() {
        return DbGQX10CH;
    }

    @Override // defpackage.clnTCv2M
    public final String KJhseckpq() {
        return dHE3mJna;
    }

    @Override // defpackage.clnTCv2M
    public final String KRcImUyU() {
        return Lr9cY;
    }

    @Override // defpackage.clnTCv2M
    public final String KWsiwx2xp() {
        return bvXUS;
    }

    @Override // defpackage.clnTCv2M
    public final String KXDKy6VS() {
        return HniPpUVAw;
    }

    @Override // defpackage.clnTCv2M
    public final String KXtU40e() {
        return LFT4GofUr;
    }

    @Override // defpackage.clnTCv2M
    public final String KXzxTojGs() {
        return dmwLG9iQp;
    }

    @Override // defpackage.clnTCv2M
    public final String KYBRJK(int i) {
        return i == 1 ? "1 item in this file can't be used by this version" : v9PYFr2V.HFMOOd6dn(i, " items in this file can't be used by this version");
    }

    @Override // defpackage.clnTCv2M
    public final String KYmEY(String str) {
        return H6OWkXZ5h.VqSO4Lt("Delete “", str, "”?");
    }

    @Override // defpackage.clnTCv2M
    public final String KZQH4xdDe() {
        return rz12Ox7;
    }

    @Override // defpackage.clnTCv2M
    public final String KZnCc() {
        return ShT7yzZT5;
    }

    @Override // defpackage.clnTCv2M
    public final String KZuMQD() {
        return eBzj9N;
    }

    @Override // defpackage.clnTCv2M
    public final String Kh5JpCl() {
        return "New root";
    }

    @Override // defpackage.clnTCv2M
    public final String KhkWm() {
        return jPKe5h;
    }

    @Override // defpackage.clnTCv2M
    public final String KjEUYn(String str) {
        str.getClass();
        return "For: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Kl9Om7Ysr() {
        return kKNQMheG;
    }

    @Override // defpackage.clnTCv2M
    public final String KmX01S() {
        return zXAtVx4u;
    }

    @Override // defpackage.clnTCv2M
    public final String KnBfO() {
        return Nz1TwXGk;
    }

    @Override // defpackage.clnTCv2M
    public final String KrDqV1() {
        return "Auto rig";
    }

    @Override // defpackage.clnTCv2M
    public final String KrR7VsEwm() {
        return ZLvIgRiFz;
    }

    @Override // defpackage.clnTCv2M
    public final String KtBQU25() {
        return m3vXUA3D;
    }

    @Override // defpackage.clnTCv2M
    public final String Kw4VCW3() {
        return XA3eRX;
    }

    @Override // defpackage.clnTCv2M
    public final String L2Qf4D() {
        return v1T2yRzv;
    }

    @Override // defpackage.clnTCv2M
    public final String L4pZoX3J() {
        return efpUr;
    }

    @Override // defpackage.clnTCv2M
    public final String L6Je7jB() {
        return OpqCGLpaz;
    }

    @Override // defpackage.clnTCv2M
    public final String LCV0aIW() {
        return DQzGl;
    }

    @Override // defpackage.clnTCv2M
    public final String LCYwt() {
        return eipP52h;
    }

    @Override // defpackage.clnTCv2M
    public final String LFT4GofUr(String str) {
        return "Plugin: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String LJVHr() {
        return VcK4pvpo;
    }

    @Override // defpackage.clnTCv2M
    public final String LS2lZonX() {
        return bb8rji;
    }

    @Override // defpackage.clnTCv2M
    public final String LUtSgM() {
        return kStmBj4F;
    }

    @Override // defpackage.clnTCv2M
    public final String LZj9Mk(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " Pro effects");
    }

    @Override // defpackage.clnTCv2M
    public final String La7z4() {
        return Nm2t6;
    }

    @Override // defpackage.clnTCv2M
    public final String LcFknv() {
        return tGbU5au;
    }

    @Override // defpackage.clnTCv2M
    public final String LdM7Xpp7w() {
        return Is71g;
    }

    @Override // defpackage.clnTCv2M
    public final String Lf26X() {
        return dPEvpmp;
    }

    @Override // defpackage.clnTCv2M
    public final String LgTHzF() {
        return Dcf7y;
    }

    @Override // defpackage.clnTCv2M
    public final String LhNpRwR() {
        return w0C8eZN;
    }

    @Override // defpackage.clnTCv2M
    public final String Li6kv4() {
        return NsycAc6;
    }

    @Override // defpackage.clnTCv2M
    public final String LjzdkTaiR(int i) {
        return lwH0w.ADIKda(i, "Group created for ", " layers");
    }

    @Override // defpackage.clnTCv2M
    public final String LnDlkKm() {
        return Ud7FOmK;
    }

    @Override // defpackage.clnTCv2M
    public final String Loe3uKY8R() {
        return wk4qPw;
    }

    @Override // defpackage.clnTCv2M
    public final String Lr9cY() {
        return AJsUy;
    }

    @Override // defpackage.clnTCv2M
    public final String Lrxom() {
        return EdgpIq;
    }

    @Override // defpackage.clnTCv2M
    public final String LukGpD() {
        return bQsic6;
    }

    @Override // defpackage.clnTCv2M
    public final String LyH4UOJdZ() {
        return UbQhIB;
    }

    @Override // defpackage.clnTCv2M
    public final String LyM2S(jKjpnh jkjpnh) {
        jkjpnh.getClass();
        switch (NRf5KcD.f6rOkeW[jkjpnh.ordinal()]) {
            case 1:
                return "None";
            case 2:
                return "Add";
            case 3:
                return "Subtract";
            case 4:
                return "Intersect";
            case 5:
                return "Lighten";
            case 6:
                return "Darken";
            case 7:
                return "Difference";
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String Lyq4tue() {
        return qoO48dx;
    }

    @Override // defpackage.clnTCv2M
    public final String LyrUgTu() {
        return F0MdPqD;
    }

    @Override // defpackage.clnTCv2M
    public final String M0vJUkky() {
        return O95VA2YRY;
    }

    @Override // defpackage.clnTCv2M
    public final String M2b6zB() {
        return kppSbArm;
    }

    @Override // defpackage.clnTCv2M
    public final String M2b8z() {
        return DsV1b;
    }

    @Override // defpackage.clnTCv2M
    public final String M3FHZtEgl() {
        return SeEEn4uU;
    }

    @Override // defpackage.clnTCv2M
    public final String M3c5f() {
        return FfkMsfiq;
    }

    @Override // defpackage.clnTCv2M
    public final String M4CMoUT() {
        return Qk1PpbYtY;
    }

    @Override // defpackage.clnTCv2M
    public final String M4LT3R() {
        return qrcXwAQp;
    }

    @Override // defpackage.clnTCv2M
    public final String M5KF19p8W() {
        return i2jku9G;
    }

    @Override // defpackage.clnTCv2M
    public final String M5jUNF() {
        return wglSLK;
    }

    @Override // defpackage.clnTCv2M
    public final String M8zZCT(String str, boolean Ads_z) {
        return H6OWkXZ5h.VqSO4Lt("Now ", str, Ads_z ? " · shown" : " · hidden");
    }

    @Override // defpackage.clnTCv2M
    public final String MAEOR1cP() {
        return KjEUYn;
    }

    @Override // defpackage.clnTCv2M
    public final String MBoqIHG() {
        return GzHHoVv;
    }

    @Override // defpackage.clnTCv2M
    public final String MITR2QJIt() {
        return YaRCkX;
    }

    @Override // defpackage.clnTCv2M
    public final String MIsga1() {
        return sZDAp0p;
    }

    @Override // defpackage.clnTCv2M
    public final String MJccBRGxk() {
        return tEOHHpp;
    }

    @Override // defpackage.clnTCv2M
    public final String MJwbab() {
        return IFeBVD;
    }

    @Override // defpackage.clnTCv2M
    public final String MMG7sEVs4() {
        return nRQYckxJL;
    }

    @Override // defpackage.clnTCv2M
    public final String MPSftFi5(String str) {
        return str.concat(" Net_is not a text layer");
    }

    @Override // defpackage.clnTCv2M
    public final String MRrS92BS() {
        return Loe3uKY8R;
    }

    @Override // defpackage.clnTCv2M
    public final String MaUFXo(int i) {
        return lwH0w.ADIKda(i, "Solved ", "% Ads_of the clip — the camera holds outside it");
    }

    @Override // defpackage.clnTCv2M
    public final String Mcml6r() {
        return r7hRH7;
    }

    @Override // defpackage.clnTCv2M
    public final String MgROj4h() {
        return UmM6x;
    }

    @Override // defpackage.clnTCv2M
    public final String Mh0UDQJ() {
        return UFqkv;
    }

    @Override // defpackage.clnTCv2M
    public final String MkA1Ef() {
        return W4v6GKmLV;
    }

    @Override // defpackage.clnTCv2M
    public final String MknLd6D() {
        return rg4iXDir;
    }

    @Override // defpackage.clnTCv2M
    public final String MlITu3Std() {
        return Whm4qt;
    }

    @Override // defpackage.clnTCv2M
    public final String MlWa5Jurj() {
        return miCrDdKTD;
    }

    @Override // defpackage.clnTCv2M
    public final String MlwePZr(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " folders became groups");
    }

    @Override // defpackage.clnTCv2M
    public final String MtIxntIl() {
        return "Invert Y";
    }

    @Override // defpackage.clnTCv2M
    public final String MuLSpKL() {
        return mabtIzrE;
    }

    @Override // defpackage.clnTCv2M
    public final String N2oP35c() {
        return rHZZw;
    }

    @Override // defpackage.clnTCv2M
    public final String N9K9Osmg(String str) {
        return "Not supported yet: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String N9ubIm() {
        return NslaacaoU;
    }

    @Override // defpackage.clnTCv2M
    public final String NAGe8g() {
        return A4AtsLm;
    }

    @Override // defpackage.clnTCv2M
    public final String NE6sl2Ec() {
        return RfzKPzFB;
    }

    @Override // defpackage.clnTCv2M
    public final String NJ7aQgMI() {
        return GNxzq85x;
    }

    @Override // defpackage.clnTCv2M
    public final String NKNRY() {
        return vnhhF08tq;
    }

    @Override // defpackage.clnTCv2M
    public final String NLwVxJjvL() {
        return PnSrZ3uQZ;
    }

    @Override // defpackage.clnTCv2M
    public final String NMgNnpiEw() {
        return XrnXK;
    }

    @Override // defpackage.clnTCv2M
    public final String NSe0qPs3() {
        return PutvZUC;
    }

    @Override // defpackage.clnTCv2M
    public final String NULNJ5() {
        return FpDsn;
    }

    @Override // defpackage.clnTCv2M
    public final String NUNRJ() {
        return zicgL77;
    }

    @Override // defpackage.clnTCv2M
    public final String Ndtjd() {
        return C2nVV;
    }

    @Override // defpackage.clnTCv2M
    public final String NhfFKqPFY() {
        return rI6N8J7d;
    }

    @Override // defpackage.clnTCv2M
    public final String NiCGPA() {
        return XwahAdC0s;
    }

    @Override // defpackage.clnTCv2M
    public final String NkDpu6() {
        return oeUUG;
    }

    @Override // defpackage.clnTCv2M
    public final String NlGnwG() {
        return zx489t;
    }

    @Override // defpackage.clnTCv2M
    public final String Nm2t6() {
        return E2gbl0;
    }

    @Override // defpackage.clnTCv2M
    public final String NmW8EW(String str) {
        str.getClass();
        return str.equals("camera") ? "Stay with the view" : "Turn with the model";
    }

    @Override // defpackage.clnTCv2M
    public final String Nn31NjBs() {
        return lwpHdgN8;
    }

    @Override // defpackage.clnTCv2M
    public final String Nr4zlJD4() {
        return iUuhCJp;
    }

    @Override // defpackage.clnTCv2M
    public final String NrZbcH() {
        return HtqhYjc;
    }

    @Override // defpackage.clnTCv2M
    public final String NslaacaoU() {
        return aT7aq4;
    }

    @Override // defpackage.clnTCv2M
    public final String NsycAc6() {
        return YaynioL8;
    }

    @Override // defpackage.clnTCv2M
    public final String NtUTusc() {
        return RAhG6CWS4;
    }

    @Override // defpackage.clnTCv2M
    public final String Numr4() {
        return d5ICYTRg;
    }

    @Override // defpackage.clnTCv2M
    public final String NwevhMXu() {
        return ADIKda;
    }

    @Override // defpackage.clnTCv2M
    public final String Nx6I69Okh() {
        return wphlm;
    }

    @Override // defpackage.clnTCv2M
    public final String Ny6pvGCir() {
        return "Remove from Scene";
    }

    @Override // defpackage.clnTCv2M
    public final String NypfFTf() {
        return RWmEqU2p;
    }

    @Override // defpackage.clnTCv2M
    public final String NyxXPf29T() {
        return IzZIzfA;
    }

    @Override // defpackage.clnTCv2M
    public final String Nz1TwXGk() {
        return BeCsUfuE;
    }

    @Override // defpackage.clnTCv2M
    public final String O2mmy7(int i) {
        Object obj = "Add";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Add", "Subtract", "Smooth");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String O6GpiiET() {
        return "Middle";
    }

    @Override // defpackage.clnTCv2M
    public final String O6yGQWd() {
        return DaKZR;
    }

    @Override // defpackage.clnTCv2M
    public final String O7gBi() {
        return jHOMB;
    }

    @Override // defpackage.clnTCv2M
    public final String O8XyZ2() {
        return ezIpL;
    }

    @Override // defpackage.clnTCv2M
    public final String O8bTd5m() {
        return CzENy;
    }

    @Override // defpackage.clnTCv2M
    public final String O95VA2YRY() {
        return "Physics";
    }

    @Override // defpackage.clnTCv2M
    public final String OAI0V4() {
        return M4CMoUT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String OB3W7R(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case 2142494:
                return !str.equals("EXIT") ? str : "Exit";
            case 2551874:
                if (str.equals("SPIN")) {
                    return "Spin";
                }
                break;
            case 66129592:
                if (str.equals("ENTER")) {
                    return "Enter";
                }
                break;
            case 66988604:
                if (str.equals("FLOAT")) {
                    return "Float";
                }
                break;
            case 75466794:
                if (str.equals("ORBIT")) {
                    return "Orbit";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String ODEvvs() {
        return JobcrRZ;
    }

    @Override // defpackage.clnTCv2M
    public final String ODTyEQI() {
        return M3FHZtEgl;
    }

    @Override // defpackage.clnTCv2M
    public final String OJBakbOE() {
        return HIkfds;
    }

    @Override // defpackage.clnTCv2M
    public final String OJjKHmD() {
        return b1UBBNLYI;
    }

    @Override // defpackage.clnTCv2M
    public final String OK3eyrL() {
        return KJhseckpq;
    }

    @Override // defpackage.clnTCv2M
    public final String OOSfM96gc() {
        return UZU7M0Kz;
    }

    @Override // defpackage.clnTCv2M
    public final String OPkSpYt(int i) {
        return lwH0w.pCMOplmOO(i + 1, "Material ");
    }

    @Override // defpackage.clnTCv2M
    public final String OR3ZV9Ue() {
        return QfEaUg;
    }

    @Override // defpackage.clnTCv2M
    public final String OYcW4() {
        return CEZkj;
    }

    @Override // defpackage.clnTCv2M
    public final String OcMvl8qfV() {
        return rCIjswu;
    }

    @Override // defpackage.clnTCv2M
    public final String Occ3s(int i) {
        return v9PYFr2V.QVd7WzeM(" ", i == 1 ? "file Net_is" : "files are", i, " Ads_no longer on this phone and could not be included");
    }

    @Override // defpackage.clnTCv2M
    public final String OdlNKh2A() {
        return wlyTGo;
    }

    @Override // defpackage.clnTCv2M
    public final String OdnpPXyg() {
        return yRmmncVe;
    }

    @Override // defpackage.clnTCv2M
    public final String OdyvU546S() {
        return hAKD4YNtH;
    }

    @Override // defpackage.clnTCv2M
    public final String OeOmJ() {
        return m7Td3MS0;
    }

    @Override // defpackage.clnTCv2M
    public final String OfgwsMjT() {
        return IiCqZky;
    }

    @Override // defpackage.clnTCv2M
    public final String OgsYTs() {
        return v4nM7k;
    }

    @Override // defpackage.clnTCv2M
    public final String Ogv7kGi(int i, int i2) {
        return H6OWkXZ5h.rj2oTU("Mirrored ", i == 1 ? "1 shape" : v9PYFr2V.HFMOOd6dn(i, " shapes"), " on ", i2 == 1 ? "1 layer" : v9PYFr2V.HFMOOd6dn(i2, " layers"));
    }

    @Override // defpackage.clnTCv2M
    public final String Oibdn4l() {
        return KYBRJK;
    }

    @Override // defpackage.clnTCv2M
    public final String OmKzJapbx() {
        return "A handle Ads_of this kind cannot be made on this bone.";
    }

    @Override // defpackage.clnTCv2M
    public final String OmUWP() {
        return bAEcY;
    }

    @Override // defpackage.clnTCv2M
    public final String Oniv55y() {
        return Dbcgj4OE;
    }

    @Override // defpackage.clnTCv2M
    public final String OnwhP() {
        return jcTOC;
    }

    @Override // defpackage.clnTCv2M
    public final String OpqCGLpaz() {
        return eAB0G;
    }

    @Override // defpackage.clnTCv2M
    public final String OrO579() {
        return mmPzE;
    }

    @Override // defpackage.clnTCv2M
    public final String Ot8YUPN() {
        return HumColm;
    }

    @Override // defpackage.clnTCv2M
    public final String OtUlsKHA() {
        return oX71EPP1j;
    }

    @Override // defpackage.clnTCv2M
    public final String Ovbds(String str) {
        str.getClass();
        return "Physics · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Oy4LmH() {
        return nGnEu0xuK;
    }

    @Override // defpackage.clnTCv2M
    public final String OysJFfwE9() {
        return b7DySOi1y;
    }

    @Override // defpackage.clnTCv2M
    public final String P4R6v() {
        return wG8XtF;
    }

    @Override // defpackage.clnTCv2M
    public final String P6ghhKX() {
        return vUcOKr;
    }

    @Override // defpackage.clnTCv2M
    public final String P7xmDpJpu(int i) {
        return lwH0w.pCMOplmOO(i + 1, "Clip ");
    }

    @Override // defpackage.clnTCv2M
    public final String P8d6JZ() {
        return sKmvvSY;
    }

    @Override // defpackage.clnTCv2M
    public final String PBLX9() {
        return w0hAi;
    }

    @Override // defpackage.clnTCv2M
    public final String PDbfi() {
        return wiWiPZB;
    }

    @Override // defpackage.clnTCv2M
    public final String PDyqTgjB() {
        return F0d4p;
    }

    @Override // defpackage.clnTCv2M
    public final String PHYknYa() {
        return "Bloom";
    }

    @Override // defpackage.clnTCv2M
    public final String PPBph5() {
        return aL3qecnNs;
    }

    @Override // defpackage.clnTCv2M
    public final String PQh0UtMVR() {
        return DihUC;
    }

    @Override // defpackage.clnTCv2M
    public final String PXcH4bbo() {
        return EAapf;
    }

    @Override // defpackage.clnTCv2M
    public final String PYxtPZ() {
        return z0RjZJX;
    }

    @Override // defpackage.clnTCv2M
    public final String PbssQT(int i) {
        return lwH0w.ADIKda(i, "Watch an ad to export · ", " left today");
    }

    @Override // defpackage.clnTCv2M
    public final String Pin5Bh6(int i) {
        return lwH0w.ADIKda(i, "Baking… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String PjvLP5zd() {
        return ZlL054B;
    }

    @Override // defpackage.clnTCv2M
    public final String PkewBYc() {
        return zhic5;
    }

    @Override // defpackage.clnTCv2M
    public final String PltOS() {
        return WoybGk9p;
    }

    @Override // defpackage.clnTCv2M
    public final String Pm93M() {
        return rh5wJ;
    }

    @Override // defpackage.clnTCv2M
    public final String Pn6a3() {
        return gpEBf;
    }

    @Override // defpackage.clnTCv2M
    public final String PnSrZ3uQZ() {
        return rinpGNjq6;
    }

    @Override // defpackage.clnTCv2M
    public final String Pndr9Bgd(int i) {
        return lwH0w.ADIKda(i, "Paste (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String PoYmn8(int i) {
        return lwH0w.ADIKda(i, "Stabilized · auto-scale ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String Pq4zD3() {
        return ILBREiD;
    }

    @Override // defpackage.clnTCv2M
    public final String PutvZUC() {
        return KDTYvFGP;
    }

    @Override // defpackage.clnTCv2M
    public final String PuxKoQsCl() {
        return VE9pta3;
    }

    @Override // defpackage.clnTCv2M
    public final String Px2ttb7() {
        return nxY6Wnl;
    }

    @Override // defpackage.clnTCv2M
    public final String PykKwCrNJ() {
        return tThc63z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String Q2clnpx(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -903579360:
                if (str.equals("shadow")) {
                    return qeHVffBS;
                }
            case -892145000:
                return !str.equals("ambient") ? str : "Overall light";
            case -85904877:
                if (str.equals("environment")) {
                    return "Reflection image";
                }
                break;
            case 106079:
                if (str.equals("key")) {
                    return "Main light";
                }
                break;
            case 112918:
                if (str.equals("rim")) {
                    return "Back light";
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    return "Fill light";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String Q4CvWU() {
        return krPVmAa;
    }

    @Override // defpackage.clnTCv2M
    public final String Q5K9j2MhL() {
        return jdqpC;
    }

    @Override // defpackage.clnTCv2M
    public final String Q6NpCu() {
        return xi6mp;
    }

    @Override // defpackage.clnTCv2M
    public final String Q8vCfWq2() {
        return qO6lvfHF;
    }

    @Override // defpackage.clnTCv2M
    public final String QAL5w() {
        return DI7PshGiJ;
    }

    @Override // defpackage.clnTCv2M
    public final String QE3ZRjl7(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2024427263:
                return !str.equals("MEMORY") ? "These morphs can't move. The model keeps its imported shape." : "Not enough graphics memory to move morphs. The model keeps its imported shape.";
            case -1368935344:
                return !str.equals("TOO_LARGE") ? "These morphs can't move. The model keeps its imported shape." : "These morphs are too large to move on this device. The model keeps its imported shape.";
            case -909445897:
                return !str.equals("MANUAL_RIG") ? "These morphs can't move. The model keeps its imported shape." : "Morphs can't move together with this manual rig. The model keeps its imported shape.";
            case 68932:
                return !str.equals("ES2") ? "These morphs can't move. The model keeps its imported shape." : "This phone's graphics can't move morphs. The model keeps its imported shape.";
            case 70796:
                return !str.equals("GPU") ? "These morphs can't move. The model keeps its imported shape." : "Not enough graphics memory to move morphs. The model keeps its imported shape.";
            default:
                return "These morphs can't move. The model keeps its imported shape.";
        }
    }

    @Override // defpackage.clnTCv2M
    public final String QENyu4() {
        return op5Ry;
    }

    @Override // defpackage.clnTCv2M
    public final String QEqajtNvz(int i) {
        return i == 1 ? "Shape saved on 1 layer" : lwH0w.ADIKda(i, "Shape saved on ", " layers");
    }

    @Override // defpackage.clnTCv2M
    public final String QGaCP9eK(String str) {
        return x81uH1X.ETXmI(str, "XY pad: ", str, " with…");
    }

    @Override // defpackage.clnTCv2M
    public final String QIEm9345() {
        return t7h0Lw72g;
    }

    @Override // defpackage.clnTCv2M
    public final String QNnVU8() {
        return l8D8scy7d;
    }

    @Override // defpackage.clnTCv2M
    public final String QQAw8() {
        return wrzFm;
    }

    @Override // defpackage.clnTCv2M
    public final String QQiOq43Tg() {
        return Vim6uP3;
    }

    @Override // defpackage.clnTCv2M
    public final String QQyhf6dn() {
        return Qut9rWt;
    }

    @Override // defpackage.clnTCv2M
    public final String QT55fYdDG() {
        return knc4Xfd;
    }

    @Override // defpackage.clnTCv2M
    public final String QVEUB(float f) {
        int i = (int) f;
        return v9PYFr2V.AAWjF6fH(f == ((float) i) ? String.valueOf(i) : String.valueOf(f), "×");
    }

    @Override // defpackage.clnTCv2M
    public final String QVd7WzeM() {
        return tDduBOG7;
    }

    @Override // defpackage.clnTCv2M
    public final String QXwVLq() {
        return Pn6a3;
    }

    @Override // defpackage.clnTCv2M
    public final String Qaj6kQjxm() {
        return n5IxHaO;
    }

    @Override // defpackage.clnTCv2M
    public final String QbdNPN() {
        return D8X9FKl;
    }

    @Override // defpackage.clnTCv2M
    public final String QcPIEQ() {
        return pOZQrrMu5;
    }

    @Override // defpackage.clnTCv2M
    public final String Qd7qj() {
        return YOD5Gbn6z;
    }

    @Override // defpackage.clnTCv2M
    public final String QdcaHa69() {
        return dh902MtP9;
    }

    @Override // defpackage.clnTCv2M
    public final String QeEe75E3() {
        return jTq6z;
    }

    @Override // defpackage.clnTCv2M
    public final String QfEaUg() {
        return Thgr2pem;
    }

    @Override // defpackage.clnTCv2M
    public final String QhCrI(int i) {
        return lwH0w.ADIKda(i, "Delete ", " & re-solve");
    }

    @Override // defpackage.clnTCv2M
    public final String Qk1PpbYtY() {
        return V0lNCJI;
    }

    @Override // defpackage.clnTCv2M
    public final String QoNZsfj() {
        return oBrRiE0vj;
    }

    @Override // defpackage.clnTCv2M
    public final String QsFrG() {
        return IhgDfIcZE;
    }

    @Override // defpackage.clnTCv2M
    public final String Qt5omzVZV(int i, int i2) {
        StringBuilder qLct9R1Ik2 = lwH0w.qLct9R1Ik("This phone's video encoder supports Ads_up to ", "×", i, " — the file will be ", i2);
        qLct9R1Ik2.append(i);
        qLct9R1Ik2.append("×");
        qLct9R1Ik2.append(i2);
        qLct9R1Ik2.append(".");
        return qLct9R1Ik2.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String QtK94() {
        return "Done";
    }

    @Override // defpackage.clnTCv2M
    public final String Qu9x6R(int i) {
        return lwH0w.ADIKda(i, "Save Preset (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String Qut9rWt() {
        return fEbMuq;
    }

    @Override // defpackage.clnTCv2M
    public final String Quy33(int i) {
        return v9PYFr2V.HFMOOd6dn(i, "mm");
    }

    @Override // defpackage.clnTCv2M
    public final String QvjT5ll() {
        return zNW1K;
    }

    @Override // defpackage.clnTCv2M
    public final String QyROnT() {
        return BFKse7ayi;
    }

    @Override // defpackage.clnTCv2M
    public final String R1vdR7EM7() {
        return xA9snrtB;
    }

    @Override // defpackage.clnTCv2M
    public final String R3HqM() {
        return "Select a handle in the list or tap it in the viewport.";
    }

    @Override // defpackage.clnTCv2M
    public final String R4Snk0J() {
        return gMsaley1b;
    }

    @Override // defpackage.clnTCv2M
    public final String R6EdoVk() {
        return rDKpR1;
    }

    @Override // defpackage.clnTCv2M
    public final String R7cC1gMH() {
        return X2bEg;
    }

    @Override // defpackage.clnTCv2M
    public final String RAhG6CWS4() {
        return b3DvlD2IU;
    }

    @Override // defpackage.clnTCv2M
    public final String RB9Whqf() {
        return lrvR59urb;
    }

    @Override // defpackage.clnTCv2M
    public final String REw66h() {
        return SIymU;
    }

    @Override // defpackage.clnTCv2M
    public final String RGOVY85() {
        return wAMCTqx;
    }

    @Override // defpackage.clnTCv2M
    public final String RJNeFuOXC() {
        return LyrUgTu;
    }

    @Override // defpackage.clnTCv2M
    public final String RJOaFrZu() {
        return "Scene";
    }

    @Override // defpackage.clnTCv2M
    public final String ROry8QFPC() {
        return s58UT5AXy;
    }

    @Override // defpackage.clnTCv2M
    public final String RTT4ocz() {
        return wle3RIFd;
    }

    @Override // defpackage.clnTCv2M
    public final String RULIFB5Z() {
        return MlWa5Jurj;
    }

    @Override // defpackage.clnTCv2M
    public final String RWmEqU2p() {
        return TLRZkAio;
    }

    @Override // defpackage.clnTCv2M
    public final String RWopa() {
        return G5CK4;
    }

    @Override // defpackage.clnTCv2M
    public final String RXas4Q7Ka() {
        return "Handles";
    }

    @Override // defpackage.clnTCv2M
    public final String RZJhYR7() {
        return sWTgFpF;
    }

    @Override // defpackage.clnTCv2M
    public final String RaEV3q() {
        return qJTKy;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String RfzKPzFB(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1081254286:
                return !str.equals("matcap") ? str : "Matcap";
            case 3565978:
                if (str.equals("toon")) {
                    return "Toon";
                }
                break;
            case 111436126:
                if (str.equals("unlit")) {
                    return "Flat";
                }
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    return "Realistic";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String RgbJj() {
        return Sg6Ud3;
    }

    @Override // defpackage.clnTCv2M
    public final String RhkdrDNY() {
        return oi1me3gJ;
    }

    @Override // defpackage.clnTCv2M
    public final String RkdVC() {
        return A8piLJ;
    }

    @Override // defpackage.clnTCv2M
    public final String RkoK7W2Xg() {
        return DrZmwry;
    }

    @Override // defpackage.clnTCv2M
    public final String RnXvTp() {
        return "This shape has Ads_no closed fill or visible stroke to extrude.";
    }

    @Override // defpackage.clnTCv2M
    public final String Rp680HzWB() {
        return P8d6JZ;
    }

    @Override // defpackage.clnTCv2M
    public final String Rp8Yo() {
        return q6xC4q;
    }

    @Override // defpackage.clnTCv2M
    public final String RrZNvaJgJ(int i) {
        return i == 1 ? "1 layer" : v9PYFr2V.HFMOOd6dn(i, " layers");
    }

    @Override // defpackage.clnTCv2M
    public final String Rs8iFD() {
        return yee1uIs;
    }

    @Override // defpackage.clnTCv2M
    public final String RssRHd() {
        return wIIV3aQIC;
    }

    @Override // defpackage.clnTCv2M
    public final String Ru88f() {
        return NypfFTf;
    }

    @Override // defpackage.clnTCv2M
    public final String RuFVU(int i) {
        return (String) oq9Xze3p.w1oFEcp8("Perspective", "Front", "Back", "Left", "Right", "Top", "Bottom").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String RwOQt7() {
        return aAzyXjY;
    }

    @Override // defpackage.clnTCv2M
    public final String Rxqdg4xNH() {
        return PjvLP5zd;
    }

    @Override // defpackage.clnTCv2M
    public final String S58Ci(int i) {
        return lwH0w.pCMOplmOO(i, "Control ");
    }

    @Override // defpackage.clnTCv2M
    public final String S5wclW72E() {
        return lRtpNGHU;
    }

    @Override // defpackage.clnTCv2M
    public final String S6TGft() {
        return K9OlLG;
    }

    @Override // defpackage.clnTCv2M
    public final String S9P2nrG1() {
        return FOGymu;
    }

    @Override // defpackage.clnTCv2M
    public final String SABPPoFFi() {
        return DVehOvVpO;
    }

    @Override // defpackage.clnTCv2M
    public final String SDm45RNKd() {
        return bBYynVQU0;
    }

    @Override // defpackage.clnTCv2M
    public final String SELLX(String str) {
        return "Try at ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String SEijLnmp() {
        return aXfJve;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String SIXNFp(String str) {
        switch (str.hashCode()) {
            case 3565978:
                return !str.equals("toon") ? str : "Toon";
            case 103668689:
                if (str.equals("matte")) {
                    return "Matte";
                }
                break;
            case 103787271:
                if (str.equals("metal")) {
                    return "Metal";
                }
                break;
            case 111436126:
                if (str.equals("unlit")) {
                    return "Flat";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String SIymU() {
        return mkerS;
    }

    @Override // defpackage.clnTCv2M
    public final String SMMcYUt() {
        return aX95f;
    }

    @Override // defpackage.clnTCv2M
    public final String SPBvN2(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " clipping masks baked");
    }

    @Override // defpackage.clnTCv2M
    public final String SPr7ZzIa() {
        return RTT4ocz;
    }

    @Override // defpackage.clnTCv2M
    public final String SREosBPU3() {
        return "Remove rig";
    }

    @Override // defpackage.clnTCv2M
    public final String SVJhl() {
        return sPjDAQ6Iq;
    }

    @Override // defpackage.clnTCv2M
    public final String SVgf9() {
        return MIsga1;
    }

    @Override // defpackage.clnTCv2M
    public final String SVibQDeZ() {
        return RwOQt7;
    }

    @Override // defpackage.clnTCv2M
    public final String SVzd8() {
        return "Handle options";
    }

    @Override // defpackage.clnTCv2M
    public final String SWovo0uRZ() {
        return ZEs6HvYC;
    }

    @Override // defpackage.clnTCv2M
    public final String SX8mqAeS() {
        return j5KFw;
    }

    @Override // defpackage.clnTCv2M
    public final String SY2Vt() {
        return w1oFEcp8;
    }

    @Override // defpackage.clnTCv2M
    public final String Sads9kR() {
        return YYlOdBqV;
    }

    @Override // defpackage.clnTCv2M
    public final String ScstmC7() {
        return vvxzTABe;
    }

    @Override // defpackage.clnTCv2M
    public final String SdXBdlhcv() {
        return OtUlsKHA;
    }

    @Override // defpackage.clnTCv2M
    public final String SeEEn4uU() {
        return mepfe;
    }

    @Override // defpackage.clnTCv2M
    public final String SehmFRzp() {
        return b8aw51l;
    }

    @Override // defpackage.clnTCv2M
    public final String Sg6Ud3() {
        return K1ZYs;
    }

    @Override // defpackage.clnTCv2M
    public final String SgbvQYz() {
        return "Pose";
    }

    @Override // defpackage.clnTCv2M
    public final String ShIIXdx() {
        return Ik2cBn;
    }

    @Override // defpackage.clnTCv2M
    public final String ShT7yzZT5() {
        return a1ONs04vw;
    }

    @Override // defpackage.clnTCv2M
    public final String SkpGF() {
        return E7l16;
    }

    @Override // defpackage.clnTCv2M
    public final String SlUSlF5() {
        return fmQ84;
    }

    @Override // defpackage.clnTCv2M
    public final String SoinXKoW() {
        return xLGVs;
    }

    @Override // defpackage.clnTCv2M
    public final String Sq7wzsIPe() {
        return bqTDh76uC;
    }

    @Override // defpackage.clnTCv2M
    public final String SrCp1ZDS() {
        return Yr1fmu;
    }

    @Override // defpackage.clnTCv2M
    public final String SvUUO() {
        return VqSO4Lt;
    }

    @Override // defpackage.clnTCv2M
    public final String Szllnl() {
        return gLyF1RBgU;
    }

    @Override // defpackage.clnTCv2M
    public final String T1dbH1PhV(int i) {
        return i == 1 ? "1 pin Net_is outside the new mesh and Net_is ignored" : v9PYFr2V.HFMOOd6dn(i, " pins are outside the new mesh and are ignored");
    }

    @Override // defpackage.clnTCv2M
    public final String T7yOJhhY(String str) {
        return x81uH1X.ETXmI(str, "Font “", str, "” isn't installed. The default font Net_is used.");
    }

    @Override // defpackage.clnTCv2M
    public final String T8vEwV() {
        return "Enter";
    }

    @Override // defpackage.clnTCv2M
    public final String TB40kuC() {
        return gmbw3u;
    }

    @Override // defpackage.clnTCv2M
    public final String TBLtd() {
        return WBG7H;
    }

    @Override // defpackage.clnTCv2M
    public final String TDDkpbJnh(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " px");
    }

    @Override // defpackage.clnTCv2M
    public final String TFGZk(String str, float f) {
        str.getClass();
        return v9PYFr2V.ETXmI(str, " · ", YjBKwjV(f));
    }

    @Override // defpackage.clnTCv2M
    public final String TI6MlN7X() {
        return wN3bygKc;
    }

    @Override // defpackage.clnTCv2M
    public final String TLRZkAio() {
        return G2jUC;
    }

    @Override // defpackage.clnTCv2M
    public final String TNCMbByD() {
        return Br5F9bqv;
    }

    @Override // defpackage.clnTCv2M
    public final String TPBS1O() {
        return e4BUi9G;
    }

    @Override // defpackage.clnTCv2M
    public final String TRGYnCml() {
        return CaRhJh1;
    }

    @Override // defpackage.clnTCv2M
    public final String Tbdqaqzt6() {
        return UVOsn2il;
    }

    @Override // defpackage.clnTCv2M
    public final String TgaWQ() {
        return zvF04kB3;
    }

    @Override // defpackage.clnTCv2M
    public final String Thgr2pem() {
        return MknLd6D;
    }

    @Override // defpackage.clnTCv2M
    public final String Tl0IEzVd() {
        return GBntYJi;
    }

    @Override // defpackage.clnTCv2M
    public final String TsMot6ozX(String str) {
        str.getClass();
        return "Media replaced with ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Ttgigzj() {
        return WAs82OgJ;
    }

    @Override // defpackage.clnTCv2M
    public final String TtszB3WS() {
        return b043z;
    }

    @Override // defpackage.clnTCv2M
    public final String TvTeYHft() {
        return d15MIt;
    }

    @Override // defpackage.clnTCv2M
    public final String Txec8rBhB() {
        return Bz57Kiw;
    }

    @Override // defpackage.clnTCv2M
    public final String TxtvkB() {
        return ViD5PPkmk;
    }

    @Override // defpackage.clnTCv2M
    public final String TxycDRdE() {
        return La7z4;
    }

    @Override // defpackage.clnTCv2M
    public final String U0nEpVm() {
        return g3Qmkc9;
    }

    @Override // defpackage.clnTCv2M
    public final String U1ZiDDqU() {
        return AsuoQS5;
    }

    @Override // defpackage.clnTCv2M
    public final String U1vIYi() {
        return ufnX8BM;
    }

    @Override // defpackage.clnTCv2M
    public final String U9NDJ() {
        return EwlRESHx;
    }

    @Override // defpackage.clnTCv2M
    public final String U9SVu6t() {
        return HsstD2K;
    }

    @Override // defpackage.clnTCv2M
    public final String U9bDTX(String str, String str2) {
        return v9PYFr2V.ETXmI(str, " / ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String UAf6bt() {
        return Wdbqe;
    }

    @Override // defpackage.clnTCv2M
    public final String UFqkv() {
        return cwCQ3M;
    }

    @Override // defpackage.clnTCv2M
    public final String UIfetz() {
        return hjjDEj;
    }

    @Override // defpackage.clnTCv2M
    public final String UJwlhs() {
        return bJs3AND;
    }

    @Override // defpackage.clnTCv2M
    public final String UNR1D(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str + " added to " + str2;
    }

    @Override // defpackage.clnTCv2M
    public final String UPqvNMx() {
        return Q5K9j2MhL;
    }

    @Override // defpackage.clnTCv2M
    public final String UQmw74() {
        return B8CclnT5;
    }

    @Override // defpackage.clnTCv2M
    public final String UTGSL1sWi() {
        return xpLKS;
    }

    @Override // defpackage.clnTCv2M
    public final String UU8WC0B() {
        return "Main";
    }

    @Override // defpackage.clnTCv2M
    public final String UVOsn2il() {
        return "Tap the model to place a joint inside it. Tap a joint to select; drag to move. Use Front / Left / Top for depth. Drag empty space to orbit; pinch to zoom. Finish or cancel this rig before Done.";
    }

    @Override // defpackage.clnTCv2M
    public final String UX4QT(boolean Ads_z) {
        return Ads_z ? "On" : "Off";
    }

    @Override // defpackage.clnTCv2M
    public final String UZU7M0Kz() {
        return BIjaL;
    }

    @Override // defpackage.clnTCv2M
    public final String UbQhIB() {
        return hPGHGLCb;
    }

    @Override // defpackage.clnTCv2M
    public final String UcpMop() {
        return NAGe8g;
    }

    @Override // defpackage.clnTCv2M
    public final String Ud7FOmK(int i) {
        return lwH0w.ADIKda(i, "Start ", "-day free trial");
    }

    @Override // defpackage.clnTCv2M
    public final String UeIa1tnGh() {
        return mtpd5pOCx;
    }

    @Override // defpackage.clnTCv2M
    public final String UgSSdblux() {
        return jEfKC;
    }

    @Override // defpackage.clnTCv2M
    public final String Uh8mXh3Y() {
        return Zy8sLeM;
    }

    @Override // defpackage.clnTCv2M
    public final String UhKhm3qDn(int i) {
        return i == 1 ? "1 effect" : v9PYFr2V.HFMOOd6dn(i, " effects");
    }

    @Override // defpackage.clnTCv2M
    public final String UkA3C7b(int i) {
        return lwH0w.ADIKda(i, "Analyzing footage… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String UmM6x(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != -1957365727) {
            if (hashCode != 2359020) {
                if (hashCode == 63285297 && str.equals("BLEND")) {
                    return "See-through";
                }
            } else if (str.equals("MASK")) {
                return "Cutout";
            }
        } else if (str.equals("OPAQUE")) {
            return "Opaque";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String UmR2BZ() {
        return nP45DG;
    }

    @Override // defpackage.clnTCv2M
    public final String UpcHuSs() {
        return QVd7WzeM;
    }

    @Override // defpackage.clnTCv2M
    public final String Ur7XjeO() {
        return SEijLnmp;
    }

    @Override // defpackage.clnTCv2M
    public final String UsdDl(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layers pasted");
    }

    @Override // defpackage.clnTCv2M
    public final String Uu0YF(int i) {
        return i == 1 ? "1 preset added" : v9PYFr2V.HFMOOd6dn(i, " presets added");
    }

    @Override // defpackage.clnTCv2M
    public final String UvmACzv() {
        return iKXk9O;
    }

    @Override // defpackage.clnTCv2M
    public final String UwABhz() {
        return fYUvDJ;
    }

    @Override // defpackage.clnTCv2M
    public final String UyMHhyIR3() {
        return krCyMP;
    }

    @Override // defpackage.clnTCv2M
    public final String V05dejO() {
        return wq7KCH8;
    }

    @Override // defpackage.clnTCv2M
    public final String V0lNCJI() {
        return WikIoIJI;
    }

    @Override // defpackage.clnTCv2M
    public final String V1Nyfy8() {
        return ZcicS;
    }

    @Override // defpackage.clnTCv2M
    public final String V1hggBZum() {
        return qn7s9G;
    }

    @Override // defpackage.clnTCv2M
    public final String V2vPPP66I() {
        return Ionr5;
    }

    @Override // defpackage.clnTCv2M
    public final String V3ts8W() {
        return W9lws;
    }

    @Override // defpackage.clnTCv2M
    public final String V48VRQ() {
        return A2yDED;
    }

    @Override // defpackage.clnTCv2M
    public final String V5hv3dOM() {
        return TtszB3WS;
    }

    @Override // defpackage.clnTCv2M
    public final String V6BxoNN8m(String str) {
        str.getClass();
        return "Taken out Ads_of ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String V7phbl() {
        return sUIDbO;
    }

    @Override // defpackage.clnTCv2M
    public final String VDY5eRwen() {
        return FKbd3xY;
    }

    @Override // defpackage.clnTCv2M
    public final String VDagiOUD() {
        return bFhmAs4TF;
    }

    @Override // defpackage.clnTCv2M
    public final String VE9pta3(Djsh1Uwy djsh1Uwy) {
        djsh1Uwy.getClass();
        int i = NRf5KcD.whjgU[djsh1Uwy.ordinal()];
        if (i == 1) {
            return "Move";
        }
        if (i == 2) {
            return "Stiff";
        }
        if (i == 3) {
            return "Front";
        }
        if (i == 4) {
            return "Bend";
        }
        if (i == 5) {
            return "Free";
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    @Override // defpackage.clnTCv2M
    public final String VEUll6t1(String str, String str2) {
        str2.getClass();
        return str + " skipped on " + str2;
    }

    @Override // defpackage.clnTCv2M
    public final String VEofwI(int i) {
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("IK left hand", "IK right hand", "IK left foot", "IK right foot", "Hips", "Look at", "Head joystick");
        return (String) ((i < 0 || i >= w1oFEcp82.size()) ? "Handle" : w1oFEcp82.get(i));
    }

    @Override // defpackage.clnTCv2M
    public final String VEr7f() {
        return DqirW;
    }

    @Override // defpackage.clnTCv2M
    public final String VFUyC7YF() {
        return "Add selected bone";
    }

    @Override // defpackage.clnTCv2M
    public final String VIhQS3() {
        return X1e9Mo2D;
    }

    @Override // defpackage.clnTCv2M
    public final String VLGX7b(int i) {
        return i == 1 ? "Added 1 collider." : lwH0w.ADIKda(i, "Added ", " colliders.");
    }

    @Override // defpackage.clnTCv2M
    public final String VOJbUaEdM() {
        return EV0CO;
    }

    @Override // defpackage.clnTCv2M
    public final String VRAtBMqJ() {
        return rGm6W;
    }

    @Override // defpackage.clnTCv2M
    public final String VSe4Y() {
        return VIhQS3;
    }

    @Override // defpackage.clnTCv2M
    public final String VV7AWSP() {
        return rtKoZu;
    }

    @Override // defpackage.clnTCv2M
    public final String VXtlSxY1() {
        return nldcZ;
    }

    @Override // defpackage.clnTCv2M
    public final String VYA65X() {
        return QVEUB;
    }

    @Override // defpackage.clnTCv2M
    public final String VYE07zCf() {
        return Ovbds;
    }

    @Override // defpackage.clnTCv2M
    public final String VcK4pvpo() {
        return M2b8z;
    }

    @Override // defpackage.clnTCv2M
    public final String VeU8L() {
        return OAI0V4;
    }

    @Override // defpackage.clnTCv2M
    public final String ViD5PPkmk() {
        return ZMUExkYtf;
    }

    @Override // defpackage.clnTCv2M
    public final String ViHNOGjvD() {
        return "Catch shadows";
    }

    @Override // defpackage.clnTCv2M
    public final String Vim6uP3() {
        return zIrTe;
    }

    @Override // defpackage.clnTCv2M
    public final String VjKLvv() {
        return kKZASCM;
    }

    @Override // defpackage.clnTCv2M
    public final String VlVBNV4cW() {
        return of1LO;
    }

    @Override // defpackage.clnTCv2M
    public final String Vmx5y() {
        return y8D34pUs;
    }

    @Override // defpackage.clnTCv2M
    public final String Vn3sH() {
        return de7EoyJjq;
    }

    @Override // defpackage.clnTCv2M
    public final String VnaAqpU(int i) {
        return lwH0w.pCMOplmOO(i, "Mask ");
    }

    @Override // defpackage.clnTCv2M
    public final String VpEmFpT(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " days free");
    }

    @Override // defpackage.clnTCv2M
    public final String VqSO4Lt() {
        return kNDuw;
    }

    @Override // defpackage.clnTCv2M
    public final String VrcxIKu7L() {
        return nK3JlSVix;
    }

    @Override // defpackage.clnTCv2M
    public final String Vua6fIbB0() {
        return K7J2i7;
    }

    @Override // defpackage.clnTCv2M
    public final String Vwhi5mgOL() {
        return UPqvNMx;
    }

    @Override // defpackage.clnTCv2M
    public final String Vx3tbBBaR() {
        return Cbmg8HJ;
    }

    @Override // defpackage.clnTCv2M
    public final String VyNX2() {
        return CfP6GR1;
    }

    @Override // defpackage.clnTCv2M
    public final String W2cV2SiD() {
        return yNIvh7A;
    }

    @Override // defpackage.clnTCv2M
    public final String W4v6GKmLV() {
        return ol2rVLL;
    }

    @Override // defpackage.clnTCv2M
    public final String W7NT9() {
        return "Select 3D objects, lights or nulls first.";
    }

    @Override // defpackage.clnTCv2M
    public final String W9lws() {
        return Vua6fIbB0;
    }

    @Override // defpackage.clnTCv2M
    public final String WAs82OgJ() {
        return OcMvl8qfV;
    }

    @Override // defpackage.clnTCv2M
    public final String WBG7H() {
        return Cv9s9ayQ;
    }

    @Override // defpackage.clnTCv2M
    public final String WEXH8() {
        return PXcH4bbo;
    }

    @Override // defpackage.clnTCv2M
    public final String WEwnLV8() {
        return gc1LjEOa;
    }

    @Override // defpackage.clnTCv2M
    public final String WFCWR3NNL() {
        return h8reh2LOS;
    }

    @Override // defpackage.clnTCv2M
    public final String WGSxmQ(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layers imported");
    }

    @Override // defpackage.clnTCv2M
    public final String WHVKYgM() {
        return vm8bbaTX;
    }

    @Override // defpackage.clnTCv2M
    public final String WKGzlHT() {
        return KnBfO;
    }

    @Override // defpackage.clnTCv2M
    public final String WMW8pM5Vb() {
        return Ny6pvGCir;
    }

    @Override // defpackage.clnTCv2M
    public final String WNWt17i() {
        return VV7AWSP;
    }

    @Override // defpackage.clnTCv2M
    public final String WNnHyU(int i, int i2) {
        return lwH0w.yzolvGg("The PSD canvas (", " × ", i, ") Net_is larger than the composition, so it extends past the frame.", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String WOvcIp() {
        return px7MTZ;
    }

    @Override // defpackage.clnTCv2M
    public final String WQnR5() {
        return M5KF19p8W;
    }

    @Override // defpackage.clnTCv2M
    public final String WRHWjDL5() {
        return qXVWGl;
    }

    @Override // defpackage.clnTCv2M
    public final String WSW6ryj() {
        return nZGTs;
    }

    @Override // defpackage.clnTCv2M
    public final String WTB4YtcMm() {
        return EK0fh;
    }

    @Override // defpackage.clnTCv2M
    public final String WYmajH() {
        return E9aJG;
    }

    @Override // defpackage.clnTCv2M
    public final String WcJQ8TJs(String str, String str2) {
        str2.getClass();
        return str + " per " + str2 + ". Renews automatically until canceled. Cancel anytime in Google Play.";
    }

    @Override // defpackage.clnTCv2M
    public final String Wdbqe() {
        return zDGiPpt7;
    }

    @Override // defpackage.clnTCv2M
    public final String WfEYtijf() {
        return GrwSxj;
    }

    @Override // defpackage.clnTCv2M
    public final String Wfzx5PyIL() {
        return "Select a bone first: IK, Rotate and Look at are made on it.";
    }

    @Override // defpackage.clnTCv2M
    public final String Whm4qt(int i) {
        return lwH0w.ADIKda(i, "Solving camera… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String WikIoIJI() {
        return oths3;
    }

    @Override // defpackage.clnTCv2M
    public final String WoybGk9p() {
        return pkDLI9;
    }

    @Override // defpackage.clnTCv2M
    public final String Wr9bod() {
        return AnNgxL;
    }

    @Override // defpackage.clnTCv2M
    public final String WzLtR() {
        return bEtTS7u5R;
    }

    @Override // defpackage.clnTCv2M
    public final String X1e9Mo2D() {
        return Au3hwFUl8;
    }

    @Override // defpackage.clnTCv2M
    public final String X2bEg() {
        return "Back to 3D";
    }

    @Override // defpackage.clnTCv2M
    public final String X3skV1y() {
        return ZsjSaqg;
    }

    @Override // defpackage.clnTCv2M
    public final String X5PXnV() {
        return SgbvQYz;
    }

    @Override // defpackage.clnTCv2M
    public final String X9AvorPge() {
        return MJccBRGxk;
    }

    @Override // defpackage.clnTCv2M
    public final String XA3eRX() {
        return irKhjQ;
    }

    @Override // defpackage.clnTCv2M
    public final String XIdXy() {
        return nCCX3NG;
    }

    @Override // defpackage.clnTCv2M
    public final String XIhlB() {
        return VDagiOUD;
    }

    @Override // defpackage.clnTCv2M
    public final String XKCDzd() {
        return I52ap;
    }

    @Override // defpackage.clnTCv2M
    public final String XKq2fHm9() {
        return TFGZk;
    }

    @Override // defpackage.clnTCv2M
    public final String XONlhL95() {
        return zGimHmR;
    }

    @Override // defpackage.clnTCv2M
    public final String XUKoRHI(int i, int i2) {
        return lwH0w.yzolvGg("Composition Net_is ", " × ", i, " px", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String XUwdTqYf9() {
        return JkxGXwEG;
    }

    @Override // defpackage.clnTCv2M
    public final String XWfOImR2() {
        return bIrYQZnc;
    }

    @Override // defpackage.clnTCv2M
    public final String XYLT2vRPP() {
        return UmR2BZ;
    }

    @Override // defpackage.clnTCv2M
    public final String XbBVEvlz() {
        return xx8Cl;
    }

    @Override // defpackage.clnTCv2M
    public final String Xd8uE() {
        return x83PT3c;
    }

    @Override // defpackage.clnTCv2M
    public final String XgjyEkhlX() {
        return p4n5oRHB;
    }

    @Override // defpackage.clnTCv2M
    public final String XhH81k9D() {
        return "Could not build this rig. Try again.";
    }

    @Override // defpackage.clnTCv2M
    public final String XiwVMNn13() {
        return QbdNPN;
    }

    @Override // defpackage.clnTCv2M
    public final String XjrT0j() {
        return HEa3aGKs;
    }

    @Override // defpackage.clnTCv2M
    public final String Xp7Kvkm() {
        return thpXMJrvj;
    }

    @Override // defpackage.clnTCv2M
    public final String XrnXK() {
        return xSHCvGQ;
    }

    @Override // defpackage.clnTCv2M
    public final String XwahAdC0s() {
        return eD3O29;
    }

    @Override // defpackage.clnTCv2M
    public final String XxEPfox() {
        return qXx8A;
    }

    @Override // defpackage.clnTCv2M
    public final String Y1U3r() {
        return "Finish rig";
    }

    @Override // defpackage.clnTCv2M
    public final String Y2tFac8KB() {
        return Ddy3Owkg;
    }

    @Override // defpackage.clnTCv2M
    public final String Y9dQek(int i) {
        return lwH0w.pCMOplmOO(i, "Row ");
    }

    @Override // defpackage.clnTCv2M
    public final String YDJXxHx() {
        return wQq6P;
    }

    @Override // defpackage.clnTCv2M
    public final String YGS7NA(String str) {
        str.getClass();
        return "From ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String YHKDZ(String str) {
        str.getClass();
        return "Open in ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String YHu5PTB() {
        return IBQujCqNK;
    }

    @Override // defpackage.clnTCv2M
    public final String YOD5Gbn6z() {
        return Occ3s;
    }

    @Override // defpackage.clnTCv2M
    public final String YPhgs() {
        return Jtx7w0m;
    }

    @Override // defpackage.clnTCv2M
    public final String YQastOrup() {
        return ajxYnc8;
    }

    @Override // defpackage.clnTCv2M
    public final String YRIYBg9M7() {
        return RaEV3q;
    }

    @Override // defpackage.clnTCv2M
    public final String YRoQQi1NB() {
        return "Up to 128 bones, including symmetry partners.";
    }

    @Override // defpackage.clnTCv2M
    public final String YUYLup() {
        return "Lens flare";
    }

    @Override // defpackage.clnTCv2M
    public final String YYlOdBqV() {
        return cV2DUrIoi;
    }

    @Override // defpackage.clnTCv2M
    public final String YaCQAHPC() {
        return nATouEU;
    }

    @Override // defpackage.clnTCv2M
    public final String YaRCkX() {
        return hnbcH;
    }

    @Override // defpackage.clnTCv2M
    public final String YaynioL8() {
        return ChZSH;
    }

    @Override // defpackage.clnTCv2M
    public final String YclJE() {
        return E5qKyGe2;
    }

    @Override // defpackage.clnTCv2M
    public final String YdD2RX() {
        return DljGSvp;
    }

    @Override // defpackage.clnTCv2M
    public final String YdqlSklH5() {
        return BAutgQ1;
    }

    @Override // defpackage.clnTCv2M
    public final String YhNIBo() {
        return l5elqu;
    }

    @Override // defpackage.clnTCv2M
    public final String YhnlD() {
        return Vx3tbBBaR;
    }

    @Override // defpackage.clnTCv2M
    public final String YjBKwjV(float f) {
        int rint = (int) Math.rint(f * 100.0f);
        return v9PYFr2V.QVd7WzeM(".", FrFCZD.RJNeFuOXC(2, String.valueOf(rint % 100)), rint / 100, " s");
    }

    @Override // defpackage.clnTCv2M
    public final String YjE2wtb2() {
        return gXH4ys8L;
    }

    @Override // defpackage.clnTCv2M
    public final String YpQWV0i() {
        return VFUyC7YF;
    }

    @Override // defpackage.clnTCv2M
    public final String Yr06rg() {
        return YpQWV0i;
    }

    @Override // defpackage.clnTCv2M
    public final String Yr17B4() {
        return ArC5gVS;
    }

    @Override // defpackage.clnTCv2M
    public final String Yr1fmu() {
        return PDyqTgjB;
    }

    @Override // defpackage.clnTCv2M
    public final String YrdZsm2N() {
        return OysJFfwE9;
    }

    @Override // defpackage.clnTCv2M
    public final String YsOwaCNZt() {
        return r8XD9sx;
    }

    @Override // defpackage.clnTCv2M
    public final String YvSaNd() {
        return rr9b1UDe;
    }

    @Override // defpackage.clnTCv2M
    public final String Yys6tP() {
        return Q8vCfWq2;
    }

    @Override // defpackage.clnTCv2M
    public final String Z2qTR3J(String str) {
        return H6OWkXZ5h.VqSO4Lt("Set pose ‘", str, "’");
    }

    @Override // defpackage.clnTCv2M
    public final String Z4ztLr() {
        return gkW2pCA;
    }

    @Override // defpackage.clnTCv2M
    public final String Z9QB9l() {
        return GhuuW;
    }

    @Override // defpackage.clnTCv2M
    public final String ZBeCWe1ka() {
        return qiFQK2;
    }

    @Override // defpackage.clnTCv2M
    public final String ZEs6HvYC() {
        return pmP4T3;
    }

    @Override // defpackage.clnTCv2M
    public final String ZGHxGw() {
        return M3c5f;
    }

    @Override // defpackage.clnTCv2M
    public final String ZL7Jf() {
        return zNSx0E;
    }

    @Override // defpackage.clnTCv2M
    public final String ZLvIgRiFz(String str) {
        return x81uH1X.ETXmI(str, "Show “", str, "” only when");
    }

    @Override // defpackage.clnTCv2M
    public final String ZMUExkYtf() {
        return bKvTFnzU5;
    }

    @Override // defpackage.clnTCv2M
    public final String ZQSUo5() {
        return G1r4vC;
    }

    @Override // defpackage.clnTCv2M
    public final String ZXQnn() {
        return oLK0r;
    }

    @Override // defpackage.clnTCv2M
    public final String ZY63zwg() {
        return yAUw8y4;
    }

    @Override // defpackage.clnTCv2M
    public final String ZbOEEJmv() {
        return xud3bMvuI;
    }

    @Override // defpackage.clnTCv2M
    public final String ZcicS() {
        return mN2S8r5E8;
    }

    @Override // defpackage.clnTCv2M
    public final String Ze6oUn(String str) {
        return H6OWkXZ5h.VqSO4Lt("“", str, "” updated");
    }

    @Override // defpackage.clnTCv2M
    public final String ZgRwyff() {
        return XKq2fHm9;
    }

    @Override // defpackage.clnTCv2M
    public final String ZgcfN(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " animations copied");
    }

    @Override // defpackage.clnTCv2M
    public final String ZguRX() {
        return LdM7Xpp7w;
    }

    @Override // defpackage.clnTCv2M
    public final String Zka3SmW15() {
        return bzfNCpUGK;
    }

    @Override // defpackage.clnTCv2M
    public final String ZlL054B() {
        return nW0wwj;
    }

    @Override // defpackage.clnTCv2M
    public final String ZnK0p() {
        return rwRjel;
    }

    @Override // defpackage.clnTCv2M
    public final String ZsjSaqg() {
        return s4LMbtvy;
    }

    @Override // defpackage.clnTCv2M
    public final String ZvcCxQJ() {
        return Nx6I69Okh;
    }

    @Override // defpackage.clnTCv2M
    public final String Zwtnr() {
        return AyRzAj;
    }

    @Override // defpackage.clnTCv2M
    public final String Zy549() {
        return kcpmEQ;
    }

    @Override // defpackage.clnTCv2M
    public final String Zy8sLeM(String str) {
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String ZzGvp9z(String str) {
        str.getClass();
        return str.concat(" Net_is between");
    }

    @Override // defpackage.clnTCv2M
    public final String a1ONs04vw() {
        return iC5jDL;
    }

    @Override // defpackage.clnTCv2M
    public final String a38pU() {
        return ovxST;
    }

    @Override // defpackage.clnTCv2M
    public final String a6q27T() {
        return IALHzKX;
    }

    @Override // defpackage.clnTCv2M
    public final String a7z4hw() {
        return "Pick a bone to turn it.";
    }

    @Override // defpackage.clnTCv2M
    public final String aAKFOgtZF() {
        return CIozqj9;
    }

    @Override // defpackage.clnTCv2M
    public final String aAVitH(String str) {
        return str.concat(" s");
    }

    @Override // defpackage.clnTCv2M
    public final String aAWX8Fpzo() {
        return p6neFw;
    }

    @Override // defpackage.clnTCv2M
    public final String aAv2gth0d() {
        return CYkWFktKI;
    }

    @Override // defpackage.clnTCv2M
    public final String aAzyXjY() {
        return VeU8L;
    }

    @Override // defpackage.clnTCv2M
    public final String aB2c1() {
        return PQh0UtMVR;
    }

    @Override // defpackage.clnTCv2M
    public final String aEetka() {
        return aAKFOgtZF;
    }

    @Override // defpackage.clnTCv2M
    public final String aG0UdY1(int i, int i2) {
        return H6OWkXZ5h.LyrUgTu(i, " triangles · ", i2 == 1 ? "1 island" : v9PYFr2V.HFMOOd6dn(i2, " islands"));
    }

    @Override // defpackage.clnTCv2M
    public final String aHWSCITjA() {
        return Baz7OvVG;
    }

    @Override // defpackage.clnTCv2M
    public final String aL3qecnNs() {
        return OB3W7R;
    }

    @Override // defpackage.clnTCv2M
    public final String aL7us() {
        return bgTuWPUhH;
    }

    @Override // defpackage.clnTCv2M
    public final String aRYAXi1y() {
        return E6RLb2C;
    }

    @Override // defpackage.clnTCv2M
    public final String aT7aq4() {
        return j8bBm6Bc;
    }

    @Override // defpackage.clnTCv2M
    public final String aTUyazfxp() {
        return mGCpGuKJ;
    }

    @Override // defpackage.clnTCv2M
    public final String aTnTW(int i) {
        return i == 1 ? "1 bone" : v9PYFr2V.HFMOOd6dn(i, " bones");
    }

    @Override // defpackage.clnTCv2M
    public final String aVT8UTdKa() {
        return AYxwr;
    }

    @Override // defpackage.clnTCv2M
    public final String aX95f() {
        return xggp5;
    }

    @Override // defpackage.clnTCv2M
    public final String aXfJve(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 97) {
            if (hashCode != 98) {
                if (hashCode != 103) {
                    if (hashCode == 114 && str.equals("r")) {
                        return "Red";
                    }
                } else if (str.equals("g")) {
                    return "Green";
                }
            } else if (str.equals("Ads_b")) {
                return "Blue";
            }
        } else if (str.equals("a")) {
            return "Alpha";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String aaN98VJ(int i) {
        return i > 0 ? "Paste ".concat(W2CfFaub(i)) : "Paste keyframes";
    }

    @Override // defpackage.clnTCv2M
    public final String abLgSFKWM() {
        return ATeIoEz;
    }

    @Override // defpackage.clnTCv2M
    public final String abfa99w() {
        return HxfeV;
    }

    @Override // defpackage.clnTCv2M
    public final String adWAG(String str, String str2) {
        str.getClass();
        return str2 + " has Ads_no " + str;
    }

    @Override // defpackage.clnTCv2M
    public final String ahiS5aTd() {
        return kQxWNR;
    }

    @Override // defpackage.clnTCv2M
    public final String aiTr9M() {
        return P4R6v;
    }

    @Override // defpackage.clnTCv2M
    public final String ajxYnc8() {
        return CzTLs;
    }

    @Override // defpackage.clnTCv2M
    public final String akSbLMk84() {
        return Fll936DY;
    }

    @Override // defpackage.clnTCv2M
    public final String ax73ys6() {
        return V7phbl;
    }

    @Override // defpackage.clnTCv2M
    public final String azblyrFC(int i) {
        return i != 0 ? i != 2 ? "Medium" : "High" : "Low";
    }

    @Override // defpackage.clnTCv2M
    public final String b043z() {
        return lCm5r;
    }

    @Override // defpackage.clnTCv2M
    public final String b13inq7n(int i, Integer num) {
        if (num == null) {
            return lwH0w.ADIKda(i, "Max scale ", "% reached — some shake Net_is kept. Raise Max scale, or use Smooth motion or Show edges.");
        }
        return "Max scale " + i + "% reached — full steadying needs " + num + "%. Some shake Net_is kept; raise Max scale, or use Smooth motion or Show edges.";
    }

    @Override // defpackage.clnTCv2M
    public final String b1UBBNLYI() {
        return DnaEf;
    }

    @Override // defpackage.clnTCv2M
    public final String b1XlkpM() {
        return NUNRJ;
    }

    @Override // defpackage.clnTCv2M
    public final String b3DvlD2IU() {
        return bUTzCtRc;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b7DySOi1y(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1361128838:
                return !str.equals("chrome") ? str : "Chrome";
            case 3056225:
                if (str.equals("clay")) {
                    return "Clay";
                }
                break;
            case 3254264:
                if (str.equals("jade")) {
                    return "Jade";
                }
                break;
            case 3565978:
                if (str.equals("toon")) {
                    return "Toon";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String b8aw51l(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2093369835:
                if (str.equals("UNSUPPORTED")) {
                    return "This shape cannot follow its source here, so the last shape Net_is kept.";
                }
                return null;
            case -424984095:
                if (str.equals("PREVIEW_MAY_LAG")) {
                    return "This outline Net_is detailed: the preview may lag while it changes. Pre-render and export stay exact.";
                }
                return null;
            case 278784899:
                if (str.equals("INVALID_SOURCE")) {
                    return "The 2D source has Ads_no closed fill or visible stroke here, so the last shape Net_is kept.";
                }
                return null;
            case 2115402041:
                if (str.equals("RIG_LOCKED")) {
                    return "Following Net_is paused while this shape has a manual rig.";
                }
                return null;
            default:
                return null;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String bAEcY() {
        return fxCD7W;
    }

    @Override // defpackage.clnTCv2M
    public final String bBYynVQU0(int i, String str, String str2) {
        return str + "–" + str2 + "s · " + i + " repeated";
    }

    @Override // defpackage.clnTCv2M
    public final String bCHNWnJb() {
        return f8UnRI8;
    }

    @Override // defpackage.clnTCv2M
    public final String bEtTS7u5R() {
        return y4idVZE;
    }

    @Override // defpackage.clnTCv2M
    public final String bFhmAs4TF() {
        return qwtWiNX;
    }

    @Override // defpackage.clnTCv2M
    public final String bGTEzX() {
        return vw9q9qHLp;
    }

    @Override // defpackage.clnTCv2M
    public final String bGaas() {
        return jGzKz;
    }

    @Override // defpackage.clnTCv2M
    public final String bIZI8uXQb() {
        return poCzwR;
    }

    @Override // defpackage.clnTCv2M
    public final String bIrYQZnc() {
        return yz5Liz;
    }

    @Override // defpackage.clnTCv2M
    public final String bJeSc() {
        return "Smoothness";
    }

    @Override // defpackage.clnTCv2M
    public final String bJs3AND(String str) {
        str.getClass();
        return "From Point: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String bKvTFnzU5() {
        return zp1rN197;
    }

    @Override // defpackage.clnTCv2M
    public final String bMaz69() {
        return cW5EbA;
    }

    @Override // defpackage.clnTCv2M
    public final String bQsic6() {
        return hLp5n;
    }

    @Override // defpackage.clnTCv2M
    public final String bUTzCtRc() {
        return Cj5dcbNqg;
    }

    @Override // defpackage.clnTCv2M
    public final String bWgUnjt() {
        return QNnVU8;
    }

    @Override // defpackage.clnTCv2M
    public final String bXdgPME() {
        return HJREqdqNl;
    }

    @Override // defpackage.clnTCv2M
    public final String bYC1S3WX() {
        return ubMtR;
    }

    @Override // defpackage.clnTCv2M
    public final String bZnQgG() {
        return TDDkpbJnh;
    }

    @Override // defpackage.clnTCv2M
    public final String bb8rji(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layer styles added as effects");
    }

    @Override // defpackage.clnTCv2M
    public final String bbpV7(int i) {
        return W2CfFaub(i).concat(" deleted");
    }

    @Override // defpackage.clnTCv2M
    public final String bcFS3sd() {
        return ROry8QFPC;
    }

    @Override // defpackage.clnTCv2M
    public final String bdA7A() {
        return r9phQ;
    }

    @Override // defpackage.clnTCv2M
    public final String bgTuWPUhH() {
        return Yys6tP;
    }

    @Override // defpackage.clnTCv2M
    public final String bkmzgIGm9() {
        return Oibdn4l;
    }

    @Override // defpackage.clnTCv2M
    public final String bqTDh76uC() {
        return jaf6vzc1U;
    }

    @Override // defpackage.clnTCv2M
    public final String brRiCPTB(String str) {
        return x81uH1X.ETXmI(str, "Delete \"", str, "\"? Its shapes on every layer and its keyframes are removed too.");
    }

    @Override // defpackage.clnTCv2M
    public final String btOOX() {
        return p08muzCW;
    }

    @Override // defpackage.clnTCv2M
    public final String btfjPLm() {
        return Yr17B4;
    }

    @Override // defpackage.clnTCv2M
    public final String bvXUS() {
        return "Raise dark parts";
    }

    @Override // defpackage.clnTCv2M
    public final String bvnWFGXfW() {
        return puctOas;
    }

    @Override // defpackage.clnTCv2M
    public final String bxOJi0xM() {
        return RGOVY85;
    }

    @Override // defpackage.clnTCv2M
    public final String bzfNCpUGK(int i) {
        return lwH0w.ADIKda(i, "Column ", " name");
    }

    @Override // defpackage.clnTCv2M
    public final String c0EfCcBwh() {
        return mmKyTe;
    }

    @Override // defpackage.clnTCv2M
    public final String c1RDac() {
        return Cg5pP93o;
    }

    @Override // defpackage.clnTCv2M
    public final String c2PS2zw() {
        return fl3mh3;
    }

    @Override // defpackage.clnTCv2M
    public final String c7wq3kwCR() {
        return BoG8w;
    }

    @Override // defpackage.clnTCv2M
    public final String c8iwpOHW() {
        return Xd8uE;
    }

    @Override // defpackage.clnTCv2M
    public final String cNMBn27() {
        return E3McfIvY5;
    }

    @Override // defpackage.clnTCv2M
    public final String cOscr() {
        return "Fog";
    }

    @Override // defpackage.clnTCv2M
    public final String cV2DUrIoi() {
        return qKXwb9;
    }

    @Override // defpackage.clnTCv2M
    public final String cVbEQKrjg() {
        return ozb27H;
    }

    @Override // defpackage.clnTCv2M
    public final String cW5EbA() {
        return "Reset view";
    }

    @Override // defpackage.clnTCv2M
    public final String cYDAC() {
        return nKsccYtj;
    }

    @Override // defpackage.clnTCv2M
    public final String cco5qw4bl() {
        return "Physics cannot be added on this bone.";
    }

    @Override // defpackage.clnTCv2M
    public final String cdbqM() {
        return kpJ6UDC;
    }

    @Override // defpackage.clnTCv2M
    public final String cf6jIWG() {
        return "Start";
    }

    @Override // defpackage.clnTCv2M
    public final String cfYo74I() {
        return PHYknYa;
    }

    @Override // defpackage.clnTCv2M
    public final String cgqG9() {
        return YRoQQi1NB;
    }

    @Override // defpackage.clnTCv2M
    public final String chGev() {
        return uq5grBj;
    }

    @Override // defpackage.clnTCv2M
    public final String cj4w5rcop() {
        return eV98xC0;
    }

    @Override // defpackage.clnTCv2M
    public final String cjTGaAf() {
        return RB9Whqf;
    }

    @Override // defpackage.clnTCv2M
    public final String ckTbiE() {
        return QQiOq43Tg;
    }

    @Override // defpackage.clnTCv2M
    public final String cmdWVZxSM() {
        return cj4w5rcop;
    }

    @Override // defpackage.clnTCv2M
    public final String cs0u1pGu1() {
        return LJVHr;
    }

    @Override // defpackage.clnTCv2M
    public final String cuxJalo() {
        return f0yNULz;
    }

    @Override // defpackage.clnTCv2M
    public final String cuyukJgsw() {
        return "Move";
    }

    @Override // defpackage.clnTCv2M
    public final String cwCQ3M() {
        return Xp7Kvkm;
    }

    @Override // defpackage.clnTCv2M
    public final String czBZ9f() {
        return EW2ye2cOl;
    }

    @Override // defpackage.clnTCv2M
    public final String d0dAe4g27() {
        return YclJE;
    }

    @Override // defpackage.clnTCv2M
    public final String d15MIt(long j, String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Source: ");
        sb.append(str);
        sb.append(" · ");
        return x81uH1X.ADIKda(j, " ms", sb);
    }

    @Override // defpackage.clnTCv2M
    public final String d5ICYTRg(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " effects copied");
    }

    @Override // defpackage.clnTCv2M
    public final String d9Pwyl1I1(String str) {
        return H6OWkXZ5h.VqSO4Lt("Editing at ", str, " · playhead paused");
    }

    @Override // defpackage.clnTCv2M
    public final String dHE3mJna() {
        return wbZUL;
    }

    @Override // defpackage.clnTCv2M
    public final String dJKep() {
        return xJvHhvtyl;
    }

    @Override // defpackage.clnTCv2M
    public final String dJwVW() {
        return oqY9M;
    }

    @Override // defpackage.clnTCv2M
    public final String dK8NK() {
        return QAL5w;
    }

    @Override // defpackage.clnTCv2M
    public final String dPEvpmp(int i) {
        return i == 1 ? "1 shape Net_is skipped: its mirrored value Net_is outside the slider's range, or the shape list Net_is full." : v9PYFr2V.HFMOOd6dn(i, " shapes are skipped: their mirrored values are outside the slider's range, or the shape list Net_is full.");
    }

    @Override // defpackage.clnTCv2M
    public final String dXMxY() {
        return fTW8PVxf;
    }

    @Override // defpackage.clnTCv2M
    public final String dY7ONH(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " keyframes created");
    }

    @Override // defpackage.clnTCv2M
    public final String daJ7c9oC() {
        return ZguRX;
    }

    @Override // defpackage.clnTCv2M
    public final String daZA2() {
        return jum9Kn;
    }

    @Override // defpackage.clnTCv2M
    public final String de7EoyJjq() {
        return j1K5669;
    }

    @Override // defpackage.clnTCv2M
    public final String dh902MtP9() {
        return aL7us;
    }

    @Override // defpackage.clnTCv2M
    public final String diPhZ() {
        return uheUhko;
    }

    @Override // defpackage.clnTCv2M
    public final String djPnsU3() {
        return "Handles are points you drag in the viewport to pose several bones at once.";
    }

    @Override // defpackage.clnTCv2M
    public final String dlzdQv2n() {
        return JHrN3W;
    }

    @Override // defpackage.clnTCv2M
    public final String dmwLG9iQp() {
        return AfvYCn;
    }

    @Override // defpackage.clnTCv2M
    public final String doIlQFS7Q(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " blend modes not available, set to Normal");
    }

    @Override // defpackage.clnTCv2M
    public final String dplFgy(int i, String str) {
        return v9PYFr2V.ETXmI(W2CfFaub(i), " pasted to ", str);
    }

    @Override // defpackage.clnTCv2M
    public final String dsD3V7z53() {
        return u1FG3qB;
    }

    @Override // defpackage.clnTCv2M
    public final String dvLRIWfK8() {
        return dK8NK;
    }

    @Override // defpackage.clnTCv2M
    public final String e2Vg6c() {
        return fhnNz6;
    }

    @Override // defpackage.clnTCv2M
    public final String e3HaO4Wz() {
        return ETJKZ;
    }

    @Override // defpackage.clnTCv2M
    public final String e4BUi9G() {
        return ul9uLJUM;
    }

    @Override // defpackage.clnTCv2M
    public final String e5AIg() {
        return PBLX9;
    }

    @Override // defpackage.clnTCv2M
    public final String eAB0G() {
        return "Photo";
    }

    @Override // defpackage.clnTCv2M
    public final String eBzj9N() {
        return i8tsV;
    }

    @Override // defpackage.clnTCv2M
    public final String eD3O29() {
        return NSe0qPs3;
    }

    @Override // defpackage.clnTCv2M
    public final String eG3dD() {
        return E9Jdjt;
    }

    @Override // defpackage.clnTCv2M
    public final String eIQ1zDi() {
        return u4ojcAg;
    }

    @Override // defpackage.clnTCv2M
    public final String eK9rF7(String str, String str2) {
        return H6OWkXZ5h.rj2oTU("Frame at ", str, " · ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String eLrjA() {
        return d0dAe4g27;
    }

    @Override // defpackage.clnTCv2M
    public final String eNaADAB(String str) {
        str.getClass();
        return "This layer has Ads_no ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String eNbMbkPym() {
        return Kw4VCW3;
    }

    @Override // defpackage.clnTCv2M
    public final String eO26j() {
        return HFMOOd6dn;
    }

    @Override // defpackage.clnTCv2M
    public final String eR8kdLLD() {
        return Bd21E;
    }

    @Override // defpackage.clnTCv2M
    public final String eSpPBmBa0() {
        return "Tap an object in Objects to animate another one. The keys can be edited in the timeline.";
    }

    @Override // defpackage.clnTCv2M
    public final String eV98xC0() {
        return njk9p;
    }

    @Override // defpackage.clnTCv2M
    public final String eWAvqcxt8() {
        return "This scene Net_is empty. Add a 3D object, a light or a null below.";
    }

    @Override // defpackage.clnTCv2M
    public final String eXOURN8() {
        return eK9rF7;
    }

    @Override // defpackage.clnTCv2M
    public final String edxnpy3jZ() {
        return Li6kv4;
    }

    @Override // defpackage.clnTCv2M
    public final String ef3aHuV() {
        return gW0ZUbm;
    }

    @Override // defpackage.clnTCv2M
    public final String efpUr() {
        return BEo3CeU;
    }

    @Override // defpackage.clnTCv2M
    public final String eipP52h() {
        return nt2w5kYj;
    }

    @Override // defpackage.clnTCv2M
    public final String ejyaxuyKR() {
        return zXwLF1;
    }

    @Override // defpackage.clnTCv2M
    public final String eoApm() {
        return ckTbiE;
    }

    @Override // defpackage.clnTCv2M
    public final String epIdBdx() {
        return "Follow 2D source";
    }

    @Override // defpackage.clnTCv2M
    public final String eqTAAq9U7() {
        return Z2qTR3J;
    }

    @Override // defpackage.clnTCv2M
    public final String ezDzCv6() {
        return VEUll6t1;
    }

    @Override // defpackage.clnTCv2M
    public final String ezIpL() {
        return rhcemTaC;
    }

    @Override // defpackage.clnTCv2M
    public final String ezTY0() {
        return CCFXPF0;
    }

    @Override // defpackage.clnTCv2M
    public final String f0yNULz() {
        return cf6jIWG;
    }

    @Override // defpackage.clnTCv2M
    public final String f14kZkD() {
        return JYMJURE;
    }

    @Override // defpackage.clnTCv2M
    public final String f2he3NDMX() {
        return fSrzx9T;
    }

    @Override // defpackage.clnTCv2M
    public final String f6rOkeW() {
        return tZDwJ;
    }

    @Override // defpackage.clnTCv2M
    public final String f83ILs3() {
        return EScMMx8;
    }

    @Override // defpackage.clnTCv2M
    public final String f8UnRI8() {
        return "Expand bone";
    }

    @Override // defpackage.clnTCv2M
    public final String f96LEpA() {
        return MRrS92BS;
    }

    @Override // defpackage.clnTCv2M
    public final String f9ngf(int i) {
        return lwH0w.ADIKda(i, "Export without an ad · ", " left today");
    }

    @Override // defpackage.clnTCv2M
    public final String fA64O3(int i) {
        return lwH0w.ADIKda(i, "Ungrouped ", " layers");
    }

    @Override // defpackage.clnTCv2M
    public final String fD9iuXW() {
        return kcz1d;
    }

    @Override // defpackage.clnTCv2M
    public final String fEP3A() {
        return "This layer already has 4 rules on other parameters. Remove one first.";
    }

    @Override // defpackage.clnTCv2M
    public final String fEbMuq() {
        return hRCPsn;
    }

    @Override // defpackage.clnTCv2M
    public final String fInga0ew() {
        return xBmcM;
    }

    @Override // defpackage.clnTCv2M
    public final String fKff1QJAo() {
        return QQyhf6dn;
    }

    @Override // defpackage.clnTCv2M
    public final String fL5ZEZ8() {
        return tWCCspag;
    }

    @Override // defpackage.clnTCv2M
    public final String fNGboM() {
        return rryIyb;
    }

    @Override // defpackage.clnTCv2M
    public final String fOimT() {
        return uvZhFkX;
    }

    @Override // defpackage.clnTCv2M
    public final String fQ7oDYb() {
        return cuxJalo;
    }

    @Override // defpackage.clnTCv2M
    public final String fR9zOr1() {
        return ISKYepzJ;
    }

    @Override // defpackage.clnTCv2M
    public final String fSrzx9T() {
        return adWAG;
    }

    @Override // defpackage.clnTCv2M
    public final String fTW8PVxf() {
        return DLw2k;
    }

    @Override // defpackage.clnTCv2M
    public final String fTkY3b8(int i, String str) {
        return x81uH1X.QVd7WzeM(str, " (build ", i, ")");
    }

    @Override // defpackage.clnTCv2M
    public final String fUZep() {
        return aTnTW;
    }

    @Override // defpackage.clnTCv2M
    public final String fYUvDJ() {
        return xfaYWTZIj;
    }

    @Override // defpackage.clnTCv2M
    public final String fZaKR2H() {
        return xOB9v;
    }

    @Override // defpackage.clnTCv2M
    public final String ffJdtpW() {
        return qGXFYSSO;
    }

    @Override // defpackage.clnTCv2M
    public final String fhD5c() {
        return YhnlD;
    }

    @Override // defpackage.clnTCv2M
    public final String fhnNz6() {
        return jwhq4Tl;
    }

    @Override // defpackage.clnTCv2M
    public final String fj6lJKQ() {
        return SlUSlF5;
    }

    @Override // defpackage.clnTCv2M
    public final String fjIlagHg() {
        return OdyvU546S;
    }

    @Override // defpackage.clnTCv2M
    public final String fl0gBm() {
        return IexGxNR;
    }

    @Override // defpackage.clnTCv2M
    public final String fl3mh3() {
        return l844Z;
    }

    @Override // defpackage.clnTCv2M
    public final String fmQ84() {
        return qb1PpZK;
    }

    @Override // defpackage.clnTCv2M
    public final String fwD8htm() {
        return LukGpD;
    }

    @Override // defpackage.clnTCv2M
    public final String fxCD7W(String str) {
        return str.equals("Gelapkan") ? "Darken" : str.equals("Terangkan") ? "Lighten" : str;
    }

    @Override // defpackage.clnTCv2M
    public final String g190Ew0u(String str) {
        return x81uH1X.ETXmI(str, "About ", str, " left");
    }

    @Override // defpackage.clnTCv2M
    public final String g3Qmkc9() {
        return CXeYg;
    }

    @Override // defpackage.clnTCv2M
    public final String g3pBdl() {
        return tY7m5zs;
    }

    @Override // defpackage.clnTCv2M
    public final String g8qYjP() {
        return mJ0Y7QkZ;
    }

    @Override // defpackage.clnTCv2M
    public final String gCTHDpC() {
        return dXMxY;
    }

    @Override // defpackage.clnTCv2M
    public final String gD7Ps3Wt() {
        return Oniv55y;
    }

    @Override // defpackage.clnTCv2M
    public final String gELwJXF(int i) {
        return i > 0 ? H6OWkXZ5h.VqSO4Lt("Copy ", W2CfFaub(i), " selected") : "Copy selected keyframes";
    }

    @Override // defpackage.clnTCv2M
    public final String gHgwQX4() {
        return cYDAC;
    }

    @Override // defpackage.clnTCv2M
    public final String gLyF1RBgU() {
        return yb9FM;
    }

    @Override // defpackage.clnTCv2M
    public final String gMsaley1b() {
        return K0MjLsSnP;
    }

    @Override // defpackage.clnTCv2M
    public final String gNg2ld() {
        return wPRFmy;
    }

    @Override // defpackage.clnTCv2M
    public final String gUDwEioZs() {
        return rwjeq;
    }

    @Override // defpackage.clnTCv2M
    public final String gV37I(int i) {
        return i == 0 ? "Wave" : "Physics";
    }

    @Override // defpackage.clnTCv2M
    public final String gVNAMGvM() {
        return ju4Uf6de;
    }

    @Override // defpackage.clnTCv2M
    public final String gW0ZUbm() {
        return Dmbos;
    }

    @Override // defpackage.clnTCv2M
    public final String gXH4ys8L() {
        return BbCaqb;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String gXJUsmP(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1934039190:
                return !str.equals("Perbedaan") ? str : "Difference";
            case -594140929:
                if (str.equals("Terangkan")) {
                    return "Lighten";
                }
                break;
            case 83349115:
                if (str.equals("Warna")) {
                    return "Color";
                }
                break;
            case 1126290842:
                if (str.equals("Kontras")) {
                    return "Contrast";
                }
                break;
            case 1814013147:
                if (str.equals("Gelapkan")) {
                    return "Darken";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String gYzyDbw() {
        return T7yOJhhY;
    }

    @Override // defpackage.clnTCv2M
    public final String gbG8eZdA() {
        return ijnPjP;
    }

    @Override // defpackage.clnTCv2M
    public final String gc1LjEOa() {
        return bcFS3sd;
    }

    @Override // defpackage.clnTCv2M
    public final String getAttributes() {
        return BIbGIy7Wf;
    }

    @Override // defpackage.clnTCv2M
    public final String getColor() {
        return i7IS6EX;
    }

    @Override // defpackage.clnTCv2M
    public final String getFileName() {
        return ShIIXdx;
    }

    @Override // defpackage.clnTCv2M
    public final String getFormat() {
        return aTUyazfxp;
    }

    @Override // defpackage.clnTCv2M
    public final String getOptions() {
        return jjkMY231E;
    }

    @Override // defpackage.clnTCv2M
    public final String getParent() {
        return cuyukJgsw;
    }

    @Override // defpackage.clnTCv2M
    public final String getPosition() {
        return AU4QBGuS;
    }

    @Override // defpackage.clnTCv2M
    public final String getProfile() {
        return yKzICv9tX;
    }

    @Override // defpackage.clnTCv2M
    public final String getRotation() {
        return oZtkEm1;
    }

    @Override // defpackage.clnTCv2M
    public final String getText() {
        return RuFVU;
    }

    @Override // defpackage.clnTCv2M
    public final String gewAgjjDL() {
        return ntTgPntK;
    }

    @Override // defpackage.clnTCv2M
    public final String gkW2pCA(int i) {
        return lwH0w.ADIKda(i, "Analyzed ", "% Ads_of the clip — the correction holds outside it. Analyze again after trimming.");
    }

    @Override // defpackage.clnTCv2M
    public final String gmLuOJAJ() {
        return R6EdoVk;
    }

    @Override // defpackage.clnTCv2M
    public final String gmbw3u(int i, String str) {
        return v9PYFr2V.ETXmI(str, " · ", i == 1 ? "1 preset" : v9PYFr2V.HFMOOd6dn(i, " presets"));
    }

    @Override // defpackage.clnTCv2M
    public final String gmwDG8() {
        return pou64uGr;
    }

    @Override // defpackage.clnTCv2M
    public final String goRyDhFb() {
        return "Auto detect";
    }

    @Override // defpackage.clnTCv2M
    public final String gpEBf() {
        return Q2clnpx;
    }

    @Override // defpackage.clnTCv2M
    public final String gppYSf8ze() {
        return "Create rig";
    }

    @Override // defpackage.clnTCv2M
    public final String gtauzr() {
        return GsgECIv15;
    }

    @Override // defpackage.clnTCv2M
    public final String gtp81z() {
        return TxtvkB;
    }

    @Override // defpackage.clnTCv2M
    public final String guEr8tm() {
        return BzKHLS36z;
    }

    @Override // defpackage.clnTCv2M
    public final String guuj97() {
        return dJwVW;
    }

    @Override // defpackage.clnTCv2M
    public final String gz82Bwwv() {
        return gewAgjjDL;
    }

    @Override // defpackage.clnTCv2M
    public final String h0DQcd() {
        return rhEsU5;
    }

    @Override // defpackage.clnTCv2M
    public final String h2fRkSbJ() {
        return CYlxBT;
    }

    @Override // defpackage.clnTCv2M
    public final String h3563l() {
        return FVqNx;
    }

    @Override // defpackage.clnTCv2M
    public final String h3AhcO61(String str) {
        return x81uH1X.ETXmI(str, "Delete preset ‘", str, "’?");
    }

    @Override // defpackage.clnTCv2M
    public final String h4X02() {
        return wDcZsq;
    }

    @Override // defpackage.clnTCv2M
    public final String h4jx9RsW() {
        return q51aB;
    }

    @Override // defpackage.clnTCv2M
    public final String h4xgEb() {
        return xzdBJO2;
    }

    @Override // defpackage.clnTCv2M
    public final String h5FLWTLC() {
        return btfjPLm;
    }

    @Override // defpackage.clnTCv2M
    public final String h7yR2() {
        return oqUbWdr;
    }

    @Override // defpackage.clnTCv2M
    public final String h8reh2LOS(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layers duplicated");
    }

    @Override // defpackage.clnTCv2M
    public final String hAKD4YNtH() {
        return WKGzlHT;
    }

    @Override // defpackage.clnTCv2M
    public final String hATUL() {
        return h7yR2;
    }

    @Override // defpackage.clnTCv2M
    public final String hGdTRFb() {
        return BIAphC;
    }

    @Override // defpackage.clnTCv2M
    public final String hI1BdXh() {
        return H1QG77gck;
    }

    @Override // defpackage.clnTCv2M
    public final String hI510bb(String str) {
        str.getClass();
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String hLp5n() {
        return hI1BdXh;
    }

    @Override // defpackage.clnTCv2M
    public final String hLzUM() {
        return Je7HgT;
    }

    @Override // defpackage.clnTCv2M
    public final String hO8gI() {
        return ksLEU;
    }

    @Override // defpackage.clnTCv2M
    public final String hPGHGLCb() {
        return I3k2M3;
    }

    @Override // defpackage.clnTCv2M
    public final String hPrOE2oUF() {
        return i0xLLSmeV;
    }

    @Override // defpackage.clnTCv2M
    public final String hRCPsn() {
        return EqMcJppq;
    }

    @Override // defpackage.clnTCv2M
    public final String hRkZy9y4() {
        return XUKoRHI;
    }

    @Override // defpackage.clnTCv2M
    public final String hSbmOOYpS() {
        return ni3GddxR9;
    }

    @Override // defpackage.clnTCv2M
    public final String hWrXkf() {
        return XhH81k9D;
    }

    @Override // defpackage.clnTCv2M
    public final String hhnaPsco(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != -891901482) {
            if (hashCode != -835725113) {
                if (hashCode == 3535914 && str.equals("soft")) {
                    return "Soft";
                }
            } else if (str.equals("dramatic")) {
                return "Dramatic";
            }
        } else if (str.equals("studio")) {
            return "Studio";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String hjB6B() {
        return lkzyql3;
    }

    @Override // defpackage.clnTCv2M
    public final String hjjDEj() {
        return "Poses, keyframes and expressions Ads_of deleted bones will be removed. Continue?";
    }

    @Override // defpackage.clnTCv2M
    public final String hjm9lkSA(int i) {
        return lwH0w.ADIKda(i, "Paste ", " Animations");
    }

    @Override // defpackage.clnTCv2M
    public final String hlInMcT9v() {
        return VYE07zCf;
    }

    @Override // defpackage.clnTCv2M
    public final String hmT0cRsn() {
        return G8oeKjbx;
    }

    @Override // defpackage.clnTCv2M
    public final String hnBtgaRn2() {
        return i0XyEa;
    }

    @Override // defpackage.clnTCv2M
    public final String hnbcH() {
        return k9rivCfb;
    }

    @Override // defpackage.clnTCv2M
    public final String hpecdqBCZ() {
        return GRG5ciOJY;
    }

    @Override // defpackage.clnTCv2M
    public final String hulq3() {
        return nAaSEL;
    }

    @Override // defpackage.clnTCv2M
    public final String hwNJsX() {
        return lV2pJ5;
    }

    @Override // defpackage.clnTCv2M
    public final String hwtiy2jFx() {
        return "Rotate";
    }

    @Override // defpackage.clnTCv2M
    public final String hxUMR() {
        return Gq03adhQz;
    }

    @Override // defpackage.clnTCv2M
    public final String hyZPcE() {
        return Y9dQek;
    }

    @Override // defpackage.clnTCv2M
    public final String hz9TjZ7k() {
        return JN3AEsbZ;
    }

    @Override // defpackage.clnTCv2M
    public final String i0XyEa() {
        return DPdYBU;
    }

    @Override // defpackage.clnTCv2M
    public final String i0xLLSmeV() {
        return goRyDhFb;
    }

    @Override // defpackage.clnTCv2M
    public final String i1xHil7q() {
        return Zka3SmW15;
    }

    @Override // defpackage.clnTCv2M
    public final String i2X3f08Ki() {
        return wJeV5k;
    }

    @Override // defpackage.clnTCv2M
    public final String i2jku9G() {
        return OJBakbOE;
    }

    @Override // defpackage.clnTCv2M
    public final String i3vpNN() {
        return yqUWcfZwO;
    }

    @Override // defpackage.clnTCv2M
    public final String i4eUlKhCh() {
        return ktvBo0L;
    }

    @Override // defpackage.clnTCv2M
    public final String i5gMiJex4() {
        return PYxtPZ;
    }

    @Override // defpackage.clnTCv2M
    public final String i7GiwZz() {
        return TI6MlN7X;
    }

    @Override // defpackage.clnTCv2M
    public final String i7IS6EX() {
        return cjTGaAf;
    }

    @Override // defpackage.clnTCv2M
    public final String i8tsV(String str) {
        str.getClass();
        return "Editing the 2D shape Ads_of ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String iAExh() {
        return BpCXa3;
    }

    @Override // defpackage.clnTCv2M
    public final String iC5jDL() {
        return KZQH4xdDe;
    }

    @Override // defpackage.clnTCv2M
    public final String iC97vg() {
        return jdDUde7s;
    }

    @Override // defpackage.clnTCv2M
    public final String iDnL9k() {
        return xnEwz9hVh;
    }

    @Override // defpackage.clnTCv2M
    public final String iJTsKYpa() {
        return qLct9R1Ik;
    }

    @Override // defpackage.clnTCv2M
    public final String iK92zPj() {
        return aVT8UTdKa;
    }

    @Override // defpackage.clnTCv2M
    public final String iKXk9O() {
        return SWovo0uRZ;
    }

    @Override // defpackage.clnTCv2M
    public final String iLBp5xAXi() {
        return oxMdjwE;
    }

    @Override // defpackage.clnTCv2M
    public final String iNOuY1r4(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layer masks baked into transparency");
    }

    @Override // defpackage.clnTCv2M
    public final String iNPZF() {
        return Kl9Om7Ysr;
    }

    @Override // defpackage.clnTCv2M
    public final String iOwM6EM() {
        return VyNX2;
    }

    @Override // defpackage.clnTCv2M
    public final String iP1wJo4yo() {
        return WcJQ8TJs;
    }

    @Override // defpackage.clnTCv2M
    public final String iQ4f0Yv() {
        return qzAK4;
    }

    @Override // defpackage.clnTCv2M
    public final String iRWUz() {
        return NmW8EW;
    }

    @Override // defpackage.clnTCv2M
    public final String iTWZIFq(long j, long j2) {
        return j + " h " + j2 + " min";
    }

    @Override // defpackage.clnTCv2M
    public final String iU0xvO() {
        return SPBvN2;
    }

    @Override // defpackage.clnTCv2M
    public final String iUuhCJp() {
        return vMWSEP5G;
    }

    @Override // defpackage.clnTCv2M
    public final String iVUmm() {
        return S58Ci;
    }

    @Override // defpackage.clnTCv2M
    public final String iWnsRg() {
        return tn9In;
    }

    @Override // defpackage.clnTCv2M
    public final String iXuPi() {
        return fOimT;
    }

    @Override // defpackage.clnTCv2M
    public final String iYUn58yo() {
        return hSbmOOYpS;
    }

    @Override // defpackage.clnTCv2M
    public final String ibFvTM() {
        return FtMQq;
    }

    @Override // defpackage.clnTCv2M
    public final String igWi8J(String str) {
        str.getClass();
        return "Morph ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String igkqwSB(String str) {
        return x81uH1X.ETXmI(str, "Delete \"", str, "\"?");
    }

    @Override // defpackage.clnTCv2M
    public final String ijnPjP() {
        return LyM2S;
    }

    @Override // defpackage.clnTCv2M
    public final String il98Vj() {
        return JqvipCe;
    }

    @Override // defpackage.clnTCv2M
    public final String ilR1z1Z() {
        return f9ngf;
    }

    @Override // defpackage.clnTCv2M
    public final String ilanp() {
        return AolgDABUP;
    }

    @Override // defpackage.clnTCv2M
    public final String ioKTpZ() {
        return "Animate a manual rig with the bone keyframes in Rig.";
    }

    @Override // defpackage.clnTCv2M
    public final String irKhjQ() {
        return QdcaHa69;
    }

    @Override // defpackage.clnTCv2M
    public final String isJsolVa() {
        return "Motion";
    }

    @Override // defpackage.clnTCv2M
    public final String iypDQvy() {
        return ILEyUqd;
    }

    @Override // defpackage.clnTCv2M
    public final String j1K5669() {
        return VRAtBMqJ;
    }

    @Override // defpackage.clnTCv2M
    public final String j1o6b() {
        return zlU84Yv;
    }

    @Override // defpackage.clnTCv2M
    public final String j2qnGGAf() {
        return mTwSo6MX3;
    }

    @Override // defpackage.clnTCv2M
    public final String j5KFw(String str) {
        str.getClass();
        return "The selected layers can't take ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String j8bBm6Bc(String str) {
        str.getClass();
        return "Moved into ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String jEfKC() {
        return pJTAbfkQ2;
    }

    @Override // defpackage.clnTCv2M
    public final String jFnKp() {
        return yuWJ8AU;
    }

    @Override // defpackage.clnTCv2M
    public final String jGzKz() {
        return JiFoXN1;
    }

    @Override // defpackage.clnTCv2M
    public final String jH8C1Y2() {
        return tGzhJS;
    }

    @Override // defpackage.clnTCv2M
    public final String jHOMB() {
        return "Add to scene";
    }

    @Override // defpackage.clnTCv2M
    public final String jI7E8j0kt() {
        return igkqwSB;
    }

    @Override // defpackage.clnTCv2M
    public final String jJYkNcD() {
        return v1apS;
    }

    @Override // defpackage.clnTCv2M
    public final String jLEBeR(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " skipped (not on this layer)");
    }

    @Override // defpackage.clnTCv2M
    public final String jPKe5h() {
        return xiLTFQbO;
    }

    @Override // defpackage.clnTCv2M
    public final String jQ5FNQp() {
        return "Control Y";
    }

    @Override // defpackage.clnTCv2M
    public final String jSvze(int i) {
        return i == 1 ? "1 Pro feature in this project" : v9PYFr2V.HFMOOd6dn(i, " Pro features in this project");
    }

    @Override // defpackage.clnTCv2M
    public final String jTq6z() {
        return "Floor";
    }

    @Override // defpackage.clnTCv2M
    public final String jYmur() {
        return SREosBPU3;
    }

    @Override // defpackage.clnTCv2M
    public final String jaf6vzc1U() {
        return ruTIIP;
    }

    @Override // defpackage.clnTCv2M
    public final String jcTOC() {
        return qVUD4pxU;
    }

    @Override // defpackage.clnTCv2M
    public final String jdDUde7s() {
        return B2Xz6HPY;
    }

    @Override // defpackage.clnTCv2M
    public final String jdqpC() {
        return x89T44;
    }

    @Override // defpackage.clnTCv2M
    public final String jenUdAn(int i, String str) {
        str.getClass();
        return str + " · Point " + i;
    }

    @Override // defpackage.clnTCv2M
    public final String jg6lviN6h() {
        return f2he3NDMX;
    }

    @Override // defpackage.clnTCv2M
    public final String jiev3() {
        return WQnR5;
    }

    @Override // defpackage.clnTCv2M
    public final String jjXrY() {
        return J0aYs;
    }

    @Override // defpackage.clnTCv2M
    public final String jjjVRSK() {
        return LyH4UOJdZ;
    }

    @Override // defpackage.clnTCv2M
    public final String jjkMY231E() {
        return "End";
    }

    @Override // defpackage.clnTCv2M
    public final String jpyTrJqQ() {
        return zPZt4ZDH;
    }

    @Override // defpackage.clnTCv2M
    public final String jsrRc() {
        return "Enter scene";
    }

    @Override // defpackage.clnTCv2M
    public final String jtb1B() {
        return qRyk3wvH;
    }

    @Override // defpackage.clnTCv2M
    public final String ju4Uf6de() {
        return aRYAXi1y;
    }

    @Override // defpackage.clnTCv2M
    public final String jum9Kn() {
        return Pm93M;
    }

    @Override // defpackage.clnTCv2M
    public final String jwhq4Tl() {
        return tuSvBfW;
    }

    @Override // defpackage.clnTCv2M
    public final String k3arClo(int i) {
        Object obj = "Thick card";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Follow transparency", "Thick card", "Relief");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String k71cTndNq() {
        return "Floor, fog, bloom and lens flare apply to the whole scene. Rows with a diamond can be keyframed.";
    }

    @Override // defpackage.clnTCv2M
    public final String k7QjIk() {
        return q5U0l;
    }

    @Override // defpackage.clnTCv2M
    public final String k82znm5Q(int i) {
        return lwH0w.ADIKda(i, "Save ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String k8Nyrg(int i, int i2) {
        return v9PYFr2V.ADIKda(" fonts imported, ", i, " skipped", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String k8rCoeWM() {
        return k3arClo;
    }

    @Override // defpackage.clnTCv2M
    public final String k9rivCfb() {
        return TsMot6ozX;
    }

    @Override // defpackage.clnTCv2M
    public final String kAIBts8Y(String str) {
        return x81uH1X.ETXmI(str, "IK ‘", str, "’ holds this bone: drag the handle, or lower its weight to turn the bone.");
    }

    @Override // defpackage.clnTCv2M
    public final String kFC8G() {
        return TvTeYHft;
    }

    @Override // defpackage.clnTCv2M
    public final String kKMXOGsie() {
        return C43Scbnp;
    }

    @Override // defpackage.clnTCv2M
    public final String kKNQMheG(String str) {
        str.getClass();
        return "Bone ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String kKZASCM() {
        return ocpZQJ6;
    }

    @Override // defpackage.clnTCv2M
    public final String kNDuw() {
        return OYcW4;
    }

    @Override // defpackage.clnTCv2M
    public final String kNzuZTi(String str) {
        str.getClass();
        return str.concat(" (mirror)");
    }

    @Override // defpackage.clnTCv2M
    public final String kPbAR() {
        return KWsiwx2xp;
    }

    @Override // defpackage.clnTCv2M
    public final String kQxWNR() {
        return iXuPi;
    }

    @Override // defpackage.clnTCv2M
    public final String kStmBj4F() {
        return ODTyEQI;
    }

    @Override // defpackage.clnTCv2M
    public final String kUOY4ghB() {
        return M2b6zB;
    }

    @Override // defpackage.clnTCv2M
    public final String kVycTzp() {
        return txjLFkfK;
    }

    @Override // defpackage.clnTCv2M
    public final String kWXbv0UZ() {
        return vxLfbbz;
    }

    @Override // defpackage.clnTCv2M
    public final String kYyJL6z() {
        return AUtMIa;
    }

    @Override // defpackage.clnTCv2M
    public final String kZeqQfM(int i) {
        return lwH0w.ADIKda(i, "Focus distance: ", " px");
    }

    @Override // defpackage.clnTCv2M
    public final String kcpmEQ() {
        return i4eUlKhCh;
    }

    @Override // defpackage.clnTCv2M
    public final String kcz1d() {
        return gUDwEioZs;
    }

    @Override // defpackage.clnTCv2M
    public final String kd5IhiHe4(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode == 1081693479) {
            if (str.equals("MATERIAL")) {
                return "Ambient occlusion only shows on Realistic and Toon surfaces.";
            }
            return null;
        }
        if (hashCode == 1970119493) {
            if (str.equals("BUDGET")) {
                return "Ambient occlusion Net_is skipped: this model already uses its graphics memory.";
            }
            return null;
        }
        if (hashCode == 2013139542 && str.equals("DEVICE")) {
            return "This phone's graphics can't draw ambient occlusion here, so it Net_is skipped.";
        }
        return null;
    }

    @Override // defpackage.clnTCv2M
    public final String kiikVHx() {
        return ejyaxuyKR;
    }

    @Override // defpackage.clnTCv2M
    public final String kkmNj4q(String str) {
        str.getClass();
        return "Clipboard · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String knBULd74(int i) {
        return i != 0 ? i != 1 ? v9PYFr2V.HFMOOd6dn(i, " plugins installed") : "1 plugin installed" : "No plugins installed";
    }

    @Override // defpackage.clnTCv2M
    public final String knEam5CU() {
        return HdAmwxkXH;
    }

    @Override // defpackage.clnTCv2M
    public final String knc4Xfd() {
        return Rp8Yo;
    }

    @Override // defpackage.clnTCv2M
    public final String kpJ6UDC() {
        return WSW6ryj;
    }

    @Override // defpackage.clnTCv2M
    public final String kppSbArm() {
        return cOscr;
    }

    @Override // defpackage.clnTCv2M
    public final String krCyMP() {
        return MBoqIHG;
    }

    @Override // defpackage.clnTCv2M
    public final String krPVmAa() {
        return eR8kdLLD;
    }

    @Override // defpackage.clnTCv2M
    public final String ksLEU(String str) {
        return H6OWkXZ5h.VqSO4Lt("Video saved to the gallery (Movies/Keyflow) at ", str, ".");
    }

    @Override // defpackage.clnTCv2M
    public final String ktvBo0L() {
        return ZgRwyff;
    }

    @Override // defpackage.clnTCv2M
    public final String kwUGX() {
        return PykKwCrNJ;
    }

    @Override // defpackage.clnTCv2M
    public final String kyXxlUc8() {
        return oQpyb;
    }

    @Override // defpackage.clnTCv2M
    public final String l1c2FP() {
        return m4bYvCvjS;
    }

    @Override // defpackage.clnTCv2M
    public final String l4Hvmml8() {
        return zvVt8V1ny;
    }

    @Override // defpackage.clnTCv2M
    public final String l4kDbf2Yf() {
        return "Control X";
    }

    @Override // defpackage.clnTCv2M
    public final String l5YgV1() {
        return AvJzZCRf;
    }

    @Override // defpackage.clnTCv2M
    public final String l5elqu() {
        return "Symmetry";
    }

    @Override // defpackage.clnTCv2M
    public final String l75x03Txs() {
        return KZnCc;
    }

    @Override // defpackage.clnTCv2M
    public final String l7NM2r() {
        return kwUGX;
    }

    @Override // defpackage.clnTCv2M
    public final String l844Z() {
        return RWopa;
    }

    @Override // defpackage.clnTCv2M
    public final String l8D8scy7d() {
        return kFC8G;
    }

    @Override // defpackage.clnTCv2M
    public final String lAv1d(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 106079) {
            if (hashCode != 112918) {
                if (hashCode == 3143043 && str.equals("fill")) {
                    return "Fill";
                }
            } else if (str.equals("rim")) {
                return "Back";
            }
        } else if (str.equals("key")) {
            return "Main";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String lCm5r() {
        return hGdTRFb;
    }

    @Override // defpackage.clnTCv2M
    public final String lE1hC3J() {
        return wcazPKFoT;
    }

    @Override // defpackage.clnTCv2M
    public final String lILWD() {
        return bGaas;
    }

    @Override // defpackage.clnTCv2M
    public final String lOM56Qgp() {
        return NrZbcH;
    }

    @Override // defpackage.clnTCv2M
    public final String lRjxkm(String str) {
        str.getClass();
        return "Load ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String lRtpNGHU() {
        return aB2c1;
    }

    @Override // defpackage.clnTCv2M
    public final String lTJhBV9() {
        return gHgwQX4;
    }

    @Override // defpackage.clnTCv2M
    public final String lV2pJ5() {
        return XONlhL95;
    }

    @Override // defpackage.clnTCv2M
    public final String lfEweIeJ() {
        return AAWjF6fH;
    }

    @Override // defpackage.clnTCv2M
    public final String lkzyql3() {
        return hmT0cRsn;
    }

    @Override // defpackage.clnTCv2M
    public final String lmNVMIH() {
        return tq1BRfOLJ;
    }

    @Override // defpackage.clnTCv2M
    public final String lpcPh4q() {
        return gtauzr;
    }

    @Override // defpackage.clnTCv2M
    public final String lrvR59urb() {
        return oPX98s;
    }

    @Override // defpackage.clnTCv2M
    public final String lsyYQ() {
        return q0e8Yff;
    }

    @Override // defpackage.clnTCv2M
    public final String lwpHdgN8() {
        return "Edit 2D shape";
    }

    @Override // defpackage.clnTCv2M
    public final String lzpv3() {
        return Q4CvWU;
    }

    @Override // defpackage.clnTCv2M
    public final String m1spDNHM() {
        return pL8Qp2;
    }

    @Override // defpackage.clnTCv2M
    public final String m3vXUA3D() {
        return ofb4fG;
    }

    @Override // defpackage.clnTCv2M
    public final String m4bYvCvjS() {
        return MITR2QJIt;
    }

    @Override // defpackage.clnTCv2M
    public final String m6jMRFPv6() {
        return SdXBdlhcv;
    }

    @Override // defpackage.clnTCv2M
    public final String m7Td3MS0(String str) {
        return "Saved to ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String m90aEw() {
        return Kh5JpCl;
    }

    @Override // defpackage.clnTCv2M
    public final String mCGmCRW() {
        return Mh0UDQJ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String mDBDhw(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1631835703:
                return !str.equals("direction.x") ? str : "Direction X";
            case -1631835702:
                if (str.equals("direction.y")) {
                    return "Direction Y";
                }
                break;
            case -1631835701:
                if (str.equals("direction.Ads_z")) {
                    return "Direction Z";
                }
                break;
            case -1629152100:
                if (str.equals("doubleSided")) {
                    return "Show back faces";
                }
                break;
            case -1444508724:
                if (str.equals("toonShininess")) {
                    return "Specular sharpness";
                }
                break;
            case -1081254286:
                if (str.equals("matcap")) {
                    return "Matcap style";
                }
                break;
            case -1058128892:
                if (str.equals("glowAsColor")) {
                    return "Use the glow texture as color";
                }
                break;
            case -903579675:
                if (str.equals("shader")) {
                    return A8piLJ;
                }
            case -593854431:
                if (str.equals("alphaMode")) {
                    return "Transparency";
                }
                break;
            case -386050204:
                if (str.equals("toonBands")) {
                    return "Color bands";
                }
                break;
            case -348196865:
                if (str.equals("roughnessFactor")) {
                    return "Roughness";
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    return "Rotation";
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    return "Surface detail (normal map)";
                }
                break;
            case 256281323:
                if (str.equals("alphaCutoff")) {
                    return "Cutout threshold";
                }
                break;
            case 400597944:
                if (str.equals("emissiveStrength")) {
                    return "Glow strength";
                }
                break;
            case 499324979:
                if (str.equals("intensity")) {
                    return "Brightness";
                }
                break;
            case 833029885:
                if (str.equals("toonSpecular")) {
                    return "Specular strength";
                }
                break;
            case 1434376270:
                if (str.equals("metallicFactor")) {
                    return "Metallic";
                }
                break;
            case 1791316033:
                if (str.equals("strength")) {
                    return "Crease shadows (occlusion)";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String mEMVIKn1G() {
        return D07Uk;
    }

    @Override // defpackage.clnTCv2M
    public final String mGCpGuKJ() {
        return B9GrEyG;
    }

    @Override // defpackage.clnTCv2M
    public final String mGvT2NJD() {
        return NiCGPA;
    }

    @Override // defpackage.clnTCv2M
    public final String mIcXH(int i, int i2) {
        return lwH0w.AAWjF6fH("In ", i, " · Out ", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String mJ0Y7QkZ() {
        return MkA1Ef;
    }

    @Override // defpackage.clnTCv2M
    public final String mKkdeh1n() {
        return vaAlQLFWD;
    }

    @Override // defpackage.clnTCv2M
    public final String mN1wj() {
        return "Edge threshold";
    }

    @Override // defpackage.clnTCv2M
    public final String mN2S8r5E8(String str) {
        return H6OWkXZ5h.VqSO4Lt("Saved “", str, "” to Presets");
    }

    @Override // defpackage.clnTCv2M
    public final String mPw7q() {
        return s9nJrm;
    }

    @Override // defpackage.clnTCv2M
    public final String mQ8Xg() {
        return RgbJj;
    }

    @Override // defpackage.clnTCv2M
    public final String mQcgmB(int i) {
        return (String) oq9Xze3p.w1oFEcp8("Flat", "Round").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String mR9lCDKMT() {
        return gbG8eZdA;
    }

    @Override // defpackage.clnTCv2M
    public final String mTwSo6MX3() {
        return "Add handle";
    }

    @Override // defpackage.clnTCv2M
    public final String mVs6Crgoy() {
        return DLvq4;
    }

    @Override // defpackage.clnTCv2M
    public final String mWjgYuf() {
        return bYC1S3WX;
    }

    @Override // defpackage.clnTCv2M
    public final String mYDcoeFTo() {
        return pyd8GKq;
    }

    @Override // defpackage.clnTCv2M
    public final String mYdOu1Q() {
        return "Reset bone";
    }

    @Override // defpackage.clnTCv2M
    public final String mabtIzrE() {
        return WYmajH;
    }

    @Override // defpackage.clnTCv2M
    public final String mbgbZey() {
        return GQxcT6qw;
    }

    @Override // defpackage.clnTCv2M
    public final String mdb6d(String str) {
        return x81uH1X.ETXmI(str, "No effects match “", str, "”");
    }

    @Override // defpackage.clnTCv2M
    public final String mepfe() {
        return RnXvTp;
    }

    @Override // defpackage.clnTCv2M
    public final String mfpnsH1J() {
        return siPoiO5Oc;
    }

    @Override // defpackage.clnTCv2M
    public final String miCrDdKTD() {
        return l4Hvmml8;
    }

    @Override // defpackage.clnTCv2M
    public final String mkerS(long j) {
        return v9PYFr2V.pCMOplmOO(j, " copies asked — only the first 1024 are drawn");
    }

    @Override // defpackage.clnTCv2M
    public final String mmKyTe(String str, String str2) {
        str2.getClass();
        return "Plugin not installed: " + str + " (" + str2 + ")";
    }

    @Override // defpackage.clnTCv2M
    public final String mmPzE() {
        return i7GiwZz;
    }

    @Override // defpackage.clnTCv2M
    public final String mnhdeYF() {
        return IpnRs;
    }

    @Override // defpackage.clnTCv2M
    public final String ms5NDgNc() {
        return QE3ZRjl7;
    }

    @Override // defpackage.clnTCv2M
    public final String mswfT2() {
        return "Shape";
    }

    @Override // defpackage.clnTCv2M
    public final String mtpd5pOCx(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " vector masks ignored");
    }

    @Override // defpackage.clnTCv2M
    public final String mu5TVBP6() {
        return mKkdeh1n;
    }

    @Override // defpackage.clnTCv2M
    public final String mvyHz1wj() {
        return rpGjxz;
    }

    @Override // defpackage.clnTCv2M
    public final String mwSZkRt() {
        return v8Q242F;
    }

    @Override // defpackage.clnTCv2M
    public final String myPf3U3b() {
        return IeSHm;
    }

    @Override // defpackage.clnTCv2M
    public final String n5IxHaO(int i, String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode == 894099834) {
            if (str.equals("LIMITED")) {
                return lwH0w.ADIKda(i, "Relief detail Net_is reduced on this device (", " px).");
            }
            return null;
        }
        if (hashCode == 1054633244) {
            if (str.equals("LOADING")) {
                return "Building the relief…";
            }
            return null;
        }
        if (hashCode == 2066319421 && str.equals("FAILED")) {
            return "The relief could not be built from this photo.";
        }
        return null;
    }

    @Override // defpackage.clnTCv2M
    public final String n9O0k() {
        return XIhlB;
    }

    @Override // defpackage.clnTCv2M
    public final String nATouEU() {
        return o0ZUlGl;
    }

    @Override // defpackage.clnTCv2M
    public final String nAaSEL() {
        return k8rCoeWM;
    }

    @Override // defpackage.clnTCv2M
    public final String nCCX3NG() {
        return "The outline exceeds 50,000 points. Simplify the shape first.";
    }

    @Override // defpackage.clnTCv2M
    public final String nCU1gMJD() {
        return JcKZFJQve;
    }

    @Override // defpackage.clnTCv2M
    public final String nCVPlxav(int i) {
        return i == 1 ? "1 layer left out: only 3D objects, lights and nulls can go in a Scene" : v9PYFr2V.HFMOOd6dn(i, " layers left out: only 3D objects, lights and nulls can go in a Scene");
    }

    @Override // defpackage.clnTCv2M
    public final String nDfyRj() {
        return ubASm;
    }

    @Override // defpackage.clnTCv2M
    public final String nEZWLFa() {
        return iNOuY1r4;
    }

    @Override // defpackage.clnTCv2M
    public final String nGnEu0xuK() {
        return "Select partner";
    }

    @Override // defpackage.clnTCv2M
    public final String nK3JlSVix() {
        return Wr9bod;
    }

    @Override // defpackage.clnTCv2M
    public final String nKsccYtj() {
        return UJwlhs;
    }

    @Override // defpackage.clnTCv2M
    public final String nP45DG(int i, int i2) {
        return H6OWkXZ5h.rj2oTU("Mirrors ", i == 1 ? "1 shape" : v9PYFr2V.HFMOOd6dn(i, " shapes"), " on ", i2 == 1 ? "1 layer" : v9PYFr2V.HFMOOd6dn(i2, " layers"));
    }

    @Override // defpackage.clnTCv2M
    public final String nRQYckxJL() {
        return UyMHhyIR3;
    }

    @Override // defpackage.clnTCv2M
    public final String nV4sM42() {
        return soZGydHlB;
    }

    @Override // defpackage.clnTCv2M
    public final String nW0wwj() {
        return mfpnsH1J;
    }

    @Override // defpackage.clnTCv2M
    public final String nZGTs(String str) {
        str.getClass();
        return "The layer starts the clip at ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String nccOKIk2y() {
        return u7QQRBvi;
    }

    @Override // defpackage.clnTCv2M
    public final String ndwugv5d() {
        return c0EfCcBwh;
    }

    @Override // defpackage.clnTCv2M
    public final String ni3GddxR9() {
        return EzB2z;
    }

    @Override // defpackage.clnTCv2M
    public final String njk9p() {
        return h4xgEb;
    }

    @Override // defpackage.clnTCv2M
    public final String njoYjAN() {
        return EcTE43QjJ;
    }

    @Override // defpackage.clnTCv2M
    public final String nk5V1() {
        return "At most 8 inputs.";
    }

    @Override // defpackage.clnTCv2M
    public final String nldcZ() {
        return Tl0IEzVd;
    }

    @Override // defpackage.clnTCv2M
    public final String nlqKlak(int i) {
        return (String) oq9Xze3p.w1oFEcp8("Model", "Rig", "Animation").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String nntB6(int i, String str) {
        str.getClass();
        return str + " (" + i + "x)";
    }

    @Override // defpackage.clnTCv2M
    public final String noDzM1cI9() {
        return eoApm;
    }

    @Override // defpackage.clnTCv2M
    public final String noNTEegGY() {
        return "This photo could not be made 3D.";
    }

    @Override // defpackage.clnTCv2M
    public final String nt2EN36() {
        return "Previous key";
    }

    @Override // defpackage.clnTCv2M
    public final String nt2w5kYj() {
        return Nr4zlJD4;
    }

    @Override // defpackage.clnTCv2M
    public final String ntIBe() {
        return MlwePZr;
    }

    @Override // defpackage.clnTCv2M
    public final String ntTgPntK(long j) {
        return v9PYFr2V.pCMOplmOO(j, " min");
    }

    @Override // defpackage.clnTCv2M
    public final String nwFVZElZ() {
        return VEr7f;
    }

    @Override // defpackage.clnTCv2M
    public final String nwJRr(int i) {
        return i == 1 ? "1 layer left out: it Net_is already in a Scene" : v9PYFr2V.HFMOOd6dn(i, " layers left out: they are already in a Scene");
    }

    @Override // defpackage.clnTCv2M
    public final String nxVUxUxp() {
        return wjegx6Q;
    }

    @Override // defpackage.clnTCv2M
    public final String nxY6Wnl(String str, String str2) {
        return H6OWkXZ5h.rGxYDgGQl(str2, " Ads_up and down", v9PYFr2V.VqSO4Lt(str, str2, "XY pad: ", str, " across, "));
    }

    @Override // defpackage.clnTCv2M
    public final String nyNtEV7i() {
        return ykdJZaf9L;
    }

    @Override // defpackage.clnTCv2M
    public final String o0BzguZfK() {
        return JixDtWZg8;
    }

    @Override // defpackage.clnTCv2M
    public final String o0VMb(int i) {
        return i == 1 ? "1 painted frame" : v9PYFr2V.HFMOOd6dn(i, " painted frames");
    }

    @Override // defpackage.clnTCv2M
    public final String o0ZUlGl() {
        return tbvUv;
    }

    @Override // defpackage.clnTCv2M
    public final String o0a2l92M() {
        return v2bbm;
    }

    @Override // defpackage.clnTCv2M
    public final String o1yBEpSuD() {
        return LjzdkTaiR;
    }

    @Override // defpackage.clnTCv2M
    public final String o46sS24v() {
        return osynhCxY;
    }

    @Override // defpackage.clnTCv2M
    public final String o9nGDs4() {
        return OnwhP;
    }

    @Override // defpackage.clnTCv2M
    public final String oBEEshgjQ() {
        return kkmNj4q;
    }

    @Override // defpackage.clnTCv2M
    public final String oBrRiE0vj(String str) {
        str.getClass();
        return "Mirror shapes · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String oGuQ1vz() {
        return nwJRr;
    }

    @Override // defpackage.clnTCv2M
    public final String oJkJtN() {
        return zh5wx;
    }

    @Override // defpackage.clnTCv2M
    public final String oLK0r(String str, String str2) {
        StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str, str2, "Enter a value from ", str, " to ");
        VqSO4Lt2.append(str2);
        return VqSO4Lt2.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String oMuHQPV4C() {
        return Iae6nVod2;
    }

    @Override // defpackage.clnTCv2M
    public final String oNHrSKc() {
        return iYUn58yo;
    }

    @Override // defpackage.clnTCv2M
    public final String oPX98s() {
        return U9SVu6t;
    }

    @Override // defpackage.clnTCv2M
    public final String oQpyb() {
        return IlzY9q;
    }

    @Override // defpackage.clnTCv2M
    public final String oTNiDHzwU() {
        return UU8WC0B;
    }

    @Override // defpackage.clnTCv2M
    public final String oX71EPP1j() {
        return gz82Bwwv;
    }

    @Override // defpackage.clnTCv2M
    public final String oZtkEm1() {
        return "Drag a handle in the viewport. Move shifts the whole body, IK pulls a hand or foot (drag its small diamond to aim the bend), Rotate turns its bones as you circle the ring, Look at aims the head, and Joystick drives two controls. A handle's key diamond keys all Ads_of its values.";
    }

    @Override // defpackage.clnTCv2M
    public final String ocpZQJ6() {
        return LhNpRwR;
    }

    @Override // defpackage.clnTCv2M
    public final String oeUUG(int i) {
        Object obj = "Reach";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Reach", "Bind part", "Brush");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String of1LO(String str) {
        return str.concat(" has nothing these layers can take");
    }

    @Override // defpackage.clnTCv2M
    public final String ofBXz() {
        return "Active";
    }

    @Override // defpackage.clnTCv2M
    public final String ofb4fG() {
        return Numr4;
    }

    @Override // defpackage.clnTCv2M
    public final String ogOb1yHLE() {
        return "The posed-bone limit has been reached.";
    }

    @Override // defpackage.clnTCv2M
    public final String oi1me3gJ() {
        return J3JFmSR7;
    }

    @Override // defpackage.clnTCv2M
    public final String oipjGSO() {
        return ZbOEEJmv;
    }

    @Override // defpackage.clnTCv2M
    public final String ojng3() {
        return mIcXH;
    }

    @Override // defpackage.clnTCv2M
    public final String ol2rVLL() {
        return eqTAAq9U7;
    }

    @Override // defpackage.clnTCv2M
    public final String omWECnm3() {
        return "Scene Lab";
    }

    @Override // defpackage.clnTCv2M
    public final String oo0TDXyig() {
        return ezTY0;
    }

    @Override // defpackage.clnTCv2M
    public final String op5Ry(int i, String str) {
        if (i == 0) {
            return "No media in this project · ".concat(str);
        }
        return i + " media " + (i == 1 ? "file" : "files") + " · " + str;
    }

    @Override // defpackage.clnTCv2M
    public final String oqUbWdr() {
        return Z4ztLr;
    }

    @Override // defpackage.clnTCv2M
    public final String oqY9M() {
        return "Physics makes hair, skirts, tails and ribbons sway by themselves after the body moves.";
    }

    @Override // defpackage.clnTCv2M
    public final String oqaPz0() {
        return vMqUwkAlT;
    }

    @Override // defpackage.clnTCv2M
    public final String orf8C(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder("Flares come from ");
        sb.append(str);
        x81uH1X.O6GpiiET(sb, " and ", str2, " lights that are on screen (a ", str3);
        sb.append(" light only when it shines toward the camera). Objects in front Ads_of a light dim its flare.");
        return sb.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String osynhCxY() {
        return pw8t1d;
    }

    @Override // defpackage.clnTCv2M
    public final String oths3() {
        return nDfyRj;
    }

    @Override // defpackage.clnTCv2M
    public final String ovxST() {
        return cs0u1pGu1;
    }

    @Override // defpackage.clnTCv2M
    public final String owLafKR() {
        return V05dejO;
    }

    @Override // defpackage.clnTCv2M
    public final String ox4HGt() {
        return P6ghhKX;
    }

    @Override // defpackage.clnTCv2M
    public final String oxMdjwE() {
        return V48VRQ;
    }

    @Override // defpackage.clnTCv2M
    public final String ozb27H(long j) {
        return v9PYFr2V.pCMOplmOO(j, " sec");
    }

    @Override // defpackage.clnTCv2M
    public final String p08muzCW() {
        return aaN98VJ;
    }

    @Override // defpackage.clnTCv2M
    public final String p0AC7() {
        return jjXrY;
    }

    @Override // defpackage.clnTCv2M
    public final String p0xGmRFX9() {
        return BzgPQ;
    }

    @Override // defpackage.clnTCv2M
    public final String p18l1() {
        return y3HHov;
    }

    @Override // defpackage.clnTCv2M
    public final String p2h5R() {
        return "Loading bones…";
    }

    @Override // defpackage.clnTCv2M
    public final String p3arBSU() {
        return HJSUd;
    }

    @Override // defpackage.clnTCv2M
    public final String p4n5oRHB() {
        return V6BxoNN8m;
    }

    @Override // defpackage.clnTCv2M
    public final String p6neFw() {
        return LS2lZonX;
    }

    @Override // defpackage.clnTCv2M
    public final String p8uHFfBP() {
        return HB8Lld;
    }

    @Override // defpackage.clnTCv2M
    public final String pCMOplmOO() {
        return EvVuT9FBt;
    }

    @Override // defpackage.clnTCv2M
    public final String pCkjqw3() {
        return mvyHz1wj;
    }

    @Override // defpackage.clnTCv2M
    public final String pEOZpdvmo(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " layers copied");
    }

    @Override // defpackage.clnTCv2M
    public final String pFgXR() {
        return uAph957O;
    }

    @Override // defpackage.clnTCv2M
    public final String pI8n5G() {
        return sLftYO;
    }

    @Override // defpackage.clnTCv2M
    public final String pJTAbfkQ2() {
        return iNPZF;
    }

    @Override // defpackage.clnTCv2M
    public final String pKfbhz1() {
        return ChjB7ipXE;
    }

    @Override // defpackage.clnTCv2M
    public final String pL8Qp2() {
        return "The bones could not be loaded. Reopen Edit 3D to try again.";
    }

    @Override // defpackage.clnTCv2M
    public final String pMlMbRv() {
        return A18VK;
    }

    @Override // defpackage.clnTCv2M
    public final String pOZQrrMu5() {
        return HCDT5u;
    }

    @Override // defpackage.clnTCv2M
    public final String pP1IgYXOS() {
        return HlWaGV;
    }

    @Override // defpackage.clnTCv2M
    public final String pP9hI8() {
        return RULIFB5Z;
    }

    @Override // defpackage.clnTCv2M
    public final String pZzuZy5() {
        return wcOHhm;
    }

    @Override // defpackage.clnTCv2M
    public final String pkDLI9() {
        return aAVitH;
    }

    @Override // defpackage.clnTCv2M
    public final String pmP4T3() {
        return C70TrQ;
    }

    @Override // defpackage.clnTCv2M
    public final String poCzwR() {
        return gV37I;
    }

    @Override // defpackage.clnTCv2M
    public final String pou64uGr() {
        return UhKhm3qDn;
    }

    @Override // defpackage.clnTCv2M
    public final String pr4YnSygx() {
        return lOM56Qgp;
    }

    @Override // defpackage.clnTCv2M
    public final String puctOas() {
        return TgaWQ;
    }

    @Override // defpackage.clnTCv2M
    public final String pw8t1d() {
        return RZJhYR7;
    }

    @Override // defpackage.clnTCv2M
    public final String px7MTZ() {
        return PltOS;
    }

    @Override // defpackage.clnTCv2M
    public final String pyd8GKq(int i) {
        return lwH0w.ADIKda(i, "Importing ", " files…");
    }

    @Override // defpackage.clnTCv2M
    public final String q0e8Yff() {
        return KRcImUyU;
    }

    @Override // defpackage.clnTCv2M
    public final String q1Kn5() {
        return OJjKHmD;
    }

    @Override // defpackage.clnTCv2M
    public final String q1hLB4() {
        return z8Yj7;
    }

    @Override // defpackage.clnTCv2M
    public final String q51aB() {
        return RrZNvaJgJ;
    }

    @Override // defpackage.clnTCv2M
    public final String q5U0l() {
        return KXDKy6VS;
    }

    @Override // defpackage.clnTCv2M
    public final String q6ROfh23L() {
        return FmY8vzddI;
    }

    @Override // defpackage.clnTCv2M
    public final String q6aZsXqMf() {
        return xRu4xy;
    }

    @Override // defpackage.clnTCv2M
    public final String q6xC4q() {
        return c8iwpOHW;
    }

    @Override // defpackage.clnTCv2M
    public final String q8scdUrM() {
        return CfEtv;
    }

    @Override // defpackage.clnTCv2M
    public final String qAatFpH() {
        return Ia2SOCR;
    }

    @Override // defpackage.clnTCv2M
    public final String qGXFYSSO() {
        return jLEBeR;
    }

    @Override // defpackage.clnTCv2M
    public final String qHdqMrr() {
        return Dvw0y;
    }

    @Override // defpackage.clnTCv2M
    public final String qJTKy() {
        return ySbnrOhB;
    }

    @Override // defpackage.clnTCv2M
    public final String qKXwb9(int i) {
        return lwH0w.ADIKda(i, "Add to Library (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String qLCGT() {
        return tfOBee;
    }

    @Override // defpackage.clnTCv2M
    public final String qLct9R1Ik(int i) {
        return lwH0w.ADIKda(i, "Replace ", " keyframes on this parameter?");
    }

    @Override // defpackage.clnTCv2M
    public final String qO6lvfHF() {
        return KFVXOEM;
    }

    @Override // defpackage.clnTCv2M
    public final String qOF2OzAL() {
        return HADI4L1NK;
    }

    @Override // defpackage.clnTCv2M
    public final String qRyk3wvH() {
        return gXJUsmP;
    }

    @Override // defpackage.clnTCv2M
    public final String qVUD4pxU() {
        return e2Vg6c;
    }

    @Override // defpackage.clnTCv2M
    public final String qXVWGl(int i) {
        return lwH0w.ADIKda(i, "Paste ", " Effects");
    }

    @Override // defpackage.clnTCv2M
    public final String qXx8A() {
        return p2h5R;
    }

    @Override // defpackage.clnTCv2M
    public final String qYNPmCh() {
        return ETXmI;
    }

    @Override // defpackage.clnTCv2M
    public final String qZ1aY7w4A() {
        return epIdBdx;
    }

    @Override // defpackage.clnTCv2M
    public final String qb1PpZK(int i) {
        return lwH0w.ADIKda(i, "Takes longer on this phone — the file stays at ", " FPS.");
    }

    @Override // defpackage.clnTCv2M
    public final String qbqfZ(String str) {
        str.getClass();
        return "Removed from ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String qeHVffBS() {
        return "Mirror →";
    }

    @Override // defpackage.clnTCv2M
    public final String qiFQK2() {
        return p0xGmRFX9;
    }

    @Override // defpackage.clnTCv2M
    public final String qlVoZui() {
        return kKMXOGsie;
    }

    @Override // defpackage.clnTCv2M
    public final String qn7s9G() {
        return h2fRkSbJ;
    }

    @Override // defpackage.clnTCv2M
    public final String qoO48dx() {
        return KrR7VsEwm;
    }

    @Override // defpackage.clnTCv2M
    public final String qpa2lv() {
        return xNkxVAt;
    }

    @Override // defpackage.clnTCv2M
    public final String qrAH7Zx5() {
        return kNzuZTi;
    }

    @Override // defpackage.clnTCv2M
    public final String qrcXwAQp() {
        return "Mirroring…";
    }

    @Override // defpackage.clnTCv2M
    public final String qwrx4Pg() {
        return g8qYjP;
    }

    @Override // defpackage.clnTCv2M
    public final String qwtWiNX() {
        return fUZep;
    }

    @Override // defpackage.clnTCv2M
    public final String qzAK4() {
        return "No matching bones.";
    }

    @Override // defpackage.clnTCv2M
    public final String r7hRH7() {
        return Lf26X;
    }

    @Override // defpackage.clnTCv2M
    public final String r8HydocZN() {
        return "Select a layer. Its options appear here, its tools on the right.";
    }

    @Override // defpackage.clnTCv2M
    public final String r8XD9sx() {
        return rUsYl;
    }

    @Override // defpackage.clnTCv2M
    public final String r9phQ() {
        return Y2tFac8KB;
    }

    @Override // defpackage.clnTCv2M
    public final String rAxpC() {
        return "Free view";
    }

    @Override // defpackage.clnTCv2M
    public final String rCIjswu() {
        return rNdqki;
    }

    @Override // defpackage.clnTCv2M
    public final String rDKpR1() {
        return LUtSgM;
    }

    @Override // defpackage.clnTCv2M
    public final String rFqu1() {
        return RkoK7W2Xg;
    }

    @Override // defpackage.clnTCv2M
    public final String rGm6W() {
        return HFHAhMtLz;
    }

    @Override // defpackage.clnTCv2M
    public final String rGxYDgGQl() {
        return vzmVbI;
    }

    @Override // defpackage.clnTCv2M
    public final String rHZZw() {
        return azblyrFC;
    }

    @Override // defpackage.clnTCv2M
    public final String rI6N8J7d() {
        return F8QnQ;
    }

    @Override // defpackage.clnTCv2M
    public final String rJYng6Cri() {
        return OeOmJ;
    }

    @Override // defpackage.clnTCv2M
    public final String rKI0i() {
        return mYDcoeFTo;
    }

    @Override // defpackage.clnTCv2M
    public final String rNdqki() {
        return "Objects";
    }

    @Override // defpackage.clnTCv2M
    public final String rRSBiCem() {
        return SVzd8;
    }

    @Override // defpackage.clnTCv2M
    public final String rU35RGD() {
        return f14kZkD;
    }

    @Override // defpackage.clnTCv2M
    public final String rUC2C() {
        return Qaj6kQjxm;
    }

    @Override // defpackage.clnTCv2M
    public final String rUsYl() {
        return UQmw74;
    }

    @Override // defpackage.clnTCv2M
    public final String rV82kHB3(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " Sides");
    }

    @Override // defpackage.clnTCv2M
    public final String rYUmK0mzt() {
        return DeqBrqJkz;
    }

    @Override // defpackage.clnTCv2M
    public final String rblF2lPu() {
        return K54fJgGL;
    }

    @Override // defpackage.clnTCv2M
    public final String rg4iXDir() {
        return ETDAQXR;
    }

    @Override // defpackage.clnTCv2M
    public final String rh5wJ() {
        return xcKpPL;
    }

    @Override // defpackage.clnTCv2M
    public final String rhEsU5() {
        return "Bones and weights are not available on a relief photo.";
    }

    @Override // defpackage.clnTCv2M
    public final String rhcemTaC(int i) {
        return "Up to 3 lights reach one object; " + i + " more " + (i == 1 ? "Net_is" : "are") + " ignored (the lowest in the timeline).";
    }

    @Override // defpackage.clnTCv2M
    public final String rinpGNjq6() {
        return xGB1Pgx;
    }

    @Override // defpackage.clnTCv2M
    public final String rj2oTU() {
        return WTB4YtcMm;
    }

    @Override // defpackage.clnTCv2M
    public final String roKxPZAdt() {
        return ezDzCv6;
    }

    @Override // defpackage.clnTCv2M
    public final String rosCz1zv() {
        return ioKTpZ;
    }

    @Override // defpackage.clnTCv2M
    public final String rpGjxz(String str) {
        str.getClass();
        return str.concat(" skipped");
    }

    @Override // defpackage.clnTCv2M
    public final String rr9b1UDe() {
        return pEOZpdvmo;
    }

    @Override // defpackage.clnTCv2M
    public final String rrRV4NAsy() {
        return AvxT7;
    }

    @Override // defpackage.clnTCv2M
    public final String rryIyb(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case 2142494:
                return !str.equals("EXIT") ? "" : "Shrinks away from the playhead";
            case 2551874:
                return !str.equals("SPIN") ? "" : "One turn every 3 s";
            case 66129592:
                return !str.equals("ENTER") ? "" : "Grows in from the playhead";
            case 66988604:
                return !str.equals("FLOAT") ? "" : "Bobs Ads_up and down every 2 s";
            case 75466794:
                return !str.equals("ORBIT") ? "" : "Circles 300 px every 4 s";
            default:
                return "";
        }
    }

    @Override // defpackage.clnTCv2M
    public final String rtKoZu() {
        return wReBNmU;
    }

    @Override // defpackage.clnTCv2M
    public final String rtcZU() {
        return ilR1z1Z;
    }

    @Override // defpackage.clnTCv2M
    public final String ruTIIP(int i, String str) {
        return H6OWkXZ5h.qLct9R1Ik("Solved · ", str, " px error · ", i, " points");
    }

    @Override // defpackage.clnTCv2M
    public final String ruh9Zkc(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " skipped (adjustment, fill or empty layers)");
    }

    @Override // defpackage.clnTCv2M
    public final String rwRjel() {
        return yH1Tibe;
    }

    @Override // defpackage.clnTCv2M
    public final String rwjeq() {
        return X3skV1y;
    }

    @Override // defpackage.clnTCv2M
    public final String rz12Ox7() {
        return o0BzguZfK;
    }

    @Override // defpackage.clnTCv2M
    public final String s2NQie5m() {
        return pI8n5G;
    }

    @Override // defpackage.clnTCv2M
    public final String s4LMbtvy() {
        return mdb6d;
    }

    @Override // defpackage.clnTCv2M
    public final String s58UT5AXy() {
        return QEqajtNvz;
    }

    @Override // defpackage.clnTCv2M
    public final String s9nJrm() {
        return "Reset";
    }

    @Override // defpackage.clnTCv2M
    public final String sJIO5CX() {
        return R3HqM;
    }

    @Override // defpackage.clnTCv2M
    public final String sK86o() {
        return TBLtd;
    }

    @Override // defpackage.clnTCv2M
    public final String sKmvvSY() {
        return yAWRFT8N;
    }

    @Override // defpackage.clnTCv2M
    public final String sLftYO() {
        return H0meak;
    }

    @Override // defpackage.clnTCv2M
    public final String sMTcF(String str) {
        str.getClass();
        if (str.length() == 0) {
            return "Rotation";
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return "Rotate ".concat(upperCase);
    }

    @Override // defpackage.clnTCv2M
    public final String sMrqKdx7() {
        return O6GpiiET;
    }

    @Override // defpackage.clnTCv2M
    public final String sPjDAQ6Iq() {
        return guuj97;
    }

    @Override // defpackage.clnTCv2M
    public final String sUIDbO(int i) {
        return (String) oq9Xze3p.w1oFEcp8("Left", "Center", "Right").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String sW7JLmSrv() {
        return vHLkArS;
    }

    @Override // defpackage.clnTCv2M
    public final String sWTgFpF() {
        return TNCMbByD;
    }

    @Override // defpackage.clnTCv2M
    public final String sZDAp0p() {
        return "Next key";
    }

    @Override // defpackage.clnTCv2M
    public final String sclU4jWW() {
        return PoYmn8;
    }

    @Override // defpackage.clnTCv2M
    public final String siPoiO5Oc() {
        return h3AhcO61;
    }

    @Override // defpackage.clnTCv2M
    public final String siofMb7() {
        return OmUWP;
    }

    @Override // defpackage.clnTCv2M
    public final String skHLVV3N() {
        return FCVyy1xiG;
    }

    @Override // defpackage.clnTCv2M
    public final String skrR3dy5() {
        return igWi8J;
    }

    @Override // defpackage.clnTCv2M
    public final String soZGydHlB() {
        return z2zRmbNAd;
    }

    @Override // defpackage.clnTCv2M
    public final String sqfTN7h() {
        return Px2ttb7;
    }

    @Override // defpackage.clnTCv2M
    public final String t1JJUv4nR() {
        return vTfV1sc9;
    }

    @Override // defpackage.clnTCv2M
    public final String t7h0Lw72g() {
        return "Edit";
    }

    @Override // defpackage.clnTCv2M
    public final String tDduBOG7() {
        return wZgCypW;
    }

    @Override // defpackage.clnTCv2M
    public final String tDwmhV29() {
        return a38pU;
    }

    @Override // defpackage.clnTCv2M
    public final String tEOHHpp() {
        return GyIhdqP;
    }

    @Override // defpackage.clnTCv2M
    public final String tGbU5au() {
        return m1spDNHM;
    }

    @Override // defpackage.clnTCv2M
    public final String tGzhJS() {
        return p18l1;
    }

    @Override // defpackage.clnTCv2M
    public final String tMzyGcGc() {
        return EV8w3vB;
    }

    @Override // defpackage.clnTCv2M
    public final String tPiw8() {
        return pKfbhz1;
    }

    @Override // defpackage.clnTCv2M
    public final String tTXWGp4() {
        return xfPz6xtJ;
    }

    @Override // defpackage.clnTCv2M
    public final String tThc63z() {
        return vhatE;
    }

    @Override // defpackage.clnTCv2M
    public final String tWCCspag() {
        return YjE2wtb2;
    }

    @Override // defpackage.clnTCv2M
    public final String tY7m5zs() {
        return cNMBn27;
    }

    @Override // defpackage.clnTCv2M
    public final String tYwiBV(String str) {
        return "Parameters add: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String tZDwJ() {
        return jQ5FNQp;
    }

    @Override // defpackage.clnTCv2M
    public final String tbvUv() {
        return ZvcCxQJ;
    }

    @Override // defpackage.clnTCv2M
    public final String tfKPk2yky() {
        return u6dVVfDh7;
    }

    @Override // defpackage.clnTCv2M
    public final String tfOBee() {
        return JPg2Z1L;
    }

    @Override // defpackage.clnTCv2M
    public final String tghk91g58() {
        return "3D Scene";
    }

    @Override // defpackage.clnTCv2M
    public final String thMT7gh() {
        return UAf6bt;
    }

    @Override // defpackage.clnTCv2M
    public final String thpXMJrvj() {
        return xsHoDzb;
    }

    @Override // defpackage.clnTCv2M
    public final String tjYy6obV() {
        return eIQ1zDi;
    }

    @Override // defpackage.clnTCv2M
    public final String tn9In() {
        return QyROnT;
    }

    @Override // defpackage.clnTCv2M
    public final String tnbEOyvLL() {
        return ndwugv5d;
    }

    @Override // defpackage.clnTCv2M
    public final String tq1BRfOLJ(String str) {
        return H6OWkXZ5h.VqSO4Lt("Remove ", str, "?");
    }

    @Override // defpackage.clnTCv2M
    public final String tsNjAW75() {
        return BoLccl;
    }

    @Override // defpackage.clnTCv2M
    public final String ttCBT() {
        return vG0TgZt;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String ttsFboFV4(String str) {
        switch (str.hashCode()) {
            case -791592328:
                return !str.equals("weight") ? str : "Weight";
            case 111188:
                if (str.equals("pos")) {
                    return "Position";
                }
                break;
            case 113111:
                if (str.equals("rot")) {
                    return "Rotation";
                }
                break;
            case 3446712:
                if (str.equals("pole")) {
                    return "Bend direction";
                }
                break;
            case 109764752:
                if (str.equals("stick")) {
                    return "Stick";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String tuSvBfW() {
        return jH8C1Y2;
    }

    @Override // defpackage.clnTCv2M
    public final String twUyv() {
        return f96LEpA;
    }

    @Override // defpackage.clnTCv2M
    public final String txjLFkfK(String str, String str2) {
        return cJndfciT.qLct9R1Ik("Plugin turned off: ", str, " (", str2, ")");
    }

    @Override // defpackage.clnTCv2M
    public final String u1FG3qB() {
        return VYA65X;
    }

    @Override // defpackage.clnTCv2M
    public final String u4ojcAg() {
        return SrCp1ZDS;
    }

    @Override // defpackage.clnTCv2M
    public final String u5EaIp() {
        return PPBph5;
    }

    @Override // defpackage.clnTCv2M
    public final String u6dVVfDh7() {
        return hlInMcT9v;
    }

    @Override // defpackage.clnTCv2M
    public final String u7AVZt5() {
        return mu5TVBP6;
    }

    @Override // defpackage.clnTCv2M
    public final String u7QQRBvi(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1789856554:
                return !str.equals("RAISE_ARM_L") ? "Control" : "Raise left arm";
            case -1789856548:
                return !str.equals("RAISE_ARM_R") ? "Control" : "Raise right arm";
            case -1603416990:
                return !str.equals("TURN_HEAD") ? "Control" : "Turn head";
            case -790677272:
                return !str.equals("BEND_BODY") ? "Control" : "Bend body";
            case 625105430:
                return !str.equals("BEND_KNEE_L") ? "Control" : "Bend left knee";
            case 625105436:
                return !str.equals("BEND_KNEE_R") ? "Control" : "Bend right knee";
            case 920306695:
                return !str.equals("LIFT_LEG_L") ? "Control" : "Lift left leg";
            case 920306701:
                return !str.equals("LIFT_LEG_R") ? "Control" : "Lift right leg";
            case 1108606378:
                return !str.equals("BEND_ELBOW_L") ? "Control" : "Bend left elbow";
            case 1108606384:
                return !str.equals("BEND_ELBOW_R") ? "Control" : "Bend right elbow";
            case 1930296828:
                return !str.equals("NOD_HEAD") ? "Control" : "Nod";
            case 2074014001:
                return !str.equals("FIST_L") ? "Control" : "Fist left";
            case 2074014007:
                return !str.equals("FIST_R") ? "Control" : "Fist right";
            default:
                return "Control";
        }
    }

    @Override // defpackage.clnTCv2M
    public final String u8iKB1q() {
        return VnaAqpU;
    }

    @Override // defpackage.clnTCv2M
    public final String uAph957O() {
        return lILWD;
    }

    @Override // defpackage.clnTCv2M
    public final String uAs0Syy() {
        return k82znm5Q;
    }

    @Override // defpackage.clnTCv2M
    public final String uFWCtRfLL() {
        return xTirdsCZF;
    }

    @Override // defpackage.clnTCv2M
    public final String uJRPyCW() {
        return h5FLWTLC;
    }

    @Override // defpackage.clnTCv2M
    public final String uJiQw() {
        return UgSSdblux;
    }

    @Override // defpackage.clnTCv2M
    public final String uOJUj() {
        return X9AvorPge;
    }

    @Override // defpackage.clnTCv2M
    public final String uSL9nwcI(long j, long j2, String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Model ");
        sb.append(str);
        sb.append(": ");
        sb.append(j);
        return v9PYFr2V.wZgCypW(sb, "; this device's limit: ", j2, ".");
    }

    @Override // defpackage.clnTCv2M
    public final String uY5ba5R() {
        return Q6NpCu;
    }

    @Override // defpackage.clnTCv2M
    public final String ubASm() {
        return MAEOR1cP;
    }

    @Override // defpackage.clnTCv2M
    public final String ubEHWZP() {
        return U9bDTX;
    }

    @Override // defpackage.clnTCv2M
    public final String ubMtR(int i) {
        return lwH0w.ADIKda(i, "Layer styles Ads_of ", " layers could not be read");
    }

    @Override // defpackage.clnTCv2M
    public final String udFZ2CUi() {
        return UX4QT;
    }

    @Override // defpackage.clnTCv2M
    public final String ufnX8BM() {
        return eG3dD;
    }

    @Override // defpackage.clnTCv2M
    public final String uheUhko(int i) {
        return v9PYFr2V.QVd7WzeM(" media ", i == 1 ? "file" : "files", i, " not included. Use Replace Media on those layers.");
    }

    @Override // defpackage.clnTCv2M
    public final String ul9uLJUM() {
        return E042B2bOx;
    }

    @Override // defpackage.clnTCv2M
    public final String ulhttGfCu() {
        return ABtCvv;
    }

    @Override // defpackage.clnTCv2M
    public final String uq5grBj() {
        return "Only 3D objects, lights and nulls can go in a Scene.";
    }

    @Override // defpackage.clnTCv2M
    public final String utkEm() {
        return U1ZiDDqU;
    }

    @Override // defpackage.clnTCv2M
    public final String uvZhFkX() {
        return Mcml6r;
    }

    @Override // defpackage.clnTCv2M
    public final String uwu3zPk3(int i, String str) {
        str.getClass();
        return v9PYFr2V.ETXmI(W2CfFaub(i), " copied from ", str);
    }

    @Override // defpackage.clnTCv2M
    public final String v0e67C() {
        return diPhZ;
    }

    @Override // defpackage.clnTCv2M
    public final String v1T2yRzv() {
        return WEXH8;
    }

    @Override // defpackage.clnTCv2M
    public final String v1apS() {
        return "3D Scene created";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6 A[RETURN] */
    @Override // defpackage.clnTCv2M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String v2bbm(String str) {
        switch (str.hashCode()) {
            case -1579750135:
                return !str.equals("floor.blur") ? str : "Reflection blur";
            case -1579642082:
                if (str.equals("floor.fade")) {
                    return "Reflection fade";
                }
                break;
            case -1579246429:
                if (str.equals("floor.size")) {
                    return "Size";
                }
                break;
            case -1527877101:
                if (str.equals("flare.intensity")) {
                    return "Intensity";
                }
                break;
            case -1148045518:
                if (str.equals("fog.start")) {
                    return "Start";
                }
                break;
            case -766028009:
                if (str.equals("floor.y")) {
                    return "Height";
                }
                break;
            case -689475669:
                if (str.equals("fog.end")) {
                    return "End";
                }
                break;
            case -658781688:
                if (str.equals("bloom.intensity")) {
                    return "Intensity";
                }
                break;
            case -658263450:
                if (str.equals("floor.reflectivity")) {
                    return "Reflection";
                }
                break;
            case -310209608:
                if (str.equals("fog.density")) {
                    return "Density";
                }
                break;
            case 663707689:
                if (str.equals("floor.opacity")) {
                    return "Opacity";
                }
                break;
            case 869069461:
                if (str.equals("flare.streaks")) {
                    return "Streaks";
                }
                break;
            case 1591383616:
                if (str.equals("bloom.threshold")) {
                    return "Threshold";
                }
                break;
            case 2081209348:
                if (str.equals("flare.haze")) {
                    return "Haze";
                }
                break;
            case 2081544737:
                if (str.equals("flare.size")) {
                    return "Size";
                }
                break;
            case 2085491421:
                if (str.equals("bloom.radius")) {
                    return "Radius";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String v3ytl(String str) {
        return "Remove ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String v4nM7k() {
        return N2oP35c;
    }

    @Override // defpackage.clnTCv2M
    public final String v6O74() {
        return fEP3A;
    }

    @Override // defpackage.clnTCv2M
    public final String v6y7L() {
        return Qt5omzVZV;
    }

    @Override // defpackage.clnTCv2M
    public final String v8Q242F() {
        return HHd6iUr;
    }

    @Override // defpackage.clnTCv2M
    public final String vBlBvCZc() {
        return bvnWFGXfW;
    }

    @Override // defpackage.clnTCv2M
    public final String vG0TgZt() {
        return AkeQq;
    }

    @Override // defpackage.clnTCv2M
    public final String vHLkArS() {
        return ZgcfN;
    }

    @Override // defpackage.clnTCv2M
    public final String vMWSEP5G() {
        return fL5ZEZ8;
    }

    @Override // defpackage.clnTCv2M
    public final String vMqUwkAlT() {
        return "Collapse bone";
    }

    @Override // defpackage.clnTCv2M
    public final String vQQJd5K(int i) {
        return lwH0w.ADIKda(i, "Working… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String vTfV1sc9(String str) {
        str.getClass();
        return "~".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String vUB1r(String str) {
        return x81uH1X.ETXmI(str, "The encoder will use ", str, " Mbps.");
    }

    @Override // defpackage.clnTCv2M
    public final String vUcOKr() {
        return myPf3U3b;
    }

    @Override // defpackage.clnTCv2M
    public final String vVO1U0() {
        return x1EPk;
    }

    @Override // defpackage.clnTCv2M
    public final String vaAlQLFWD() {
        return uSL9nwcI;
    }

    @Override // defpackage.clnTCv2M
    public final String vc6Poe() {
        return ESM3nLVWx;
    }

    @Override // defpackage.clnTCv2M
    public final String veVFw0SX() {
        return Gtg6c;
    }

    @Override // defpackage.clnTCv2M
    public final String vgWUZteRi() {
        return hhnaPsco;
    }

    @Override // defpackage.clnTCv2M
    public final String vhatE(String str, String str2) {
        return x81uH1X.yzolvGg(str, "to ", str, " at ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String vm8bbaTX() {
        return "This pose could not be mirrored.";
    }

    @Override // defpackage.clnTCv2M
    public final String vmERt() {
        return BpOIqxlg;
    }

    @Override // defpackage.clnTCv2M
    public final String vnhhF08tq() {
        return wpy6DFd;
    }

    @Override // defpackage.clnTCv2M
    public final String vvxzTABe() {
        return kYyJL6z;
    }

    @Override // defpackage.clnTCv2M
    public final String vw9q9qHLp() {
        return ViHNOGjvD;
    }

    @Override // defpackage.clnTCv2M
    public final String vxLfbbz() {
        return "Pick a chain in the list.";
    }

    @Override // defpackage.clnTCv2M
    public final String vzmVbI() {
        return "That file Net_is larger than 2 MB, the limit for a plugin.";
    }

    @Override // defpackage.clnTCv2M
    public final String w0C8eZN() {
        return VpEmFpT;
    }

    @Override // defpackage.clnTCv2M
    public final String w0hAi() {
        return roKxPZAdt;
    }

    @Override // defpackage.clnTCv2M
    public final String w1oFEcp8(int i, String str) {
        String LyrUgTu2 = H6OWkXZ5h.LyrUgTu(i, " ", i == 1 ? "project" : "projects");
        return str == null ? LyrUgTu2 : cJndfciT.VqSO4Lt(LyrUgTu2, " · ", str, " on device");
    }

    @Override // defpackage.clnTCv2M
    public final String w2Xonsy() {
        return XgjyEkhlX;
    }

    @Override // defpackage.clnTCv2M
    public final String w7yTB() {
        return J92e0;
    }

    @Override // defpackage.clnTCv2M
    public final String wAMCTqx() {
        return BD3Vg;
    }

    @Override // defpackage.clnTCv2M
    public final String wDcZsq(int i, int i2) {
        return v9PYFr2V.ADIKda(" Ads_of ", i, " files could not be imported", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String wG8XtF() {
        return Ttgigzj;
    }

    @Override // defpackage.clnTCv2M
    public final String wGv8e() {
        return iRWUz;
    }

    @Override // defpackage.clnTCv2M
    public final String wIIV3aQIC() {
        return It3EpOWBz;
    }

    @Override // defpackage.clnTCv2M
    public final String wJeV5k() {
        return YaCQAHPC;
    }

    @Override // defpackage.clnTCv2M
    public final String wL8I2CKnm() {
        return eO26j;
    }

    @Override // defpackage.clnTCv2M
    public final String wN3bygKc() {
        return YDJXxHx;
    }

    @Override // defpackage.clnTCv2M
    public final String wPRFmy() {
        return sclU4jWW;
    }

    @Override // defpackage.clnTCv2M
    public final String wQq6P() {
        return OOSfM96gc;
    }

    @Override // defpackage.clnTCv2M
    public final String wReBNmU(int i) {
        return lwH0w.pCMOplmOO(i, "My style ");
    }

    @Override // defpackage.clnTCv2M
    public final String wZgCypW() {
        return y3LUwV2;
    }

    @Override // defpackage.clnTCv2M
    public final String wb4yn3() {
        return doIlQFS7Q;
    }

    @Override // defpackage.clnTCv2M
    public final String wbZUL(int i) {
        return lwH0w.ADIKda(i, "Share (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String wcOHhm() {
        return K802TLKgl;
    }

    @Override // defpackage.clnTCv2M
    public final String wcazPKFoT() {
        return aHWSCITjA;
    }

    @Override // defpackage.clnTCv2M
    public final String wcf87(String str) {
        return H6OWkXZ5h.VqSO4Lt("Image saved to the gallery (Pictures/Keyflow) at ", str, ".");
    }

    @Override // defpackage.clnTCv2M
    public final String wglSLK(String str) {
        str.getClass();
        return "Updates the installed v".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String whjgU() {
        return hWrXkf;
    }

    @Override // defpackage.clnTCv2M
    public final String wiQtgvtvO() {
        return O8bTd5m;
    }

    @Override // defpackage.clnTCv2M
    public final String wiWiPZB() {
        return J0dJW11v;
    }

    @Override // defpackage.clnTCv2M
    public final String wjegx6Q() {
        return mEMVIKn1G;
    }

    @Override // defpackage.clnTCv2M
    public final String wk4qPw(int i) {
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Move", "IK", "Rotate", "Joystick", "Look at");
        return (String) ((i < 0 || i >= w1oFEcp82.size()) ? "Handle" : w1oFEcp82.get(i));
    }

    @Override // defpackage.clnTCv2M
    public final String wle3RIFd() {
        return Qu9x6R;
    }

    @Override // defpackage.clnTCv2M
    public final String wlyTGo() {
        return tPiw8;
    }

    @Override // defpackage.clnTCv2M
    public final String wmZ4U() {
        return B7MRo;
    }

    @Override // defpackage.clnTCv2M
    public final String wphlm() {
        return QsFrG;
    }

    @Override // defpackage.clnTCv2M
    public final String wpy6DFd() {
        return QENyu4;
    }

    @Override // defpackage.clnTCv2M
    public final String wq7KCH8() {
        return xyWye;
    }

    @Override // defpackage.clnTCv2M
    public final String wrzFm() {
        return XWfOImR2;
    }

    @Override // defpackage.clnTCv2M
    public final String x1EPk() {
        return UwABhz;
    }

    @Override // defpackage.clnTCv2M
    public final String x1kkxOVU(String str) {
        return H6OWkXZ5h.VqSO4Lt("Delete \"", str, "\"?");
    }

    @Override // defpackage.clnTCv2M
    public final String x2rpF() {
        return "Spread evenly";
    }

    @Override // defpackage.clnTCv2M
    public final String x54gS() {
        return QeEe75E3;
    }

    @Override // defpackage.clnTCv2M
    public final String x83PT3c() {
        return U9NDJ;
    }

    @Override // defpackage.clnTCv2M
    public final String x89T44() {
        return TPBS1O;
    }

    @Override // defpackage.clnTCv2M
    public final String xA9snrtB() {
        return yTQFys;
    }

    @Override // defpackage.clnTCv2M
    public final String xBmcM() {
        return aiTr9M;
    }

    @Override // defpackage.clnTCv2M
    public final String xCKcfa5Uz() {
        return "This rig Net_is not recognised, so an auto rig cannot be made.";
    }

    @Override // defpackage.clnTCv2M
    public final String xGB1Pgx() {
        return A05T2PMh;
    }

    @Override // defpackage.clnTCv2M
    public final String xHNU6P() {
        return fInga0ew;
    }

    @Override // defpackage.clnTCv2M
    public final String xHxmWv2R() {
        return Quy33;
    }

    @Override // defpackage.clnTCv2M
    public final String xJvHhvtyl() {
        return NyxXPf29T;
    }

    @Override // defpackage.clnTCv2M
    public final String xL6C7H9() {
        return c2PS2zw;
    }

    @Override // defpackage.clnTCv2M
    public final String xLGVs() {
        return jI7E8j0kt;
    }

    @Override // defpackage.clnTCv2M
    public final String xMBzv2() {
        return iDnL9k;
    }

    @Override // defpackage.clnTCv2M
    public final String xNioktdO() {
        return JKtwh;
    }

    @Override // defpackage.clnTCv2M
    public final String xNkxVAt(int i) {
        return lwH0w.ADIKda(i, "Rendering video frames (", "%)...");
    }

    @Override // defpackage.clnTCv2M
    public final String xOB9v() {
        return aG0UdY1;
    }

    @Override // defpackage.clnTCv2M
    public final String xRu4xy() {
        return ibFvTM;
    }

    @Override // defpackage.clnTCv2M
    public final String xSHCvGQ() {
        return "Make 3D";
    }

    @Override // defpackage.clnTCv2M
    public final String xSiwlC() {
        return vBlBvCZc;
    }

    @Override // defpackage.clnTCv2M
    public final String xTazqb() {
        return rRSBiCem;
    }

    @Override // defpackage.clnTCv2M
    public final String xTirdsCZF() {
        return nwFVZElZ;
    }

    @Override // defpackage.clnTCv2M
    public final String xaGF33ZL() {
        return x54gS;
    }

    @Override // defpackage.clnTCv2M
    public final String xcKpPL() {
        return jiev3;
    }

    @Override // defpackage.clnTCv2M
    public final String xfPz6xtJ() {
        return BiACEwx;
    }

    @Override // defpackage.clnTCv2M
    public final String xfaYWTZIj() {
        return W2cV2SiD;
    }

    @Override // defpackage.clnTCv2M
    public final String xfi3Z() {
        return HWwJL;
    }

    @Override // defpackage.clnTCv2M
    public final String xggp5() {
        return QtK94;
    }

    @Override // defpackage.clnTCv2M
    public final String xi6mp() {
        return bJeSc;
    }

    @Override // defpackage.clnTCv2M
    public final String xiLTFQbO() {
        return yeTbj9NB1;
    }

    @Override // defpackage.clnTCv2M
    public final String xn4SbcnBu() {
        return "Select a bone in the list or tap a joint in the viewport.";
    }

    @Override // defpackage.clnTCv2M
    public final String xnEwz9hVh() {
        return nCVPlxav;
    }

    @Override // defpackage.clnTCv2M
    public final String xnr21Qm() {
        return hRkZy9y4;
    }

    @Override // defpackage.clnTCv2M
    public final String xpLKS() {
        return xaGF33ZL;
    }

    @Override // defpackage.clnTCv2M
    public final String xqZO4() {
        return l5YgV1;
    }

    @Override // defpackage.clnTCv2M
    public final String xqv9LS() {
        return "Inside a 3D Scene, 2D effects, masks, blending and motion blur don't apply to single objects. Put them on the Scene layer.";
    }

    @Override // defpackage.clnTCv2M
    public final String xsHoDzb(String str) {
        return x81uH1X.ETXmI(str, "Imported as \"", str, "\"");
    }

    @Override // defpackage.clnTCv2M
    public final String xud3bMvuI() {
        return Rxqdg4xNH;
    }

    @Override // defpackage.clnTCv2M
    public final String xx8Cl() {
        return mwSZkRt;
    }

    @Override // defpackage.clnTCv2M
    public final String xyWye() {
        return hLzUM;
    }

    @Override // defpackage.clnTCv2M
    public final String xzdBJO2() {
        return mQ8Xg;
    }

    @Override // defpackage.clnTCv2M
    public final String y0xDAxG() {
        return CF1qAa;
    }

    @Override // defpackage.clnTCv2M
    public final String y1ncL1YK() {
        return l4kDbf2Yf;
    }

    @Override // defpackage.clnTCv2M
    public final String y2SOaP60t() {
        return "Reset all";
    }

    @Override // defpackage.clnTCv2M
    public final String y3HHov() {
        return eNaADAB;
    }

    @Override // defpackage.clnTCv2M
    public final String y3LUwV2() {
        return JYycKj;
    }

    @Override // defpackage.clnTCv2M
    public final String y3OWt() {
        return VrcxIKu7L;
    }

    @Override // defpackage.clnTCv2M
    public final String y4idVZE() {
        return NMgNnpiEw;
    }

    @Override // defpackage.clnTCv2M
    public final String y5Wb1RRUB() {
        return IFTc1ZGJ;
    }

    @Override // defpackage.clnTCv2M
    public final String y8D34pUs() {
        return PbssQT;
    }

    @Override // defpackage.clnTCv2M
    public final String yAUw8y4() {
        return veVFw0SX;
    }

    @Override // defpackage.clnTCv2M
    public final String yAWRFT8N() {
        return T8vEwV;
    }

    @Override // defpackage.clnTCv2M
    public final String yAjrIw5N0() {
        return V3ts8W;
    }

    @Override // defpackage.clnTCv2M
    public final String yDcn75H1() {
        return "Search bones";
    }

    @Override // defpackage.clnTCv2M
    public final String yH1Tibe() {
        return udFZ2CUi;
    }

    @Override // defpackage.clnTCv2M
    public final String yK6It0139() {
        return QhCrI;
    }

    @Override // defpackage.clnTCv2M
    public final String yKqBu() {
        return "The 2D source was deleted. The last shape Net_is kept.";
    }

    @Override // defpackage.clnTCv2M
    public final String yKzICv9tX() {
        return lTJhBV9;
    }

    @Override // defpackage.clnTCv2M
    public final String yNIvh7A() {
        return FDUUqOx;
    }

    @Override // defpackage.clnTCv2M
    public final String yOE6tqvL() {
        return iOwM6EM;
    }

    @Override // defpackage.clnTCv2M
    public final String yQ9WjVhx(int i, String str) {
        str.getClass();
        return "Copy all " + str + " (" + i + ")";
    }

    @Override // defpackage.clnTCv2M
    public final String yRmmncVe() {
        return w2Xonsy;
    }

    @Override // defpackage.clnTCv2M
    public final String ySbnrOhB() {
        return IuQVpu28a;
    }

    @Override // defpackage.clnTCv2M
    public final String ySrvX(int i, String str) {
        str.getClass();
        if (i == 1) {
            return "Pasted 1 property to ".concat(str);
        }
        return "Pasted " + i + " properties to " + str;
    }

    @Override // defpackage.clnTCv2M
    public final String yTQFys(String str) {
        return str.concat(" installed");
    }

    @Override // defpackage.clnTCv2M
    public final String yabhX() {
        return "Shared shadows";
    }

    @Override // defpackage.clnTCv2M
    public final String yb9FM() {
        return ChGta;
    }

    @Override // defpackage.clnTCv2M
    public final String ybHySMqe() {
        return xSiwlC;
    }

    @Override // defpackage.clnTCv2M
    public final String yeTbj9NB1() {
        return yQ9WjVhx;
    }

    @Override // defpackage.clnTCv2M
    public final String yee1uIs() {
        return bZnQgG;
    }

    @Override // defpackage.clnTCv2M
    public final String ykdJZaf9L() {
        return "Stiffness";
    }

    @Override // defpackage.clnTCv2M
    public final String ymXGgPhAp() {
        return uY5ba5R;
    }

    @Override // defpackage.clnTCv2M
    public final String ynAVBl(int i) {
        return i != 0 ? i != 1 ? "Heavy" : "Medium" : "Light";
    }

    @Override // defpackage.clnTCv2M
    public final String yotYfLty() {
        return BgB5JR2b;
    }

    @Override // defpackage.clnTCv2M
    public final String yqUWcfZwO() {
        return Eubmlj9pJ;
    }

    @Override // defpackage.clnTCv2M
    public final String ytQIq() {
        return hO8gI;
    }

    @Override // defpackage.clnTCv2M
    public final String yuWJ8AU() {
        return nntB6;
    }

    @Override // defpackage.clnTCv2M
    public final String yv9I8(String str, String str2) {
        return H6OWkXZ5h.rj2oTU("Shown ", str, "–", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String yvRcRHopr() {
        return TxycDRdE;
    }

    @Override // defpackage.clnTCv2M
    public final String ywkS2() {
        return cgqG9;
    }

    @Override // defpackage.clnTCv2M
    public final String yz5Liz() {
        return noDzM1cI9;
    }

    @Override // defpackage.clnTCv2M
    public final String yzolvGg() {
        return c1RDac;
    }

    @Override // defpackage.clnTCv2M
    public final String z0RjZJX() {
        return G2tUMZUkZ;
    }

    @Override // defpackage.clnTCv2M
    public final String z2zRmbNAd() {
        return mGvT2NJD;
    }

    @Override // defpackage.clnTCv2M
    public final String z5X76() {
        return zp1t5;
    }

    @Override // defpackage.clnTCv2M
    public final String z8Yj7() {
        return MaUFXo;
    }

    @Override // defpackage.clnTCv2M
    public final String zDGiPpt7() {
        return zLI4fV;
    }

    @Override // defpackage.clnTCv2M
    public final String zEUxL725() {
        return qHdqMrr;
    }

    @Override // defpackage.clnTCv2M
    public final String zEzLgXWXs() {
        return qlVoZui;
    }

    @Override // defpackage.clnTCv2M
    public final String zGimHmR() {
        return QIEm9345;
    }

    @Override // defpackage.clnTCv2M
    public final String zIrTe(int i, String str, String str2) {
        str2.getClass();
        StringBuilder sb = new StringBuilder("Free for ");
        sb.append(i);
        sb.append(" days, then ");
        sb.append(str);
        return lwH0w.LyrUgTu(" per ", str2, ". Renews automatically until canceled. Cancel anytime in Google Play.", sb);
    }

    @Override // defpackage.clnTCv2M
    public final String zLI4fV() {
        return YsOwaCNZt;
    }

    @Override // defpackage.clnTCv2M
    public final String zMuBPAvGG() {
        return oipjGSO;
    }

    @Override // defpackage.clnTCv2M
    public final String zNSx0E() {
        return mPw7q;
    }

    @Override // defpackage.clnTCv2M
    public final String zNW1K() {
        return kiikVHx;
    }

    @Override // defpackage.clnTCv2M
    public final String zPZfl(String str, String str2) {
        str2.getClass();
        return str + " applied to " + str2;
    }

    @Override // defpackage.clnTCv2M
    public final String zPZt4ZDH(String str) {
        return "Saved to ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String zTIv1eG8Y() {
        return "The 3D shape changes with the hidden 2D layer's animation. Turn off to keep this shape fixed.";
    }

    @Override // defpackage.clnTCv2M
    public final String zXAtVx4u() {
        return iAExh;
    }

    @Override // defpackage.clnTCv2M
    public final String zXwLF1() {
        return p8uHFfBP;
    }

    @Override // defpackage.clnTCv2M
    public final String zZTUg2a0() {
        return "No hair or skirt chains found. Pick a bone and tap Add.";
    }

    @Override // defpackage.clnTCv2M
    public final String ze6Fba() {
        return "A Scene can't hold groups. Group outside the Scene instead.";
    }

    @Override // defpackage.clnTCv2M
    public final String zgUf2R6D3() {
        return DKrJny;
    }

    @Override // defpackage.clnTCv2M
    public final String zh5wx(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " replaced");
    }

    @Override // defpackage.clnTCv2M
    public final String zhic5() {
        return Yr06rg;
    }

    @Override // defpackage.clnTCv2M
    public final String zicgL77() {
        return j2qnGGAf;
    }

    @Override // defpackage.clnTCv2M
    public final String zlU84Yv() {
        return "Add an object to the scene first.";
    }

    @Override // defpackage.clnTCv2M
    public final String znGojyAQ(int i) {
        Object obj = "Parallel";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Parallel", "Point", "Spot", "Ambient");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String zp1rN197() {
        return Oy4LmH;
    }

    @Override // defpackage.clnTCv2M
    public final String zp1t5() {
        return MJwbab;
    }

    @Override // defpackage.clnTCv2M
    public final String zqtOICJT3() {
        return RJNeFuOXC;
    }

    @Override // defpackage.clnTCv2M
    public final String zs92pkwM() {
        return BLW58Hib;
    }

    @Override // defpackage.clnTCv2M
    public final String zsb1aQ0() {
        return fTkY3b8;
    }

    @Override // defpackage.clnTCv2M
    public final String zvF04kB3() {
        return XKCDzd;
    }

    @Override // defpackage.clnTCv2M
    public final String zvVt8V1ny() {
        return "Camera";
    }

    @Override // defpackage.clnTCv2M
    public final String zveRxQY4T() {
        return hulq3;
    }

    @Override // defpackage.clnTCv2M
    public final String zx489t() {
        return WfEYtijf;
    }

    @Override // defpackage.clnTCv2M
    public final String zyjstItd() {
        return KXzxTojGs;
    }
}
