package defpackage;

import java.util.List;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Model3D_iKjF9NS implements clnTCv2M {
    public final /* synthetic */ Timeline_XuN3CnSN f6rOkeW = Timeline_XuN3CnSN.f6rOkeW;
    public static final Model3D_iKjF9NS whjgU = new Model3D_iKjF9NS();
    public static final String ezDzCv6 = "مشهد 3D";
    public static final String ul9uLJUM = "المشهد";
    public static final String l844Z = "دمج في مشهد 3D";
    public static final String UgSSdblux = "إخراج من المشهد";
    public static final String HFMOOd6dn = "الكائنات";
    public static final String pCMOplmOO = "البيئة";
    public static final String ADIKda = "الحركة";
    public static final String AAWjF6fH = "هذا المشهد فارغ. أضف كائنًا 3D أو إضاءة أو كائنًا فارغًا من الأسفل.";
    public static final String QVd7WzeM = "إضافة إلى المشهد";
    public static final String ETXmI = "ادخل المشهد";
    public static final String yzolvGg = "دخول";
    public static final String LyrUgTu = "تم";
    public static final String wZgCypW = "تحريك";
    public static final String K9OlLG = "تدوير";
    public static final String VqSO4Lt = "الكاميرا";
    public static final String qLct9R1Ik = "إعادة العرض";
    public static final String rj2oTU = "مختبر المشهد";
    public static final String rGxYDgGQl = "عرض حر";
    public static final String O6GpiiET = "اضغط على كائن لتحديده · اسحب الشاشة للدوران · بإصبعين للتحريك والتكبير";
    public static final String v1apS = "تم إنشاء مشهد 3D";
    public static final String LjzdkTaiR = "لا يدخل المشهد إلا كائنات 3D والإضاءات والكائنات الفارغة.";
    public static final String kYyJL6z = "حدد كائنات 3D أو إضاءات أو كائنات فارغة أولًا.";
    public static final String u7AVZt5 = "لا يمكن أن يحتوي المشهد على مجموعات. أنشئ المجموعة خارج المشهد.";
    public static final String nccOKIk2y = "ظلال مشتركة";
    public static final String efpUr = "الأرضية";
    public static final String wG8XtF = "الضباب";
    public static final String YjE2wtb2 = "التوهج";
    public static final String wDcZsq = "وهج العدسة";
    public static final String JDp16 = "استقبال الظلال";
    public static final String rDKpR1 = "تنطبق الأرضية والضباب والتوهج ووهج العدسة على المشهد كله. الصفوف التي بها معيّن تقبل الإطارات المفتاحية.";
    public static final String lfEweIeJ = "داخل مشهد 3D لا تنطبق التأثيرات 2D والأقنعة والمزج وضبابية الحركة على كل كائن وحده. ضعها على طبقة المشهد.";
    public static final String j8bBm6Bc = "أضف كائنًا إلى المشهد أولًا.";
    public static final String Nz1TwXGk = "انقر على كائن في تبويب الكائنات لتحريك كائن آخر. يمكن تعديل الإطارات المفتاحية في الخط الزمني.";
    public static final String IexGxNR = "تحويل إلى 3D";
    public static final String BeCsUfuE = "الشكل";
    public static final String jFnKp = "ليس لهذا الشكل تعبئة مغلقة أو خط محيط مرئي لتحويله إلى مجسم.";
    public static final String HyZdy = "يتجاوز المحيط 50,000 نقطة. بسّط الشكل أولًا.";
    public static final String DeqBrqJkz = "لقطة ثابتة من المصدر 2D. لا تغيّر تعديلات المصدر اللاحقة هذا الكائن.";
    public static final String nxY6Wnl = "تتبّع المصدر 2D";
    public static final String vnhhF08tq = "يتغيّر الشكل 3D مع حركة الطبقة 2D المخفية. أوقف الخيار لتثبيت هذا الشكل.";
    public static final String udFZ2CUi = "حُذف المصدر 2D. تم الاحتفاظ بآخر شكل.";
    public static final String NypfFTf = "تعديل الشكل 2D";
    public static final String w1oFEcp8 = "العودة إلى 3D";
    public static final String UhKhm3qDn = "الصورة";
    public static final String EdgpIq = "حد الحافة";
    public static final String ABtCvv = "اتباع الشفافية يقصّ الكائن 3D على امتداد المناطق الشفافة في الصورة (الشعارات والملصقات والقصاصات). البطاقة السميكة تُبقي الصورة كاملة كلوح. النقش البارز يرفع الأجزاء الساطعة مثل عملة منقوشة.";
    public static final String A05T2PMh = "لا يوجد في هذه الصورة ما هو معتم بما يكفي عند هذا الحد.";
    public static final String VIhQS3 = "تعذّر تحويل هذه الصورة إلى 3D.";
    public static final String Je7HgT = "جارٍ تحويل الصورة إلى 3D…";
    public static final String nRQYckxJL = "قوة النقش";
    public static final String vm8bbaTX = "النعومة";
    public static final String QsFrG = "رفع الأجزاء الداكنة";
    public static final String CaRhJh1 = "العظام والأوزان غير متاحة للصورة ذات النقش.";
    public static final String rinpGNjq6 = "الوضعية";
    public static final String oi1me3gJ = "إطار تلقائي";
    public static final String tGbU5au = "اختر عظمة لتدويرها.";
    public static final String M2b6zB = "الإطار السابق";
    public static final String WfEYtijf = "الإطار التالي";
    public static final String nATouEU = "البداية";
    public static final String OR3ZV9Ue = "الوسط";
    public static final String JYycKj = "اختر طبقة. تظهر خياراتها هنا وأدواتها على اليمين.";
    public static final String RJNeFuOXC = "النهاية";
    public static final String krCyMP = "جارٍ تحميل العظام…";
    public static final String IlzY9q = "تعذّر تحميل العظام. أعد فتح تعديل 3D للمحاولة مجددًا.";
    public static final String bZnQgG = "لا توجد عظام في هذا النموذج لتحريكها.";
    public static final String ICM9sxe = "الرئيسية";
    public static final String tbvUv = "الكل";
    public static final String y5Wb1RRUB = "بحث في العظام";
    public static final String vMWSEP5G = "لا توجد عظام مطابقة.";
    public static final String K54fJgGL = "اختر عظمة من القائمة أو المس مفصلًا في منفذ العرض.";
    public static final String fOimT = "توسيع العظمة";
    public static final String Jtx7w0m = "طي العظمة";
    public static final String rhcemTaC = "تصفير العظمة";
    public static final String qKXwb9 = "إعادة ضبط الكل";
    public static final String hnbcH = "انعكاس ←";
    public static final String RB9Whqf = "جارٍ الانعكاس…";
    public static final String Kw4VCW3 = "اختيار النظير";
    public static final String NrZbcH = "تعذّر عكس هذه الوضعية.";
    public static final String DVehOvVpO = "تم بلوغ حد العظام المحرّكة.";
    public static final String KGq6Kc274 = "إنشاء هيكل";
    public static final String hRCPsn = "تعديل الهيكل";
    public static final String ZcicS = "إزالة الهيكل";
    public static final String vw9q9qHLp = "إنهاء الهيكل";
    public static final String OOSfM96gc = "جذر جديد";
    public static final String ofb4fG = "التماثل";
    public static final String Wfzx5PyIL = "المس النموذج لوضع مفصل داخله. المس مفصلًا لتحديده واسحبه لتحريكه. استخدم أمامي / يسار / أعلى لضبط العمق. اسحب المساحة الفارغة للدوران وقرّب بإصبعين للتكبير. أنهِ هذا الهيكل أو ألغِه قبل «تم».";
    public static final String jaf6vzc1U = "تعذّر إنشاء هذا الهيكل. حاول مجددًا.";
    public static final String s58UT5AXy = "ستُزال وضعيات العظام المحذوفة وإطاراتها الرئيسية وتعبيراتها. هل تريد المتابعة؟";
    public static final String f8UnRI8 = "حتى 128 عظمة، بما فيها نظائر التماثل.";
    public static final String UwABhz = "حرّك الهيكل اليدوي بالإطارات الرئيسية للعظام في قسم الهيكل.";
    public static final String Iae6nVod2 = "ضوء";
    public static final String jdqpC = "ضوء";
    public static final String xBmcM = "النوع";
    public static final String WAs82OgJ = "الشدة (%)";
    public static final String mGCpGuKJ = "اللون";
    public static final String kpJ6UDC = "زاوية المخروط";
    public static final String pKfbhz1 = "تدرّج المخروط (%)";
    public static final String SVzd8 = "التلاشي";
    public static final String tDwmhV29 = "نصف القطر (px)";
    public static final String MknLd6D = "يلقي ظلالًا";
    public static final String GzHHoVv = "عتمة الظل (%)";
    public static final String VyNX2 = "نعومة الظل (%)";
    public static final String eqTAAq9U7 = "يضيء نماذج 3D والنصوص 3D والأشكال 3D فقط. لا تُضاء الصور ومقاطع الفيديو والطبقات 2D.";
    public static final String yAWRFT8N = "الضوء المحيطي بلا موضع أو اتجاه: يُنير كل كائن 3D يصل إليه بالتساوي.";
    public static final String i7GiwZz = "تؤثر الأضواء في نماذج 3D والنصوص 3D والأشكال 3D فقط.";
    public static final String VlVBNV4cW = "تحريك الضوء";
    public static final String ChGta = "توجيه الضوء";
    public static final String eV98xC0 = "استخدام أضواء المشهد";
    public static final String Dvw0y = "الانسداد المحيطي";
    public static final String mEMVIKn1G = "قوة الانسداد";
    public static final String f14kZkD = "نصف قطر الانسداد (px)";
    public static final String veVFw0SX = "يُعتّم الطيّات والزوايا الداخلية ومواضع التماس بين الأجزاء. لا يُعتّم إلا الضوء المحيطي والمنعكس.";
    public static final String PnSrZ3uQZ = "يستخدم هذا الكائن أضواءه الخاصة أدناه، لا أضواء المشهد.";
    public static final String x54gS = "لا توجد طبقة ضوء تصل إلى هذا الكائن، لذا يستخدم أضواءه الخاصة أدناه.";
    public static final String soZGydHlB = "العظام";
    public static final String JN3AEsbZ = "تعديل الأوزان";
    public static final String Rp8Yo = "المدى";
    public static final String NUNRJ = "الليونة";
    public static final String xiLTFQbO = "تنعيم";
    public static final String R1vdR7EM7 = "المدى يحدد مدى سحب هذه العظمة، والليونة مدى نعومة تلاشيها. الأحمر = قوي، الأزرق = لا شيء. المس مفصلًا لاختيار عظمة أخرى.";
    public static final String iOwM6EM = "المس جزءًا من النموذج ليتبع هذه العظمة بالكامل.";
    public static final String uvZhFkX = "حجم الفرشاة";
    public static final String gXH4ys8L = "القوة";
    public static final String ubMtR = "ارسم بإصبع واحد: تظهر الحلقة فوق إصبعك. إصبعان يحرّكان العرض.";
    public static final String pyd8GKq = "تعذّر تحديث الأوزان. حاول مجددًا.";
    public static final String OJjKHmD = "التشكيلات";
    public static final String UJwlhs = "مستخدمة";
    public static final String oths3 = "بحث في التشكيلات";
    public static final String ElQwYHj = "لا توجد تشكيلات مطابقة.";
    public static final String YOD5Gbn6z = "اختر تشكيلة من القائمة.";
    public static final String HumColm = "الوزن";
    public static final String LFT4GofUr = "إضافة إلى المقطع";
    public static final String sUIDbO = "يحرّكها المقطع";
    public static final String XONlhL95 = "تصفير التشكيلة";
    public static final String jtb1B = "إعادة ضبط كل التشكيلات";
    public static final String ArC5gVS = "تم بلوغ حد التشكيلات المعدّلة.";
    public static final String cjTGaAf = "تتحرك 8 تشكيلات كحد أقصى في آن واحد، وتُستخدم الأقوى.";
    public static final String vgWUZteRi = "التشكيلات تغييرات في الشكل مخزّنة في النموذج، مثل ابتسامة أو رمشة. تُضاف الإطارات الرئيسية إلى المخطط الزمني للمحرر عند مؤشر التشغيل.";
    public static final String oJkJtN = "استبدال الوسائط غير مدعوم لنماذج 3D.";
    public static final String LJVHr = "نص 3D";
    public static final String fZaKR2H = "حركة النص 3D";
    public static final String czBZ9f = "إعادة تسمية المحرّك";
    public static final String YaynioL8 = "صورة تعكسها الأسطح الواقعية بدل الاستوديو المدمج. يظهر أثرها أكثر على المعدن.";
    public static final String jiev3 = "اختيار صورة";
    public static final String v0e67C = "استبدال الصورة";
    public static final String xTazqb = "إزالة";
    public static final String VDagiOUD = "جارٍ التحميل…";
    public static final String Q4CvWU = "تعذّر استخدام هذه الصورة.";
    public static final String ojng3 = "تُستخدم كصورة بانورامية 360° (صورة 2:1).";
    public static final String pEOZpdvmo = "تُستخدم كصورة عادية، تنعكس حول النموذج.";
    public static final String owLafKR = "جعل النموذج كله معدنًا";
    public static final String vzmVbI = "3D";
    public static final String EaMcrDf = "استيراد نموذج";
    public static final String jjkMY231E = "نص 3D";
    public static final String rryIyb = "نص";
    public static final String Zy8sLeM = "الافتراضي";
    public static final String KZQH4xdDe = "عريض";
    public static final String zPZt4ZDH = "مائل";
    public static final String A18VK = "المحاذاة";
    public static final String E9Jdjt = "الحَفر";
    public static final String ISKYepzJ = "لا يوجد محيط لهذا النص. يبقى آخر نص مرئي إلى أن تدخل حروفًا لها محيط.";
    public static final String ZvcCxQJ = "اضبط ألوان الأمام والجانب والخلف في تبويب الخامة.";
    public static final String JYMJURE = "صورة";
    public static final String qoO48dx = "تعذّر استيراد هذه الصورة.";
    public static final String cj4w5rcop = "أوقف تعبير اللون قبل اختيار صورة.";
    public static final String rHZZw = "الأحرف";
    public static final String H1QG77gck = "تعذّر على وحدة GPU إكمال عرض نموذج 3D. حاول مجددًا أو اختر دقة أقل.";
    public static final String ywkS2 = "توقفت معاينة GPU، لذا أُخفيت طبقات 3D. أعد فتح المشروع للمحاولة مجددًا.";
    public static final String b8aw51l = "كل ما تحتها";
    public static final String OgsYTs = "نموذج 3D تالف أو يحتوي على هندسة غير صالحة.";
    public static final String Q6NpCu = "يتجاوز هذا النموذج حدًّا أمنيًا للاستيراد على هذا الجهاز.";
    public static final String bIrYQZnc = "لا توجد ذاكرة عمل كافية لهذا النموذج. جرّب نموذجًا أصغر أو أغلق مشاريع أخرى.";
    public static final String QEqajtNvz = "يستخدم هذا النموذج ميزة غير مدعومة. استورد GLB أو glTF (ZIP) أو VRM أو OBJ (ZIP مع MTL) أو STL أو PLY بأوجه مضلعة وخامات PNG أو JPEG أو WebP أو BMP أو TGA.";
    public static final String aAVitH = "النماذج المضغوطة بـ Draco غير مدعومة. صدّر ملف GLB غير مضغوط.";
    public static final String nEZWLFa = "ملف يحتاجه النموذج (خامة أو نسيج أو مخزن بيانات) مفقود. ضع النموذج وكل ملفاته معًا في ملف ZIP واحد.";
    public static final String v3ytl = "يحتوي ملف ZIP هذا على مسارات غير آمنة أو يتجاوز حدود الاستخراج.";
    public static final String TgaWQ = "يجب أن يحتوي ملف ZIP على ملف نموذج واحد فقط (OBJ أو glTF أو GLB أو VRM أو STL أو PLY).";
    public static final String g3Qmkc9 = "تعذّر فك ترميز نسيج النموذج (PNG أو JPEG أو WebP أو BMP أو TGA).";
    public static final String WEXH8 = "تعذّرت قراءة نموذج 3D أو حفظه.";
    public static final String OpqCGLpaz = "استيراد نماذج 3D غير متاح على هذه المنصة بعد.";
    public static final String WNWt17i = "لهذا النموذج هيكل أو حركة أو أهداف تشكيل. يُستورد كوضعية ثابتة عند بداية أول حركة، أو بوضعيته الافتراضية إن لم توجد حركة.";
    public static final String hI1BdXh = "ملف OBJ منفرد يستورد الهندسة فقط. استخدم ملف ZIP لتضمين الخامات والنسيج.";
    public static final String mTwSo6MX3 = "تُحوَّل خامات OBJ تقريبيًا إلى خامات معدنية-خشنة.";
    public static final String IBQujCqNK = "بعض خرائط أو خيارات MTL غير مدعومة وتم حذفها.";
    public static final String LukGpD = "لم يتم العثور على النسيج المذكور في ملف PLY هذا، لذا تم تخطيه. استورد ملف ZIP يتضمنه.";
    public static final String Cv9s9ayQ = "كشف الإطارات الميتة";
    public static final String Qaj6kQjxm = "افحص فيديو المصدر كاملًا بحثًا عن الإطارات المكررة أو المجمّدة. تظهر أزمنة المصدر أدناه. قد تُحدَّد اللقطات الثابتة المقصودة أيضًا؛ ويبقى التوقيت دون تغيير.";
    public static final String cuyukJgsw = "صارم";
    public static final String wq7KCH8 = "عادي";
    public static final String KjEUYn = "حساس";
    public static final String ZgcfN = "تعذّر فحص إطارات المصدر. قد يكون الملف أو المفكّك غير متاح.";
    public static final String N2oP35c = "Keyflow";
    public static final String oBrRiE0vj = "إلغاء";
    public static final String Oniv55y = "حذف";
    public static final String IeSHm = "إغلاق";
    public static final String IiCqZky = "رجوع";
    public static final String hRkZy9y4 = "حفظ";
    public static final String Gtg6c = "إعادة تسمية";
    public static final String IuQVpu28a = "تكرار";
    public static final String iWnsRg = "نسخ";
    public static final String l8D8scy7d = "لصق";
    public static final String P4R6v = "إزالة";
    public static final String q1hLB4 = "استيراد";
    public static final String oqUbWdr = "بلا";
    public static final String mkerS = "الإعدادات";
    public static final String Ah6rduia = "خيارات";
    public static final String u1FG3qB = "أعد المحاولة";
    public static final String tPiw8 = "مشروع جديد";
    public static final String TDDkpbJnh = "اسم المشروع";
    public static final String SdXBdlhcv = "إعادة تسمية المشروع";
    public static final String U1vIYi = "حذف المشروع";
    public static final String p18l1 = "سيُحذف المشروع وكل ما فيه من هذا الهاتف. لا يمكن التراجع عن هذا.";
    public static final String LUtSgM = "يستخدم مشروع آخر هذا الاسم";
    public static final String kcpmEQ = "إنشاء مشروع";
    public static final String m4bYvCvjS = "نسبة الأبعاد";
    public static final String fhnNz6 = "مخصص";
    public static final String bvXUS = "معدل الإطارات (FPS)";
    public static final String HB8Lld = "اللوحة";
    public static final String WTB4YtcMm = "الجودة و FPS";
    public static final String pkDLI9 = "طاولة عملك";
    public static final String cOscr = "لا توجد مشاريع بعد";
    public static final String EqMcJppq = "تصدير ملف المشروع";
    public static final String ntIBe = "استيراد ملف مشروع";
    public static final String hlInMcT9v = "كبير جدًا للرفع على Discord. احفظه ثم أرسله عبر Google Drive.";
    public static final String FDUUqOx = "تضمين الوسائط";
    public static final String njk9p = "تحتفظ الطبقات بحركتها، لكن الفيديو والصور والصوت ستكون مفقودة.";
    public static final String ybHySMqe = "جارٍ التجهيز…";
    public static final String yNIvh7A = "مشاركة";
    public static final String aiTr9M = "فشل التصدير";
    public static final String wlyTGo = "جارٍ قراءة المشروع…";
    public static final String TPBS1O = "صُدّر من";
    public static final String y3OWt = "هذا الملف ليس مشروع Keyflow.";
    public static final String a38pU = "أُنشئ بإصدار أحدث من Keyflow. حدّث التطبيق أولًا.";
    public static final String XhH81k9D = "تعذّرت قراءة المشروع الموجود بداخله.";
    public static final String BzgPQ = "تعذّرت قراءة هذا الملف.";
    public static final String JiFoXN1 = "لا توجد مساحة فارغة كافية على هذا الهاتف لهذا المشروع.";
    public static final String jLEBeR = "إعدادات المشروع";
    public static final String d15MIt = "تصدير";
    public static final String LhNpRwR = "تمويه الحركة";
    public static final String X9AvorPge = "الأب";
    public static final String wb4yn3 = "المزيد";
    public static final String hpecdqBCZ = "استيراد وسائط";
    public static final String KFVXOEM = "طبقة نص";
    public static final String KWsiwx2xp = "طبقة صلبة";
    public static final String QcPIEQ = "طبقة ضبط";
    public static final String txjLFkfK = "طبقة شكل";
    public static final String Ia2SOCR = "كاميرا";
    public static final String kwUGX = "وسائط";
    public static final String RWmEqU2p = "نص";
    public static final String hO8gI = "صلبة";
    public static final String HEa3aGKs = "ضبط";
    public static final String kcz1d = "فارغ";
    public static final String OK3eyrL = "شكل";
    public static final String ufnX8BM = "كاميرا";
    public static final String mtpd5pOCx = "التقريب (%)";
    public static final String xzdBJO2 = "فعّل مفتاح 3D لطبقة لرؤيتها عبر الكاميرا";
    public static final String rCIjswu = "أضف طبقة صوت أو فيديو ليستمع إليها الطيف";
    public static final String F0d4p = "يُرسم تأثير هذه الطبقة في 3D، لذا يبقى مفتاح 3D مفعّلًا";
    public static final String lkzyql3 = "إعدادات مسبقة";
    public static final String E9aJG = "المس المنحنى لإضافة نقطة · اسحب النقطة خارج الشبكة لإزالتها";
    public static final String HlWaGV = "لا توجد نقاط حرة في هذه القناة. أزل نقطة لإضافة أخرى";
    public static final String gmLuOJAJ = "إزالة";
    public static final String ChZSH = "إعادة ضبط";
    public static final String iNPZF = "العدسة";
    public static final String cVbEQKrjg = "زاوية الرؤية (°)";
    public static final String gbG8eZdA = "التركيز";
    public static final String yz5Liz = "عمق الميدان";
    public static final String kPbAR = "التركيز على طبقة";
    public static final String TsMot6ozX = "مسافة التركيز (px)";
    public static final String NAGe8g = "فتحة العدسة (px)";
    public static final String SvUUO = "شكل الحدقة";
    public static final String Cbmg8HJ = "دائرة";
    public static final String RnXvTp = "دوران الحدقة (°)";
    public static final String x1kkxOVU = "تعزيز الإضاءات (%)";
    public static final String OmKzJapbx = "عتبة الإضاءات (%)";
    public static final String yotYfLty = "عمق الميدان يطمس طبقات 3D فقط";
    public static final String tfOBee = "عرض 3D";
    public static final String mQ8Xg = "الكاميرا النشطة";
    public static final String PuxKoQsCl = "عرض مخصص";
    public static final String thMT7gh = "أعلى";
    public static final String eipP52h = "يسار";
    public static final String E5qKyGe2 = "ليس الناتج النهائي";
    public static final String MlWa5Jurj = "ضبط العرض المخصص";
    public static final String g190Ew0u = "دوران أفقي";
    public static final String gXJUsmP = "دوران عمودي";
    public static final String VE9pta3 = "المسافة";
    public static final String wPRFmy = "إلغاء التحديد";
    public static final String IxeTUGf = "تعديل";
    public static final String KYBRJK = "تعديل النص";
    public static final String aRYAXi1y = "تحريك";
    public static final String WSW6ryj = "حركة النص";
    public static final String q6aZsXqMf = "نقل";
    public static final String OB3W7R = "التأثيرات";
    public static final String nwFVZElZ = "إضافة تأثير";
    public static final String I0qEEqxL = "المزج";
    public static final String XgjyEkhlX = "السرعة";
    public static final String jTq6z = "مستوى الصوت";
    public static final String yOE6tqvL = "قوة المزج";
    public static final String b7DySOi1y = "الأقنعة";
    public static final String CYkWFktKI = "قناع القص";
    public static final String fL5ZEZ8 = "يظهر فقط حيث توجد بكسلات الطبقة التي تحته";
    public static final String N9K9Osmg = "تحديد كل الطبقات";
    public static final String a1ONs04vw = "تحديد عدة طبقات";
    public static final String Y9dQek = "تم التحديد";
    public static final String YpQWV0i = "تجميع الطبقات";
    public static final String gUDwEioZs = "فك التجميع";
    public static final String bGaas = "طي التحويلات";
    public static final String vMqUwkAlT = "مطوي: تصل الكاميرا إلى الطبقات الداخلية. فعّل 3D لتدويرها في الفضاء";
    public static final String irKhjQ = "مطوي: يحرّك تحويل 3D للمجموعة كل طبقة بداخلها";
    public static final String WikIoIJI = "الطي متوقف: تُعرض المجموعة كطبقة مسطحة واحدة";
    public static final String BFKse7ayi = "إضافة إلى مجموعة";
    public static final String MgROj4h = "إزالة من المجموعة";
    public static final String jjXrY = "ملء اللوحة";
    public static final String XIhlB = "احتواء في اللوحة";
    public static final String jg6lviN6h = "قلب أفقي";
    public static final String XA3eRX = "قلب عمودي";
    public static final String fmQ84 = "لون التسمية";
    public static final String y3LUwV2 = "تلقائي";
    public static final String Ogv7kGi = "معلومات الوسائط";
    public static final String V6BxoNN8m = "تحويل إلى مسار";
    public static final String x1EPk = "لا يوجد ما يمكن تحويله: هذه الطبقة ليس لها مخطط.";
    public static final String kiikVHx = "الطبقات المتأثرة";
    public static final String Ny6pvGCir = "كل الطبقات أدناه";
    public static final String HdAmwxkXH = "لا توجد طبقة أسفل هذه الطبقة";
    public static final String Qk1PpbYtY = "إظهار كل الإطارات الرئيسية";
    public static final String X1e9Mo2D = "إخفاء كل الإطارات الرئيسية";
    public static final String q5U0l = "الحافظة فارغة";
    public static final String DPdYBU = "الخصائص";
    public static final String ni3GddxR9 = "لصق الخصائص";
    public static final String ShIIXdx = "حدد طبقة لتكرارها أولًا";
    public static final String M5jUNF = "انسخ طبقة أولًا. خصائصها هي ما سيُلصق";
    public static final String aTUyazfxp = "انسخ طبقة واحدة فقط للصق خصائصها";
    public static final String kNDuw = "حدد الطبقة المراد اللصق عليها. تُتخطى الطبقة المنسوخة نفسها";
    public static final String Xd8uE = "لا تقبل الطبقات المحددة أيًّا من هذه الخصائص";
    public static final String m1spDNHM = "الموضع";
    public static final String QfEaUg = "المقياس";
    public static final String FOGymu = "الدوران";
    public static final String bMaz69 = "الارتكاز";
    public static final String xfPz6xtJ = "العتامة";
    public static final String ROry8QFPC = "التأثيرات";
    public static final String dPEvpmp = "المزج";
    public static final String Zka3SmW15 = "الأقنعة";
    public static final String TLRZkAio = "نمط النص";
    public static final String iU0xvO = "الإطارات الرئيسية";
    public static final String U9SVu6t = "انسخ إطارات رئيسية من مسار في المخطط الزمني أولًا";
    public static final String nxVUxUxp = "الكل";
    public static final String vvxzTABe = "بلا";
    public static final String XKq2fHm9 = "إضافة";
    public static final String Px2ttb7 = "استبدال";
    public static final String tZDwJ = "متحرك";
    public static final String LgTHzF = "ثابت";
    public static final String JqvipCe = "علامة";
    public static final String OmUWP = "الطبقات";
    public static final String AU4QBGuS = "تراجع";
    public static final String e4BUi9G = "إعادة";
    public static final String fl3mh3 = "الشبكة والموجّهات";
    public static final String vBlBvCZc = "تغيير حجم المعاينة (انقر مرتين لإعادة الضبط)";
    public static final String nGnEu0xuK = "الشبكة";
    public static final String i4eUlKhCh = "الخلايا";
    public static final String DljGSvp = "خلايا أقل";
    public static final String Ndtjd = "خلايا أكثر";
    public static final String HADI4L1NK = "خط رفيع";
    public static final String oZtkEm1 = "قاعدة الأثلاث";
    public static final String RWopa = "المناطق الآمنة";
    public static final String VEUll6t1 = "آمن للعنوان / للحركة";
    public static final String E042B2bOx = "مسار الحركة";
    public static final String jGzKz = "إطارات الموضع الرئيسية على اللوحة";
    public static final String wphlm = "إطار رئيسي للموضع";
    public static final String hWrXkf = "مقبض المنحنى الداخل";
    public static final String jEfKC = "مقبض المنحنى الخارج";
    public static final String JobcrRZ = "تكبير";
    public static final String nt2w5kYj = "تصغير";
    public static final String BIbGIy7Wf = "ملاءمة";
    public static final String cW5EbA = "القرص للتقريب";
    public static final String EAapf = "قرّب وحرّك العرض بإصبعين";
    public static final String HCDT5u = "الدقة";
    public static final String Dbcgj4OE = "معدل الإطارات";
    public static final String ruh9Zkc = "النسبة";
    public static final String xcKpPL = "زاوية الغالق";
    public static final String VcK4pvpo = "طول تمويه الحركة (للطبقات المفعّل فيها التمويه)";
    public static final String U9bDTX = "الخلفية";
    public static final String Ttgigzj = "اسم الملف";
    public static final String bKvTFnzU5 = "حجم الملف";
    public static final String pFgXR = "الصيغة";
    public static final String HFHAhMtLz = "مدة المصدر";
    public static final String qGXFYSSO = "طول المقطع";
    public static final String z8Yj7 = "ترميز الفيديو";
    public static final String Whm4qt = "ترميز الصوت";
    public static final String YHu5PTB = "معدل البت";
    public static final String JBn5p = "معدل العينة";
    public static final String of1LO = "القنوات";
    public static final String RuFVU = "أحادي";
    public static final String ZguRX = "ستيريو";
    public static final String doIlQFS7Q = "جارٍ القراءة…";
    public static final String LyM2S = "تعذّرت قراءة ملف المصدر";
    public static final String rpGjxz = "الموضع X";
    public static final String HIkfds = "الموضع Y";
    public static final String sclU4jWW = "الموضع Z";
    public static final String ozb27H = "المقياس (%)";
    public static final String y2SOaP60t = "المقياس X (%)";
    public static final String ChjB7ipXE = "المقياس Y (%)";
    public static final String J0aYs = "المقياس X";
    public static final String rz12Ox7 = "المقياس Y";
    public static final String uq5grBj = "فصل المقياس X/Y";
    public static final String BpCXa3 = "ربط المقياس X/Y";
    public static final String o0BzguZfK = "الموضع";
    public static final String UeIa1tnGh = "فصل الأبعاد";
    public static final String YRoQQi1NB = "دمج الأبعاد";
    public static final String RTT4ocz = "وضع النقل";
    public static final String YDJXxHx = "اسحب هنا لنقل الطبقة";
    public static final String ulhttGfCu = "دقيق";
    public static final String goRyDhFb = "مستقيم";
    public static final String qbqfZ = "إعادة للافتراضي";
    public static final String nCVPlxav = "تعبير…";
    public static final String E7l16 = "الدوران";
    public static final String QvjT5ll = "الدوران X";
    public static final String ILBREiD = "الدوران Y";
    public static final String zPZfl = "الدوران Z";
    public static final String PykKwCrNJ = "العتامة";
    public static final String ySbnrOhB = "العتامة (%)";
    public static final String OysJFfwE9 = "الارتكاز X";
    public static final String Dcf7y = "الارتكاز Y";
    public static final String YclJE = "ارتكاز مسبق";
    public static final String fYUvDJ = "محاذاة إلى اللوحة";
    public static final String qlVoZui = "السمات";
    public static final String nCCX3NG = "الارتكاز والمحاذاة";
    public static final String ZEs6HvYC = "محرر المخططات";
    public static final String uheUhko = "إضافة إطار رئيسي";
    public static final String bzfNCpUGK = "سرعة التشغيل";
    public static final String FfkMsfiq = "مستوى الصوت";
    public static final String zp1rN197 = "كتم";
    public static final String rg4iXDir = "ما فوق 100% يُطبَّق عند التصدير فقط، فلا تستطيع المعاينة التشغيل بصوت أعلى من المصدر.";
    public static final String bdA7A = "ضبط الزمن";
    public static final String aHWSCITjA = "يعمل تدرّج السرعة على مقاطع الفيديو والصوت.";
    public static final String eAB0G = "اسحب الإطارات الرئيسية عند طرفي المقطع: كلما ابتعدت قلّت السرعة، وكلما اقتربت زادت.";
    public static final String gmbw3u = "تحدد الإطارات الرئيسية أي لحظة من حركة الـ 3D تظهر هنا: كلما ابتعدت أبطأ، وكلما اقتربت أسرع، والقيم المتساوية تثبّتها. يبقى طول الطبقة كما هو.";
    public static final String uJiQw = "اختر مقطع حركة في تعديل 3D › الحركة لتغيير سرعته.";
    public static final String ttsFboFV4 = "إعادة ضبط";
    public static final String utkEm = "استيفاء الإطارات";
    public static final String bJeSc = "إيقاف";
    public static final String JkxGXwEG = "مزج الإطارات";
    public static final String G2tUMZUkZ = "التدفق الضوئي";
    public static final String kVycTzp = "يملأ الإطارات الناقصة في المقطع المبطّأ. التدفق الضوئي أوضح لكنه أثقل، وقد يلوي حواف الأجسام سريعة الحركة.";
    public static final String igkqwSB = "نص";
    public static final String rFqu1 = "المحرّك";
    public static final String fInga0ew = "خيارات المسار";
    public static final String p2h5R = "المسار";
    public static final String LyH4UOJdZ = "بلا";
    public static final String SDm45RNKd = "ارسم مسارًا من القناع ← رسم.";
    public static final String fSrzx9T = "عكس المسار";
    public static final String DaKZR = "عمودي على المسار";
    public static final String YrdZsm2N = "فرض المحاذاة";
    public static final String ZsjSaqg = "الهامش الأول";
    public static final String eR8kdLLD = "الهامش الأخير";
    public static final String hLp5n = "اكتب النص هنا...";
    public static final String bWgUnjt = "الحجم";
    public static final String sMrqKdx7 = "التباعد";
    public static final String GBntYJi = "السطر";
    public static final String XUKoRHI = "الخط";
    public static final String eD3O29 = "النمط";
    public static final String RGOVY85 = "التخطيط";
    public static final String btOOX = "الأحرف";
    public static final String zgUf2R6D3 = "الأصل";
    public static final String B7MRo = "كلها كبيرة";
    public static final String lzpv3 = "كلها صغيرة";
    public static final String KJhseckpq = "أول حرف كبير";
    public static final String mPw7q = "لكل سطر";
    public static final String ezTY0 = "كتلة";
    public static final String X3skV1y = "الحشوة";
    public static final String XjrT0j = "الزاوية";
    public static final String eLrjA = "خارج";
    public static final String Br5F9bqv = "وسط";
    public static final String wAMCTqx = "داخل";
    public static final String Nn31NjBs = "حاد";
    public static final String wglSLK = "مربع فقرة";
    public static final String w0C8eZN = "التفاف الأسطر عند حافة المربع";
    public static final String T8vEwV = "عمودي";
    public static final String qYNPmCh = "ضبط";
    public static final String RkoK7W2Xg = "أعلى";
    public static final String IgLI0pL = "وسط";
    public static final String lRtpNGHU = "أسفل";
    public static final String Qt5omzVZV = "حفظ النمط";
    public static final String fl0gBm = "تم حفظ النمط";
    public static final String iYUn58yo = "حذف هذا النمط؟";
    public static final String kQxWNR = "سيُحذف من كل المشاريع. النص الذي يستخدمه بالفعل يبقى كما هو.";
    public static final String Nm2t6 = "نظيف";
    public static final String k8rCoeWM = "حدود";
    public static final String xfi3Z = "تعليق";
    public static final String NKNRY = "أنيق";
    public static final String qXx8A = "نيون";
    public static final String PDyqTgjB = "الافتراضي";
    public static final String e3HaO4Wz = "ابحث عن خط";
    public static final String bqTDh76uC = "الكل";
    public static final String MRrS92BS = "المستوردة";
    public static final String UmM6x = "النظام";
    public static final String azblyrFC = "لا توجد خطوط مطابقة";
    public static final String QQyhf6dn = "النص الذي يستخدم هذا الخط، في هذا المشروع أو غيره، سيتحول إلى الخط الافتراضي. لا يمكن التراجع عن ذلك.";
    public static final String FVqNx = "المحاذاة";
    public static final String A4AtsLm = "ألوان أخرى";
    public static final String hATUL = "مائل";
    public static final String bYC1S3WX = "لا محرّكات بعد.";
    public static final String lpcPh4q = "إضافة محرّك";
    public static final String y0xDAxG = "نسخ الحركة";
    public static final String aaN98VJ = "تكرار الحركة";
    public static final String bUTzCtRc = "نسخ كل الحركات";
    public static final String jum9Kn = "يوجد محرّك آخر في هذه الطبقة بهذا الاسم";
    public static final String PHYknYa = "لصق الحركة";
    public static final String r7hRH7 = "تم نسخ الحركة";
    public static final String xqZO4 = "لم تُنسخ أي حركة";
    public static final String jHOMB = "الوحدة";
    public static final String Bd21E = "الكل";
    public static final String BzKHLS36z = "لكل حرف";
    public static final String xSiwlC = "لكل كلمة";
    public static final String G5CK4 = "لكل سطر";
    public static final String yv9I8 = "تدفق";
    public static final String jdDUde7s = "دخول دفعة واحدة: القوة والتأخير وقيم البداية";
    public static final String ZnK0p = "نطاق";
    public static final String UyMHhyIR3 = "خصائص يقودها محدِّدا النطاق والتذبذب";
    public static final String DrZmwry = "إضافة";
    public static final String G1r4vC = "هذا المحرّك فارغ. أضف خاصية للبدء.";
    public static final String i7IS6EX = "خاصية";
    public static final String eG3dD = "محدِّد";
    public static final String iNOuY1r4 = "نقل لأعلى";
    public static final String UbQhIB = "نقل لأسفل";
    public static final String kAIBts8Y = "إعدادات مسبقة";
    public static final String pJTAbfkQ2 = "دخول";
    public static final String ILEyUqd = "خروج";
    public static final String RfzKPzFB = "تكرار";
    public static final String BmrIJMWdv = "قريبًا";
    public static final String F4epI96U = "بحث في التأثيرات";
    public static final String FmY8vzddI = "مسح البحث";
    public static final String oqY9M = "المستخدمة مؤخرًا";
    public static final String nAaSEL = "الكل";
    public static final String krPVmAa = "شائعة";
    public static final String jH8C1Y2 = "تشويه";
    public static final String aXfJve = "محاكاة";
    public static final String xRu4xy = "توليد";
    public static final String EEWyZ1C = "حركة";
    public static final String zicgL77 = "تنميق";
    public static final String Quy33 = "إقصاء لوني";
    public static final String tuSvBfW = "انتقال";
    public static final String NtUTusc = "التحكم";
    public static final String zXwLF1 = "التكرار";
    public static final String aB2c1 = "وصفات بلمسة واحدة";
    public static final String It3EpOWBz = "يحتاج Repeater إلى طبقة لها صورتها الخاصة";
    public static final String rKI0i = "يحتاج إلى Repeater فوقه";
    public static final String GQxcT6qw = "انقل تحت Repeater";
    public static final String W4v6GKmLV = "لا يوجد Proximity فوقه — يُستخدم مركز التخطيط";
    public static final String diPhZ = "غير متاح مع Trail";
    public static final String tGzhJS = "إضافة مُعدِّل";
    public static final String pou64uGr = "تأثير";
    public static final String ksLEU = "لا توجد تأثيرات.\nاضغط + للإضافة.";
    public static final String QXwVLq = "الإعدادات";
    public static final String wjegx6Q = "نسخ التأثير";
    public static final String oX71EPP1j = "تكرار التأثير";
    public static final String oLK0r = "نسخ كل التأثيرات";
    public static final String CfP6GR1 = "لصق التأثير";
    public static final String hhnaPsco = "تم نسخ التأثير";
    public static final String nZGTs = "إعادة تسمية التأثير";
    public static final String A13FfAlK = "اسم التأثير";
    public static final String wL8I2CKnm = "يوجد تأثير آخر في هذه الطبقة بهذا الاسم";
    public static final String Rxqdg4xNH = "يجب تحديث التعبيرات التي تستخدم الاسم القديم إلى الاسم الجديد.";
    public static final String nP45DG = "نسخ مرجع التعبير";
    public static final String VEr7f = "تم نسخ مرجع التعبير";
    public static final String ESM3nLVWx = "لم يُنسخ أي تأثير";
    public static final String HHd6iUr = "المس الإطارات الرئيسية لتحديدها";
    public static final String JxbFETX8 = "لم يُنسخ شيء بعد";
    public static final String tDduBOG7 = "اللوحة المحفوظة";
    public static final String RULIFB5Z = "اضغط مطولًا للحذف";
    public static final String TtszB3WS = "التقاط من المعاينة";
    public static final String IFeBVD = "حفظ اللون";
    public static final String OcMvl8qfV = "اسحب للالتقاط";
    public static final String f0yNULz = "اللون";
    public static final String EXVA7hdZ = "بلا";
    public static final String qRyk3wvH = "إضافة طبقة شكل";
    public static final String GrwSxj = "حذف الطبقة";
    public static final String rRSBiCem = "استخراج الصوت";
    public static final String VnaAqpU = "تم استخراج الصوت إلى مسار جديد (الفيديو مكتوم)";
    public static final String Yr17B4 = "التعبئة";
    public static final String WQnR5 = "الحد";
    public static final String EV8w3vB = "الشكل";
    public static final String h8reh2LOS = "ضبط";
    public static final String UPqvNMx = "العرض";
    public static final String gLyF1RBgU = "الارتفاع";
    public static final String UAf6bt = "العمق";
    public static final String VrcxIKu7L = "الركن";
    public static final String tTXWGp4 = "السُّمك";
    public static final String ETDAQXR = "الامتداد";
    public static final String bb8rji = "الزاوية";
    public static final String T7yOJhhY = "الرأس";
    public static final String l5YgV1 = "الجسم";
    public static final String WEwnLV8 = "السعة";
    public static final String FtMQq = "المحور";
    public static final String wrzFm = "الحجم";
    public static final String OeOmJ = "الشكل";
    public static final String Kh5JpCl = "عرض الحد";
    public static final String wcazPKFoT = "قفل النسبة";
    public static final String fj6lJKQ = "تدرّج";
    public static final String nldcZ = "خطي";
    public static final String SEijLnmp = "شعاعي";
    public static final String eWAvqcxt8 = "الزاوية";
    public static final String Gq03adhQz = "المركز X";
    public static final String oeUUG = "المركز Y";
    public static final String l4kDbf2Yf = "البداية";
    public static final String ykdJZaf9L = "النهاية";
    public static final String BAutgQ1 = "بداية التدرّج";
    public static final String s9nJrm = "نهاية التدرّج";
    public static final String igWi8J = "تبديل الألوان";
    public static final String qLCGT = "التدرّج مفعّل (ضبط). يظهر هذا اللون عند إيقافه";
    public static final String rNdqki = "بحجم التركيب";
    public static final String p6neFw = "بنفس حجم التركيب";
    public static final String MJccBRGxk = "متجه";
    public static final String IFTc1ZGJ = "طبقة متجه";
    public static final String xi6mp = "مسار";
    public static final String hGdTRFb = "رسم";
    public static final String AsuoQS5 = "المسار";
    public static final String tThc63z = "أب النقطة";
    public static final String Oy4LmH = "إنشاء كائن فارغ هنا";
    public static final String gtauzr = "إنشاء كائنات فارغة لكل النقاط";
    public static final String l4Hvmml8 = "ربط بـ";
    public static final String bgTuWPUhH = "فك الربط";
    public static final String YUYLup = "لا كائنات فارغة في هذه الحاوية";
    public static final String wcOHhm = "المزيد";
    public static final String xnEwz9hVh = "معاينة";
    public static final String HgK5Vl6 = "المعاينة مفعّلة · التعديل متوقف مؤقتًا";
    public static final String qb1PpZK = "الاستدقاق";
    public static final String TxycDRdE = "بداية الاستدقاق";
    public static final String gMsaley1b = "نهاية الاستدقاق";
    public static final String yTQFys = "تخفيف الاستدقاق";
    public static final String tn9In = "اسحب للتحريك";
    public static final String hjjDEj = "قلم";
    public static final String iAExh = "تحديد";
    public static final String FUVvZxWGi = "ناعم";
    public static final String EyEjhLpAO = "ركن";
    public static final String b1UBBNLYI = "حر";
    public static final String lV2pJ5 = "حذف";
    public static final String wbZUL = "النقطة السابقة";
    public static final String EwlRESHx = "النقطة التالية";
    public static final String VFUyC7YF = "مسار جديد";
    public static final String gW0ZUbm = "مسار مغلق";
    public static final String c2PS2zw = "التقاط";
    public static final String Kl9Om7Ysr = "تم";
    public static final String Yr06rg = "ثقوب زوجي-فردي";
    public static final String Q8vCfWq2 = "الإصبع: نقرة = ركن · سحب = منحنى · نقرة على الخط = إضافة نقطة";
    public static final String TFGZk = "الإصبع: اسحب النقاط والمقابض · نقرة على الخط = إضافة نقطة";
    public static final String PXcH4bbo = "نقرة";
    public static final String b043z = "ضغط مطول";
    public static final String aAWX8Fpzo = "سحب";
    public static final String NSe0qPs3 = "ارفع للتحرير";
    public static final String z0RjZJX = "واصل الضغط…";
    public static final String HWwJL = "جارٍ السحب";
    public static final String h3AhcO61 = "إضافة ركن";
    public static final String Li6kv4 = "إضافة منحنى";
    public static final String fUZep = "تحديد";
    public static final String QIEm9345 = "إلغاء التحديد";
    public static final String AUtMIa = "إغلاق المسار";
    public static final String f83ILs3 = "نقل النقطة";
    public static final String M3c5f = "نقل المقبض";
    public static final String qVUD4pxU = "إضافة نقطة على الخط";
    public static final String UVOsn2il = "إضافة نقطة في المنتصف";
    public static final String oBEEshgjQ = "إضافة وسحب";
    public static final String UZU7M0Kz = "النقطة الأولى";
    public static final String jcTOC = "مقبض الدخول";
    public static final String ju4Uf6de = "مقبض الخروج";
    public static final String knc4Xfd = "على الخط";
    public static final String e2Vg6c = "منتصف الخط";
    public static final String VpEmFpT = "الحد";
    public static final String TB40kuC = "قص المسارات";
    public static final String d5ICYTRg = "الطرف";
    public static final String fA64O3 = "الوصلة";
    public static final String Txec8rBhB = "الشرطة";
    public static final String I5TTIx = "الفجوة";
    public static final String kNzuZTi = "إزاحة الشرطة";
    public static final String EScMMx8 = "البداية";
    public static final String O8bTd5m = "النهاية";
    public static final String ze6Fba = "الإزاحة";
    public static final String xJvHhvtyl = "مسطح";
    public static final String siPoiO5Oc = "مستدير";
    public static final String QhCrI = "مربع";
    public static final String G8oeKjbx = "حاد";
    public static final String mYDcoeFTo = "مستدير";
    public static final String PYxtPZ = "مشطوف";
    public static final String k3arClo = "قناع";
    public static final String p8uHFfBP = "الأقنعة";
    public static final String BEo3CeU = "الحافة";
    public static final String HsstD2K = "مستطيل";
    public static final String IhgDfIcZE = "إهليلج";
    public static final String VV7AWSP = "قلم";
    public static final String v6y7L = "لا أقنعة بعد. أضف قناعًا لقص هذه الطبقة بشكل معين.";
    public static final String Z4ztLr = "أضف قناعًا أو اختر واحدًا أولًا.";
    public static final String pL8Qp2 = "الوضع";
    public static final String HtqhYjc = "معكوس";
    public static final String RwOQt7 = "حذف القناع";
    public static final String ZBeCWe1ka = "تكرار القناع";
    public static final String eoApm = "تنعيم الحافة";
    public static final String nW0wwj = "عتامة القناع";
    public static final String H46R4CHOz = "التوسيع";
    public static final String CCFXPF0 = "روتو";
    public static final String K0MjLsSnP = "فرشاة روتو";
    public static final String eBzj9N = "بدء فرشاة روتو";
    public static final String ijnPjP = "ارسم باللون الأخضر فوق الكائن. بدّل إلى «الخلفية» وارسم بالأحمر لاستبعاد مناطق.";
    public static final String ckTbiE = "الكائن";
    public static final String WYmajH = "الخلفية";
    public static final String V7phbl = "فرشاة";
    public static final String qJTKy = "تتبّع المقطع كاملًا";
    public static final String dXMxY = "تحديث الإطارات الأخرى";
    public static final String OAI0V4 = "إلغاء";
    public static final String QVEUB = "تراجع عن الضربة";
    public static final String IALHzKX = "جارٍ تحميل نموذج الكائن…";
    public static final String ShT7yzZT5 = "جارٍ البحث عن الكائن…";
    public static final String ZlL054B = "جارٍ الحفظ…";
    public static final String nK3JlSVix = "تعمل فرشاة روتو على طبقات الفيديو.";
    public static final String BIjaL = "أوقف المثبّت لاستخدام فرشاة روتو على هذا المقطع.";
    public static final String hulq3 = "يتعذّر فك ترميز هذا المقطع لفرشاة روتو.";
    public static final String poCzwR = "فشلت فرشاة روتو. حاول مجددًا.";
    public static final String mu5TVBP6 = "تغيّرت الضربات منذ التتبّع. حدّث الإطارات الأخرى.";
    public static final String H0meak = "كل الإطارات محدّثة.";
    public static final String uSL9nwcI = "الحافة";
    public static final String LdM7Xpp7w = "تنعيم";
    public static final String ZLvIgRiFz = "نموذج الكائن غير متاح. يُستخدم اللون والحواف فقط.";
    public static final String vc6Poe = "هذا قناع فرشاة روتو، ارسمه من تبويب روتو.";
    public static final String btfjPLm = "نطاق تتبّع روتو";
    public static final String y4idVZE = "الإطار الأساسي";
    public static final String yqUWcfZwO = "تصحيح";
    public static final String FpDsn = "الإطار السابق";
    public static final String fEbMuq = "الإطار التالي";
    public static final String Thgr2pem = "إظهار النتيجة";
    public static final String HJSUd = "تصدير المشروع";
    public static final String SehmFRzp = "صيغة إخراج الفيديو";
    public static final String C2nVV = "جارٍ تجهيز الموارد...";
    public static final String miCrDdKTD = "جارٍ ضغط الفيديو...";
    public static final String BoG8w = "حدث خطأ أثناء التصدير.";
    public static final String APK7DYvtE = "اكتمل التصدير!";
    public static final String B5Ls0 = "العودة إلى المحرر";
    public static final String aTnTW = "معاينة التصدير";
    public static final String Dmbos = "افحص النتيجة قبل الحفظ. لم تُحفظ في المعرض بعد.";
    public static final String S6TGft = "حفظ في المعرض";
    public static final String V05dejO = "تجاهل";
    public static final String oMuHQPV4C = "جارٍ الحفظ...";
    public static final String CIozqj9 = "فشل التصدير";
    public static final String t1JJUv4nR = "خُفضت الدقة تلقائيًا لتناسب قدرة الجهاز.";
    public static final String wJeV5k = "حُفظ الفيديو بدون صوته: فشل مزج الصوت على هذا الجهاز.";
    public static final String Xp7Kvkm = "في هذه الدقة رُسمت بعض نماذج 3D المتداخلة بالترتيب القديم (الذاكرة غير كافية). اختر دقة أقل لتبقى متداخلة.";
    public static final String djPnsU3 = "حدث خطأ غير معروف.";
    public static final String y8D34pUs = "الحجم التقديري للملف";
    public static final String zx489t = "ذاكرة هذا الهاتف قليلة، وقد يفشل التصدير فوق 720p. يمكنك المحاولة مع ذلك.";
    public static final String EKl9N = "الوقت التقديري للتصدير";
    public static final String j2qnGGAf = "بناءً على آخر تصدير لهذا المشروع على هذا الهاتف.";
    public static final String RAhG6CWS4 = "تلقائي";
    public static final String RZJhYR7 = "منخفض";
    public static final String Qu9x6R = "متوسط";
    public static final String D07Uk = "مرتفع";
    public static final String AYxwr = "الأقصى";
    public static final String aT7aq4 = "مخصص";
    public static final String WoybGk9p = "التقاط إطار (PNG)";
    public static final String NhfFKqPFY = "جارٍ التقاط الإطار...";
    public static final String MaUFXo = "معاينة اللقطة";
    public static final String zNSx0E = "إضافة وسائط";
    public static final String xsHoDzb = "إضافة إلى المشروع";
    public static final String mmPzE = "الصور";
    public static final String vHLkArS = "الفيديو";
    public static final String cV2DUrIoi = "الصوت";
    public static final String wk4qPw = "ابحث عن صوت أو فنان";
    public static final String gpEBf = "لا يوجد صوت مطابق.";
    public static final String w2Xonsy = "جارٍ طلب الوصول إلى الوسائط…";
    public static final String j1K5669 = "جارٍ التحميل…";
    public static final String U0nEpVm = "الوصول إلى الوسائط مطلوب لعرض معرضك داخل التطبيق.";
    public static final String Oibdn4l = "فتح الإعدادات";
    public static final String TRGYnCml = "استخدام مدير الملفات";
    public static final String DemLY = "اختيار من الجهاز";
    public static final String hz9TjZ7k = "تُختار الصور ومقاطع الفيديو بأداة الاختيار الخاصة بـ Android، فلا يطلب Keyflow الوصول إلى معرضك بالكامل. اضغط مطولًا على عنصر هناك لمعاينته. المجلد غير مدرج ضمن «الألبومات»؟ تصفّح كل المجلدات بدلًا من ذلك.";
    public static final String Loe3uKY8R = "تصفّح كل المجلدات";
    public static final String t7h0Lw72g = "الكل";
    public static final String o0ZUlGl = "تشغيل";
    public static final String AvJzZCRf = "إيقاف مؤقت";
    public static final String uAs0Syy = "الخط غير مدعوم (.ttf / .otf)";
    public static final String TNCMbByD = "صيغة الوسائط غير مدعومة";
    public static final String rI6N8J7d = "حدد طبقة لنسخها أولًا";
    public static final String bvnWFGXfW = "انسخ طبقة أولًا";
    public static final String iRWUz = "حدد طبقة لتجميعها أولًا";
    public static final String OdyvU546S = "يلزم إطاران رئيسيان على الأقل لتعديل تخفيف الحركة";
    public static final String rhEsU5 = "فشل استيراد الوسائط";
    public static final String wiWiPZB = "تم استيراد PSD";
    public static final String mepfe = "ملفات PSD: اضغط تصفح كل المجلدات";
    public static final String DecJq8XA = "ملفات PSB (المستندات الكبيرة) غير مدعومة. احفظه بصيغة PSD.";
    public static final String kStmBj4F = "ملفات PSD بعمق 8 بت فقط مدعومة. حوّله إلى 8 بت لكل قناة.";
    public static final String u4ojcAg = "ملفات PSD بنظام RGB فقط مدعومة. غيّر وضع الألوان إلى RGB.";
    public static final String KXtU40e = "يستخدم ملف PSD هذا ضغط ZIP، وهو غير مدعوم بعد.";
    public static final String op5Ry = "ملف PSD هذا كبير جدًا للاستيراد على هذا الهاتف.";
    public static final String UU8WC0B = "ملف PSD هذا تالف أو تعذّرت قراءته.";
    public static final String roKxPZAdt = "اختر صورة أو فيديو لاستبدال هذه الطبقة";
    public static final String TvTeYHft = "استبدال الوسائط";
    public static final String NmW8EW = "وضع الوسائط الجديدة";
    public static final String gz82Bwwv = "الموضع فقط";
    public static final String qHdqMrr = "احتواء";
    public static final String zp1t5 = "تمديد";
    public static final String bIZI8uXQb = "نفس المكان، بحجم الوسائط الجديدة نفسه.";
    public static final String eO26j = "تُحتوى داخل إطار الوسائط القديمة مع الحفاظ على النسبة.";
    public static final String zDGiPpt7 = "تملأ إطار الوسائط القديمة تمامًا. قد تبدو مضغوطة.";
    public static final String xx8Cl = "عند إضافة عدة ملفات";
    public static final String J3JFmSR7 = "واحدًا تلو الآخر";
    public static final String q0e8Yff = "كلها معًا";
    public static final String UpcHuSs = "يبدأ كل ملف حيث ينتهي السابق.";
    public static final String z2zRmbNAd = "يبدأ كل ملف عند مؤشر التشغيل، مرصوفًا كطبقات.";
    public static final String v8Q242F = "ضع مؤشر التشغيل داخل الطبقة للقص";
    public static final String EvVuT9FBt = "تعذّر التقاط اللون من الشاشة";
    public static final String pOZQrrMu5 = "أُغلق التطبيق بشكل غير متوقع";
    public static final String p0xGmRFX9 = "حُفظ على هذا الجهاز تقرير عمّا حدث. إرساله هو السبيل الوحيد لإصلاح هذا الخطأ؛ فهو يحتوي على الخطأ وطراز جهازك فقط، ولا شيء من مشاريعك.";
    public static final String q6xC4q = "إرسال التقرير";
    public static final String BzHJ2 = "ليس الآن";
    public static final String QENyu4 = "تقرير تعطل Keyflow";
    public static final String iC97vg = "لا توجد طبقات للتصدير في هذا المشروع بعد.";
    public static final String dmwLG9iQp = "ليس لهذا المشروع مدة للعرض. امنح طبقة طولًا أولًا.";
    public static final String zXAtVx4u = "تعذّرت قراءة المشروع. افتحه في المحرر مرة واحدة ثم صدّره مجددًا.";
    public static final String n5IxHaO = "نفدت الذاكرة أثناء عرض الفيديو. جرّب دقة أقل أو صدّر جزءًا أقصر من المشروع.";
    public static final String r9phQ = "لا توجد مساحة تخزين كافية لعرض هذا الفيديو. حرّر بعض المساحة وحاول مجددًا.";
    public static final String bAEcY = "رفض مرمّز الفيديو في هذا الجهاز عملية التصدير. جرّب دقة أو معدل إطارات أقل.";
    public static final String Wdbqe = "لم يعد الفيديو المعروض متاحًا. صدّر مجددًا من فضلك.";
    public static final String JPg2Z1L = "تعذّر الحفظ في المعرض. ملفك المعروض محفوظ لإعادة المحاولة. افحص مساحة التخزين واسمح بالوصول إلى التخزين إن طُلب، ثم حاول الحفظ مجددًا.";
    public static final String mCGmCRW = "معاينة GPU غير متاحة على هذا الجهاز، وتُعرض المعاينة الأساسية بدلًا منها.";
    public static final String IS9v1DpN = "تسمية العلامة";
    public static final String gkW2pCA = "اسم العلامة";
    public static final String DlTIRa = "يمكن للتعبيرات الوصول إلى هذه العلامة بالاسم: marker.key(\"name\")";
    public static final String I3k2M3 = "التطبيق";
    public static final String h7yR2 = "هذا الجهاز";
    public static final String v2bbm = "المساعدة";
    public static final String eK9rF7 = "اللغة";
    public static final String f96LEpA = "استخدام لغة الهاتف";
    public static final String fTkY3b8 = "البناء";
    public static final String mdb6d = "الطراز";
    public static final String jQ5FNQp = "Android";
    public static final String mJ0Y7QkZ = "GPU";
    public static final String qpa2lv = "يُعرف بعد فتح مشروع مرة واحدة";
    public static final String CXeYg = "نسخ معلومات الجهاز";
    public static final String rwjeq = "تم النسخ";
    public static final String ZzGvp9z = "إرسال آخر تقرير تعطل";
    public static final String P6ghhKX = "أُغلق Keyflow بشكل غير متوقع في وقت ما، وما يزال التقرير على هذا الهاتف. إرساله هو السبيل الوحيد لإصلاح ذلك التعطل.";
    public static final String dHE3mJna = "انضم إلى مجتمع Keyflow على Discord";
    public static final String CYlxBT = "اطرح أسئلتك وشارك مقاطعك وكن أول من يعلم بالتحديثات";
    public static final String Z2qTR3J = "حجم الواجهة";
    public static final String aAKFOgtZF = "تلقائي";
    public static final String OJBakbOE = "يُبقي الأزرار واللوحات بالحجم المعتاد لهذا الهاتف، حتى عندما يجعل أصغر عرض (خيارات المطور) أو حجم العرض كل شيء أصغر";
    public static final String V0lNCJI = "أصغر (70%)";
    public static final String lwpHdgN8 = "صغير (85%)";
    public static final String VXtlSxY1 = "كبير (115%)";
    public static final String KZnCc = "أكبر (130%)";
    public static final String oQpyb = "اتباع Android";
    public static final String CQOy3m = "استخدم الحجم من إعدادات العرض في Android كما هو";
    public static final String rUC2C = "الحجم المستخدم (مقابل Android)";
    public static final String AfvYCn = "الإبلاغ عن مشكلة";
    public static final String abfa99w = "صف ما حدث من خطأ. تُرفق تفاصيل الإصدار والجهاز تلقائيًا، فهي في الغالب ما يحدد إمكانية العثور على الخطأ أصلًا. لا يُضمَّن أي شيء من مشاريعك.";
    public static final String xqv9LS = "ملخص في سطر واحد";
    public static final String nntB6 = "مثال: يصبح النص غير مرئي بعد إضافة Glow";
    public static final String aVT8UTdKa = "ما الذي حدث";
    public static final String qXVWGl = "ما كنت تتوقعه وما حدث بدلًا من ذلك";
    public static final String DbGQX10CH = "ما فعلته قبل ذلك مباشرة (اختياري)";
    public static final String Y2tFac8KB = "الخطوات المؤدية إليه، إن أمكنك تكراره";
    public static final String OnwhP = "مرفق تلقائيًا";
    public static final String D8X9FKl = "إرسال";
    public static final String CzTLs = "تقرير مشكلة Keyflow";
    public static final String yRmmncVe = "PRO";
    public static final String SWovo0uRZ = "Keyflow Pro";
    public static final String iUuhCJp = "افتح كل التأثيرات والأدوات";
    public static final String xSHCvGQ = "كل تأثيرات Pro: Glow وParticles وChroma Key وغيرها";
    public static final String u7QQRBvi = "طبقات كاميرا 3D";
    public static final String MITR2QJIt = "تدرّج السرعة";
    public static final String Eubmlj9pJ = "مثبّت الفيديو";
    public static final String B9GrEyG = "ادعم التطوير المستقل";
    public static final String brRiCPTB = "Pro مفعّل";
    public static final String PkewBYc = "شكرًا لدعمك Keyflow. جميع تأثيرات Pro وميزاتها مفتوحة.";
    public static final String UQmw74 = "إدارة الاشتراك";
    public static final String d0dAe4g27 = "استعادة المشتريات";
    public static final String zvF04kB3 = "تمت استعادة Pro";
    public static final String kppSbArm = "لا يوجد اشتراك نشط في Keyflow Pro على حساب Google هذا";
    public static final String VYA65X = "تعذّر الاتصال بـ Google Play. افحص اتصالك وحاول مجددًا.";
    public static final String xOB9v = "أسبوعي";
    public static final String pmP4T3 = "شهري";
    public static final String OfgwsMjT = "سنوي";
    public static final String JHrN3W = "أسبوع";
    public static final String F0MdPqD = "شهر";
    public static final String dJwVW = "سنة";
    public static final String kKMXOGsie = "أفضل قيمة";
    public static final String vTfV1sc9 = "اشتراك";
    public static final String mabtIzrE = "الدفع قيد الانتظار. يُفتح Pro فور اكتمال الدفع.";
    public static final String r8XD9sx = "لم تتم عملية الشراء. حاول مجددًا.";
    public static final String GNxzq85x = "مرحبًا بك في Keyflow Pro!";
    public static final String fxCD7W = "فوترة Google Play غير متاحة على هذا الجهاز. تأكد من تثبيت متجر Play وتسجيل دخولك.";
    public static final String DKrJny = "تعذّر تحميل الاشتراكات الآن. افحص اتصالك وحاول مجددًا.";
    public static final String ilR1z1Z = "أعد المحاولة";
    public static final String zs92pkwM = Y4rQFLLv(new int[]{1648, 1567, Token.DO, 1648, 1635, 1653, 1552, 1566, Token.DO, 1565, 1642, 1565, Token.DO, 1661, 1566, 1564, 1641, 1652, 1651, Token.DO, 1567, 1564, Token.DO, 17, 63, 35, 60, 54, 53, 45, 1622, Token.DO, 1566, 1642, 1661, Token.DO, 1566, 1661, Token.DO, 1552, 1567, 1561, 1564, Token.DO, 1563, 1648, 1655, Token.DO, 10, 40, 53, Token.DO, 1563, 1552, 1565, 1661, Token.IF, Token.DO, 1552, 1648, 1554, 1563, 1643, Token.DO, 10, 40, 53, Token.DO, 1563, 1560, 1645, Token.DO, 1563, 1552, Token.DO, 1661, 1566, 1648, 1645, 1650, 1552, 1560, Token.DO, 1661, 1566, 1643, 1641, 1567, 1552, Token.DO, 1567, 1564, Token.DO, 29, 53, 53, 61, 54, 63, Token.DO, 10, 54, 59, 35, Token.IF});
    public static final String WKGzlHT = "فتح Google Play";
    public static final String xHNU6P = "تأثيرات Pro تتطلب Keyflow الرسمي";
    public static final String nwJRr = Y4rQFLLv(new int[]{1648, 1567, Token.DO, 1648, 1635, 1653, 1552, 1566, Token.DO, 1565, 1642, 1565, Token.DO, 1661, 1566, 1564, 1641, 1652, 1651, Token.DO, 1567, 1564, Token.DO, 17, 63, 35, 60, 54, 53, 45, Token.DO, 1554, 1566, 1552, 1641, 1648, Token.DO, 1661, 1566, 1564, 1641, 1652, 1651, Token.DO, 1661, 1566, 1657, 1647, 1566, 1552, 1651, Token.DO, 1567, 1564, Token.DO, 29, 53, 53, 61, 54, 63, Token.DO, 10, 54, 59, 35, 1622, Token.DO, 1566, 1642, 1661, Token.DO, 1566, 1661, Token.DO, 1648, 1634, 1565, 1643, Token.DO, 1648, 1657, 1649, 1552, 1643, 1661, 1648, Token.DO, 10, 40, 53, Token.DO, 1563, 1552, 1565, 1661, Token.IF, Token.DO, 1661, 1566, 1648, 1645, 1650, 1552, 1560, Token.DO, 1661, 1566, 1643, 1641, 1567, 1552, Token.DO, 1567, 1654, 1661, 1564, 1552, Token.DO, 1635, 1566, 1555, Token.DO, 29, 53, 53, 61, 54, 63, Token.DO, 10, 54, 59, 35, 1622, Token.DO, 1554, 1552, 1567, 1561, 1564, 1561, Token.DO, 1648, 1654, 1643, 1650, 1651, Token.DO, 1561, 1566, Token.DO, 1648, 1657, 1649, 1552, 1643, 1661, 1648, Token.DO, 10, 40, 53, Token.DO, 1565, 1564, 1661, 1561, Token.IF, 80, 80, 1566, 1648, 1649, 1650, 1552, 1648, 1565, Token.DO, 1635, 1566, 1552, 1561, Token.DO, 1663, 1640, 1661, 1566, 1651, Token.DO, 1565, 1642, 1565, Token.DO, 1661, 1566, 1564, 1641, 1652, 1651, Token.DO, 1657, 1554, 1566, 1553, 1661, 1622, Token.DO, 1567, 1567, 1661, Token.DO, 1552, 1655, 1642, 1563, Token.DO, 1567, 1646, 1661, 1643, 1552, 1635, 1565, 1661, Token.IF, Token.DO, 1661, 1655, 1563, 1634, Token.DO, 1561, 1566, Token.DO, 1567, 1646, 1643, 1554, 1635, Token.DO, 1650, 1562, Token.DO, 241, 1648, 1647, 1653, 1552, 1643, Token.DO, 1567, 1566, 1563, Token.DO, 1661, 1566, 1567, 1646, 1643, 1554, 1635, 225, Token.DO, 1560, 1650, 1566, Token.DO, 1642, 1566, 1561, Token.IF});
    public static final String k9rivCfb = "ليس الآن";
    public static final String iDnL9k = "مفعّل";
    public static final String dY7ONH = "افتح كل تأثيرات Pro والكاميرا وتدرّج السرعة";
    public static final String UmR2BZ = "يستخدم هذا المشروع ميزات Pro";
    public static final String qrcXwAQp = "كل شيء يعمل في المحرر. أما تصديره فيتطلب Keyflow Pro.";
    public static final String cs0u1pGu1 = "تعذّر تأكيد Pro لديك";
    public static final String VYE07zCf = "تعذّر على Keyflow تأكيد اشتراكك مع Google Play. افحص اتصالك ثم حاول مجددًا.";
    public static final String hmT0cRsn = "افتح Pro للتصدير";
    public static final String KnBfO = "الكاميرا";
    public static final String UsdDl = "تدرّج السرعة";
    public static final String knBULd74 = "المثبّت";
    public static final String bQsic6 = "فرشاة روتو";
    public static final String YaCQAHPC = "السرعة المتغيرة مع الزمن (التدرّج) تتطلب Pro للتصدير. السرعة الثابتة مجانية.";
    public static final String Au3hwFUl8 = "أو أزلها للتصدير مجانًا. يمكنك أيضًا مشاهدة إعلان قصير في شاشة التصدير للتصدير مرة واحدة.";
    public static final String Ud7FOmK = "فهمت";
    public static final String EzB2z = "عدم الإظهار مجددًا";
    public static final String zlU84Yv = "تحميل الإعلان…";
    public static final String ndwugv5d = "لا مزيد من تصديرات الإعلانات اليوم. حاول غدًا أو احصل على Pro.";
    public static final String vUcOKr = "لا يتوفر إعلان الآن، فالإعلانات محدودة مؤقتًا. اضغط مرة أخرى؛ وإن لم يظهر إعلان، يُفتح التصدير دون إعلان.";
    public static final String qwtWiNX = "أُغلق الإعلان قبل نهايته، فلم يُفتح التصدير.";
    public static final String xaGF33ZL = "خيارات خصوصية الإعلانات";
    public static final String jJYkNcD = "غيّر كيف قد تستخدم إعلانات التصدير بياناتك";
    public static final String i0xLLSmeV = "الملف الشخصي";
    public static final String hAKD4YNtH = "مجاني";
    public static final String O95VA2YRY = "الخطة المجانية";
    public static final String YhnlD = "تعمل تأثيرات Pro والكاميرا وتدرّج السرعة كلها في المحرر. أما تصديرها فيتطلب Keyflow Pro.";
    public static final String xggp5 = "الاشتراك";
    public static final String HxfeV = "الحالة";
    public static final String Vx3tbBBaR = "غير مشترك";
    public static final String wle3RIFd = "الدفع قيد الانتظار";
    public static final String GWHEhs8x = "التجديد";
    public static final String zIrTe = "يتجدد تلقائيًا";
    public static final String de7EoyJjq = "ملغى · Pro حتى نهاية الفترة";
    public static final String ibFvTM = "منذ";
    public static final String p0AC7 = "رقم الطلب";
    public static final String hLzUM = "آخر تحقق من Google Play";
    public static final String SREosBPU3 = "لم يتم بعد";
    public static final String DsV1b = "الترقية إلى Pro";
    public static final String qn7s9G = "تحديث الحالة";
    public static final String Q5K9j2MhL = "ما يفتحه Pro";
    public static final String cgqG9 = "مفتوح";
    public static final String ilanp = "يتطلب Pro للتصدير";
    public static final String LS2lZonX = "تتبّع";
    public static final String KDTYvFGP = "يحلل اللقطات وينشئ كاميرا 3D تتحرك مثل الكاميرا الحقيقية. يعمل بأفضل شكل عندما تتحرك الكاميرا جانبيًا عبر مشهد ثابت.";
    public static final String yKzICv9tX = "تتبّع الكاميرا";
    public static final String Uh8mXh3Y = "تتبّع مجددًا";
    public static final String VOJbUaEdM = "إلغاء";
    public static final String xHxmWv2R = " · تدوير على حامل";
    public static final String zLI4fV = "المس نقاط التتبّع حيث ستوضع الطبقة الجديدة";
    public static final String eNaADAB = "أنشئ طبقة 3D على الهدف:";
    public static final String wGv8e = "نص";
    public static final String bFhmAs4TF = "صلبة";
    public static final String mN2S8r5E8 = "فارغ";
    public static final String i2jku9G = "حجم الهدف";
    public static final String mfpnsH1J = "كاميرا متتبع 3D";
    public static final String Baz7OvVG = "تم إنشاء كاميرا 3D. المس نقاط التتبّع لإضافة طبقات";
    public static final String cwCQ3M = "تغيّر توقيت المقطع بعد التتبّع (السرعة أو إعادة تعيين الوقت أو القص) — الكاميرا لم تعد مطابقة.";
    public static final String BU6QCgHd = "إعادة ملاءمة الكاميرا";
    public static final String DI7PshGiJ = "أُعيدت ملاءمة الكاميرا للتوقيت الجديد";
    public static final String QeEe75E3 = "لا توجد تفاصيل كافية للتتبّع. استخدم لقطات ذات نسيج أكثر وتمويه أقل.";
    public static final String Yr1fmu = "تعذّر حل الكاميرا. يجب أن تتحرك (لا أن تقرّب فقط) عبر مشهد ثابت.";
    public static final String f9ngf = "وسّط الفيديو في الإطار قبل التتبّع (محاذاة ← وسط).";
    public static final String iQ4f0Yv = "الفيديو ممدود. اجعل مقياسه X وY متساويين قبل التتبّع.";
    public static final String rwRjel = "طبقة الفيديو تتحرك. أزل حركة موضعها ومقياسها ودورانها قبل التتبّع.";
    public static final String YdqlSklH5 = "أوقف مفتاح 3D للفيديو، فاللقطات هي التي تُحل منها الكاميرا.";
    public static final String vG0TgZt = "لا يستطيع تتبّع 3D قراءة هذا الفيديو على هذا الجهاز.";
    public static final String Ddy3Owkg = "فشل التتبّع.";
    public static final String Cby0QUZ = "حذف النقاط";
    public static final String SlUSlF5 = "امسح بالفرشاة النقاط التي ليست جزءًا من المشهد الثابت، كالأشخاص والسيارات والانعكاسات. المس نقطة لتبديلها.";
    public static final String rh5wJ = "تعيين كأرضية";
    public static final String zEzLgXWXs = "تم تعيين الأرضية. تحريك X أو Z ينزلق الآن على الأرض";
    public static final String tsNjAW75 = " · الأرضية معيّنة";
    public static final String ATeIoEz = "المثبّت";
    public static final String bcFS3sd = "كاميرا 3D";
    public static final String sLftYO = "يخفف اهتزاز اليد. تُحلَّل اللقطات مرة واحدة، ثم يحدّث كل إعداد أدناه المعاينة فورًا.";
    public static final String tq1BRfOLJ = "تثبيت";
    public static final String SeEEn4uU = "مثبّت · الحواف ظاهرة";
    public static final String KrR7VsEwm = "المثبّت متوقف";
    public static final String B8CclnT5 = "لهذا المقطع أيضًا تتبّع كاميرا 3D — تتبع كاميرته التثبيت، لذا تبقى الطبقات الموضوعة عليه ملتصقة باللقطات.";
    public static final String WBG7H = "النتيجة";
    public static final String Ik2cBn = "حركة سلسة";
    public static final String hwtiy2jFx = "بلا حركة";
    public static final String NslaacaoU = "النعومة";
    public static final String R6EdoVk = "الطريقة";
    public static final String J92e0 = "الموضع";
    public static final String qzAK4 = "الموضع · المقياس · الدوران";
    public static final String MAEOR1cP = "التأطير";
    public static final String yDcn75H1 = "قص وتحجيم تلقائي";
    public static final String sqfTN7h = "إظهار الحواف";
    public static final String VRAtBMqJ = "تحريك الفيديو";
    public static final String SrCp1ZDS = "يتحرك الفيديو كله لإلغاء الاهتزاز، دون قص أو تكبير. قد تظهر اللوحة حوله.";
    public static final String CBKM0r = "مثبّت · الفيديو يتحرك";
    public static final String BD3Vg = "إظهار نقاط التتبع";
    public static final String ol2rVLL = "الأخضر: نقاط متتبَّعة · الرمادي: مُتجاهلة (تتحرك وحدها)";
    public static final String DQzGl = "أقصى تحجيم";
    public static final String RgbJj = "حلّل مجددًا";
    public static final String La7z4 = "إزالة";
    public static final String P8d6JZ = "الهدف";
    public static final String h4xgEb = "الإطار كاملًا";
    public static final String Is71g = "كائن";
    public static final String QQiOq43Tg = "اسحب المربع إلى الكائن المراد تثبيته، واسحب زاويته لتغيير حجمه. يبقى الكائن في مكانه في هذا الإطار.";
    public static final String adWAG = "تثبيت الكائن";
    public static final String E3McfIvY5 = "اختيار الكائن مجددًا";
    public static final String QNnVU8 = "حرّك مؤشر التشغيل إلى داخل المقطع لوضع المربع.";
    public static final String HniPpUVAw = "اختر عنصرًا";
    public static final String PQh0UtMVR = "ضع مربعًا على العنصر لقفله. يبقى التثبيت الحالي حتى تقفل.";
    public static final String Pm93M = "حلّل الإطار كله مجددًا بدل العنصر.";
    public static final String ZGHxGw = "تحويل إلى إطارات مفتاحية";
    public static final String c1RDac = "تم التحويل إلى إطارات مفتاحية";
    public static final String MlITu3Std = "حركة المثبّت الآن في الإطارات المفتاحية للموضع والتحجيم والدوران. استعده لتغيير إعداداته مجددًا.";
    public static final String xNkxVAt = "استعادة المثبّت";
    public static final String TBLtd = "تم تحويل المثبّت إلى إطارات مفتاحية";
    public static final String px7MTZ = "تمت استعادة المثبّت";
    public static final String PjvLP5zd = "تعذّرت قراءة هذا الفيديو على هذا الجهاز.";
    public static final String BBEOTEU = "تخفيف";
    public static final String gCTHDpC = "القيمة";
    public static final String KXzxTojGs = "السرعة";
    public static final String vmERt = "بيزييه";
    public static final String i8tsV = "مرن";
    public static final String C1U6j0z = "ارتداد";
    public static final String thpXMJrvj = "موجة";
    public static final String bEtTS7u5R = "درجات";
    public static final String iC5jDL = "نوع المنحنى";
    public static final String JixDtWZg8 = "التذبذبات";
    public static final String wpy6DFd = "الارتدادات";
    public static final String wmZ4U = "الموجات";
    public static final String oo0TDXyig = "الدرجات";
    public static final String mvyHz1wj = "إغلاق";
    public static final String ax73ys6 = "عكس";
    public static final String QE3ZRjl7 = "نسخ المنحنى";
    public static final String aL3qecnNs = "لصق المنحنى";
    public static final String Bz2LOT = "إعادة المنحنى إلى الخطي";
    public static final String CEZkj = "حفظ كإعداد مسبق";
    public static final String EcTE43QjJ = "تم الحفظ";
    public static final String BgB5JR2b = "الأحدث";
    public static final String xpLKS = "تطبيق على كل المقاطع";
    public static final String mGvT2NJD = "تثبيت في الأعلى";
    public static final String skrR3dy5 = "فك التثبيت";
    public static final String wIIV3aQIC = "حذف الإعداد المسبق";
    public static final String XwahAdC0s = "إعداد مسبق مدمج";
    public static final String Pn6a3 = "القيمة نفسها في الإطارين: التوقيت فقط";
    public static final String sKmvvSY = "شكّل هذا المنحنى من تبويب التخفيف";
    public static final String gc1LjEOa = "معاينة ثقيلة · 4x+";
    public static final String G2jUC = "ملاءمة للعرض";
    public static final String Lf26X = "تعديل 3D";
    public static final String MJwbab = "إصبع واحد للدوران · إصبعان للتحريك والقرص · انقر النموذج مرتين للتركيز عليه";
    public static final String I0LX3UEG = "جارٍ تحميل النموذج…";
    public static final String XWfOImR2 = "النموذج كله";
    public static final String qiFQK2 = "المس جزءًا من النموذج لتغيير ذلك الجزء فقط";
    public static final String bBYynVQU0 = "المس جزءًا آخر، أو مساحة فارغة لتحديد النموذج كله";
    public static final String NsycAc6 = "المظهر";
    public static final String iKXk9O = "اللمعان";
    public static final String lrvR59urb = "اختر جزءًا لتغيير لونه وتوهجه";
    public static final String FVaFT = "إلغاء التغييرات";
    public static final String Tl0IEzVd = "إلغاء كل التغييرات";
    public static final String f2he3NDMX = "تعذّر تحميل هذا النموذج هنا. قد يكون ملفه مفقودًا أو نفدت ذاكرة الهاتف.";
    public static final String CVrfXF = "هذه الخيارات تغيّر طريقة رؤيتك للنموذج هنا فقط؛ ولا يتغيّر المشروع. الموضع هو النقطة التي يدور العرض حولها، ويتحرك التقريب نحوها.";
    public static final String XIdXy = "دوران";
    public static final String J0dJW11v = "إمالة";
    public static final String T1dbH1PhV = "تقريب";
    public static final String AvxT7 = "العدسة";
    public static final String MlwePZr = "الموضع X";
    public static final String fEP3A = "الموضع Y";
    public static final String U9NDJ = "الموضع Z";
    public static final String yKqBu = "إخفاء اللوحة";
    public static final String QtK94 = "إخفاء العظام";
    public static final String V48VRQ = "إظهار العظام";
    public static final String F8QnQ = "الشبكة";
    public static final String oxMdjwE = "أشعة";
    public static final String BbCaqb = "إظهار اللوحة";
    public static final String PbssQT = "إعادة ضبط العرض";
    public static final String mKkdeh1n = "متقدم";
    public static final String hSbmOOYpS = "معاينات محايدة · يبقى نسيجك ولونك وحركتك";
    public static final String skHLVV3N = "محسوب بتعبير · عدّله من المخطط الزمني";
    public static final String PoYmn8 = "غير مسجل لهذا الاستيراد";
    public static final String o46sS24v = "نموذج ثابت";
    public static final String yQ9WjVhx = "المصدر";
    public static final String l5elqu = "المثلثات";
    public static final String EK0fh = "النسيج";
    public static final String Nx6I69Okh = "الوضعية";
    public static final String puctOas = "المظلّل";
    public static final String v6O74 = "اللون";
    public static final String yAUw8y4 = "التوهج";
    public static final String twUyv = "في المشروع، عند دوران النموذج، الأضواء…";
    public static final String mIcXH = "الظلال";
    public static final String WcJQ8TJs = "أرضية الظل";
    public static final String SgbvQYz = "قوة الظل";
    public static final String GyIhdqP = "نعومة الظل";
    public static final String ZgRwyff = "إزاحة الأرضية";
    public static final String eIQ1zDi = "اللون";
    public static final String ktvBo0L = "الاتجاه";
    public static final String TxtvkB = "السمت";
    public static final String Ionr5 = "الارتفاع";
    public static final String SMMcYUt = "تؤثر الإضاءة في المظهرين الواقعي والكرتوني";
    public static final String Q2clnpx = "اسحب نقطة لتحريك ذلك الضوء. البقعة الساطعة على الكرة هي لمعانه.";
    public static final String K802TLKgl = "أمام";
    public static final String AJsUy = "خلف";
    public static final String Hn9f5 = "عن هذا النموذج";
    public static final String XrnXK = "لا حركة خاصة لهذا النموذج.";
    public static final String gtp81z = "وضعية ثابتة";
    public static final String K7J2i7 = "اختر مقطعًا لتشغيل حركة النموذج نفسها.";
    public static final String Lr9cY = "تشغيل";
    public static final String BpOIqxlg = "إيقاف مؤقت";
    public static final String A8piLJ = "تكرار";
    public static final String nDfyRj = "السرعة";
    public static final String M3FHZtEgl = "ابدأ هنا";
    public static final String ubASm = "يعمل المقطع بزمن الطبقة نفسها، في المحرر والعرض المسبق والتصدير.";
    public static final String qeHVffBS = "أصبحت السرعة ونقطة البدء تتبعان إطارات ضبط الزمن لهذه الطبقة (لوحة السرعة في الخط الزمني الرئيسي). ما زال التكرار يعمل.";
    public static final String V1Nyfy8 = "تعذّر تحميل نموذج 3D. أعد المحاولة أو افحص ملفاته.";
    public static final String xLGVs = "تحرير الجدول";
    public static final String sWTgFpF = "استيراد CSV";
    public static final String cuxJalo = "لا يوجد جدول في الحافظة للصق";
    public static final String q1Kn5 = "تعذّرت قراءة جدول من ذلك الملف";
    public static final String nk5V1 = "الجدول كبير جدًا — أبقِه أقل من 256 KB";
    public static final String Vmx5y = "الصف الأول = أسماء الأعمدة";
    public static final String AolgDABUP = "الأعمدة";
    public static final String aAzyXjY = "إضافة عمود";
    public static final String mR9lCDKMT = "حذف عمود";
    public static final String TI6MlN7X = "إضافة صف";
    public static final String Ovbds = "حذف صف";
    public static final String Vua6fIbB0 = "إيقاف";
    public static final String gppYSf8ze = "الربط والسلوكيات…";
    public static final String zGimHmR = "ربط";
    public static final String r8HydocZN = "تشويش";
    public static final String tYwiBV = "تذبذب";
    public static final String QdcaHa69 = "تكرار الإطارات الرئيسية";
    public static final String jPKe5h = "خطوات";
    public static final String wReBNmU = "أضف بطاقة بالأسفل: الربط يحرّك هذه الخاصية من طبقة أخرى، والبطاقات الأخرى تضيف حركة. تعمل البطاقات من الأعلى إلى الأسفل.";
    public static final String MBoqIHG = "لهذه الخاصية كود مكتوب يدويًا. إضافة بطاقة ستستبدله.";
    public static final String BLW58Hib = "عرض الكود";
    public static final String YhNIBo = "إخفاء الكود";
    public static final String tWCCspag = "محرر الكود";
    public static final String k82znm5Q = "تحويل إلى تعبير";
    public static final String lCm5r = "تم";
    public static final String UFqkv = "الربط بأي طبقة؟";
    public static final String IpnRs = "أي خاصية؟";
    public static final String R3HqM = "(هذه الطبقة)";
    public static final String B2Xz6HPY = "الطبقة غير موجودة";
    public static final String OdnpPXyg = "استبدال";
    public static final String x83PT3c = "إضافة";
    public static final String mDBDhw = "المحور";
    public static final String ruTIIP = "الكل";
    public static final String Wr9bod = "تحويل النطاق";
    public static final String b3DvlD2IU = "تقييد";
    public static final String ntTgPntK = "الإدخال من";
    public static final String n9O0k = "الإدخال إلى";
    public static final String ezIpL = "الإخراج من";
    public static final String FZAHrWL = "الإخراج إلى";
    public static final String qO6lvfHF = "ضرب";
    public static final String xyWye = "إزاحة";
    public static final String ViD5PPkmk = "تأخير (ث)";
    public static final String I52ap = "المقدار";
    public static final String lRjxkm = "السرعة (Hz)";
    public static final String dK8NK = "البذرة";
    public static final String rr9b1UDe = "الطور (°)";
    public static final String YRIYBg9M7 = "دورة";
    public static final String DLvq4 = "ذهاب وإياب";
    public static final String DnaEf = "تراكم";
    public static final String gewAgjjDL = "استمرار";
    public static final String ahiS5aTd = "خطوات / ث";
    public static final String lILWD = "الموضع (الكل)";
    public static final String yH1Tibe = "الحجم (كلاهما)";
    public static final String PPBph5 = "نقل لأعلى";
    public static final String jI7E8j0kt = "إزالة البطاقة";
    public static final String u8iKB1q = "تشغيل البطاقة أو إيقافها";
    public static final String rUsYl = "إضافة بطاقة";
    public static final String gHgwQX4 = "الوضع";
    public static final String UX4QT = "المصدر";
    public static final String mnhdeYF = "حرّكها من خاصية أخرى أو من شريط تمرير";
    public static final String FKbd3xY = "اهتزاز عشوائي";
    public static final String p08muzCW = "تأرجح ذهابًا وإيابًا";
    public static final String QyROnT = "تكرار الإطارات المفتاحية";
    public static final String YYlOdBqV = "حركة متقطعة";
    public static final String DqirW = "اختيار";
    public static final String iXuPi = "الاختيار من أي طبقة؟";
    public static final String aX95f = "التحويل";
    public static final String ioKTpZ = "المقياس";
    public static final String AnNgxL = "نقطة الارتكاز";
    public static final String NMgNnpiEw = "تحكم";
    public static final String VeU8L = "أي عنصر تحكم تريد إضافته؟";
    public static final String Nr4zlJD4 = "إعداد مسبق";
    public static final String tEOHHpp = "اختر طبقة واحدة لحفظها كإعداد مسبق";
    public static final String W9lws = "طبقة الصوت لا تحتوي على شيء يُحفظ كإعداد مسبق";
    public static final String h2fRkSbJ = "حفظ إعداد مسبق";
    public static final String BoLccl = "اسم الإعداد المسبق";
    public static final String xGB1Pgx = "حفظ الإعداد المسبق";
    public static final String p4n5oRHB = "تعذّر حفظ الإعداد المسبق";
    public static final String uAph957O = "تعذّرت قراءة إعداداتك المسبقة، لذلك لم يتغير شيء. أعد تشغيل Keyflow وحاول مجددًا.";
    public static final String j1o6b = "إعدادات مسبقة";
    public static final String IA2DUy = "استيراد";
    public static final String SIymU = "لا توجد إعدادات مسبقة بعد. اختر طبقة، ثم Layers › إعداد مسبق للحفظ.";
    public static final String tY7m5zs = "ثابت";
    public static final String hPGHGLCb = "تعبير";
    public static final String kkmNj4q = "المزيد";
    public static final String m3vXUA3D = "تحديث من الطبقة";
    public static final String Cib9uFq = "مشاركة…";
    public static final String zhic5 = "إعادة تسمية الإعداد المسبق";
    public static final String C43Scbnp = "اختر طبقة أولًا";
    public static final String rYUmK0mzt = "مشاركة الإعدادات المسبقة";
    public static final String EW2ye2cOl = "اختر واحدًا أو أكثر. تُرسل كلها في ملف صغير واحد.";
    public static final String Occ3s = "اسم الحزمة";
    public static final String QbdNPN = "حفظ على الجهاز";
    public static final String vaAlQLFWD = "تعذّرت مشاركة الملف";
    public static final String w0hAi = "داخل هذا الملف";
    public static final String ajxYnc8 = "تعمل تأثيرات Pro في المحرر. التصدير يتطلب Pro.";
    public static final String u6dVVfDh7 = "هذا الملف ليس ملف إعدادات مسبقة من Keyflow";
    public static final String g8qYjP = "أُنشئ ملف الإعدادات المسبقة هذا بإصدار أحدث من Keyflow. حدّث التطبيق لفتحه.";
    public static final String JcKZFJQve = "هذا الملف أكبر من أن يكون ملف إعدادات مسبقة";
    public static final String E6RLb2C = "ملف الإعدادات المسبقة هذا تالف وتعذّرت قراءته";
    public static final String y3HHov = "في الأمام";
    public static final String PBLX9 = "المدى";
    public static final String tghk91g58 = "حيث تتداخل الصورة مع نفسها، تُرسم المنطقة حول دبوس Front في الأعلى. القيمة الأقل من 0 ترسلها إلى الخلف. يُقاس المدى على امتداد الصورة.";
    public static final String i0XyEa = "تسجيل";
    public static final String UvmACzv = "السرعة";
    public static final String PltOS = "التنعيم";
    public static final String dh902MtP9 = "اضغط مطولًا على الدبوس واسحبه: يتحرك مؤشر التشغيل وتتحول حركتك إلى إطارات مفتاحية. إصبعان للإلغاء.";
    public static final String M0vJUkky = "Null عند الدبوس";
    public static final String Mcml6r = "ربط بـ Null";
    public static final String YHKDZ = "بدون ربط";
    public static final String m7Td3MS0 = "لا توجد طبقات Null بعد";
    public static final String KRcImUyU = "المعاملات";
    public static final String RrZNvaJgJ = "معامل";
    public static final String xTirdsCZF = "ضبط الشكل";
    public static final String IzZIzfA = "Warp";
    public static final String ViHNOGjvD = "رمش تلقائي";
    public static final String DZiAEa8a = "حركة الفم (صوت)";
    public static final String noDzM1cI9 = "ريغ وجه سريع";
    public static final String oipjGSO = "المعاملات أشرطة تمرير تحرّك الأشكال المحفوظة لهذه الطبقة وللطبقات التي بداخلها.";
    public static final String jwhq4Tl = "إضافة معامل";
    public static final String YaRCkX = "التفات الرأس";
    public static final String KXDKy6VS = "إيماءة";
    public static final String x89T44 = "ميل";
    public static final String AyRzAj = "فتح العين اليسرى";
    public static final String cYDAC = "فتح العين اليمنى";
    public static final String MkA1Ef = "فتح الفم";
    public static final String VDY5eRwen = "الجسم";
    public static final String BiACEwx = "النطاق";
    public static final String CdOtRs = "الحد الأدنى";
    public static final String cfYo74I = "الحد الأقصى";
    public static final String xA9snrtB = "قيمة الراحة";
    public static final String BIAphC = "حذف الشكل عند هذه القيمة";
    public static final String wQq6P = "حذف المعامل";
    public static final String kKNQMheG = "لا يوجد شكل محفوظ عند هذه القيمة";
    public static final String Cj5dcbNqg = "تم حذف الشكل";
    public static final String Exbo7p = "دمج مع…";
    public static final String GRG5ciOJY = "جارٍ تسجيل شكل: عدّل الطبقات ثم اضغط حفظ على اللوحة.";
    public static final String osynhCxY = "حرّك شريط التمرير بعيدًا عن قيمة الراحة أولًا";
    public static final String DM851jHaj = "لم يتغير شيء، لذا لم يُحفظ أي شكل";
    public static final String yee1uIs = "تم تخطي الخصائص التي لها expression نشط";
    public static final String pw8t1d = "هذه الطبقة تحمل بالفعل أقصى عدد من المعاملات";
    public static final String OYcW4 = "لا يوجد معامل آخر للدمج معه";
    public static final String SPBvN2 = "تشغيل Warp";
    public static final String guuj97 = "أعمدة";
    public static final String zvVt8V1ny = "صفوف";
    public static final String ZMUExkYtf = "ناعم";
    public static final String myPf3U3b = "مستقيم";
    public static final String C70TrQ = "نقاط";
    public static final String fTW8PVxf = "مربع";
    public static final String z5X76 = "إعادة تعيين";
    public static final String RaEV3q = "إزالة Warp";
    public static final String K1ZYs = "استخدام Warp مجاني في المحرر؛ تصديره يتطلب Pro.";
    public static final String xud3bMvuI = "اسحب النقاط على اللوحة لثني الصورة. استخدم ضبط الشكل على معامل لتحريكها.";
    public static final String cf6jIWG = "غيّر حجم الشبكة بعد انتهاء التسجيل";
    public static final String nV4sM42 = "شبكة Warp";
    public static final String gmwDG8 = "متوسط الفاصل";
    public static final String i1xHil7q = "العشوائية";
    public static final String W2cV2SiD = "الإغلاق";
    public static final String WOvcIp = "مغلقة";
    public static final String ETJKZ = "الفتح";
    public static final String gV37I = "رمشة مزدوجة";
    public static final String uY5ba5R = "Seed";
    public static final String A2yDED = "قيمة الإغلاق";
    public static final String vhatE = "قيمة الفتح";
    public static final String MIsga1 = "الصوت من";
    public static final String mmKyTe = "أضف طبقة صوت أو فيديو أولًا";
    public static final String v4nM7k = "الكسب";
    public static final String lOM56Qgp = "حد الصمت";
    public static final String DihUC = "الصعود";
    public static final String E2gbl0 = "الهبوط";
    public static final String ODTyEQI = "التفاصيل";
    public static final String rtKoZu = "جارٍ قراءة الصوت…";
    public static final String Bz57Kiw = "تعذّرت قراءة هذا الصوت";
    public static final String NlGnwG = "إنشاء إطارات رئيسية";
    public static final String zNW1K = "استبدال";
    public static final String CF1qAa = "Warp";
    public static final String Z9QB9l = "شبكة Warp للطبقات والمجموعات";
    public static final String Fll936DY = "الحجم";
    public static final String bkmzgIGm9 = "يدوّر الصورة ويغيّر حجمها حول هذه النقطة، وتبقى الدبابيس الأخرى في مكانها. يبقى هذا الدبوس حيث وضعته.";
    public static final String M4CMoUT = "يحرّك الصورة ويدوّرها ويغيّر حجمها حول هذه النقطة. بعد نحو 100° قد ينثني مثلث أو اثنان بجوار الدبوس، وتبدو 360° مثل 0°.";

    public static String W2CfFaub(int i) {
        return i == 1 ? "إطار رئيسي واحد" : lwH0w.ADIKda(i, "إطارات رئيسية (", ")");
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
        this.f6rOkeW.getClass();
        return "Name";
    }

    @Override // defpackage.clnTCv2M
    public final String A13FfAlK() {
        return qwtWiNX;
    }

    @Override // defpackage.clnTCv2M
    public final String A18VK() {
        return Ddy3Owkg;
    }

    @Override // defpackage.clnTCv2M
    public final String A2yDED() {
        return UX4QT;
    }

    @Override // defpackage.clnTCv2M
    public final String A3Za5KB() {
        return DeqBrqJkz;
    }

    @Override // defpackage.clnTCv2M
    public final String A4AtsLm() {
        return q5U0l;
    }

    @Override // defpackage.clnTCv2M
    public final String A8piLJ() {
        return F4epI96U;
    }

    @Override // defpackage.clnTCv2M
    public final String AAWjF6fH(String str) {
        return "هنا: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String ABtCvv() {
        return M5jUNF;
    }

    @Override // defpackage.clnTCv2M
    public final String ADIKda() {
        return wL8I2CKnm;
    }

    @Override // defpackage.clnTCv2M
    public final String AHJEORv6k() {
        return nV4sM42;
    }

    @Override // defpackage.clnTCv2M
    public final String AJsUy() {
        return QfEaUg;
    }

    @Override // defpackage.clnTCv2M
    public final String AP6Mffu() {
        return Pm93M;
    }

    @Override // defpackage.clnTCv2M
    public final String APK7DYvtE(float f) {
        return f < 0.8f ? "واسع" : f > 1.25f ? "طويل" : "عادي";
    }

    @Override // defpackage.clnTCv2M
    public final String ATeIoEz(String str) {
        this.f6rOkeW.getClass();
        return "by ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String AU4QBGuS() {
        return VeU8L;
    }

    @Override // defpackage.clnTCv2M
    public final String AUtMIa() {
        return bYC1S3WX;
    }

    @Override // defpackage.clnTCv2M
    public final String AYxwr(String str) {
        return FrFCZD.M2b6zB(str) ? "الأوزان" : "الأوزان · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String AfvYCn() {
        return u6dVVfDh7;
    }

    @Override // defpackage.clnTCv2M
    public final String Agu3mUSmE() {
        return CQOy3m;
    }

    @Override // defpackage.clnTCv2M
    public final String Ah6rduia() {
        return vvxzTABe;
    }

    @Override // defpackage.clnTCv2M
    public final String AkeQq() {
        return wrzFm;
    }

    @Override // defpackage.clnTCv2M
    public final String AnNgxL() {
        return pJTAbfkQ2;
    }

    @Override // defpackage.clnTCv2M
    public final String AoawjDXQW() {
        return O6GpiiET;
    }

    @Override // defpackage.clnTCv2M
    public final String AolgDABUP() {
        return R1vdR7EM7;
    }

    @Override // defpackage.clnTCv2M
    public final String ArC5gVS() {
        return EqMcJppq;
    }

    @Override // defpackage.clnTCv2M
    public final String ArOFjJ() {
        return YaCQAHPC;
    }

    @Override // defpackage.clnTCv2M
    public final String AsuoQS5() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.SELLX;
    }

    @Override // defpackage.clnTCv2M
    public final String Au3hwFUl8(int i) {
        return i > 0 ? "حذف المحدد: ".concat(W2CfFaub(i)) : "حذف الإطارات المحددة";
    }

    @Override // defpackage.clnTCv2M
    public final String AvJzZCRf() {
        return hLzUM;
    }

    @Override // defpackage.clnTCv2M
    public final String AvxT7() {
        return IA2DUy;
    }

    @Override // defpackage.clnTCv2M
    public final String AyRzAj() {
        return AvJzZCRf;
    }

    @Override // defpackage.clnTCv2M
    public final String B2Xz6HPY() {
        return jGzKz;
    }

    @Override // defpackage.clnTCv2M
    public final String B5Ls0() {
        return Q2clnpx;
    }

    @Override // defpackage.clnTCv2M
    public final String B7IKWc(String str) {
        return H6OWkXZ5h.VqSO4Lt("لا يوجد ", str, " هنا.");
    }

    @Override // defpackage.clnTCv2M
    public final String B7MRo() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.FZAHrWL;
    }

    @Override // defpackage.clnTCv2M
    public final String B8CclnT5() {
        return G5CK4;
    }

    @Override // defpackage.clnTCv2M
    public final String B9GrEyG() {
        return YpQWV0i;
    }

    @Override // defpackage.clnTCv2M
    public final String BAutgQ1() {
        return LS2lZonX;
    }

    @Override // defpackage.clnTCv2M
    public final String BBEOTEU() {
        return EScMMx8;
    }

    @Override // defpackage.clnTCv2M
    public final String BD3Vg() {
        return ZnK0p;
    }

    @Override // defpackage.clnTCv2M
    public final String BEo3CeU(String str) {
        str.getClass();
        return "تم الحفظ في ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String BFKse7ayi() {
        return HniPpUVAw;
    }

    @Override // defpackage.clnTCv2M
    public final String BFsDGWV() {
        return B9GrEyG;
    }

    @Override // defpackage.clnTCv2M
    public final String BFu1Wj68() {
        return z0RjZJX;
    }

    @Override // defpackage.clnTCv2M
    public final String BIAphC() {
        return ktvBo0L;
    }

    @Override // defpackage.clnTCv2M
    public final String BIbGIy7Wf() {
        return eK9rF7;
    }

    @Override // defpackage.clnTCv2M
    public final String BIjaL() {
        return aB2c1;
    }

    @Override // defpackage.clnTCv2M
    public final String BLW58Hib() {
        return kppSbArm;
    }

    @Override // defpackage.clnTCv2M
    public final String BRpXtesT() {
        return mKkdeh1n;
    }

    @Override // defpackage.clnTCv2M
    public final String BShIA() {
        return PDyqTgjB;
    }

    @Override // defpackage.clnTCv2M
    public final String BU6QCgHd() {
        return XrnXK;
    }

    @Override // defpackage.clnTCv2M
    public final String BYEGmI() {
        return Je7HgT;
    }

    @Override // defpackage.clnTCv2M
    public final String Baz7OvVG() {
        return jH8C1Y2;
    }

    @Override // defpackage.clnTCv2M
    public final String BbCaqb(int i, boolean Ads_z) {
        return Ads_z ? lwH0w.ADIKda(i, "تحسين الفيديو · ", "% · متوقف مؤقتًا أثناء التشغيل") : lwH0w.ADIKda(i, "تحسين الفيديو للمعاينة · ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String Bd21E() {
        return X1e9Mo2D;
    }

    @Override // defpackage.clnTCv2M
    public final String BeCsUfuE() {
        return gtauzr;
    }

    @Override // defpackage.clnTCv2M
    public final String BgB5JR2b(int i) {
        return this.f6rOkeW.BgB5JR2b(i);
    }

    @Override // defpackage.clnTCv2M
    public final String BiACEwx() {
        return UU8WC0B;
    }

    @Override // defpackage.clnTCv2M
    public final String BmrIJMWdv(String str) {
        str.getClass();
        return "النتيجة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String BnSUp07bN() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.nccOKIk2y;
    }

    @Override // defpackage.clnTCv2M
    public final String BoG8w() {
        return EV8w3vB;
    }

    @Override // defpackage.clnTCv2M
    public final String BoLccl() {
        return qb1PpZK;
    }

    @Override // defpackage.clnTCv2M
    public final String BokXk9Ih(String str) {
        return this.f6rOkeW.BokXk9Ih(str);
    }

    @Override // defpackage.clnTCv2M
    public final String BpCXa3() {
        return nwJRr;
    }

    @Override // defpackage.clnTCv2M
    public final String BpOIqxlg() {
        return V6BxoNN8m;
    }

    @Override // defpackage.clnTCv2M
    public final String BquJ9gI() {
        return RgbJj;
    }

    @Override // defpackage.clnTCv2M
    public final String Br5F9bqv() {
        return j1K5669;
    }

    @Override // defpackage.clnTCv2M
    public final String By6LdAA() {
        return qXx8A;
    }

    @Override // defpackage.clnTCv2M
    public final String Bz2LOT() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.bxOJi0xM;
    }

    @Override // defpackage.clnTCv2M
    public final String Bz57Kiw() {
        return tuSvBfW;
    }

    @Override // defpackage.clnTCv2M
    public final String BzHJ2() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.iypDQvy;
    }

    @Override // defpackage.clnTCv2M
    public final String BzKHLS36z(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return str.concat(" moves across the pad. Pick the slider that moves Ads_up and down.");
    }

    @Override // defpackage.clnTCv2M
    public final String BzgPQ() {
        return y8D34pUs;
    }

    @Override // defpackage.clnTCv2M
    public final String BzjNqBI() {
        return WNWt17i;
    }

    @Override // defpackage.clnTCv2M
    public final String C1U6j0z() {
        return l844Z;
    }

    @Override // defpackage.clnTCv2M
    public final String C1ybcQF() {
        return eG3dD;
    }

    @Override // defpackage.clnTCv2M
    public final String C2nVV(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str + " السبب: " + str2 + ".";
    }

    @Override // defpackage.clnTCv2M
    public final String C43Scbnp(int i) {
        return lwH0w.ADIKda(i, "إزاحة الوقت: حتى ", " عمليات تصيير إضافية لكل إطار");
    }

    @Override // defpackage.clnTCv2M
    public final String C5ARi() {
        return yv9I8;
    }

    @Override // defpackage.clnTCv2M
    public final String C5clS() {
        return Qaj6kQjxm;
    }

    @Override // defpackage.clnTCv2M
    public final String C70TrQ() {
        return cgqG9;
    }

    @Override // defpackage.clnTCv2M
    public final String C9ory9() {
        return GRG5ciOJY;
    }

    @Override // defpackage.clnTCv2M
    public final String CBKM0r() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.I5TTIx;
    }

    @Override // defpackage.clnTCv2M
    public final String CCFXPF0(int i) {
        return lwH0w.ADIKda(i, "تم نقل ", " كائن إلى المشهد");
    }

    @Override // defpackage.clnTCv2M
    public final String CEZkj() {
        return wpy6DFd;
    }

    @Override // defpackage.clnTCv2M
    public final String CEu4U() {
        return J3JFmSR7;
    }

    @Override // defpackage.clnTCv2M
    public final String CF1qAa() {
        return eIQ1zDi;
    }

    @Override // defpackage.clnTCv2M
    public final String CIozqj9() {
        return g8qYjP;
    }

    @Override // defpackage.clnTCv2M
    public final String CJY3HkVY() {
        return dK8NK;
    }

    @Override // defpackage.clnTCv2M
    public final String CQOy3m() {
        return yQ9WjVhx;
    }

    @Override // defpackage.clnTCv2M
    public final String CVrfXF() {
        return WcJQ8TJs;
    }

    @Override // defpackage.clnTCv2M
    public final String CXeYg(String str) {
        this.f6rOkeW.getClass();
        return str.concat(" removed");
    }

    @Override // defpackage.clnTCv2M
    public final String CYkWFktKI() {
        return sWTgFpF;
    }

    @Override // defpackage.clnTCv2M
    public final String CYlxBT(int i) {
        return lwH0w.pCMOplmOO(i, "نقطة ");
    }

    @Override // defpackage.clnTCv2M
    public final String CaRhJh1() {
        return kQxWNR;
    }

    @Override // defpackage.clnTCv2M
    public final String CagVe() {
        return vG0TgZt;
    }

    @Override // defpackage.clnTCv2M
    public final String Cbmg8HJ() {
        return RULIFB5Z;
    }

    @Override // defpackage.clnTCv2M
    public final String Cby0QUZ() {
        return KnBfO;
    }

    @Override // defpackage.clnTCv2M
    public final String CdOtRs() {
        return DbGQX10CH;
    }

    @Override // defpackage.clnTCv2M
    public final String CfEtv() {
        return kKMXOGsie;
    }

    @Override // defpackage.clnTCv2M
    public final String CfP6GR1() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.TB40kuC;
    }

    @Override // defpackage.clnTCv2M
    public final String Cg5pP93o() {
        this.f6rOkeW.getClass();
        return "Gravity";
    }

    @Override // defpackage.clnTCv2M
    public final String ChGta() {
        return mdb6d;
    }

    @Override // defpackage.clnTCv2M
    public final String ChZSH(String str, boolean Ads_z) {
        str.getClass();
        return this.f6rOkeW.ChZSH(str, Ads_z);
    }

    @Override // defpackage.clnTCv2M
    public final String ChjB7ipXE() {
        return O95VA2YRY;
    }

    @Override // defpackage.clnTCv2M
    public final String Cib9uFq(int i) {
        return (String) oq9Xze3p.w1oFEcp8("الخامة", "الأضواء", "العرض", "النص").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String Cj5dcbNqg() {
        return ksLEU;
    }

    @Override // defpackage.clnTCv2M
    public final String ClBsewQ() {
        return YrdZsm2N;
    }

    @Override // defpackage.clnTCv2M
    public final String CmvTkTSp() {
        return bKvTFnzU5;
    }

    @Override // defpackage.clnTCv2M
    public final String Cv9s9ayQ() {
        return ABtCvv;
    }

    @Override // defpackage.clnTCv2M
    public final String CzENy() {
        return Vx3tbBBaR;
    }

    @Override // defpackage.clnTCv2M
    public final String CzTLs() {
        return F0d4p;
    }

    @Override // defpackage.clnTCv2M
    public final String D07Uk() {
        return PuxKoQsCl;
    }

    @Override // defpackage.clnTCv2M
    public final String D8X9FKl() {
        return JcKZFJQve;
    }

    @Override // defpackage.clnTCv2M
    public final String DEGPR() {
        return skrR3dy5;
    }

    @Override // defpackage.clnTCv2M
    public final String DI7PshGiJ(int i, int i2) {
        return i == 0 ? "لم يُكتشف أي إطار مكرر." : lwH0w.AAWjF6fH("نطاقات محتملة: ", i, " · إطارات مكررة: ", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String DKPo68eHk() {
        return BD3Vg;
    }

    @Override // defpackage.clnTCv2M
    public final String DKrJny() {
        return gc1LjEOa;
    }

    @Override // defpackage.clnTCv2M
    public final String DLvq4() {
        return Nr4zlJD4;
    }

    @Override // defpackage.clnTCv2M
    public final String DLw2k() {
        return gCTHDpC;
    }

    @Override // defpackage.clnTCv2M
    public final String DM851jHaj() {
        return KjEUYn;
    }

    @Override // defpackage.clnTCv2M
    public final String DPdYBU(int i) {
        return lwH0w.pCMOplmOO(i, "معامل ");
    }

    @Override // defpackage.clnTCv2M
    public final String DQzGl() {
        return NKNRY;
    }

    @Override // defpackage.clnTCv2M
    public final String DSfFkaXGD() {
        return LFT4GofUr;
    }

    @Override // defpackage.clnTCv2M
    public final String DVehOvVpO(String str) {
        return H6OWkXZ5h.VqSO4Lt("يستخدم تأثير Pro: ", str, ". التحرير مجاني؛ والتصدير معه يتطلب Pro.");
    }

    @Override // defpackage.clnTCv2M
    public final String DZiAEa8a() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.u8iKB1q;
    }

    @Override // defpackage.clnTCv2M
    public final String DaKZR(int i, int i2) {
        return lwH0w.QVd7WzeM(" px)", i2, lwH0w.qLct9R1Ik("تم تخطي ", " لأنها كبيرة جدًا (أكبر من ", i, " × ", i2));
    }

    @Override // defpackage.clnTCv2M
    public final String DbGQX10CH() {
        return XjrT0j;
    }

    @Override // defpackage.clnTCv2M
    public final String Dbcgj4OE() {
        return jTq6z;
    }

    @Override // defpackage.clnTCv2M
    public final String Dc94ikjtN(String str, String str2) {
        str.getClass();
        str2.getClass();
        return this.f6rOkeW.Dc94ikjtN(str, str2);
    }

    @Override // defpackage.clnTCv2M
    public final String Dcf7y() {
        return YhNIBo;
    }

    @Override // defpackage.clnTCv2M
    public final String Dd84Bjkqc() {
        return FVaFT;
    }

    @Override // defpackage.clnTCv2M
    public final String Ddy3Owkg() {
        return ybHySMqe;
    }

    @Override // defpackage.clnTCv2M
    public final String DecJq8XA() {
        return K0MjLsSnP;
    }

    @Override // defpackage.clnTCv2M
    public final String DemLY() {
        return FpDsn;
    }

    @Override // defpackage.clnTCv2M
    public final String DeqBrqJkz() {
        return YRIYBg9M7;
    }

    @Override // defpackage.clnTCv2M
    public final String DihUC() {
        return o46sS24v;
    }

    @Override // defpackage.clnTCv2M
    public final String Dk5Gz5n() {
        this.f6rOkeW.getClass();
        return "Show handles";
    }

    @Override // defpackage.clnTCv2M
    public final String DlTIRa(String str) {
        str.getClass();
        return this.f6rOkeW.DlTIRa(str);
    }

    @Override // defpackage.clnTCv2M
    public final String DljGSvp() {
        return a38pU;
    }

    @Override // defpackage.clnTCv2M
    public final String Dmbos() {
        return pCMOplmOO;
    }

    @Override // defpackage.clnTCv2M
    public final String DnaEf() {
        return JkxGXwEG;
    }

    @Override // defpackage.clnTCv2M
    public final String DqirW() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.rj2oTU;
    }

    @Override // defpackage.clnTCv2M
    public final String DrZmwry(String str) {
        this.f6rOkeW.getClass();
        return "v".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String DsV1b() {
        return T1dbH1PhV;
    }

    @Override // defpackage.clnTCv2M
    public final String Dvw0y() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ahiS5aTd;
    }

    @Override // defpackage.clnTCv2M
    public final String E042B2bOx() {
        return EKl9N;
    }

    @Override // defpackage.clnTCv2M
    public final String E2gbl0() {
        return NUNRJ;
    }

    @Override // defpackage.clnTCv2M
    public final String E3McfIvY5() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.f83ILs3;
    }

    @Override // defpackage.clnTCv2M
    public final String E5qKyGe2() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.H46R4CHOz;
    }

    @Override // defpackage.clnTCv2M
    public final String E6RLb2C() {
        return JobcrRZ;
    }

    @Override // defpackage.clnTCv2M
    public final String E7l16() {
        return Ny6pvGCir;
    }

    @Override // defpackage.clnTCv2M
    public final String E7vkrM5kx(int i, boolean Ads_z) {
        return H6OWkXZ5h.qLct9R1Ik("التتبّع ", Ads_z ? "للأمام" : "للخلف", " ", i, "%");
    }

    @Override // defpackage.clnTCv2M
    public final String E9Jdjt() {
        return ykdJZaf9L;
    }

    @Override // defpackage.clnTCv2M
    public final String E9Sdp() {
        return oQpyb;
    }

    @Override // defpackage.clnTCv2M
    public final String E9aJG(int i, int i2) {
        return i2 <= 1 ? lwH0w.pCMOplmOO(i, "النقاط: ") : lwH0w.AAWjF6fH("النقاط: ", i, " · المسارات: ", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String EAapf() {
        return VFUyC7YF;
    }

    @Override // defpackage.clnTCv2M
    public final String EEWyZ1C() {
        return QENyu4;
    }

    @Override // defpackage.clnTCv2M
    public final String EGcYD() {
        return KRcImUyU;
    }

    @Override // defpackage.clnTCv2M
    public final String EK0fh() {
        return hRkZy9y4;
    }

    @Override // defpackage.clnTCv2M
    public final String EKl9N(String str) {
        return x81uH1X.ETXmI(str, "يحدّه مشفّر هذا الهاتف إلى ", str, " Mbps.");
    }

    @Override // defpackage.clnTCv2M
    public final String ELloYqTN() {
        return xJvHhvtyl;
    }

    @Override // defpackage.clnTCv2M
    public final String ERbgsa() {
        return UmM6x;
    }

    @Override // defpackage.clnTCv2M
    public final String ESM3nLVWx() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.HyZdy;
    }

    @Override // defpackage.clnTCv2M
    public final String EScMMx8() {
        return xpLKS;
    }

    @Override // defpackage.clnTCv2M
    public final String ETDAQXR(String str) {
        this.f6rOkeW.getClass();
        return "License: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String ETJKZ() {
        return OAI0V4;
    }

    @Override // defpackage.clnTCv2M
    public final String ETXmI() {
        return MlITu3Std;
    }

    @Override // defpackage.clnTCv2M
    public final String EV0CO(int i) {
        return this.f6rOkeW.EV0CO(i);
    }

    @Override // defpackage.clnTCv2M
    public final String EV8w3vB() {
        return zgUf2R6D3;
    }

    @Override // defpackage.clnTCv2M
    public final String EW2ye2cOl() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.YRIYBg9M7;
    }

    @Override // defpackage.clnTCv2M
    public final String EXVA7hdZ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.kd5IhiHe4;
    }

    @Override // defpackage.clnTCv2M
    public final String EaMcrDf() {
        return yNIvh7A;
    }

    @Override // defpackage.clnTCv2M
    public final String Eb9nqq() {
        return VDY5eRwen;
    }

    @Override // defpackage.clnTCv2M
    public final String EcTE43QjJ() {
        return qbqfZ;
    }

    @Override // defpackage.clnTCv2M
    public final String EdgpIq() {
        return fTkY3b8;
    }

    @Override // defpackage.clnTCv2M
    public final String Ei7hVyVGE() {
        return aTUyazfxp;
    }

    @Override // defpackage.clnTCv2M
    public final String ElQwYHj() {
        return fmQ84;
    }

    @Override // defpackage.clnTCv2M
    public final String EqMcJppq() {
        return rpGjxz;
    }

    @Override // defpackage.clnTCv2M
    public final String Eubmlj9pJ() {
        return Gtg6c;
    }

    @Override // defpackage.clnTCv2M
    public final String EvVuT9FBt() {
        return AU4QBGuS;
    }

    @Override // defpackage.clnTCv2M
    public final String EwdXCSoo() {
        return TxtvkB;
    }

    @Override // defpackage.clnTCv2M
    public final String EwlRESHx() {
        return Quy33;
    }

    @Override // defpackage.clnTCv2M
    public final String ExF0wo() {
        return wk4qPw;
    }

    @Override // defpackage.clnTCv2M
    public final String Exbo7p() {
        return A05T2PMh;
    }

    @Override // defpackage.clnTCv2M
    public final String EyEjhLpAO() {
        return YhnlD;
    }

    @Override // defpackage.clnTCv2M
    public final String EzB2z(int i) {
        return lwH0w.pCMOplmOO(i, "الطبقات المحددة: ");
    }

    @Override // defpackage.clnTCv2M
    public final String F0MdPqD() {
        return KXtU40e;
    }

    @Override // defpackage.clnTCv2M
    public final String F0d4p() {
        return hRCPsn;
    }

    @Override // defpackage.clnTCv2M
    public final String F4epI96U() {
        return rRSBiCem;
    }

    @Override // defpackage.clnTCv2M
    public final String F8QnQ() {
        return ROry8QFPC;
    }

    @Override // defpackage.clnTCv2M
    public final String FCVyy1xiG() {
        return l8D8scy7d;
    }

    @Override // defpackage.clnTCv2M
    public final String FDUUqOx() {
        return wjegx6Q;
    }

    @Override // defpackage.clnTCv2M
    public final String FDgQYRHdb() {
        return G2tUMZUkZ;
    }

    @Override // defpackage.clnTCv2M
    public final String FHhCT8TJV() {
        return oBrRiE0vj;
    }

    @Override // defpackage.clnTCv2M
    public final String FJ3zOE() {
        return HsstD2K;
    }

    @Override // defpackage.clnTCv2M
    public final String FKbd3xY() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.a6q27T;
    }

    @Override // defpackage.clnTCv2M
    public final String FNAEDz() {
        return mtpd5pOCx;
    }

    @Override // defpackage.clnTCv2M
    public final String FOGymu() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.pCMOplmOO;
    }

    @Override // defpackage.clnTCv2M
    public final String FUVvZxWGi() {
        return bIrYQZnc;
    }

    @Override // defpackage.clnTCv2M
    public final String FVaFT() {
        return btfjPLm;
    }

    @Override // defpackage.clnTCv2M
    public final String FVqNx() {
        return fj6lJKQ;
    }

    @Override // defpackage.clnTCv2M
    public final String FZAHrWL() {
        return aaN98VJ;
    }

    @Override // defpackage.clnTCv2M
    public final String FfkMsfiq() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.oBEEshgjQ;
    }

    @Override // defpackage.clnTCv2M
    public final String FhWcMVWO() {
        return P8d6JZ;
    }

    @Override // defpackage.clnTCv2M
    public final String Fig1wpg() {
        this.f6rOkeW.getClass();
        return "Drag";
    }

    @Override // defpackage.clnTCv2M
    public final String FlGKbt() {
        return DlTIRa;
    }

    @Override // defpackage.clnTCv2M
    public final String Fll936DY() {
        return PkewBYc;
    }

    @Override // defpackage.clnTCv2M
    public final String FmY8vzddI() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.lRjxkm;
    }

    @Override // defpackage.clnTCv2M
    public final String Fp8D8HmU() {
        return FfkMsfiq;
    }

    @Override // defpackage.clnTCv2M
    public final String FpDsn() {
        return lzpv3;
    }

    @Override // defpackage.clnTCv2M
    public final String FtMQq() {
        this.f6rOkeW.getClass();
        return "Add from selected bone";
    }

    @Override // defpackage.clnTCv2M
    public final String G1r4vC() {
        return aT7aq4;
    }

    @Override // defpackage.clnTCv2M
    public final String G2jUC() {
        return ezTY0;
    }

    @Override // defpackage.clnTCv2M
    public final String G2tUMZUkZ() {
        return IFTc1ZGJ;
    }

    @Override // defpackage.clnTCv2M
    public final String G5CK4() {
        return oBEEshgjQ;
    }

    @Override // defpackage.clnTCv2M
    public final String G5Ft1v() {
        return owLafKR;
    }

    @Override // defpackage.clnTCv2M
    public final String G8oeKjbx(String str, String str2) {
        return H6OWkXZ5h.rj2oTU("تسجيل الشكل · ", str, " = ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String GBntYJi() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.yzolvGg;
    }

    @Override // defpackage.clnTCv2M
    public final String GLMjA() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.OdnpPXyg;
    }

    @Override // defpackage.clnTCv2M
    public final String GNxzq85x() {
        return hAKD4YNtH;
    }

    @Override // defpackage.clnTCv2M
    public final String GQxcT6qw() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.RssRHd;
    }

    @Override // defpackage.clnTCv2M
    public final String GRG5ciOJY(int i) {
        return lwH0w.ADIKda(i, "جارٍ حساب أوزان الجلد… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String GWHEhs8x() {
        return Li6kv4;
    }

    @Override // defpackage.clnTCv2M
    public final String GbjrS(String str) {
        return "حاول مرة أخرى بعد ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String GhuuW() {
        return g190Ew0u;
    }

    @Override // defpackage.clnTCv2M
    public final String Gq03adhQz() {
        return QQyhf6dn;
    }

    @Override // defpackage.clnTCv2M
    public final String GqsTokQyP() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.mDBDhw;
    }

    @Override // defpackage.clnTCv2M
    public final String GrwSxj() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.oNHrSKc;
    }

    @Override // defpackage.clnTCv2M
    public final String GsgECIv15(int i) {
        return lwH0w.ADIKda(i, "تم استيراد ", " طبقة مقصوصة بدون قص");
    }

    @Override // defpackage.clnTCv2M
    public final String Gtg6c() {
        return eO26j;
    }

    @Override // defpackage.clnTCv2M
    public final String GyIhdqP() {
        return Uh8mXh3Y;
    }

    @Override // defpackage.clnTCv2M
    public final String GzHHoVv() {
        return lILWD;
    }

    @Override // defpackage.clnTCv2M
    public final String H0meak() {
        return JxbFETX8;
    }

    @Override // defpackage.clnTCv2M
    public final String H1QG77gck() {
        return XUKoRHI;
    }

    @Override // defpackage.clnTCv2M
    public final String H46R4CHOz() {
        return eNaADAB;
    }

    @Override // defpackage.clnTCv2M
    public final String HADI4L1NK() {
        return AnNgxL;
    }

    @Override // defpackage.clnTCv2M
    public final String HB8Lld() {
        return poCzwR;
    }

    @Override // defpackage.clnTCv2M
    public final String HCDT5u() {
        return j2qnGGAf;
    }

    @Override // defpackage.clnTCv2M
    public final String HEa3aGKs() {
        return Lr9cY;
    }

    @Override // defpackage.clnTCv2M
    public final String HFHAhMtLz() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.lfEweIeJ;
    }

    @Override // defpackage.clnTCv2M
    public final String HFMOOd6dn() {
        return rz12Ox7;
    }

    @Override // defpackage.clnTCv2M
    public final String HHd6iUr(int i) {
        return this.f6rOkeW.HHd6iUr(i);
    }

    @Override // defpackage.clnTCv2M
    public final String HIkfds() {
        return ZlL054B;
    }

    @Override // defpackage.clnTCv2M
    public final String HJREqdqNl() {
        return zDGiPpt7;
    }

    @Override // defpackage.clnTCv2M
    public final String HJSUd() {
        return kcz1d;
    }

    @Override // defpackage.clnTCv2M
    public final String HPl8Xy2() {
        return nwFVZElZ;
    }

    @Override // defpackage.clnTCv2M
    public final String HWwJL() {
        return zPZt4ZDH;
    }

    @Override // defpackage.clnTCv2M
    public final String HdAmwxkXH() {
        return MlwePZr;
    }

    @Override // defpackage.clnTCv2M
    public final String HgK5Vl6() {
        return cfYo74I;
    }

    @Override // defpackage.clnTCv2M
    public final String HlWaGV() {
        return Oniv55y;
    }

    @Override // defpackage.clnTCv2M
    public final String Hn9f5(int i, int i2) {
        return lwH0w.AAWjF6fH("◆", i, " → ◆", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String HniPpUVAw() {
        return gmbw3u;
    }

    @Override // defpackage.clnTCv2M
    public final String HsstD2K() {
        return XIhlB;
    }

    @Override // defpackage.clnTCv2M
    public final String HtqhYjc() {
        return zXAtVx4u;
    }

    @Override // defpackage.clnTCv2M
    public final String HumColm() {
        return QeEe75E3;
    }

    @Override // defpackage.clnTCv2M
    public final String HxfeV() {
        return oi1me3gJ;
    }

    @Override // defpackage.clnTCv2M
    public final String HyZdy() {
        return BIAphC;
    }

    @Override // defpackage.clnTCv2M
    public final String I0LX3UEG() {
        return nRQYckxJL;
    }

    @Override // defpackage.clnTCv2M
    public final String I0qEEqxL() {
        return mkerS;
    }

    @Override // defpackage.clnTCv2M
    public final String I3k2M3() {
        return mDBDhw;
    }

    @Override // defpackage.clnTCv2M
    public final String I52ap() {
        return BgB5JR2b;
    }

    @Override // defpackage.clnTCv2M
    public final String I5TTIx() {
        return mIcXH;
    }

    @Override // defpackage.clnTCv2M
    public final String I98Im(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " صف");
    }

    @Override // defpackage.clnTCv2M
    public final String I9Pif() {
        return oX71EPP1j;
    }

    @Override // defpackage.clnTCv2M
    public final String IA2DUy() {
        return ChZSH;
    }

    @Override // defpackage.clnTCv2M
    public final String IALHzKX() {
        return RAhG6CWS4;
    }

    @Override // defpackage.clnTCv2M
    public final String IBQujCqNK() {
        return Fll936DY;
    }

    @Override // defpackage.clnTCv2M
    public final String ICM9sxe() {
        return DPdYBU;
    }

    @Override // defpackage.clnTCv2M
    public final String IFTc1ZGJ() {
        return gewAgjjDL;
    }

    @Override // defpackage.clnTCv2M
    public final String IFeBVD() {
        return rh5wJ;
    }

    @Override // defpackage.clnTCv2M
    public final String IIsICox() {
        return sclU4jWW;
    }

    @Override // defpackage.clnTCv2M
    public final String IJbph(int i) {
        return this.f6rOkeW.IJbph(i);
    }

    @Override // defpackage.clnTCv2M
    public final String ILBREiD() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ZBeCWe1ka;
    }

    @Override // defpackage.clnTCv2M
    public final String ILEyUqd() {
        return iKXk9O;
    }

    @Override // defpackage.clnTCv2M
    public final String IS9v1DpN() {
        return ZgcfN;
    }

    @Override // defpackage.clnTCv2M
    public final String ISKYepzJ(int i, int i2, String str) {
        return cJndfciT.VqSO4Lt(v9PYFr2V.HFMOOd6dn(i, " إعداد مسبق"), " · ", str, i2 > 0 ? lwH0w.ADIKda(i2, " · يحتوي على ", " عنصر Pro") : "");
    }

    @Override // defpackage.clnTCv2M
    public final String Ia2SOCR() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.rGxYDgGQl;
    }

    @Override // defpackage.clnTCv2M
    public final String Iae6nVod2() {
        return H0meak;
    }

    @Override // defpackage.clnTCv2M
    public final String IcsMh0() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.u7AVZt5;
    }

    @Override // defpackage.clnTCv2M
    public final String IeSHm(int i) {
        return lwH0w.ADIKda(i, "مضاء بأضواء المشهد: ", ". أضواؤه الخاصة أدناه متوقفة.");
    }

    @Override // defpackage.clnTCv2M
    public final String IexGxNR() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.aAWX8Fpzo;
    }

    @Override // defpackage.clnTCv2M
    public final String IgLI0pL() {
        return oqY9M;
    }

    @Override // defpackage.clnTCv2M
    public final String IhgDfIcZE() {
        return tZDwJ;
    }

    @Override // defpackage.clnTCv2M
    public final String IiCqZky() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.Txec8rBhB;
    }

    @Override // defpackage.clnTCv2M
    public final String Ik2cBn() {
        return vgWUZteRi;
    }

    @Override // defpackage.clnTCv2M
    public final String IkgeR() {
        return RWopa;
    }

    @Override // defpackage.clnTCv2M
    public final String IlzY9q() {
        return nK3JlSVix;
    }

    @Override // defpackage.clnTCv2M
    public final String Ionr5() {
        return v2bbm;
    }

    @Override // defpackage.clnTCv2M
    public final String IpnRs() {
        return K7J2i7;
    }

    @Override // defpackage.clnTCv2M
    public final String Is71g(String str, String str2) {
        return cJndfciT.qLct9R1Ik("غير موجود على هذا الجهاز: ", str, ". باقي ", str2, " ما زال يعمل.");
    }

    @Override // defpackage.clnTCv2M
    public final String It3EpOWBz() {
        return r7hRH7;
    }

    @Override // defpackage.clnTCv2M
    public final String IuQVpu28a() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.n9O0k;
    }

    @Override // defpackage.clnTCv2M
    public final String IxbZx(String str, String str2) {
        str2.getClass();
        return this.f6rOkeW.IxbZx(str, str2);
    }

    @Override // defpackage.clnTCv2M
    public final String IxeTUGf() {
        return OmKzJapbx;
    }

    @Override // defpackage.clnTCv2M
    public final String Iytsm() {
        return xqZO4;
    }

    @Override // defpackage.clnTCv2M
    public final String IzZIzfA() {
        return tbvUv;
    }

    @Override // defpackage.clnTCv2M
    public final String J0aYs() {
        return yDcn75H1;
    }

    @Override // defpackage.clnTCv2M
    public final String J0dJW11v() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.zEUxL725;
    }

    @Override // defpackage.clnTCv2M
    public final String J3JFmSR7() {
        return tWCCspag;
    }

    @Override // defpackage.clnTCv2M
    public final String J5xITvb() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.JDp16;
    }

    @Override // defpackage.clnTCv2M
    public final String J62M4L58q() {
        return OdyvU546S;
    }

    @Override // defpackage.clnTCv2M
    public final String J92e0() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.jFnKp;
    }

    @Override // defpackage.clnTCv2M
    public final String JBn5p() {
        return Occ3s;
    }

    @Override // defpackage.clnTCv2M
    public final String JDp16() {
        return iNOuY1r4;
    }

    @Override // defpackage.clnTCv2M
    public final String JHrN3W() {
        return Bz2LOT;
    }

    @Override // defpackage.clnTCv2M
    public final String JKtwh() {
        this.f6rOkeW.getClass();
        return "No handles yet. Make them in Edit 3D → Rig → Handles.";
    }

    @Override // defpackage.clnTCv2M
    public final String JN3AEsbZ() {
        return QNnVU8;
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
                return !str.equals("ambient") ? str : "يرفع كل الظلال بالتساوي. اخفضه لتباين أكبر.";
            case 106079:
                if (str.equals("key")) {
                    return "أقوى ضوء. يصنع الإبراز الساطع والظل الرئيسي.";
                }
                break;
            case 112918:
                if (str.equals("rim")) {
                    return "يسطع من الخلف ويحدد حواف النموذج.";
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    return "ضوء أنعم من الجهة الأخرى، لئلا تكون الظلال سوداء.";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String JSN2YCiml() {
        return B5Ls0;
    }

    @Override // defpackage.clnTCv2M
    public final String JYMJURE() {
        return Q8vCfWq2;
    }

    @Override // defpackage.clnTCv2M
    public final String JYycKj() {
        return LdM7Xpp7w;
    }

    @Override // defpackage.clnTCv2M
    public final List JZEutWJ5() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.whjgU;
    }

    @Override // defpackage.clnTCv2M
    public final String JcKZFJQve(int i) {
        return this.f6rOkeW.JcKZFJQve(i);
    }

    @Override // defpackage.clnTCv2M
    public final String Jca61() {
        return T7yOJhhY;
    }

    @Override // defpackage.clnTCv2M
    public final String Je7HgT() {
        return BEo3CeU;
    }

    @Override // defpackage.clnTCv2M
    public final String JiFoXN1() {
        return B2Xz6HPY;
    }

    @Override // defpackage.clnTCv2M
    public final String JixDtWZg8() {
        return veVFw0SX;
    }

    @Override // defpackage.clnTCv2M
    public final String JkxGXwEG() {
        return ol2rVLL;
    }

    @Override // defpackage.clnTCv2M
    public final String JobcrRZ() {
        return dJwVW;
    }

    @Override // defpackage.clnTCv2M
    public final String Jqjm8() {
        return q1hLB4;
    }

    @Override // defpackage.clnTCv2M
    public final String JqvipCe() {
        return bZnQgG;
    }

    @Override // defpackage.clnTCv2M
    public final String JtTOCGAlT() {
        return iU0xvO;
    }

    @Override // defpackage.clnTCv2M
    public final String JtoZu2W(int i) {
        return this.f6rOkeW.JtoZu2W(i);
    }

    @Override // defpackage.clnTCv2M
    public final String Jtx7w0m() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.WGSxmQ;
    }

    @Override // defpackage.clnTCv2M
    public final String JwypuhgmH() {
        return h8reh2LOS;
    }

    @Override // defpackage.clnTCv2M
    public final String JxbFETX8() {
        return MJccBRGxk;
    }

    @Override // defpackage.clnTCv2M
    public final String JzZPr() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.fA64O3;
    }

    @Override // defpackage.clnTCv2M
    public final String Jzi7CHx() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ze6Fba;
    }

    @Override // defpackage.clnTCv2M
    public final String K0MjLsSnP() {
        return JBn5p;
    }

    @Override // defpackage.clnTCv2M
    public final String K1ZYs() {
        return OB3W7R;
    }

    @Override // defpackage.clnTCv2M
    public final String K54fJgGL() {
        return p4n5oRHB;
    }

    @Override // defpackage.clnTCv2M
    public final String K7J2i7(int i, int i2) {
        return this.f6rOkeW.K7J2i7(i, i2);
    }

    @Override // defpackage.clnTCv2M
    public final String K802TLKgl() {
        return zLI4fV;
    }

    @Override // defpackage.clnTCv2M
    public final String K9OlLG() {
        return qeHVffBS;
    }

    @Override // defpackage.clnTCv2M
    public final String KDTYvFGP() {
        return pkDLI9;
    }

    @Override // defpackage.clnTCv2M
    public final String KFVXOEM() {
        return qzAK4;
    }

    @Override // defpackage.clnTCv2M
    public final String KGq6Kc274() {
        return CXeYg;
    }

    @Override // defpackage.clnTCv2M
    public final String KJhseckpq() {
        return r9phQ;
    }

    @Override // defpackage.clnTCv2M
    public final String KRcImUyU() {
        return EK0fh;
    }

    @Override // defpackage.clnTCv2M
    public final String KWsiwx2xp() {
        return TsMot6ozX;
    }

    @Override // defpackage.clnTCv2M
    public final String KXDKy6VS() {
        return NslaacaoU;
    }

    @Override // defpackage.clnTCv2M
    public final String KXtU40e() {
        return IBQujCqNK;
    }

    @Override // defpackage.clnTCv2M
    public final String KXzxTojGs() {
        return roKxPZAdt;
    }

    @Override // defpackage.clnTCv2M
    public final String KYBRJK(int i) {
        return lwH0w.ADIKda(i, "لا يمكن لهذا الإصدار استخدام ", " عنصر في هذا الملف");
    }

    @Override // defpackage.clnTCv2M
    public final String KYmEY(String str) {
        return H6OWkXZ5h.VqSO4Lt("حذف “", str, "”؟");
    }

    @Override // defpackage.clnTCv2M
    public final String KZQH4xdDe() {
        return hLp5n;
    }

    @Override // defpackage.clnTCv2M
    public final String KZnCc() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ShT7yzZT5;
    }

    @Override // defpackage.clnTCv2M
    public final String KZuMQD() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.eBzj9N;
    }

    @Override // defpackage.clnTCv2M
    public final String Kh5JpCl() {
        return OOSfM96gc;
    }

    @Override // defpackage.clnTCv2M
    public final String KhkWm() {
        return A8piLJ;
    }

    @Override // defpackage.clnTCv2M
    public final String KjEUYn(String str) {
        str.getClass();
        return "لـ: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Kl9Om7Ysr() {
        return BoLccl;
    }

    @Override // defpackage.clnTCv2M
    public final String KmX01S() {
        return TvTeYHft;
    }

    @Override // defpackage.clnTCv2M
    public final String KnBfO() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.Nz1TwXGk;
    }

    @Override // defpackage.clnTCv2M
    public final String KrDqV1() {
        this.f6rOkeW.getClass();
        return "Auto rig";
    }

    @Override // defpackage.clnTCv2M
    public final String KrR7VsEwm() {
        return CCFXPF0;
    }

    @Override // defpackage.clnTCv2M
    public final String KtBQU25() {
        return R3HqM;
    }

    @Override // defpackage.clnTCv2M
    public final String Kw4VCW3() {
        return wphlm;
    }

    @Override // defpackage.clnTCv2M
    public final String L2Qf4D() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.v1T2yRzv;
    }

    @Override // defpackage.clnTCv2M
    public final String L4pZoX3J() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.efpUr;
    }

    @Override // defpackage.clnTCv2M
    public final String L6Je7jB() {
        return y3OWt;
    }

    @Override // defpackage.clnTCv2M
    public final String LCV0aIW() {
        return ATeIoEz;
    }

    @Override // defpackage.clnTCv2M
    public final String LCYwt() {
        return kNDuw;
    }

    @Override // defpackage.clnTCv2M
    public final String LFT4GofUr(String str) {
        this.f6rOkeW.getClass();
        return "Plugin: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String LJVHr() {
        return rg4iXDir;
    }

    @Override // defpackage.clnTCv2M
    public final String LS2lZonX() {
        return c2PS2zw;
    }

    @Override // defpackage.clnTCv2M
    public final String LUtSgM() {
        return gpEBf;
    }

    @Override // defpackage.clnTCv2M
    public final String LZj9Mk(int i) {
        return lwH0w.pCMOplmOO(i, "تأثيرات Pro: ");
    }

    @Override // defpackage.clnTCv2M
    public final String La7z4() {
        return EEWyZ1C;
    }

    @Override // defpackage.clnTCv2M
    public final String LcFknv() {
        return eV98xC0;
    }

    @Override // defpackage.clnTCv2M
    public final String LdM7Xpp7w() {
        return KrR7VsEwm;
    }

    @Override // defpackage.clnTCv2M
    public final String Lf26X() {
        return ZguRX;
    }

    @Override // defpackage.clnTCv2M
    public final String LgTHzF() {
        return Nn31NjBs;
    }

    @Override // defpackage.clnTCv2M
    public final String LhNpRwR() {
        return RfzKPzFB;
    }

    @Override // defpackage.clnTCv2M
    public final String Li6kv4() {
        return ax73ys6;
    }

    @Override // defpackage.clnTCv2M
    public final String LjzdkTaiR(int i) {
        return lwH0w.pCMOplmOO(i, "تم إنشاء مجموعة للطبقات: ");
    }

    @Override // defpackage.clnTCv2M
    public final String LnDlkKm() {
        return GNxzq85x;
    }

    @Override // defpackage.clnTCv2M
    public final String Loe3uKY8R() {
        return t1JJUv4nR;
    }

    @Override // defpackage.clnTCv2M
    public final String Lr9cY() {
        return PoYmn8;
    }

    @Override // defpackage.clnTCv2M
    public final String Lrxom() {
        return pKfbhz1;
    }

    @Override // defpackage.clnTCv2M
    public final String LukGpD() {
        return vTfV1sc9;
    }

    @Override // defpackage.clnTCv2M
    public final String LyH4UOJdZ() {
        return GrwSxj;
    }

    @Override // defpackage.clnTCv2M
    public final String LyM2S(jKjpnh jkjpnh) {
        jkjpnh.getClass();
        switch (DAUpCq.f6rOkeW[jkjpnh.ordinal()]) {
            case 1:
                return "بلا";
            case 2:
                return "إضافة";
            case 3:
                return "طرح";
            case 4:
                return "تقاطع";
            case 5:
                return "تفتيح";
            case 6:
                return "تغميق";
            case 7:
                return "فرق";
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String Lyq4tue() {
        return fhnNz6;
    }

    @Override // defpackage.clnTCv2M
    public final String LyrUgTu() {
        return OnwhP;
    }

    @Override // defpackage.clnTCv2M
    public final String M0vJUkky() {
        return dY7ONH;
    }

    @Override // defpackage.clnTCv2M
    public final String M2b6zB() {
        return xqv9LS;
    }

    @Override // defpackage.clnTCv2M
    public final String M2b8z() {
        return EzB2z;
    }

    @Override // defpackage.clnTCv2M
    public final String M3FHZtEgl() {
        return mfpnsH1J;
    }

    @Override // defpackage.clnTCv2M
    public final String M3c5f() {
        return Qt5omzVZV;
    }

    @Override // defpackage.clnTCv2M
    public final String M4CMoUT() {
        return Dbcgj4OE;
    }

    @Override // defpackage.clnTCv2M
    public final String M4LT3R() {
        return xOB9v;
    }

    @Override // defpackage.clnTCv2M
    public final String M5KF19p8W() {
        return zIrTe;
    }

    @Override // defpackage.clnTCv2M
    public final String M5jUNF() {
        return ILEyUqd;
    }

    @Override // defpackage.clnTCv2M
    public final String M8zZCT(String str, boolean Ads_z) {
        return this.f6rOkeW.M8zZCT(str, Ads_z);
    }

    @Override // defpackage.clnTCv2M
    public final String MAEOR1cP() {
        return hpecdqBCZ;
    }

    @Override // defpackage.clnTCv2M
    public final String MBoqIHG() {
        return EaMcrDf;
    }

    @Override // defpackage.clnTCv2M
    public final String MITR2QJIt() {
        return QyROnT;
    }

    @Override // defpackage.clnTCv2M
    public final String MIsga1() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.sZDAp0p;
    }

    @Override // defpackage.clnTCv2M
    public final String MJccBRGxk() {
        return r8HydocZN;
    }

    @Override // defpackage.clnTCv2M
    public final String MJwbab() {
        return wcOHhm;
    }

    @Override // defpackage.clnTCv2M
    public final String MMG7sEVs4() {
        return VyNX2;
    }

    @Override // defpackage.clnTCv2M
    public final String MPSftFi5(String str) {
        return H6OWkXZ5h.VqSO4Lt("الطبقة ", str, " ليست طبقة نص");
    }

    @Override // defpackage.clnTCv2M
    public final String MRrS92BS() {
        return RZJhYR7;
    }

    @Override // defpackage.clnTCv2M
    public final String MaUFXo(int i) {
        return lwH0w.ADIKda(i, "تم حل ", "% من المقطع، وتثبت الكاميرا خارجه");
    }

    @Override // defpackage.clnTCv2M
    public final String Mcml6r() {
        return A13FfAlK;
    }

    @Override // defpackage.clnTCv2M
    public final String MgROj4h() {
        return GQxcT6qw;
    }

    @Override // defpackage.clnTCv2M
    public final String Mh0UDQJ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.UFqkv;
    }

    @Override // defpackage.clnTCv2M
    public final String MkA1Ef() {
        return SEijLnmp;
    }

    @Override // defpackage.clnTCv2M
    public final String MknLd6D() {
        return iYUn58yo;
    }

    @Override // defpackage.clnTCv2M
    public final String MlITu3Std() {
        return bJeSc;
    }

    @Override // defpackage.clnTCv2M
    public final String MlWa5Jurj() {
        return IALHzKX;
    }

    @Override // defpackage.clnTCv2M
    public final String MlwePZr(int i) {
        return lwH0w.ADIKda(i, "أصبح ", " مجلد مجموعات");
    }

    @Override // defpackage.clnTCv2M
    public final String MtIxntIl() {
        this.f6rOkeW.getClass();
        return "Invert Y";
    }

    @Override // defpackage.clnTCv2M
    public final String MuLSpKL() {
        return SWovo0uRZ;
    }

    @Override // defpackage.clnTCv2M
    public final String N2oP35c() {
        return HB8Lld;
    }

    @Override // defpackage.clnTCv2M
    public final String N9K9Osmg(String str) {
        return "غير مدعوم بعد: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String N9ubIm() {
        return Yr1fmu;
    }

    @Override // defpackage.clnTCv2M
    public final String NAGe8g() {
        return pou64uGr;
    }

    @Override // defpackage.clnTCv2M
    public final String NE6sl2Ec() {
        return WQnR5;
    }

    @Override // defpackage.clnTCv2M
    public final String NJ7aQgMI() {
        return xSHCvGQ;
    }

    @Override // defpackage.clnTCv2M
    public final String NKNRY() {
        return jdqpC;
    }

    @Override // defpackage.clnTCv2M
    public final String NLwVxJjvL() {
        return cj4w5rcop;
    }

    @Override // defpackage.clnTCv2M
    public final String NMgNnpiEw() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.XrnXK;
    }

    @Override // defpackage.clnTCv2M
    public final String NSe0qPs3() {
        return OYcW4;
    }

    @Override // defpackage.clnTCv2M
    public final String NULNJ5() {
        return WYmajH;
    }

    @Override // defpackage.clnTCv2M
    public final String NUNRJ() {
        return l5YgV1;
    }

    @Override // defpackage.clnTCv2M
    public final String Ndtjd() {
        return QVEUB;
    }

    @Override // defpackage.clnTCv2M
    public final String NhfFKqPFY() {
        return NhfFKqPFY;
    }

    @Override // defpackage.clnTCv2M
    public final String NiCGPA() {
        return vmERt;
    }

    @Override // defpackage.clnTCv2M
    public final String NkDpu6() {
        return QIEm9345;
    }

    @Override // defpackage.clnTCv2M
    public final String NlGnwG() {
        return yqUWcfZwO;
    }

    @Override // defpackage.clnTCv2M
    public final String Nm2t6() {
        return x89T44;
    }

    @Override // defpackage.clnTCv2M
    public final String NmW8EW(String str) {
        str.getClass();
        return str.equals("camera") ? "تبقى مع العرض" : "تدور مع النموذج";
    }

    @Override // defpackage.clnTCv2M
    public final String Nn31NjBs() {
        return gkW2pCA;
    }

    @Override // defpackage.clnTCv2M
    public final String Nr4zlJD4() {
        return aAKFOgtZF;
    }

    @Override // defpackage.clnTCv2M
    public final String NrZbcH() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.HtqhYjc;
    }

    @Override // defpackage.clnTCv2M
    public final String NslaacaoU() {
        return BoG8w;
    }

    @Override // defpackage.clnTCv2M
    public final String NsycAc6() {
        return IeSHm;
    }

    @Override // defpackage.clnTCv2M
    public final String NtUTusc() {
        return Thgr2pem;
    }

    @Override // defpackage.clnTCv2M
    public final String Numr4() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.d5ICYTRg;
    }

    @Override // defpackage.clnTCv2M
    public final String NwevhMXu() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ADIKda;
    }

    @Override // defpackage.clnTCv2M
    public final String Nx6I69Okh() {
        return ySbnrOhB;
    }

    @Override // defpackage.clnTCv2M
    public final String Ny6pvGCir() {
        return UgSSdblux;
    }

    @Override // defpackage.clnTCv2M
    public final String NypfFTf() {
        return fL5ZEZ8;
    }

    @Override // defpackage.clnTCv2M
    public final String NyxXPf29T() {
        return rUsYl;
    }

    @Override // defpackage.clnTCv2M
    public final String Nz1TwXGk() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.BeCsUfuE;
    }

    @Override // defpackage.clnTCv2M
    public final String O2mmy7(int i) {
        Object obj = "إضافة";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("إضافة", "طرح", "تنعيم");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String O6GpiiET() {
        return OR3ZV9Ue;
    }

    @Override // defpackage.clnTCv2M
    public final String O6yGQWd() {
        return y0xDAxG;
    }

    @Override // defpackage.clnTCv2M
    public final String O7gBi() {
        return Rxqdg4xNH;
    }

    @Override // defpackage.clnTCv2M
    public final String O8XyZ2() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ezIpL;
    }

    @Override // defpackage.clnTCv2M
    public final String O8bTd5m() {
        return pw8t1d;
    }

    @Override // defpackage.clnTCv2M
    public final String O95VA2YRY() {
        this.f6rOkeW.getClass();
        return "Physics";
    }

    @Override // defpackage.clnTCv2M
    public final String OAI0V4() {
        return wQq6P;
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
                return !str.equals("EXIT") ? str : "خروج";
            case 2551874:
                if (str.equals("SPIN")) {
                    return "دوران";
                }
                break;
            case 66129592:
                if (str.equals("ENTER")) {
                    return "دخول";
                }
                break;
            case 66988604:
                if (str.equals("FLOAT")) {
                    return "طفو";
                }
                break;
            case 75466794:
                if (str.equals("ORBIT")) {
                    return "مدار";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String ODEvvs() {
        return YclJE;
    }

    @Override // defpackage.clnTCv2M
    public final String ODTyEQI() {
        return yAUw8y4;
    }

    @Override // defpackage.clnTCv2M
    public final String OJBakbOE() {
        return SDm45RNKd;
    }

    @Override // defpackage.clnTCv2M
    public final String OJjKHmD() {
        return IhgDfIcZE;
    }

    @Override // defpackage.clnTCv2M
    public final String OK3eyrL() {
        return UyMHhyIR3;
    }

    @Override // defpackage.clnTCv2M
    public final String OOSfM96gc() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.UZU7M0Kz;
    }

    @Override // defpackage.clnTCv2M
    public final String OPkSpYt(int i) {
        return lwH0w.pCMOplmOO(i + 1, "الخامة ");
    }

    @Override // defpackage.clnTCv2M
    public final String OR3ZV9Ue() {
        return Whm4qt;
    }

    @Override // defpackage.clnTCv2M
    public final String OYcW4() {
        return xNkxVAt;
    }

    @Override // defpackage.clnTCv2M
    public final String OcMvl8qfV() {
        return irKhjQ;
    }

    @Override // defpackage.clnTCv2M
    public final String Occ3s(int i) {
        return H6OWkXZ5h.K9OlLG(i == 1 ? "ملف لم يعد" : "ملفات لم تعد", " على هذا الهاتف وتعذّر تضمينها: ", i);
    }

    @Override // defpackage.clnTCv2M
    public final String OdlNKh2A() {
        return E5qKyGe2;
    }

    @Override // defpackage.clnTCv2M
    public final String OdnpPXyg() {
        return CYlxBT;
    }

    @Override // defpackage.clnTCv2M
    public final String OdyvU546S() {
        return iDnL9k;
    }

    @Override // defpackage.clnTCv2M
    public final String OeOmJ() {
        return yH1Tibe;
    }

    @Override // defpackage.clnTCv2M
    public final String OfgwsMjT() {
        return kwUGX;
    }

    @Override // defpackage.clnTCv2M
    public final String OgsYTs() {
        return jwhq4Tl;
    }

    @Override // defpackage.clnTCv2M
    public final String Ogv7kGi(int i, int i2) {
        return this.f6rOkeW.Ogv7kGi(i, i2);
    }

    @Override // defpackage.clnTCv2M
    public final String Oibdn4l() {
        return dPEvpmp;
    }

    @Override // defpackage.clnTCv2M
    public final String OmKzJapbx() {
        this.f6rOkeW.getClass();
        return "A handle Ads_of this kind cannot be made on this bone.";
    }

    @Override // defpackage.clnTCv2M
    public final String OmUWP() {
        return qHdqMrr;
    }

    @Override // defpackage.clnTCv2M
    public final String Oniv55y() {
        return bzfNCpUGK;
    }

    @Override // defpackage.clnTCv2M
    public final String OnwhP() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.jcTOC;
    }

    @Override // defpackage.clnTCv2M
    public final String OpqCGLpaz() {
        return k8rCoeWM;
    }

    @Override // defpackage.clnTCv2M
    public final String OrO579() {
        return V05dejO;
    }

    @Override // defpackage.clnTCv2M
    public final String Ot8YUPN() {
        return mTwSo6MX3;
    }

    @Override // defpackage.clnTCv2M
    public final String OtUlsKHA() {
        return s9nJrm;
    }

    @Override // defpackage.clnTCv2M
    public final String Ovbds(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return "Physics · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Oy4LmH() {
        return YDJXxHx;
    }

    @Override // defpackage.clnTCv2M
    public final String OysJFfwE9() {
        return LgTHzF;
    }

    @Override // defpackage.clnTCv2M
    public final String P4R6v() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.wG8XtF;
    }

    @Override // defpackage.clnTCv2M
    public final String P6ghhKX() {
        return zs92pkwM;
    }

    @Override // defpackage.clnTCv2M
    public final String P7xmDpJpu(int i) {
        return lwH0w.pCMOplmOO(i + 1, "مقطع ");
    }

    @Override // defpackage.clnTCv2M
    public final String P8d6JZ() {
        return C1U6j0z;
    }

    @Override // defpackage.clnTCv2M
    public final String PBLX9() {
        return n9O0k;
    }

    @Override // defpackage.clnTCv2M
    public final String PDbfi() {
        return vHLkArS;
    }

    @Override // defpackage.clnTCv2M
    public final String PDyqTgjB() {
        return WikIoIJI;
    }

    @Override // defpackage.clnTCv2M
    public final String PHYknYa() {
        return YjE2wtb2;
    }

    @Override // defpackage.clnTCv2M
    public final String PPBph5() {
        return c1RDac;
    }

    @Override // defpackage.clnTCv2M
    public final String PQh0UtMVR() {
        return KXDKy6VS;
    }

    @Override // defpackage.clnTCv2M
    public final String PXcH4bbo() {
        return ZEs6HvYC;
    }

    @Override // defpackage.clnTCv2M
    public final String PYxtPZ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.z0RjZJX;
    }

    @Override // defpackage.clnTCv2M
    public final String PbssQT(int i) {
        return lwH0w.pCMOplmOO(i, "شاهد إعلانًا للتصدير · المتبقي اليوم: ");
    }

    @Override // defpackage.clnTCv2M
    public final String Pin5Bh6(int i) {
        return this.f6rOkeW.Pin5Bh6(i);
    }

    @Override // defpackage.clnTCv2M
    public final String PjvLP5zd() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ZlL054B;
    }

    @Override // defpackage.clnTCv2M
    public final String PkewBYc() {
        return OdnpPXyg;
    }

    @Override // defpackage.clnTCv2M
    public final String PltOS() {
        return APK7DYvtE;
    }

    @Override // defpackage.clnTCv2M
    public final String Pm93M() {
        return xHxmWv2R;
    }

    @Override // defpackage.clnTCv2M
    public final String Pn6a3() {
        return wJeV5k;
    }

    @Override // defpackage.clnTCv2M
    public final String PnSrZ3uQZ() {
        return VlVBNV4cW;
    }

    @Override // defpackage.clnTCv2M
    public final String Pndr9Bgd(int i) {
        return lwH0w.ADIKda(i, "لصق (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String PoYmn8(int i) {
        return lwH0w.ADIKda(i, "مثبّت · تحجيم تلقائي ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String Pq4zD3() {
        return X3skV1y;
    }

    @Override // defpackage.clnTCv2M
    public final String PutvZUC() {
        return jJYkNcD;
    }

    @Override // defpackage.clnTCv2M
    public final String PuxKoQsCl() {
        return bMaz69;
    }

    @Override // defpackage.clnTCv2M
    public final String Px2ttb7() {
        return Iae6nVod2;
    }

    @Override // defpackage.clnTCv2M
    public final String PykKwCrNJ() {
        return d5ICYTRg;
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
                    return mIcXH;
                }
            case -892145000:
                return !str.equals("ambient") ? str : "الضوء العام";
            case -85904877:
                if (str.equals("environment")) {
                    return "صورة الانعكاس";
                }
                break;
            case 106079:
                if (str.equals("key")) {
                    return "الضوء الرئيسي";
                }
                break;
            case 112918:
                if (str.equals("rim")) {
                    return "الضوء الخلفي";
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    return "ضوء التعبئة";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String Q4CvWU() {
        return VrcxIKu7L;
    }

    @Override // defpackage.clnTCv2M
    public final String Q5K9j2MhL() {
        return jiev3;
    }

    @Override // defpackage.clnTCv2M
    public final String Q6NpCu() {
        return e2Vg6c;
    }

    @Override // defpackage.clnTCv2M
    public final String Q8vCfWq2() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.qO6lvfHF;
    }

    @Override // defpackage.clnTCv2M
    public final String QAL5w() {
        return SREosBPU3;
    }

    @Override // defpackage.clnTCv2M
    public final String QE3ZRjl7(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2024427263:
                return !str.equals("MEMORY") ? "لا يمكن تحريك هذه التشكيلات. يحتفظ النموذج بشكله المستورد." : "ذاكرة الرسوميات غير كافية لتحريك التشكيلات. يحتفظ النموذج بشكله المستورد.";
            case -1368935344:
                return !str.equals("TOO_LARGE") ? "لا يمكن تحريك هذه التشكيلات. يحتفظ النموذج بشكله المستورد." : "هذه التشكيلات كبيرة جدًا للتحريك على هذا الجهاز. يحتفظ النموذج بشكله المستورد.";
            case -909445897:
                return !str.equals("MANUAL_RIG") ? "لا يمكن تحريك هذه التشكيلات. يحتفظ النموذج بشكله المستورد." : "لا يمكن تحريك التشكيلات مع هذا الهيكل اليدوي. يحتفظ النموذج بشكله المستورد.";
            case 68932:
                return !str.equals("ES2") ? "لا يمكن تحريك هذه التشكيلات. يحتفظ النموذج بشكله المستورد." : "رسوميات هذا الهاتف لا تستطيع تحريك التشكيلات. يحتفظ النموذج بشكله المستورد.";
            case 70796:
                return !str.equals("GPU") ? "لا يمكن تحريك هذه التشكيلات. يحتفظ النموذج بشكله المستورد." : "ذاكرة الرسوميات غير كافية لتحريك التشكيلات. يحتفظ النموذج بشكله المستورد.";
            default:
                return "لا يمكن تحريك هذه التشكيلات. يحتفظ النموذج بشكله المستورد.";
        }
    }

    @Override // defpackage.clnTCv2M
    public final String QENyu4() {
        return U0nEpVm;
    }

    @Override // defpackage.clnTCv2M
    public final String QEqajtNvz(int i) {
        return lwH0w.ADIKda(i, "تم حفظ الشكل على ", " طبقة");
    }

    @Override // defpackage.clnTCv2M
    public final String QGaCP9eK(String str) {
        str.getClass();
        return this.f6rOkeW.QGaCP9eK(str);
    }

    @Override // defpackage.clnTCv2M
    public final String QIEm9345() {
        return Qu9x6R;
    }

    @Override // defpackage.clnTCv2M
    public final String QNnVU8() {
        return OK3eyrL;
    }

    @Override // defpackage.clnTCv2M
    public final String QQAw8() {
        return PXcH4bbo;
    }

    @Override // defpackage.clnTCv2M
    public final String QQiOq43Tg() {
        return osynhCxY;
    }

    @Override // defpackage.clnTCv2M
    public final String QQyhf6dn() {
        return CF1qAa;
    }

    @Override // defpackage.clnTCv2M
    public final String QT55fYdDG() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.knc4Xfd;
    }

    @Override // defpackage.clnTCv2M
    public final String QVEUB(float f) {
        int i = (int) f;
        return v9PYFr2V.AAWjF6fH(f == ((float) i) ? String.valueOf(i) : String.valueOf(f), "×");
    }

    @Override // defpackage.clnTCv2M
    public final String QVd7WzeM() {
        return l4Hvmml8;
    }

    @Override // defpackage.clnTCv2M
    public final String QXwVLq() {
        return i8tsV;
    }

    @Override // defpackage.clnTCv2M
    public final String Qaj6kQjxm() {
        return NmW8EW;
    }

    @Override // defpackage.clnTCv2M
    public final String QbdNPN() {
        return P6ghhKX;
    }

    @Override // defpackage.clnTCv2M
    public final String QcPIEQ() {
        return DecJq8XA;
    }

    @Override // defpackage.clnTCv2M
    public final String Qd7qj() {
        return hI1BdXh;
    }

    @Override // defpackage.clnTCv2M
    public final String QdcaHa69() {
        return DnaEf;
    }

    @Override // defpackage.clnTCv2M
    public final String QeEe75E3() {
        return Px2ttb7;
    }

    @Override // defpackage.clnTCv2M
    public final String QfEaUg() {
        return qJTKy;
    }

    @Override // defpackage.clnTCv2M
    public final String QhCrI(int i) {
        return lwH0w.ADIKda(i, "حذف (", ") وإعادة الحل");
    }

    @Override // defpackage.clnTCv2M
    public final String Qk1PpbYtY() {
        return IS9v1DpN;
    }

    @Override // defpackage.clnTCv2M
    public final String QoNZsfj() {
        return QcPIEQ;
    }

    @Override // defpackage.clnTCv2M
    public final String QsFrG() {
        return YHKDZ;
    }

    @Override // defpackage.clnTCv2M
    public final String Qt5omzVZV(int i, int i2) {
        StringBuilder qLct9R1Ik2 = lwH0w.qLct9R1Ik("يدعم مرمّز الفيديو في هذا الهاتف حتى ", "×", i, "، وسيكون الملف بحجم ", i2);
        qLct9R1Ik2.append(i);
        qLct9R1Ik2.append("×");
        qLct9R1Ik2.append(i2);
        qLct9R1Ik2.append(".");
        return qLct9R1Ik2.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String QtK94() {
        return LyrUgTu;
    }

    @Override // defpackage.clnTCv2M
    public final String Qu9x6R(int i) {
        return lwH0w.ADIKda(i, "حفظ الإعداد المسبق (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String Qut9rWt() {
        return V7phbl;
    }

    @Override // defpackage.clnTCv2M
    public final String Quy33(int i) {
        return v9PYFr2V.HFMOOd6dn(i, "mm");
    }

    @Override // defpackage.clnTCv2M
    public final String QvjT5ll() {
        return BiACEwx;
    }

    @Override // defpackage.clnTCv2M
    public final String QyROnT() {
        return oZtkEm1;
    }

    @Override // defpackage.clnTCv2M
    public final String R1vdR7EM7() {
        return tEOHHpp;
    }

    @Override // defpackage.clnTCv2M
    public final String R3HqM() {
        this.f6rOkeW.getClass();
        return "Select a handle in the list or tap it in the viewport.";
    }

    @Override // defpackage.clnTCv2M
    public final String R4Snk0J() {
        return G8oeKjbx;
    }

    @Override // defpackage.clnTCv2M
    public final String R6EdoVk() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.rDKpR1;
    }

    @Override // defpackage.clnTCv2M
    public final String R7cC1gMH() {
        return W2cV2SiD;
    }

    @Override // defpackage.clnTCv2M
    public final String RAhG6CWS4() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.b3DvlD2IU;
    }

    @Override // defpackage.clnTCv2M
    public final String RB9Whqf() {
        return aL3qecnNs;
    }

    @Override // defpackage.clnTCv2M
    public final String REw66h() {
        return k82znm5Q;
    }

    @Override // defpackage.clnTCv2M
    public final String RGOVY85() {
        return kAIBts8Y;
    }

    @Override // defpackage.clnTCv2M
    public final String RJNeFuOXC() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.LyrUgTu;
    }

    @Override // defpackage.clnTCv2M
    public final String RJOaFrZu() {
        return ul9uLJUM;
    }

    @Override // defpackage.clnTCv2M
    public final String ROry8QFPC() {
        return LJVHr;
    }

    @Override // defpackage.clnTCv2M
    public final String RTT4ocz() {
        return hmT0cRsn;
    }

    @Override // defpackage.clnTCv2M
    public final String RULIFB5Z() {
        return m1spDNHM;
    }

    @Override // defpackage.clnTCv2M
    public final String RWmEqU2p() {
        return LyM2S;
    }

    @Override // defpackage.clnTCv2M
    public final String RWopa() {
        return HHd6iUr;
    }

    @Override // defpackage.clnTCv2M
    public final String RXas4Q7Ka() {
        this.f6rOkeW.getClass();
        return "Handles";
    }

    @Override // defpackage.clnTCv2M
    public final String RZJhYR7() {
        return GyIhdqP;
    }

    @Override // defpackage.clnTCv2M
    public final String RaEV3q() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.qJTKy;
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
                    return "كرتوني";
                }
                break;
            case 111436126:
                if (str.equals("unlit")) {
                    return "مسطح";
                }
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    return "واقعي";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String RgbJj() {
        return NlGnwG;
    }

    @Override // defpackage.clnTCv2M
    public final String RhkdrDNY() {
        return ChGta;
    }

    @Override // defpackage.clnTCv2M
    public final String RkdVC() {
        return puctOas;
    }

    @Override // defpackage.clnTCv2M
    public final String RkoK7W2Xg() {
        return IFeBVD;
    }

    @Override // defpackage.clnTCv2M
    public final String RnXvTp() {
        return jFnKp;
    }

    @Override // defpackage.clnTCv2M
    public final String Rp680HzWB() {
        return tq1BRfOLJ;
    }

    @Override // defpackage.clnTCv2M
    public final String Rp8Yo() {
        return u4ojcAg;
    }

    @Override // defpackage.clnTCv2M
    public final String RrZNvaJgJ(int i) {
        return lwH0w.pCMOplmOO(i, "الطبقات: ");
    }

    @Override // defpackage.clnTCv2M
    public final String Rs8iFD() {
        return SIymU;
    }

    @Override // defpackage.clnTCv2M
    public final String RssRHd() {
        return KXzxTojGs;
    }

    @Override // defpackage.clnTCv2M
    public final String Ru88f() {
        return WAs82OgJ;
    }

    @Override // defpackage.clnTCv2M
    public final String RuFVU(int i) {
        return (String) oq9Xze3p.w1oFEcp8("منظور", "أمامي", "خلفي", "يسار", "يمين", "أعلى", "أسفل").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String RwOQt7() {
        return SMMcYUt;
    }

    @Override // defpackage.clnTCv2M
    public final String Rxqdg4xNH() {
        return CBKM0r;
    }

    @Override // defpackage.clnTCv2M
    public final String S58Ci(int i) {
        return this.f6rOkeW.S58Ci(i);
    }

    @Override // defpackage.clnTCv2M
    public final String S5wclW72E() {
        return nAaSEL;
    }

    @Override // defpackage.clnTCv2M
    public final String S6TGft() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.K9OlLG;
    }

    @Override // defpackage.clnTCv2M
    public final String S9P2nrG1() {
        return YHu5PTB;
    }

    @Override // defpackage.clnTCv2M
    public final String SABPPoFFi() {
        return HumColm;
    }

    @Override // defpackage.clnTCv2M
    public final String SDm45RNKd() {
        return mvyHz1wj;
    }

    @Override // defpackage.clnTCv2M
    public final String SELLX(String str) {
        return "جرّب بدقة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String SEijLnmp() {
        return ETDAQXR;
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
                return !str.equals("toon") ? str : "كرتوني";
            case 103668689:
                if (str.equals("matte")) {
                    return "مطفأ";
                }
                break;
            case 103787271:
                if (str.equals("metal")) {
                    return "معدن";
                }
                break;
            case 111436126:
                if (str.equals("unlit")) {
                    return "مسطح";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String SIymU() {
        return rCIjswu;
    }

    @Override // defpackage.clnTCv2M
    public final String SMMcYUt() {
        return mR9lCDKMT;
    }

    @Override // defpackage.clnTCv2M
    public final String SPBvN2(int i) {
        return lwH0w.ADIKda(i, "تم دمج ", " قناع قص");
    }

    @Override // defpackage.clnTCv2M
    public final String SPr7ZzIa() {
        return RGOVY85;
    }

    @Override // defpackage.clnTCv2M
    public final String SREosBPU3() {
        return ZcicS;
    }

    @Override // defpackage.clnTCv2M
    public final String SVJhl() {
        return z5X76;
    }

    @Override // defpackage.clnTCv2M
    public final String SVgf9() {
        return noDzM1cI9;
    }

    @Override // defpackage.clnTCv2M
    public final String SVibQDeZ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.RwOQt7;
    }

    @Override // defpackage.clnTCv2M
    public final String SVzd8() {
        this.f6rOkeW.getClass();
        return "Handle options";
    }

    @Override // defpackage.clnTCv2M
    public final String SWovo0uRZ() {
        return RkoK7W2Xg;
    }

    @Override // defpackage.clnTCv2M
    public final String SX8mqAeS() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.j5KFw;
    }

    @Override // defpackage.clnTCv2M
    public final String SY2Vt() {
        return mGCpGuKJ;
    }

    @Override // defpackage.clnTCv2M
    public final String Sads9kR() {
        return Vmx5y;
    }

    @Override // defpackage.clnTCv2M
    public final String ScstmC7() {
        return ozb27H;
    }

    @Override // defpackage.clnTCv2M
    public final String SdXBdlhcv() {
        return guuj97;
    }

    @Override // defpackage.clnTCv2M
    public final String SeEEn4uU() {
        return cV2DUrIoi;
    }

    @Override // defpackage.clnTCv2M
    public final String SehmFRzp() {
        return cOscr;
    }

    @Override // defpackage.clnTCv2M
    public final String Sg6Ud3() {
        return vaAlQLFWD;
    }

    @Override // defpackage.clnTCv2M
    public final String SgbvQYz() {
        return rinpGNjq6;
    }

    @Override // defpackage.clnTCv2M
    public final String ShIIXdx() {
        return DI7PshGiJ;
    }

    @Override // defpackage.clnTCv2M
    public final String ShT7yzZT5() {
        return e4BUi9G;
    }

    @Override // defpackage.clnTCv2M
    public final String SkpGF() {
        return mPw7q;
    }

    @Override // defpackage.clnTCv2M
    public final String SlUSlF5() {
        return hWrXkf;
    }

    @Override // defpackage.clnTCv2M
    public final String SoinXKoW() {
        return SgbvQYz;
    }

    @Override // defpackage.clnTCv2M
    public final String Sq7wzsIPe() {
        return It3EpOWBz;
    }

    @Override // defpackage.clnTCv2M
    public final String SrCp1ZDS() {
        return qn7s9G;
    }

    @Override // defpackage.clnTCv2M
    public final String SvUUO() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.VqSO4Lt;
    }

    @Override // defpackage.clnTCv2M
    public final String Szllnl() {
        return lV2pJ5;
    }

    @Override // defpackage.clnTCv2M
    public final String T1dbH1PhV(int i) {
        return this.f6rOkeW.T1dbH1PhV(i);
    }

    @Override // defpackage.clnTCv2M
    public final String T7yOJhhY(String str) {
        return x81uH1X.ETXmI(str, "الخط “", str, "” غير مثبّت. سيُستخدم الخط الافتراضي.");
    }

    @Override // defpackage.clnTCv2M
    public final String T8vEwV() {
        return yzolvGg;
    }

    @Override // defpackage.clnTCv2M
    public final String TB40kuC() {
        return xfi3Z;
    }

    @Override // defpackage.clnTCv2M
    public final String TBLtd() {
        return BU6QCgHd;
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
        return SPBvN2;
    }

    @Override // defpackage.clnTCv2M
    public final String TLRZkAio() {
        return bEtTS7u5R;
    }

    @Override // defpackage.clnTCv2M
    public final String TNCMbByD() {
        return UbQhIB;
    }

    @Override // defpackage.clnTCv2M
    public final String TPBS1O() {
        return UeIa1tnGh;
    }

    @Override // defpackage.clnTCv2M
    public final String TRGYnCml() {
        return i7GiwZz;
    }

    @Override // defpackage.clnTCv2M
    public final String Tbdqaqzt6() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.UVOsn2il;
    }

    @Override // defpackage.clnTCv2M
    public final String TgaWQ() {
        return abfa99w;
    }

    @Override // defpackage.clnTCv2M
    public final String Thgr2pem() {
        return vzmVbI;
    }

    @Override // defpackage.clnTCv2M
    public final String Tl0IEzVd() {
        return jHOMB;
    }

    @Override // defpackage.clnTCv2M
    public final String TsMot6ozX(String str) {
        str.getClass();
        return "تم استبدال الوسائط بـ ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Ttgigzj() {
        return xTazqb;
    }

    @Override // defpackage.clnTCv2M
    public final String TtszB3WS() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.b043z;
    }

    @Override // defpackage.clnTCv2M
    public final String TvTeYHft() {
        return aRYAXi1y;
    }

    @Override // defpackage.clnTCv2M
    public final String Txec8rBhB() {
        return MkA1Ef;
    }

    @Override // defpackage.clnTCv2M
    public final String TxtvkB() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ViD5PPkmk;
    }

    @Override // defpackage.clnTCv2M
    public final String TxycDRdE() {
        return sLftYO;
    }

    @Override // defpackage.clnTCv2M
    public final String U0nEpVm() {
        return wlyTGo;
    }

    @Override // defpackage.clnTCv2M
    public final String U1ZiDDqU() {
        return TB40kuC;
    }

    @Override // defpackage.clnTCv2M
    public final String U1vIYi() {
        return gUDwEioZs;
    }

    @Override // defpackage.clnTCv2M
    public final String U9NDJ() {
        return Z4ztLr;
    }

    @Override // defpackage.clnTCv2M
    public final String U9SVu6t() {
        return Mcml6r;
    }

    @Override // defpackage.clnTCv2M
    public final String U9bDTX(String str, String str2) {
        return v9PYFr2V.ETXmI(str, " / ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String UAf6bt() {
        return zp1t5;
    }

    @Override // defpackage.clnTCv2M
    public final String UFqkv() {
        return p0AC7;
    }

    @Override // defpackage.clnTCv2M
    public final String UIfetz() {
        return k3arClo;
    }

    @Override // defpackage.clnTCv2M
    public final String UJwlhs() {
        return Bz57Kiw;
    }

    @Override // defpackage.clnTCv2M
    public final String UNR1D(String str, String str2) {
        StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str, str2, "تمت إضافة ", str, " إلى ");
        VqSO4Lt2.append(str2);
        return VqSO4Lt2.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String UPqvNMx() {
        return ndwugv5d;
    }

    @Override // defpackage.clnTCv2M
    public final String UQmw74() {
        return cwCQ3M;
    }

    @Override // defpackage.clnTCv2M
    public final String UTGSL1sWi() {
        return PjvLP5zd;
    }

    @Override // defpackage.clnTCv2M
    public final String UU8WC0B() {
        return ICM9sxe;
    }

    @Override // defpackage.clnTCv2M
    public final String UVOsn2il() {
        return Wfzx5PyIL;
    }

    @Override // defpackage.clnTCv2M
    public final String UX4QT(boolean Ads_z) {
        return Ads_z ? "مفعّل" : "متوقف";
    }

    @Override // defpackage.clnTCv2M
    public final String UZU7M0Kz() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.BIjaL;
    }

    @Override // defpackage.clnTCv2M
    public final String UbQhIB() {
        return UFqkv;
    }

    @Override // defpackage.clnTCv2M
    public final String UcpMop() {
        return kiikVHx;
    }

    @Override // defpackage.clnTCv2M
    public final String Ud7FOmK(int i) {
        return lwH0w.ADIKda(i, "ابدأ تجربة مجانية (", " يوم)");
    }

    @Override // defpackage.clnTCv2M
    public final String UeIa1tnGh() {
        return bGaas;
    }

    @Override // defpackage.clnTCv2M
    public final String UgSSdblux() {
        return Dcf7y;
    }

    @Override // defpackage.clnTCv2M
    public final String Uh8mXh3Y() {
        return tPiw8;
    }

    @Override // defpackage.clnTCv2M
    public final String UhKhm3qDn(int i) {
        return this.f6rOkeW.UhKhm3qDn(i);
    }

    @Override // defpackage.clnTCv2M
    public final String UkA3C7b(int i) {
        return lwH0w.ADIKda(i, "جارٍ تحليل اللقطات… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String UmM6x(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != -1957365727) {
            if (hashCode != 2359020) {
                if (hashCode == 63285297 && str.equals("BLEND")) {
                    return "شفاف";
                }
            } else if (str.equals("MASK")) {
                return "مقصوص";
            }
        } else if (str.equals("OPAQUE")) {
            return "معتم";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String UmR2BZ() {
        return hGdTRFb;
    }

    @Override // defpackage.clnTCv2M
    public final String UpcHuSs() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.QVd7WzeM;
    }

    @Override // defpackage.clnTCv2M
    public final String Ur7XjeO() {
        return h3AhcO61;
    }

    @Override // defpackage.clnTCv2M
    public final String UsdDl(int i) {
        return lwH0w.pCMOplmOO(i, "الطبقات الملصوقة: ");
    }

    @Override // defpackage.clnTCv2M
    public final String Uu0YF(int i) {
        return lwH0w.ADIKda(i, "تمت إضافة ", " إعداد مسبق");
    }

    @Override // defpackage.clnTCv2M
    public final String UvmACzv() {
        return QE3ZRjl7;
    }

    @Override // defpackage.clnTCv2M
    public final String UwABhz() {
        return w0C8eZN;
    }

    @Override // defpackage.clnTCv2M
    public final String UyMHhyIR3() {
        return soZGydHlB;
    }

    @Override // defpackage.clnTCv2M
    public final String V05dejO() {
        return wb4yn3;
    }

    @Override // defpackage.clnTCv2M
    public final String V0lNCJI() {
        return HADI4L1NK;
    }

    @Override // defpackage.clnTCv2M
    public final String V1Nyfy8() {
        return XONlhL95;
    }

    @Override // defpackage.clnTCv2M
    public final String V1hggBZum() {
        return zlU84Yv;
    }

    @Override // defpackage.clnTCv2M
    public final String V2vPPP66I() {
        return PbssQT;
    }

    @Override // defpackage.clnTCv2M
    public final String V3ts8W() {
        return tYwiBV;
    }

    @Override // defpackage.clnTCv2M
    public final String V48VRQ() {
        return ViHNOGjvD;
    }

    @Override // defpackage.clnTCv2M
    public final String V5hv3dOM() {
        return YUYLup;
    }

    @Override // defpackage.clnTCv2M
    public final String V6BxoNN8m(String str) {
        str.getClass();
        return "أُخرجت من ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String V7phbl() {
        return LukGpD;
    }

    @Override // defpackage.clnTCv2M
    public final String VDY5eRwen() {
        return cuxJalo;
    }

    @Override // defpackage.clnTCv2M
    public final String VDagiOUD() {
        return wle3RIFd;
    }

    @Override // defpackage.clnTCv2M
    public final String VE9pta3(Djsh1Uwy djsh1Uwy) {
        djsh1Uwy.getClass();
        return this.f6rOkeW.VE9pta3(djsh1Uwy);
    }

    @Override // defpackage.clnTCv2M
    public final String VEUll6t1(String str, String str2) {
        return x81uH1X.yzolvGg(str2, "تم تخطي ", str, " في ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String VEofwI(int i) {
        return this.f6rOkeW.VEofwI(i);
    }

    @Override // defpackage.clnTCv2M
    public final String VEr7f() {
        return AolgDABUP;
    }

    @Override // defpackage.clnTCv2M
    public final String VFUyC7YF() {
        this.f6rOkeW.getClass();
        return "Add selected bone";
    }

    @Override // defpackage.clnTCv2M
    public final String VIhQS3() {
        return ruh9Zkc;
    }

    @Override // defpackage.clnTCv2M
    public final String VLGX7b(int i) {
        return this.f6rOkeW.VLGX7b(i);
    }

    @Override // defpackage.clnTCv2M
    public final String VOJbUaEdM() {
        return cf6jIWG;
    }

    @Override // defpackage.clnTCv2M
    public final String VRAtBMqJ() {
        return ZMUExkYtf;
    }

    @Override // defpackage.clnTCv2M
    public final String VSe4Y() {
        return MknLd6D;
    }

    @Override // defpackage.clnTCv2M
    public final String VV7AWSP() {
        return cYDAC;
    }

    @Override // defpackage.clnTCv2M
    public final String VXtlSxY1() {
        return HWwJL;
    }

    @Override // defpackage.clnTCv2M
    public final String VYA65X() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.QVEUB;
    }

    @Override // defpackage.clnTCv2M
    public final String VYE07zCf() {
        return AJsUy;
    }

    @Override // defpackage.clnTCv2M
    public final String VcK4pvpo() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.M2b8z;
    }

    @Override // defpackage.clnTCv2M
    public final String VeU8L() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.OAI0V4;
    }

    @Override // defpackage.clnTCv2M
    public final String ViD5PPkmk() {
        return zhic5;
    }

    @Override // defpackage.clnTCv2M
    public final String ViHNOGjvD() {
        return JDp16;
    }

    @Override // defpackage.clnTCv2M
    public final String Vim6uP3() {
        return UsdDl;
    }

    @Override // defpackage.clnTCv2M
    public final String VjKLvv() {
        return DihUC;
    }

    @Override // defpackage.clnTCv2M
    public final String VlVBNV4cW() {
        return kVycTzp;
    }

    @Override // defpackage.clnTCv2M
    public final String Vmx5y() {
        return y4idVZE;
    }

    @Override // defpackage.clnTCv2M
    public final String Vn3sH() {
        return knBULd74;
    }

    @Override // defpackage.clnTCv2M
    public final String VnaAqpU(int i) {
        return lwH0w.pCMOplmOO(i, "قناع ");
    }

    @Override // defpackage.clnTCv2M
    public final String VpEmFpT(int i) {
        return lwH0w.ADIKda(i, "مجانًا (", " يوم)");
    }

    @Override // defpackage.clnTCv2M
    public final String VqSO4Lt() {
        return HFHAhMtLz;
    }

    @Override // defpackage.clnTCv2M
    public final String VrcxIKu7L() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.nK3JlSVix;
    }

    @Override // defpackage.clnTCv2M
    public final String Vua6fIbB0() {
        return l5elqu;
    }

    @Override // defpackage.clnTCv2M
    public final String Vwhi5mgOL() {
        return b1UBBNLYI;
    }

    @Override // defpackage.clnTCv2M
    public final String Vx3tbBBaR() {
        return HdAmwxkXH;
    }

    @Override // defpackage.clnTCv2M
    public final String VyNX2() {
        return qLCGT;
    }

    @Override // defpackage.clnTCv2M
    public final String W2cV2SiD() {
        return thMT7gh;
    }

    @Override // defpackage.clnTCv2M
    public final String W4v6GKmLV() {
        return tsNjAW75;
    }

    @Override // defpackage.clnTCv2M
    public final String W7NT9() {
        return kYyJL6z;
    }

    @Override // defpackage.clnTCv2M
    public final String W9lws() {
        return Hn9f5;
    }

    @Override // defpackage.clnTCv2M
    public final String WAs82OgJ() {
        return xnEwz9hVh;
    }

    @Override // defpackage.clnTCv2M
    public final String WBG7H() {
        return d15MIt;
    }

    @Override // defpackage.clnTCv2M
    public final String WEXH8() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.PXcH4bbo;
    }

    @Override // defpackage.clnTCv2M
    public final String WEwnLV8() {
        return thpXMJrvj;
    }

    @Override // defpackage.clnTCv2M
    public final String WFCWR3NNL() {
        return EyEjhLpAO;
    }

    @Override // defpackage.clnTCv2M
    public final String WGSxmQ(int i) {
        return lwH0w.ADIKda(i, "تم استيراد ", " طبقة");
    }

    @Override // defpackage.clnTCv2M
    public final String WHVKYgM() {
        return eqTAAq9U7;
    }

    @Override // defpackage.clnTCv2M
    public final String WKGzlHT() {
        return F0MdPqD;
    }

    @Override // defpackage.clnTCv2M
    public final String WMW8pM5Vb() {
        return EAapf;
    }

    @Override // defpackage.clnTCv2M
    public final String WNWt17i() {
        return m7Td3MS0;
    }

    @Override // defpackage.clnTCv2M
    public final String WNnHyU(int i, int i2) {
        return lwH0w.yzolvGg("لوحة PSD (", " × ", i, ") أكبر من التركيبة، لذا تمتد خارج الإطار.", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String WOvcIp() {
        return SrCp1ZDS;
    }

    @Override // defpackage.clnTCv2M
    public final String WQnR5() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.M5KF19p8W;
    }

    @Override // defpackage.clnTCv2M
    public final String WRHWjDL5() {
        return qpa2lv;
    }

    @Override // defpackage.clnTCv2M
    public final String WSW6ryj() {
        return p6neFw;
    }

    @Override // defpackage.clnTCv2M
    public final String WTB4YtcMm() {
        return CVrfXF;
    }

    @Override // defpackage.clnTCv2M
    public final String WYmajH() {
        return MgROj4h;
    }

    @Override // defpackage.clnTCv2M
    public final String WcJQ8TJs(String str, String str2) {
        str2.getClass();
        return "السعر " + str + " لكل " + str2 + ". يتجدد تلقائيًا حتى يُلغى. يمكنك الإلغاء في أي وقت من Google Play.";
    }

    @Override // defpackage.clnTCv2M
    public final String Wdbqe() {
        return TNCMbByD;
    }

    @Override // defpackage.clnTCv2M
    public final String WfEYtijf() {
        return gMsaley1b;
    }

    @Override // defpackage.clnTCv2M
    public final String Wfzx5PyIL() {
        this.f6rOkeW.getClass();
        return "Select a bone first: IK, Rotate and Look at are made on it.";
    }

    @Override // defpackage.clnTCv2M
    public final String Whm4qt(int i) {
        return lwH0w.ADIKda(i, "جارٍ حل الكاميرا… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String WikIoIJI() {
        return OpqCGLpaz;
    }

    @Override // defpackage.clnTCv2M
    public final String WoybGk9p() {
        return Cbmg8HJ;
    }

    @Override // defpackage.clnTCv2M
    public final String Wr9bod() {
        return Ovbds;
    }

    @Override // defpackage.clnTCv2M
    public final String WzLtR() {
        return Is71g;
    }

    @Override // defpackage.clnTCv2M
    public final String X1e9Mo2D() {
        return r8XD9sx;
    }

    @Override // defpackage.clnTCv2M
    public final String X2bEg() {
        return w1oFEcp8;
    }

    @Override // defpackage.clnTCv2M
    public final String X3skV1y() {
        return bUTzCtRc;
    }

    @Override // defpackage.clnTCv2M
    public final String X5PXnV() {
        return yKqBu;
    }

    @Override // defpackage.clnTCv2M
    public final String X9AvorPge() {
        return ju4Uf6de;
    }

    @Override // defpackage.clnTCv2M
    public final String XA3eRX() {
        return Ndtjd;
    }

    @Override // defpackage.clnTCv2M
    public final String XIdXy() {
        return qYNPmCh;
    }

    @Override // defpackage.clnTCv2M
    public final String XIhlB() {
        return IuQVpu28a;
    }

    @Override // defpackage.clnTCv2M
    public final String XKCDzd() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.I52ap;
    }

    @Override // defpackage.clnTCv2M
    public final String XKq2fHm9() {
        return H46R4CHOz;
    }

    @Override // defpackage.clnTCv2M
    public final String XONlhL95() {
        return gtp81z;
    }

    @Override // defpackage.clnTCv2M
    public final String XUKoRHI(int i, int i2) {
        return lwH0w.yzolvGg("حجم التركيب ", " × ", i, " px", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String XUwdTqYf9() {
        return bqTDh76uC;
    }

    @Override // defpackage.clnTCv2M
    public final String XWfOImR2() {
        return hlInMcT9v;
    }

    @Override // defpackage.clnTCv2M
    public final String XYLT2vRPP() {
        return VYA65X;
    }

    @Override // defpackage.clnTCv2M
    public final String XbBVEvlz() {
        return rI6N8J7d;
    }

    @Override // defpackage.clnTCv2M
    public final String Xd8uE() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.x83PT3c;
    }

    @Override // defpackage.clnTCv2M
    public final String XgjyEkhlX() {
        return MBoqIHG;
    }

    @Override // defpackage.clnTCv2M
    public final String XhH81k9D() {
        return jaf6vzc1U;
    }

    @Override // defpackage.clnTCv2M
    public final String XiwVMNn13() {
        return b3DvlD2IU;
    }

    @Override // defpackage.clnTCv2M
    public final String XjrT0j() {
        return a1ONs04vw;
    }

    @Override // defpackage.clnTCv2M
    public final String Xp7Kvkm() {
        return h4xgEb;
    }

    @Override // defpackage.clnTCv2M
    public final String XrnXK() {
        return OJBakbOE;
    }

    @Override // defpackage.clnTCv2M
    public final String XwahAdC0s() {
        return BzKHLS36z;
    }

    @Override // defpackage.clnTCv2M
    public final String XxEPfox() {
        return NtUTusc;
    }

    @Override // defpackage.clnTCv2M
    public final String Y1U3r() {
        return vw9q9qHLp;
    }

    @Override // defpackage.clnTCv2M
    public final String Y2tFac8KB() {
        return yKzICv9tX;
    }

    @Override // defpackage.clnTCv2M
    public final String Y9dQek(int i) {
        return lwH0w.pCMOplmOO(i, "الصف ");
    }

    @Override // defpackage.clnTCv2M
    public final String YDJXxHx() {
        return h2fRkSbJ;
    }

    @Override // defpackage.clnTCv2M
    public final String YGS7NA(String str) {
        str.getClass();
        return "من ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String YHKDZ(String str) {
        str.getClass();
        return "فتح في ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String YHu5PTB() {
        return JiFoXN1;
    }

    @Override // defpackage.clnTCv2M
    public final String YOD5Gbn6z() {
        return Wr9bod;
    }

    @Override // defpackage.clnTCv2M
    public final String YPhgs() {
        return ubMtR;
    }

    @Override // defpackage.clnTCv2M
    public final String YQastOrup() {
        return ezIpL;
    }

    @Override // defpackage.clnTCv2M
    public final String YRIYBg9M7() {
        return QbdNPN;
    }

    @Override // defpackage.clnTCv2M
    public final String YRoQQi1NB() {
        return f8UnRI8;
    }

    @Override // defpackage.clnTCv2M
    public final String YUYLup() {
        return wDcZsq;
    }

    @Override // defpackage.clnTCv2M
    public final String YYlOdBqV() {
        return CIozqj9;
    }

    @Override // defpackage.clnTCv2M
    public final String YaCQAHPC() {
        return f14kZkD;
    }

    @Override // defpackage.clnTCv2M
    public final String YaRCkX() {
        return UJwlhs;
    }

    @Override // defpackage.clnTCv2M
    public final String YaynioL8() {
        return jg6lviN6h;
    }

    @Override // defpackage.clnTCv2M
    public final String YclJE() {
        return Xd8uE;
    }

    @Override // defpackage.clnTCv2M
    public final String YdD2RX() {
        return goRyDhFb;
    }

    @Override // defpackage.clnTCv2M
    public final String YdqlSklH5() {
        return M3c5f;
    }

    @Override // defpackage.clnTCv2M
    public final String YhNIBo() {
        return f2he3NDMX;
    }

    @Override // defpackage.clnTCv2M
    public final String YhnlD() {
        return VYE07zCf;
    }

    @Override // defpackage.clnTCv2M
    public final String YjBKwjV(float f) {
        int rint = (int) Math.rint(f * 100.0f);
        return v9PYFr2V.QVd7WzeM(".", FrFCZD.RJNeFuOXC(2, String.valueOf(rint % 100)), rint / 100, " s");
    }

    @Override // defpackage.clnTCv2M
    public final String YjE2wtb2() {
        return nEZWLFa;
    }

    @Override // defpackage.clnTCv2M
    public final String YpQWV0i() {
        return pL8Qp2;
    }

    @Override // defpackage.clnTCv2M
    public final String Yr06rg() {
        return vBlBvCZc;
    }

    @Override // defpackage.clnTCv2M
    public final String Yr17B4() {
        return cuyukJgsw;
    }

    @Override // defpackage.clnTCv2M
    public final String Yr1fmu() {
        return zXwLF1;
    }

    @Override // defpackage.clnTCv2M
    public final String YrdZsm2N() {
        return wAMCTqx;
    }

    @Override // defpackage.clnTCv2M
    public final String YsOwaCNZt() {
        return iUuhCJp;
    }

    @Override // defpackage.clnTCv2M
    public final String YvSaNd() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.rr9b1UDe;
    }

    @Override // defpackage.clnTCv2M
    public final String Yys6tP() {
        return nW0wwj;
    }

    @Override // defpackage.clnTCv2M
    public final String Z2qTR3J(String str) {
        return this.f6rOkeW.Z2qTR3J(str);
    }

    @Override // defpackage.clnTCv2M
    public final String Z4ztLr() {
        return xx8Cl;
    }

    @Override // defpackage.clnTCv2M
    public final String Z9QB9l() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.GhuuW;
    }

    @Override // defpackage.clnTCv2M
    public final String ZBeCWe1ka() {
        return oo0TDXyig;
    }

    @Override // defpackage.clnTCv2M
    public final String ZEs6HvYC() {
        return qXVWGl;
    }

    @Override // defpackage.clnTCv2M
    public final String ZGHxGw() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.M3c5f;
    }

    @Override // defpackage.clnTCv2M
    public final String ZL7Jf() {
        return Dmbos;
    }

    @Override // defpackage.clnTCv2M
    public final String ZLvIgRiFz(String str) {
        str.getClass();
        return this.f6rOkeW.ZLvIgRiFz(str);
    }

    @Override // defpackage.clnTCv2M
    public final String ZMUExkYtf() {
        return eAB0G;
    }

    @Override // defpackage.clnTCv2M
    public final String ZQSUo5() {
        return OcMvl8qfV;
    }

    @Override // defpackage.clnTCv2M
    public final String ZXQnn() {
        return igWi8J;
    }

    @Override // defpackage.clnTCv2M
    public final String ZY63zwg() {
        return AvxT7;
    }

    @Override // defpackage.clnTCv2M
    public final String ZbOEEJmv() {
        return w0hAi;
    }

    @Override // defpackage.clnTCv2M
    public final String ZcicS() {
        return GWHEhs8x;
    }

    @Override // defpackage.clnTCv2M
    public final String Ze6oUn(String str) {
        return H6OWkXZ5h.VqSO4Lt("تم تحديث “", str, "”");
    }

    @Override // defpackage.clnTCv2M
    public final String ZgRwyff() {
        return y2SOaP60t;
    }

    @Override // defpackage.clnTCv2M
    public final String ZgcfN(int i) {
        return lwH0w.pCMOplmOO(i, "تم نسخ الحركات: ");
    }

    @Override // defpackage.clnTCv2M
    public final String ZguRX() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.LdM7Xpp7w;
    }

    @Override // defpackage.clnTCv2M
    public final String Zka3SmW15() {
        return lRtpNGHU;
    }

    @Override // defpackage.clnTCv2M
    public final String ZlL054B() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.nW0wwj;
    }

    @Override // defpackage.clnTCv2M
    public final String ZnK0p() {
        return ilanp;
    }

    @Override // defpackage.clnTCv2M
    public final String ZsjSaqg() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.s4LMbtvy;
    }

    @Override // defpackage.clnTCv2M
    public final String ZvcCxQJ() {
        return XIdXy;
    }

    @Override // defpackage.clnTCv2M
    public final String Zwtnr() {
        return iXuPi;
    }

    @Override // defpackage.clnTCv2M
    public final String Zy549() {
        return gbG8eZdA;
    }

    @Override // defpackage.clnTCv2M
    public final String Zy8sLeM(String str) {
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String ZzGvp9z(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return str.concat(" Net_is between");
    }

    @Override // defpackage.clnTCv2M
    public final String a1ONs04vw() {
        return QQiOq43Tg;
    }

    @Override // defpackage.clnTCv2M
    public final String a38pU() {
        return uY5ba5R;
    }

    @Override // defpackage.clnTCv2M
    public final String a6q27T() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.IALHzKX;
    }

    @Override // defpackage.clnTCv2M
    public final String a7z4hw() {
        return tGbU5au;
    }

    @Override // defpackage.clnTCv2M
    public final String aAKFOgtZF() {
        return uSL9nwcI;
    }

    @Override // defpackage.clnTCv2M
    public final String aAVitH(String str) {
        return str.concat(" ث");
    }

    @Override // defpackage.clnTCv2M
    public final String aAWX8Fpzo() {
        return jcTOC;
    }

    @Override // defpackage.clnTCv2M
    public final String aAv2gth0d() {
        return JqvipCe;
    }

    @Override // defpackage.clnTCv2M
    public final String aAzyXjY() {
        return gppYSf8ze;
    }

    @Override // defpackage.clnTCv2M
    public final String aB2c1() {
        return R6EdoVk;
    }

    @Override // defpackage.clnTCv2M
    public final String aEetka() {
        return JPg2Z1L;
    }

    @Override // defpackage.clnTCv2M
    public final String aG0UdY1(int i, int i2) {
        return this.f6rOkeW.aG0UdY1(i, i2);
    }

    @Override // defpackage.clnTCv2M
    public final String aHWSCITjA() {
        return ibFvTM;
    }

    @Override // defpackage.clnTCv2M
    public final String aL3qecnNs() {
        return U9SVu6t;
    }

    @Override // defpackage.clnTCv2M
    public final String aL7us() {
        return kNzuZTi;
    }

    @Override // defpackage.clnTCv2M
    public final String aRYAXi1y() {
        return ViD5PPkmk;
    }

    @Override // defpackage.clnTCv2M
    public final String aT7aq4() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.j8bBm6Bc;
    }

    @Override // defpackage.clnTCv2M
    public final String aTUyazfxp() {
        return VDagiOUD;
    }

    @Override // defpackage.clnTCv2M
    public final String aTnTW(int i) {
        return this.f6rOkeW.aTnTW(i);
    }

    @Override // defpackage.clnTCv2M
    public final String aVT8UTdKa() {
        return miCrDdKTD;
    }

    @Override // defpackage.clnTCv2M
    public final String aX95f() {
        return qrcXwAQp;
    }

    @Override // defpackage.clnTCv2M
    public final String aXfJve(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 97) {
            if (hashCode != 98) {
                if (hashCode != 103) {
                    if (hashCode == 114 && str.equals("r")) {
                        return "أحمر";
                    }
                } else if (str.equals("g")) {
                    return "أخضر";
                }
            } else if (str.equals("Ads_b")) {
                return "أزرق";
            }
        } else if (str.equals("a")) {
            return "ألفا";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String aaN98VJ(int i) {
        return i > 0 ? "لصق ".concat(W2CfFaub(i)) : "لصق الإطارات الرئيسية";
    }

    @Override // defpackage.clnTCv2M
    public final String abLgSFKWM() {
        return wGv8e;
    }

    @Override // defpackage.clnTCv2M
    public final String abfa99w() {
        return cs0u1pGu1;
    }

    @Override // defpackage.clnTCv2M
    public final String adWAG(String str, String str2) {
        return x81uH1X.yzolvGg(str, "لا يوجد ", str, " في ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String ahiS5aTd() {
        return xRu4xy;
    }

    @Override // defpackage.clnTCv2M
    public final String aiTr9M() {
        return ufnX8BM;
    }

    @Override // defpackage.clnTCv2M
    public final String ajxYnc8() {
        return dHE3mJna;
    }

    @Override // defpackage.clnTCv2M
    public final String akSbLMk84() {
        return xA9snrtB;
    }

    @Override // defpackage.clnTCv2M
    public final String ax73ys6() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.V7phbl;
    }

    @Override // defpackage.clnTCv2M
    public final String azblyrFC(int i) {
        return this.f6rOkeW.azblyrFC(i);
    }

    @Override // defpackage.clnTCv2M
    public final String b043z() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.lCm5r;
    }

    @Override // defpackage.clnTCv2M
    public final String b13inq7n(int i, Integer num) {
        if (num == null) {
            return lwH0w.ADIKda(i, "تم بلوغ أقصى تحجيم ", "% — يبقى بعض الاهتزاز. ارفع أقصى تحجيم أو استخدم حركة سلسة أو إظهار الحواف.");
        }
        return "تم بلوغ أقصى تحجيم " + i + "% — التثبيت الكامل يحتاج " + num + "%. يبقى بعض الاهتزاز؛ ارفع أقصى تحجيم أو استخدم حركة سلسة أو إظهار الحواف.";
    }

    @Override // defpackage.clnTCv2M
    public final String b1UBBNLYI() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.DnaEf;
    }

    @Override // defpackage.clnTCv2M
    public final String b1XlkpM() {
        return OgsYTs;
    }

    @Override // defpackage.clnTCv2M
    public final String b3DvlD2IU() {
        return CfP6GR1;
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
                return !str.equals("chrome") ? str : "كروم";
            case 3056225:
                if (str.equals("clay")) {
                    return "طين";
                }
                break;
            case 3254264:
                if (str.equals("jade")) {
                    return "يشم";
                }
                break;
            case 3565978:
                if (str.equals("toon")) {
                    return "كرتوني";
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
                    return "لا يمكن لهذا الشكل تتبّع مصدره هنا، لذا يُحتفظ بآخر شكل.";
                }
                return null;
            case -424984095:
                if (str.equals("PREVIEW_MAY_LAG")) {
                    return "هذا المحيط مفصّل: قد تتباطأ المعاينة أثناء تغيّره. يبقى العرض المسبق والتصدير دقيقين.";
                }
                return null;
            case 278784899:
                if (str.equals("INVALID_SOURCE")) {
                    return "ليس للمصدر 2D تعبئة مغلقة أو خط محيط مرئي هنا، لذا يُحتفظ بآخر شكل.";
                }
                return null;
            case 2115402041:
                if (str.equals("RIG_LOCKED")) {
                    return "التتبّع متوقف ما دام لهذا الشكل هيكل يدوي.";
                }
                return null;
            default:
                return null;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String bAEcY() {
        return u7QQRBvi;
    }

    @Override // defpackage.clnTCv2M
    public final String bBYynVQU0(int i, String str, String str2) {
        return str + "–" + str2 + "s · مكرر: " + i;
    }

    @Override // defpackage.clnTCv2M
    public final String bCHNWnJb() {
        return fZaKR2H;
    }

    @Override // defpackage.clnTCv2M
    public final String bEtTS7u5R() {
        return ijnPjP;
    }

    @Override // defpackage.clnTCv2M
    public final String bFhmAs4TF() {
        return WKGzlHT;
    }

    @Override // defpackage.clnTCv2M
    public final String bGTEzX() {
        return jtb1B;
    }

    @Override // defpackage.clnTCv2M
    public final String bGaas() {
        return PykKwCrNJ;
    }

    @Override // defpackage.clnTCv2M
    public final String bIZI8uXQb() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.poCzwR;
    }

    @Override // defpackage.clnTCv2M
    public final String bIrYQZnc() {
        return Ogv7kGi;
    }

    @Override // defpackage.clnTCv2M
    public final String bJeSc() {
        return vm8bbaTX;
    }

    @Override // defpackage.clnTCv2M
    public final String bJs3AND(String str) {
        str.getClass();
        return "من النقطة: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String bKvTFnzU5() {
        return fl0gBm;
    }

    @Override // defpackage.clnTCv2M
    public final String bMaz69() {
        return nCCX3NG;
    }

    @Override // defpackage.clnTCv2M
    public final String bQsic6() {
        return PHYknYa;
    }

    @Override // defpackage.clnTCv2M
    public final String bUTzCtRc() {
        return xGB1Pgx;
    }

    @Override // defpackage.clnTCv2M
    public final String bWgUnjt() {
        return hwtiy2jFx;
    }

    @Override // defpackage.clnTCv2M
    public final String bXdgPME() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.HJREqdqNl;
    }

    @Override // defpackage.clnTCv2M
    public final String bYC1S3WX() {
        return v3ytl;
    }

    @Override // defpackage.clnTCv2M
    public final String bZnQgG() {
        return HlWaGV;
    }

    @Override // defpackage.clnTCv2M
    public final String bb8rji(int i) {
        return lwH0w.ADIKda(i, "تمت إضافة ", " نمط طبقة كتأثيرات");
    }

    @Override // defpackage.clnTCv2M
    public final String bbpV7(int i) {
        return "تم حذف ".concat(W2CfFaub(i));
    }

    @Override // defpackage.clnTCv2M
    public final String bcFS3sd() {
        return RuFVU;
    }

    @Override // defpackage.clnTCv2M
    public final String bdA7A() {
        return gz82Bwwv;
    }

    @Override // defpackage.clnTCv2M
    public final String bgTuWPUhH() {
        return rtKoZu;
    }

    @Override // defpackage.clnTCv2M
    public final String bkmzgIGm9() {
        return zx489t;
    }

    @Override // defpackage.clnTCv2M
    public final String bqTDh76uC() {
        return oJkJtN;
    }

    @Override // defpackage.clnTCv2M
    public final String brRiCPTB(String str) {
        return x81uH1X.ETXmI(str, "حذف \"", str, "\"؟ ستُحذف أشكاله على كل الطبقات وإطاراته الرئيسية أيضًا.");
    }

    @Override // defpackage.clnTCv2M
    public final String btOOX() {
        return q1Kn5;
    }

    @Override // defpackage.clnTCv2M
    public final String btfjPLm() {
        return hjjDEj;
    }

    @Override // defpackage.clnTCv2M
    public final String bvXUS() {
        return QsFrG;
    }

    @Override // defpackage.clnTCv2M
    public final String bvnWFGXfW() {
        return J0dJW11v;
    }

    @Override // defpackage.clnTCv2M
    public final String bxOJi0xM() {
        return xSiwlC;
    }

    @Override // defpackage.clnTCv2M
    public final String bzfNCpUGK(int i) {
        return lwH0w.pCMOplmOO(i, "اسم العمود ");
    }

    @Override // defpackage.clnTCv2M
    public final String c0EfCcBwh() {
        return oipjGSO;
    }

    @Override // defpackage.clnTCv2M
    public final String c1RDac() {
        return mmKyTe;
    }

    @Override // defpackage.clnTCv2M
    public final String c2PS2zw() {
        return YRoQQi1NB;
    }

    @Override // defpackage.clnTCv2M
    public final String c7wq3kwCR() {
        return ShT7yzZT5;
    }

    @Override // defpackage.clnTCv2M
    public final String c8iwpOHW() {
        return qGXFYSSO;
    }

    @Override // defpackage.clnTCv2M
    public final String cNMBn27() {
        return Ik2cBn;
    }

    @Override // defpackage.clnTCv2M
    public final String cOscr() {
        return wG8XtF;
    }

    @Override // defpackage.clnTCv2M
    public final String cV2DUrIoi() {
        return OJjKHmD;
    }

    @Override // defpackage.clnTCv2M
    public final String cVbEQKrjg() {
        return DaKZR;
    }

    @Override // defpackage.clnTCv2M
    public final String cW5EbA() {
        return qLct9R1Ik;
    }

    @Override // defpackage.clnTCv2M
    public final String cYDAC() {
        return ODTyEQI;
    }

    @Override // defpackage.clnTCv2M
    public final String cco5qw4bl() {
        this.f6rOkeW.getClass();
        return "Physics cannot be added on this bone.";
    }

    @Override // defpackage.clnTCv2M
    public final String cdbqM() {
        return Q4CvWU;
    }

    @Override // defpackage.clnTCv2M
    public final String cf6jIWG() {
        return nATouEU;
    }

    @Override // defpackage.clnTCv2M
    public final String cfYo74I() {
        return nZGTs;
    }

    @Override // defpackage.clnTCv2M
    public final String cgqG9() {
        return eD3O29;
    }

    @Override // defpackage.clnTCv2M
    public final String chGev() {
        return bWgUnjt;
    }

    @Override // defpackage.clnTCv2M
    public final String cj4w5rcop() {
        return E9Jdjt;
    }

    @Override // defpackage.clnTCv2M
    public final String cjTGaAf() {
        return oths3;
    }

    @Override // defpackage.clnTCv2M
    public final String ckTbiE() {
        return B8CclnT5;
    }

    @Override // defpackage.clnTCv2M
    public final String cmdWVZxSM() {
        return bvXUS;
    }

    @Override // defpackage.clnTCv2M
    public final String cs0u1pGu1() {
        return N2oP35c;
    }

    @Override // defpackage.clnTCv2M
    public final String cuxJalo() {
        return HgK5Vl6;
    }

    @Override // defpackage.clnTCv2M
    public final String cuyukJgsw() {
        return wZgCypW;
    }

    @Override // defpackage.clnTCv2M
    public final String cwCQ3M() {
        return vc6Poe;
    }

    @Override // defpackage.clnTCv2M
    public final String czBZ9f() {
        return ruTIIP;
    }

    @Override // defpackage.clnTCv2M
    public final String d0dAe4g27() {
        return wglSLK;
    }

    @Override // defpackage.clnTCv2M
    public final String d15MIt(long j, String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("المصدر: ");
        sb.append(str);
        sb.append(" · ");
        return x81uH1X.ADIKda(j, " ms", sb);
    }

    @Override // defpackage.clnTCv2M
    public final String d5ICYTRg(int i) {
        return lwH0w.pCMOplmOO(i, "تم نسخ التأثيرات: ");
    }

    @Override // defpackage.clnTCv2M
    public final String d9Pwyl1I1(String str) {
        return H6OWkXZ5h.VqSO4Lt("التعديل عند ", str, " · مؤشر التشغيل متوقف");
    }

    @Override // defpackage.clnTCv2M
    public final String dHE3mJna() {
        return v6y7L;
    }

    @Override // defpackage.clnTCv2M
    public final String dJKep() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.xJvHhvtyl;
    }

    @Override // defpackage.clnTCv2M
    public final String dJwVW() {
        return gLyF1RBgU;
    }

    @Override // defpackage.clnTCv2M
    public final String dK8NK() {
        return kKNQMheG;
    }

    @Override // defpackage.clnTCv2M
    public final String dPEvpmp(int i) {
        return this.f6rOkeW.dPEvpmp(i);
    }

    @Override // defpackage.clnTCv2M
    public final String dXMxY() {
        return EW2ye2cOl;
    }

    @Override // defpackage.clnTCv2M
    public final String dY7ONH(int i) {
        return lwH0w.ADIKda(i, "تم إنشاء ", " إطارًا رئيسيًا");
    }

    @Override // defpackage.clnTCv2M
    public final String daJ7c9oC() {
        return rFqu1;
    }

    @Override // defpackage.clnTCv2M
    public final String daZA2() {
        return hhnaPsco;
    }

    @Override // defpackage.clnTCv2M
    public final String de7EoyJjq() {
        return djPnsU3;
    }

    @Override // defpackage.clnTCv2M
    public final String dh902MtP9() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.aL7us;
    }

    @Override // defpackage.clnTCv2M
    public final String diPhZ() {
        return IgLI0pL;
    }

    @Override // defpackage.clnTCv2M
    public final String djPnsU3() {
        this.f6rOkeW.getClass();
        return "Handles are points you drag in the viewport to pose several bones at once.";
    }

    @Override // defpackage.clnTCv2M
    public final String dlzdQv2n() {
        return Y2tFac8KB;
    }

    @Override // defpackage.clnTCv2M
    public final String dmwLG9iQp() {
        return f96LEpA;
    }

    @Override // defpackage.clnTCv2M
    public final String doIlQFS7Q(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " وضع مزج غير متاح، تم ضبطه على Normal");
    }

    @Override // defpackage.clnTCv2M
    public final String dplFgy(int i, String str) {
        return H6OWkXZ5h.rj2oTU("تم لصق ", W2CfFaub(i), " في ", str);
    }

    @Override // defpackage.clnTCv2M
    public final String dsD3V7z53() {
        return lkzyql3;
    }

    @Override // defpackage.clnTCv2M
    public final String dvLRIWfK8() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.dK8NK;
    }

    @Override // defpackage.clnTCv2M
    public final String e2Vg6c() {
        return kPbAR;
    }

    @Override // defpackage.clnTCv2M
    public final String e3HaO4Wz() {
        return RrZNvaJgJ;
    }

    @Override // defpackage.clnTCv2M
    public final String e4BUi9G() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ul9uLJUM;
    }

    @Override // defpackage.clnTCv2M
    public final String e5AIg() {
        return lRjxkm;
    }

    @Override // defpackage.clnTCv2M
    public final String eAB0G() {
        return UhKhm3qDn;
    }

    @Override // defpackage.clnTCv2M
    public final String eBzj9N() {
        return La7z4;
    }

    @Override // defpackage.clnTCv2M
    public final String eD3O29() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.NSe0qPs3;
    }

    @Override // defpackage.clnTCv2M
    public final String eG3dD() {
        return p18l1;
    }

    @Override // defpackage.clnTCv2M
    public final String eIQ1zDi() {
        return w2Xonsy;
    }

    @Override // defpackage.clnTCv2M
    public final String eK9rF7(String str, String str2) {
        return H6OWkXZ5h.rj2oTU("الإطار عند ", str, " · ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String eLrjA() {
        return AfvYCn;
    }

    @Override // defpackage.clnTCv2M
    public final String eNaADAB(String str) {
        str.getClass();
        return "هذه الطبقة لا تحتوي على ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String eNbMbkPym() {
        return ElQwYHj;
    }

    @Override // defpackage.clnTCv2M
    public final String eO26j() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.HFMOOd6dn;
    }

    @Override // defpackage.clnTCv2M
    public final String eR8kdLLD() {
        return nP45DG;
    }

    @Override // defpackage.clnTCv2M
    public final String eSpPBmBa0() {
        return Nz1TwXGk;
    }

    @Override // defpackage.clnTCv2M
    public final String eV98xC0() {
        return mQ8Xg;
    }

    @Override // defpackage.clnTCv2M
    public final String eWAvqcxt8() {
        return AAWjF6fH;
    }

    @Override // defpackage.clnTCv2M
    public final String eXOURN8() {
        return v8Q242F;
    }

    @Override // defpackage.clnTCv2M
    public final String edxnpy3jZ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.Li6kv4;
    }

    @Override // defpackage.clnTCv2M
    public final String ef3aHuV() {
        return HtqhYjc;
    }

    @Override // defpackage.clnTCv2M
    public final String efpUr() {
        return M0vJUkky;
    }

    @Override // defpackage.clnTCv2M
    public final String eipP52h() {
        return fYUvDJ;
    }

    @Override // defpackage.clnTCv2M
    public final String ejyaxuyKR() {
        return OeOmJ;
    }

    @Override // defpackage.clnTCv2M
    public final String eoApm() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ckTbiE;
    }

    @Override // defpackage.clnTCv2M
    public final String epIdBdx() {
        return nxY6Wnl;
    }

    @Override // defpackage.clnTCv2M
    public final String eqTAAq9U7() {
        return Wdbqe;
    }

    @Override // defpackage.clnTCv2M
    public final String ezDzCv6() {
        return ILBREiD;
    }

    @Override // defpackage.clnTCv2M
    public final String ezIpL() {
        return pyd8GKq;
    }

    @Override // defpackage.clnTCv2M
    public final String ezTY0() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.CCFXPF0;
    }

    @Override // defpackage.clnTCv2M
    public final String f0yNULz() {
        return ajxYnc8;
    }

    @Override // defpackage.clnTCv2M
    public final String f14kZkD() {
        return m4bYvCvjS;
    }

    @Override // defpackage.clnTCv2M
    public final String f2he3NDMX() {
        return lpcPh4q;
    }

    @Override // defpackage.clnTCv2M
    public final String f6rOkeW() {
        return J0aYs;
    }

    @Override // defpackage.clnTCv2M
    public final String f83ILs3() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.EScMMx8;
    }

    @Override // defpackage.clnTCv2M
    public final String f8UnRI8() {
        return fOimT;
    }

    @Override // defpackage.clnTCv2M
    public final String f96LEpA() {
        return rKI0i;
    }

    @Override // defpackage.clnTCv2M
    public final String f9ngf(int i) {
        return lwH0w.pCMOplmOO(i, "تصدير دون إعلان · المتبقي اليوم: ");
    }

    @Override // defpackage.clnTCv2M
    public final String fA64O3(int i) {
        return lwH0w.pCMOplmOO(i, "تم فك تجميع الطبقات: ");
    }

    @Override // defpackage.clnTCv2M
    public final String fD9iuXW() {
        return Y9dQek;
    }

    @Override // defpackage.clnTCv2M
    public final String fEP3A() {
        this.f6rOkeW.getClass();
        return "This layer already has 4 rules on other parameters. Remove one first.";
    }

    @Override // defpackage.clnTCv2M
    public final String fEbMuq() {
        return sUIDbO;
    }

    @Override // defpackage.clnTCv2M
    public final String fInga0ew() {
        return v0e67C;
    }

    @Override // defpackage.clnTCv2M
    public final String fKff1QJAo() {
        return diPhZ;
    }

    @Override // defpackage.clnTCv2M
    public final String fL5ZEZ8() {
        return V1Nyfy8;
    }

    @Override // defpackage.clnTCv2M
    public final String fNGboM() {
        return u1FG3qB;
    }

    @Override // defpackage.clnTCv2M
    public final String fOimT() {
        return aAVitH;
    }

    @Override // defpackage.clnTCv2M
    public final String fQ7oDYb() {
        return ZgRwyff;
    }

    @Override // defpackage.clnTCv2M
    public final String fR9zOr1() {
        return LUtSgM;
    }

    @Override // defpackage.clnTCv2M
    public final String fSrzx9T() {
        return WBG7H;
    }

    @Override // defpackage.clnTCv2M
    public final String fTW8PVxf() {
        return yee1uIs;
    }

    @Override // defpackage.clnTCv2M
    public final String fTkY3b8(int i, String str) {
        return x81uH1X.QVd7WzeM(str, " (بناء ", i, ")");
    }

    @Override // defpackage.clnTCv2M
    public final String fUZep() {
        return BIjaL;
    }

    @Override // defpackage.clnTCv2M
    public final String fYUvDJ() {
        return Exbo7p;
    }

    @Override // defpackage.clnTCv2M
    public final String fZaKR2H() {
        return aVT8UTdKa;
    }

    @Override // defpackage.clnTCv2M
    public final String ffJdtpW() {
        return ttsFboFV4;
    }

    @Override // defpackage.clnTCv2M
    public final String fhD5c() {
        return UmR2BZ;
    }

    @Override // defpackage.clnTCv2M
    public final String fhnNz6() {
        return p08muzCW;
    }

    @Override // defpackage.clnTCv2M
    public final String fj6lJKQ() {
        return VOJbUaEdM;
    }

    @Override // defpackage.clnTCv2M
    public final String fjIlagHg() {
        return xsHoDzb;
    }

    @Override // defpackage.clnTCv2M
    public final String fl0gBm() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.IexGxNR;
    }

    @Override // defpackage.clnTCv2M
    public final String fl3mh3() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.l844Z;
    }

    @Override // defpackage.clnTCv2M
    public final String fmQ84() {
        return siPoiO5Oc;
    }

    @Override // defpackage.clnTCv2M
    public final String fwD8htm() {
        return jLEBeR;
    }

    @Override // defpackage.clnTCv2M
    public final String fxCD7W(String str) {
        return str.equals("Gelapkan") ? "تغميق" : str.equals("Terangkan") ? "تفتيح" : str;
    }

    @Override // defpackage.clnTCv2M
    public final String g190Ew0u(String str) {
        str.getClass();
        return "المتبقي نحو ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String g3Qmkc9() {
        return iC97vg;
    }

    @Override // defpackage.clnTCv2M
    public final String g3pBdl() {
        return lCm5r;
    }

    @Override // defpackage.clnTCv2M
    public final String g8qYjP() {
        return BzHJ2;
    }

    @Override // defpackage.clnTCv2M
    public final String gCTHDpC() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.dXMxY;
    }

    @Override // defpackage.clnTCv2M
    public final String gD7Ps3Wt() {
        return txjLFkfK;
    }

    @Override // defpackage.clnTCv2M
    public final String gELwJXF(int i) {
        return i > 0 ? "نسخ المحدد: ".concat(W2CfFaub(i)) : "نسخ الإطارات المحددة";
    }

    @Override // defpackage.clnTCv2M
    public final String gHgwQX4() {
        return aX95f;
    }

    @Override // defpackage.clnTCv2M
    public final String gLyF1RBgU() {
        return lOM56Qgp;
    }

    @Override // defpackage.clnTCv2M
    public final String gMsaley1b() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.K0MjLsSnP;
    }

    @Override // defpackage.clnTCv2M
    public final String gNg2ld() {
        return xfPz6xtJ;
    }

    @Override // defpackage.clnTCv2M
    public final String gUDwEioZs() {
        return dmwLG9iQp;
    }

    @Override // defpackage.clnTCv2M
    public final String gV37I(int i) {
        return this.f6rOkeW.gV37I(i);
    }

    @Override // defpackage.clnTCv2M
    public final String gVNAMGvM() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ju4Uf6de;
    }

    @Override // defpackage.clnTCv2M
    public final String gW0ZUbm() {
        return hulq3;
    }

    @Override // defpackage.clnTCv2M
    public final String gXH4ys8L() {
        return XWfOImR2;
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
                return !str.equals("Perbedaan") ? str : "فرق";
            case -594140929:
                if (str.equals("Terangkan")) {
                    return "تفتيح";
                }
                break;
            case 83349115:
                if (str.equals("Warna")) {
                    return "لون";
                }
                break;
            case 1126290842:
                if (str.equals("Kontras")) {
                    return "تباين";
                }
                break;
            case 1814013147:
                if (str.equals("Gelapkan")) {
                    return "تغميق";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String gYzyDbw() {
        return Kl9Om7Ysr;
    }

    @Override // defpackage.clnTCv2M
    public final String gbG8eZdA() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ijnPjP;
    }

    @Override // defpackage.clnTCv2M
    public final String gc1LjEOa() {
        return bFhmAs4TF;
    }

    @Override // defpackage.clnTCv2M
    public final String getAttributes() {
        return qlVoZui;
    }

    @Override // defpackage.clnTCv2M
    public final String getColor() {
        return f0yNULz;
    }

    @Override // defpackage.clnTCv2M
    public final String getFileName() {
        return Ttgigzj;
    }

    @Override // defpackage.clnTCv2M
    public final String getFormat() {
        return pFgXR;
    }

    @Override // defpackage.clnTCv2M
    public final String getOptions() {
        return Ah6rduia;
    }

    @Override // defpackage.clnTCv2M
    public final String getParent() {
        return X9AvorPge;
    }

    @Override // defpackage.clnTCv2M
    public final String getPosition() {
        return o0BzguZfK;
    }

    @Override // defpackage.clnTCv2M
    public final String getProfile() {
        return i0xLLSmeV;
    }

    @Override // defpackage.clnTCv2M
    public final String getRotation() {
        return E7l16;
    }

    @Override // defpackage.clnTCv2M
    public final String getText() {
        return igkqwSB;
    }

    @Override // defpackage.clnTCv2M
    public final String gewAgjjDL() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ntTgPntK;
    }

    @Override // defpackage.clnTCv2M
    public final String gkW2pCA(int i) {
        return lwH0w.ADIKda(i, "تم تحليل ", "% من المقطع، ويثبت التصحيح خارجه. حلّل مجددًا بعد القص.");
    }

    @Override // defpackage.clnTCv2M
    public final String gmLuOJAJ() {
        return f9ngf;
    }

    @Override // defpackage.clnTCv2M
    public final String gmbw3u(int i, String str) {
        return v9PYFr2V.ETXmI(str, " · ", v9PYFr2V.HFMOOd6dn(i, " إعداد مسبق"));
    }

    @Override // defpackage.clnTCv2M
    public final String gmwDG8() {
        return oeUUG;
    }

    @Override // defpackage.clnTCv2M
    public final String goRyDhFb() {
        this.f6rOkeW.getClass();
        return "Auto detect";
    }

    @Override // defpackage.clnTCv2M
    public final String gpEBf() {
        return hSbmOOYpS;
    }

    @Override // defpackage.clnTCv2M
    public final String gppYSf8ze() {
        return KGq6Kc274;
    }

    @Override // defpackage.clnTCv2M
    public final String gtauzr() {
        return C70TrQ;
    }

    @Override // defpackage.clnTCv2M
    public final String gtp81z() {
        return BbCaqb;
    }

    @Override // defpackage.clnTCv2M
    public final String guEr8tm() {
        return VEr7f;
    }

    @Override // defpackage.clnTCv2M
    public final String guuj97() {
        return D8X9FKl;
    }

    @Override // defpackage.clnTCv2M
    public final String gz82Bwwv() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.gewAgjjDL;
    }

    @Override // defpackage.clnTCv2M
    public final String h0DQcd() {
        return mmPzE;
    }

    @Override // defpackage.clnTCv2M
    public final String h2fRkSbJ() {
        return bAEcY;
    }

    @Override // defpackage.clnTCv2M
    public final String h3563l() {
        return tGzhJS;
    }

    @Override // defpackage.clnTCv2M
    public final String h3AhcO61(String str) {
        str.getClass();
        return this.f6rOkeW.h3AhcO61(str);
    }

    @Override // defpackage.clnTCv2M
    public final String h4X02() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.wDcZsq;
    }

    @Override // defpackage.clnTCv2M
    public final String h4jx9RsW() {
        return WOvcIp;
    }

    @Override // defpackage.clnTCv2M
    public final String h4xgEb() {
        return vMqUwkAlT;
    }

    @Override // defpackage.clnTCv2M
    public final String h5FLWTLC() {
        return eBzj9N;
    }

    @Override // defpackage.clnTCv2M
    public final String h7yR2() {
        return xzdBJO2;
    }

    @Override // defpackage.clnTCv2M
    public final String h8reh2LOS(int i) {
        return lwH0w.pCMOplmOO(i, "الطبقات المكرّرة: ");
    }

    @Override // defpackage.clnTCv2M
    public final String hAKD4YNtH() {
        return brRiCPTB;
    }

    @Override // defpackage.clnTCv2M
    public final String hATUL() {
        return UpcHuSs;
    }

    @Override // defpackage.clnTCv2M
    public final String hGdTRFb() {
        return W9lws;
    }

    @Override // defpackage.clnTCv2M
    public final String hI1BdXh() {
        return WTB4YtcMm;
    }

    @Override // defpackage.clnTCv2M
    public final String hI510bb(String str) {
        str.getClass();
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String hLp5n() {
        return XhH81k9D;
    }

    @Override // defpackage.clnTCv2M
    public final String hLzUM() {
        return GzHHoVv;
    }

    @Override // defpackage.clnTCv2M
    public final String hO8gI() {
        return l4kDbf2Yf;
    }

    @Override // defpackage.clnTCv2M
    public final String hPGHGLCb() {
        return q0e8Yff;
    }

    @Override // defpackage.clnTCv2M
    public final String hPrOE2oUF() {
        return k9rivCfb;
    }

    @Override // defpackage.clnTCv2M
    public final String hRCPsn() {
        return x1kkxOVU;
    }

    @Override // defpackage.clnTCv2M
    public final String hRkZy9y4() {
        return Bd21E;
    }

    @Override // defpackage.clnTCv2M
    public final String hSbmOOYpS() {
        return U9bDTX;
    }

    @Override // defpackage.clnTCv2M
    public final String hWrXkf() {
        return VE9pta3;
    }

    @Override // defpackage.clnTCv2M
    public final String hhnaPsco(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != -891901482) {
            if (hashCode != -835725113) {
                if (hashCode == 3535914 && str.equals("soft")) {
                    return "ناعم";
                }
            } else if (str.equals("dramatic")) {
                return "درامي";
            }
        } else if (str.equals("studio")) {
            return "استوديو";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String hjB6B() {
        return BFKse7ayi;
    }

    @Override // defpackage.clnTCv2M
    public final String hjjDEj() {
        return s58UT5AXy;
    }

    @Override // defpackage.clnTCv2M
    public final String hjm9lkSA(int i) {
        return lwH0w.ADIKda(i, "لصق الحركات (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String hlInMcT9v() {
        return OfgwsMjT;
    }

    @Override // defpackage.clnTCv2M
    public final String hmT0cRsn() {
        return tghk91g58;
    }

    @Override // defpackage.clnTCv2M
    public final String hnBtgaRn2() {
        return rr9b1UDe;
    }

    @Override // defpackage.clnTCv2M
    public final String hnbcH() {
        return d0dAe4g27;
    }

    @Override // defpackage.clnTCv2M
    public final String hpecdqBCZ() {
        return uAph957O;
    }

    @Override // defpackage.clnTCv2M
    public final String hulq3() {
        return UAf6bt;
    }

    @Override // defpackage.clnTCv2M
    public final String hwNJsX() {
        return VV7AWSP;
    }

    @Override // defpackage.clnTCv2M
    public final String hwtiy2jFx() {
        return K9OlLG;
    }

    @Override // defpackage.clnTCv2M
    public final String hxUMR() {
        return fUZep;
    }

    @Override // defpackage.clnTCv2M
    public final String hyZPcE() {
        return fl3mh3;
    }

    @Override // defpackage.clnTCv2M
    public final String hz9TjZ7k() {
        return ywkS2;
    }

    @Override // defpackage.clnTCv2M
    public final String i0XyEa() {
        return VcK4pvpo;
    }

    @Override // defpackage.clnTCv2M
    public final String i0xLLSmeV() {
        return B7MRo;
    }

    @Override // defpackage.clnTCv2M
    public final String i1xHil7q() {
        return doIlQFS7Q;
    }

    @Override // defpackage.clnTCv2M
    public final String i2X3f08Ki() {
        return ZLvIgRiFz;
    }

    @Override // defpackage.clnTCv2M
    public final String i2jku9G() {
        return mCGmCRW;
    }

    @Override // defpackage.clnTCv2M
    public final String i3vpNN() {
        return ckTbiE;
    }

    @Override // defpackage.clnTCv2M
    public final String i4eUlKhCh() {
        return oxMdjwE;
    }

    @Override // defpackage.clnTCv2M
    public final String i5gMiJex4() {
        return UvmACzv;
    }

    @Override // defpackage.clnTCv2M
    public final String i7GiwZz() {
        return K802TLKgl;
    }

    @Override // defpackage.clnTCv2M
    public final String i7IS6EX() {
        return wq7KCH8;
    }

    @Override // defpackage.clnTCv2M
    public final String i8tsV(String str) {
        str.getClass();
        return "تعديل الشكل 2D للطبقة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String iAExh() {
        return sMrqKdx7;
    }

    @Override // defpackage.clnTCv2M
    public final String iC5jDL() {
        return TDDkpbJnh;
    }

    @Override // defpackage.clnTCv2M
    public final String iC97vg() {
        return tDduBOG7;
    }

    @Override // defpackage.clnTCv2M
    public final String iDnL9k() {
        return ze6Fba;
    }

    @Override // defpackage.clnTCv2M
    public final String iJTsKYpa() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.qLct9R1Ik;
    }

    @Override // defpackage.clnTCv2M
    public final String iK92zPj() {
        return mJ0Y7QkZ;
    }

    @Override // defpackage.clnTCv2M
    public final String iKXk9O() {
        return Z2qTR3J;
    }

    @Override // defpackage.clnTCv2M
    public final String iLBp5xAXi() {
        return I0LX3UEG;
    }

    @Override // defpackage.clnTCv2M
    public final String iNOuY1r4(int i) {
        return lwH0w.ADIKda(i, "تم دمج ", " قناع طبقة في الشفافية");
    }

    @Override // defpackage.clnTCv2M
    public final String iNPZF() {
        return ZBeCWe1ka;
    }

    @Override // defpackage.clnTCv2M
    public final String iOwM6EM() {
        return jjkMY231E;
    }

    @Override // defpackage.clnTCv2M
    public final String iP1wJo4yo() {
        return U9NDJ;
    }

    @Override // defpackage.clnTCv2M
    public final String iQ4f0Yv() {
        return rwRjel;
    }

    @Override // defpackage.clnTCv2M
    public final String iRWUz() {
        return hz9TjZ7k;
    }

    @Override // defpackage.clnTCv2M
    public final String iTWZIFq(long j, long j2) {
        return j + " س " + j2 + " د";
    }

    @Override // defpackage.clnTCv2M
    public final String iU0xvO() {
        return kkmNj4q;
    }

    @Override // defpackage.clnTCv2M
    public final String iUuhCJp() {
        return iOwM6EM;
    }

    @Override // defpackage.clnTCv2M
    public final String iVUmm() {
        return Z9QB9l;
    }

    @Override // defpackage.clnTCv2M
    public final String iWnsRg() {
        return PYxtPZ;
    }

    @Override // defpackage.clnTCv2M
    public final String iXuPi() {
        return gXH4ys8L;
    }

    @Override // defpackage.clnTCv2M
    public final String iYUn58yo() {
        return NsycAc6;
    }

    @Override // defpackage.clnTCv2M
    public final String ibFvTM() {
        return TFGZk;
    }

    @Override // defpackage.clnTCv2M
    public final String igWi8J(String str) {
        str.getClass();
        return "تشكيلة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String igkqwSB(String str) {
        return x81uH1X.ETXmI(str, "حذف \"", str, "\"؟");
    }

    @Override // defpackage.clnTCv2M
    public final String ijnPjP() {
        return p2h5R;
    }

    @Override // defpackage.clnTCv2M
    public final String il98Vj() {
        return uq5grBj;
    }

    @Override // defpackage.clnTCv2M
    public final String ilR1z1Z() {
        return Q5K9j2MhL;
    }

    @Override // defpackage.clnTCv2M
    public final String ilanp() {
        return Ionr5;
    }

    @Override // defpackage.clnTCv2M
    public final String ioKTpZ() {
        return UwABhz;
    }

    @Override // defpackage.clnTCv2M
    public final String irKhjQ() {
        return BpOIqxlg;
    }

    @Override // defpackage.clnTCv2M
    public final String isJsolVa() {
        return ADIKda;
    }

    @Override // defpackage.clnTCv2M
    public final String iypDQvy() {
        return Yr17B4;
    }

    @Override // defpackage.clnTCv2M
    public final String j1K5669() {
        return Cby0QUZ;
    }

    @Override // defpackage.clnTCv2M
    public final String j1o6b() {
        return DKrJny;
    }

    @Override // defpackage.clnTCv2M
    public final String j2qnGGAf() {
        return BzgPQ;
    }

    @Override // defpackage.clnTCv2M
    public final String j5KFw(String str) {
        str.getClass();
        return "لا تقبل الطبقات المحددة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String j8bBm6Bc(String str) {
        str.getClass();
        return "نُقلت إلى ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String jEfKC() {
        return VnaAqpU;
    }

    @Override // defpackage.clnTCv2M
    public final String jFnKp() {
        return ETJKZ;
    }

    @Override // defpackage.clnTCv2M
    public final String jGzKz() {
        return IxeTUGf;
    }

    @Override // defpackage.clnTCv2M
    public final String jH8C1Y2() {
        return Gq03adhQz;
    }

    @Override // defpackage.clnTCv2M
    public final String jHOMB() {
        return QVd7WzeM;
    }

    @Override // defpackage.clnTCv2M
    public final String jI7E8j0kt() {
        return azblyrFC;
    }

    @Override // defpackage.clnTCv2M
    public final String jJYkNcD() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.v1apS;
    }

    @Override // defpackage.clnTCv2M
    public final String jLEBeR(int i) {
        return lwH0w.pCMOplmOO(i, "المتخطاة (ليست في هذه الطبقة): ");
    }

    @Override // defpackage.clnTCv2M
    public final String jPKe5h() {
        return Q6NpCu;
    }

    @Override // defpackage.clnTCv2M
    public final String jQ5FNQp() {
        this.f6rOkeW.getClass();
        return "Control Y";
    }

    @Override // defpackage.clnTCv2M
    public final String jSvze(int i) {
        return i == 1 ? "ميزة Pro واحدة في هذا المشروع" : lwH0w.pCMOplmOO(i, "ميزات Pro في هذا المشروع: ");
    }

    @Override // defpackage.clnTCv2M
    public final String jTq6z() {
        return efpUr;
    }

    @Override // defpackage.clnTCv2M
    public final String jYmur() {
        return Ud7FOmK;
    }

    @Override // defpackage.clnTCv2M
    public final String jaf6vzc1U() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ruTIIP;
    }

    @Override // defpackage.clnTCv2M
    public final String jcTOC() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.qVUD4pxU;
    }

    @Override // defpackage.clnTCv2M
    public final String jdDUde7s() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.B2Xz6HPY;
    }

    @Override // defpackage.clnTCv2M
    public final String jdqpC() {
        return DqirW;
    }

    @Override // defpackage.clnTCv2M
    public final String jenUdAn(int i, String str) {
        str.getClass();
        return str + " · نقطة " + i;
    }

    @Override // defpackage.clnTCv2M
    public final String jg6lviN6h() {
        return EcTE43QjJ;
    }

    @Override // defpackage.clnTCv2M
    public final String jiev3() {
        return iAExh;
    }

    @Override // defpackage.clnTCv2M
    public final String jjXrY() {
        return eR8kdLLD;
    }

    @Override // defpackage.clnTCv2M
    public final String jjjVRSK() {
        return hATUL;
    }

    @Override // defpackage.clnTCv2M
    public final String jjkMY231E() {
        return RJNeFuOXC;
    }

    @Override // defpackage.clnTCv2M
    public final String jpyTrJqQ() {
        return SdXBdlhcv;
    }

    @Override // defpackage.clnTCv2M
    public final String jsrRc() {
        return ETXmI;
    }

    @Override // defpackage.clnTCv2M
    public final String jtb1B() {
        return TxycDRdE;
    }

    @Override // defpackage.clnTCv2M
    public final String ju4Uf6de() {
        return Zka3SmW15;
    }

    @Override // defpackage.clnTCv2M
    public final String jum9Kn() {
        return J92e0;
    }

    @Override // defpackage.clnTCv2M
    public final String jwhq4Tl() {
        return FtMQq;
    }

    @Override // defpackage.clnTCv2M
    public final String k3arClo(int i) {
        Object obj = "بطاقة سميكة";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("اتباع الشفافية", "بطاقة سميكة", "نقش بارز");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String k71cTndNq() {
        return rDKpR1;
    }

    @Override // defpackage.clnTCv2M
    public final String k7QjIk() {
        return xcKpPL;
    }

    @Override // defpackage.clnTCv2M
    public final String k82znm5Q(int i) {
        return lwH0w.ADIKda(i, "وفّر ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String k8Nyrg(int i, int i2) {
        return lwH0w.AAWjF6fH("الخطوط المستوردة: ", i, "، المتخطاة: ", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String k8rCoeWM() {
        return PltOS;
    }

    @Override // defpackage.clnTCv2M
    public final String k9rivCfb() {
        return x1EPk;
    }

    @Override // defpackage.clnTCv2M
    public final String kAIBts8Y(String str) {
        str.getClass();
        return this.f6rOkeW.kAIBts8Y(str);
    }

    @Override // defpackage.clnTCv2M
    public final String kFC8G() {
        return DemLY;
    }

    @Override // defpackage.clnTCv2M
    public final String kKMXOGsie() {
        return x83PT3c;
    }

    @Override // defpackage.clnTCv2M
    public final String kKNQMheG(String str) {
        str.getClass();
        return "عظمة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String kKZASCM() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ocpZQJ6;
    }

    @Override // defpackage.clnTCv2M
    public final String kNDuw() {
        return hPGHGLCb;
    }

    @Override // defpackage.clnTCv2M
    public final String kNzuZTi(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return str.concat(" (mirror)");
    }

    @Override // defpackage.clnTCv2M
    public final String kPbAR() {
        return XgjyEkhlX;
    }

    @Override // defpackage.clnTCv2M
    public final String kQxWNR() {
        return aAzyXjY;
    }

    @Override // defpackage.clnTCv2M
    public final String kStmBj4F() {
        return AyRzAj;
    }

    @Override // defpackage.clnTCv2M
    public final String kUOY4ghB() {
        return Dvw0y;
    }

    @Override // defpackage.clnTCv2M
    public final String kVycTzp() {
        return yOE6tqvL;
    }

    @Override // defpackage.clnTCv2M
    public final String kWXbv0UZ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.vxLfbbz;
    }

    @Override // defpackage.clnTCv2M
    public final String kYyJL6z() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.AUtMIa;
    }

    @Override // defpackage.clnTCv2M
    public final String kZeqQfM(int i) {
        return lwH0w.ADIKda(i, "مسافة التركيز: ", " px");
    }

    @Override // defpackage.clnTCv2M
    public final String kcpmEQ() {
        return ulhttGfCu;
    }

    @Override // defpackage.clnTCv2M
    public final String kcz1d() {
        return nGnEu0xuK;
    }

    @Override // defpackage.clnTCv2M
    public final String kd5IhiHe4(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode == 1081693479) {
            if (str.equals("MATERIAL")) {
                return "لا يظهر الانسداد المحيطي إلا على الأسطح الواقعية والكرتونية.";
            }
            return null;
        }
        if (hashCode == 1970119493) {
            if (str.equals("BUDGET")) {
                return "تم تخطي الانسداد المحيطي: يستهلك هذا النموذج ذاكرة الرسوميات بالكامل.";
            }
            return null;
        }
        if (hashCode == 2013139542 && str.equals("DEVICE")) {
            return "رسوميات هذا الهاتف لا تستطيع رسم الانسداد المحيطي هنا، لذا يتم تخطيه.";
        }
        return null;
    }

    @Override // defpackage.clnTCv2M
    public final String kiikVHx() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ejyaxuyKR;
    }

    @Override // defpackage.clnTCv2M
    public final String kkmNj4q(String str) {
        str.getClass();
        return "الحافظة · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String knBULd74(int i) {
        return this.f6rOkeW.knBULd74(i);
    }

    @Override // defpackage.clnTCv2M
    public final String knEam5CU() {
        return HCDT5u;
    }

    @Override // defpackage.clnTCv2M
    public final String knc4Xfd() {
        return b8aw51l;
    }

    @Override // defpackage.clnTCv2M
    public final String kpJ6UDC() {
        return TLRZkAio;
    }

    @Override // defpackage.clnTCv2M
    public final String kppSbArm() {
        return RnXvTp;
    }

    @Override // defpackage.clnTCv2M
    public final String krCyMP() {
        return M3FHZtEgl;
    }

    @Override // defpackage.clnTCv2M
    public final String krPVmAa() {
        return jum9Kn;
    }

    @Override // defpackage.clnTCv2M
    public final String ksLEU(String str) {
        return H6OWkXZ5h.VqSO4Lt("حُفظ الفيديو في المعرض (Movies/Keyflow) بدقة ", str, ".");
    }

    @Override // defpackage.clnTCv2M
    public final String ktvBo0L() {
        return V48VRQ;
    }

    @Override // defpackage.clnTCv2M
    public final String kwUGX() {
        return eLrjA;
    }

    @Override // defpackage.clnTCv2M
    public final String kyXxlUc8() {
        return h7yR2;
    }

    @Override // defpackage.clnTCv2M
    public final String l1c2FP() {
        return yz5Liz;
    }

    @Override // defpackage.clnTCv2M
    public final String l4Hvmml8() {
        return Cib9uFq;
    }

    @Override // defpackage.clnTCv2M
    public final String l4kDbf2Yf() {
        this.f6rOkeW.getClass();
        return "Control X";
    }

    @Override // defpackage.clnTCv2M
    public final String l5YgV1() {
        return AYxwr;
    }

    @Override // defpackage.clnTCv2M
    public final String l5elqu() {
        return ofb4fG;
    }

    @Override // defpackage.clnTCv2M
    public final String l75x03Txs() {
        return I3k2M3;
    }

    @Override // defpackage.clnTCv2M
    public final String l7NM2r() {
        return CYkWFktKI;
    }

    @Override // defpackage.clnTCv2M
    public final String l844Z() {
        return QvjT5ll;
    }

    @Override // defpackage.clnTCv2M
    public final String l8D8scy7d() {
        return DM851jHaj;
    }

    @Override // defpackage.clnTCv2M
    public final String lAv1d(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 106079) {
            if (hashCode != 112918) {
                if (hashCode == 3143043 && str.equals("fill")) {
                    return "التعبئة";
                }
            } else if (str.equals("rim")) {
                return "الخلفي";
            }
        } else if (str.equals("key")) {
            return "الرئيسي";
        }
        return str;
    }

    @Override // defpackage.clnTCv2M
    public final String lCm5r() {
        return VpEmFpT;
    }

    @Override // defpackage.clnTCv2M
    public final String lE1hC3J() {
        return NSe0qPs3;
    }

    @Override // defpackage.clnTCv2M
    public final String lILWD() {
        return i4eUlKhCh;
    }

    @Override // defpackage.clnTCv2M
    public final String lOM56Qgp() {
        return YOD5Gbn6z;
    }

    @Override // defpackage.clnTCv2M
    public final String lRjxkm(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return "Load ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String lRtpNGHU() {
        return Kh5JpCl;
    }

    @Override // defpackage.clnTCv2M
    public final String lTJhBV9() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.gHgwQX4;
    }

    @Override // defpackage.clnTCv2M
    public final String lV2pJ5() {
        return Cv9s9ayQ;
    }

    @Override // defpackage.clnTCv2M
    public final String lfEweIeJ() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.AAWjF6fH;
    }

    @Override // defpackage.clnTCv2M
    public final String lkzyql3() {
        return JHrN3W;
    }

    @Override // defpackage.clnTCv2M
    public final String lmNVMIH() {
        return i2jku9G;
    }

    @Override // defpackage.clnTCv2M
    public final String lpcPh4q() {
        return Txec8rBhB;
    }

    @Override // defpackage.clnTCv2M
    public final String lrvR59urb() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.oPX98s;
    }

    @Override // defpackage.clnTCv2M
    public final String lsyYQ() {
        return iRWUz;
    }

    @Override // defpackage.clnTCv2M
    public final String lwpHdgN8() {
        return NypfFTf;
    }

    @Override // defpackage.clnTCv2M
    public final String lzpv3() {
        return iWnsRg;
    }

    @Override // defpackage.clnTCv2M
    public final String m1spDNHM() {
        return M4CMoUT;
    }

    @Override // defpackage.clnTCv2M
    public final String m3vXUA3D() {
        return cjTGaAf;
    }

    @Override // defpackage.clnTCv2M
    public final String m4bYvCvjS() {
        return lwpHdgN8;
    }

    @Override // defpackage.clnTCv2M
    public final String m6jMRFPv6() {
        return gmLuOJAJ;
    }

    @Override // defpackage.clnTCv2M
    public final String m7Td3MS0(String str) {
        this.f6rOkeW.getClass();
        return "Saved to ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String m90aEw() {
        return aAWX8Fpzo;
    }

    @Override // defpackage.clnTCv2M
    public final String mCGmCRW() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.Mh0UDQJ;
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
                return !str.equals("direction.x") ? str : "الاتجاه X";
            case -1631835702:
                if (str.equals("direction.y")) {
                    return "الاتجاه Y";
                }
                break;
            case -1631835701:
                if (str.equals("direction.Ads_z")) {
                    return "الاتجاه Z";
                }
                break;
            case -1629152100:
                if (str.equals("doubleSided")) {
                    return "إظهار الوجوه الخلفية";
                }
                break;
            case -1444508724:
                if (str.equals("toonShininess")) {
                    return "حدّة اللمعان";
                }
                break;
            case -1081254286:
                if (str.equals("matcap")) {
                    return "نمط Matcap";
                }
                break;
            case -1058128892:
                if (str.equals("glowAsColor")) {
                    return "استخدام نسيج التوهج كلون";
                }
                break;
            case -903579675:
                if (str.equals("shader")) {
                    return puctOas;
                }
            case -593854431:
                if (str.equals("alphaMode")) {
                    return "الشفافية";
                }
                break;
            case -386050204:
                if (str.equals("toonBands")) {
                    return "حزم الألوان";
                }
                break;
            case -348196865:
                if (str.equals("roughnessFactor")) {
                    return "خشونة";
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    return "الدوران";
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    return "تفاصيل السطح (خريطة عادية)";
                }
                break;
            case 256281323:
                if (str.equals("alphaCutoff")) {
                    return "حد القص";
                }
                break;
            case 400597944:
                if (str.equals("emissiveStrength")) {
                    return "قوة التوهج";
                }
                break;
            case 499324979:
                if (str.equals("intensity")) {
                    return "السطوع";
                }
                break;
            case 833029885:
                if (str.equals("toonSpecular")) {
                    return "قوة اللمعان";
                }
                break;
            case 1434376270:
                if (str.equals("metallicFactor")) {
                    return "معدني";
                }
                break;
            case 1791316033:
                if (str.equals("strength")) {
                    return "ظلال الطيّات (انسداد)";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String mEMVIKn1G() {
        return C2nVV;
    }

    @Override // defpackage.clnTCv2M
    public final String mGCpGuKJ() {
        return KZnCc;
    }

    @Override // defpackage.clnTCv2M
    public final String mGvT2NJD() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.NiCGPA;
    }

    @Override // defpackage.clnTCv2M
    public final String mIcXH(int i, int i2) {
        return lwH0w.AAWjF6fH("الدخل ", i, " · الخرج ", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String mJ0Y7QkZ() {
        return ioKTpZ;
    }

    @Override // defpackage.clnTCv2M
    public final String mKkdeh1n() {
        return ntTgPntK;
    }

    @Override // defpackage.clnTCv2M
    public final String mN1wj() {
        return EdgpIq;
    }

    @Override // defpackage.clnTCv2M
    public final String mN2S8r5E8(String str) {
        return H6OWkXZ5h.VqSO4Lt("تم حفظ “", str, "” في الإعدادات المسبقة");
    }

    @Override // defpackage.clnTCv2M
    public final String mPw7q() {
        return qVUD4pxU;
    }

    @Override // defpackage.clnTCv2M
    public final String mQ8Xg() {
        return bcFS3sd;
    }

    @Override // defpackage.clnTCv2M
    public final String mQcgmB(int i) {
        return (String) oq9Xze3p.w1oFEcp8("مسطح", "مستدير").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String mR9lCDKMT() {
        return y3LUwV2;
    }

    @Override // defpackage.clnTCv2M
    public final String mTwSo6MX3() {
        this.f6rOkeW.getClass();
        return "Add handle";
    }

    @Override // defpackage.clnTCv2M
    public final String mVs6Crgoy() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.DLvq4;
    }

    @Override // defpackage.clnTCv2M
    public final String mWjgYuf() {
        return QXwVLq;
    }

    @Override // defpackage.clnTCv2M
    public final String mYDcoeFTo() {
        return TgaWQ;
    }

    @Override // defpackage.clnTCv2M
    public final String mYdOu1Q() {
        return rhcemTaC;
    }

    @Override // defpackage.clnTCv2M
    public final String mabtIzrE() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.WYmajH;
    }

    @Override // defpackage.clnTCv2M
    public final String mbgbZey() {
        return nldcZ;
    }

    @Override // defpackage.clnTCv2M
    public final String mdb6d(String str) {
        return x81uH1X.ETXmI(str, "لا تأثيرات تطابق «", str, "»");
    }

    @Override // defpackage.clnTCv2M
    public final String mepfe() {
        return Qk1PpbYtY;
    }

    @Override // defpackage.clnTCv2M
    public final String mfpnsH1J() {
        return y3HHov;
    }

    @Override // defpackage.clnTCv2M
    public final String miCrDdKTD() {
        return I5TTIx;
    }

    @Override // defpackage.clnTCv2M
    public final String mkerS(long j) {
        return "طُلبت " + j + " نسخة — تُرسم أول 1024 فقط";
    }

    @Override // defpackage.clnTCv2M
    public final String mmKyTe(String str, String str2) {
        str2.getClass();
        return this.f6rOkeW.mmKyTe(str, str2);
    }

    @Override // defpackage.clnTCv2M
    public final String mmPzE() {
        return KZQH4xdDe;
    }

    @Override // defpackage.clnTCv2M
    public final String mnhdeYF() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.IpnRs;
    }

    @Override // defpackage.clnTCv2M
    public final String ms5NDgNc() {
        return ZGHxGw;
    }

    @Override // defpackage.clnTCv2M
    public final String mswfT2() {
        return BeCsUfuE;
    }

    @Override // defpackage.clnTCv2M
    public final String mtpd5pOCx(int i) {
        return lwH0w.ADIKda(i, "تم تجاهل ", " قناع متجه");
    }

    @Override // defpackage.clnTCv2M
    public final String mu5TVBP6() {
        return bBYynVQU0;
    }

    @Override // defpackage.clnTCv2M
    public final String mvyHz1wj() {
        return LyH4UOJdZ;
    }

    @Override // defpackage.clnTCv2M
    public final String mwSZkRt() {
        return wiWiPZB;
    }

    @Override // defpackage.clnTCv2M
    public final String myPf3U3b() {
        return Ia2SOCR;
    }

    @Override // defpackage.clnTCv2M
    public final String n5IxHaO(int i, String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode == 894099834) {
            if (str.equals("LIMITED")) {
                return lwH0w.ADIKda(i, "تم تقليل تفاصيل النقش على هذا الجهاز (", " px).");
            }
            return null;
        }
        if (hashCode == 1054633244) {
            if (str.equals("LOADING")) {
                return "جارٍ إنشاء النقش…";
            }
            return null;
        }
        if (hashCode == 2066319421 && str.equals("FAILED")) {
            return "تعذّر إنشاء النقش من هذه الصورة.";
        }
        return null;
    }

    @Override // defpackage.clnTCv2M
    public final String n9O0k() {
        return E042B2bOx;
    }

    @Override // defpackage.clnTCv2M
    public final String nATouEU() {
        return D07Uk;
    }

    @Override // defpackage.clnTCv2M
    public final String nAaSEL() {
        return zicgL77;
    }

    @Override // defpackage.clnTCv2M
    public final String nCCX3NG() {
        return HyZdy;
    }

    @Override // defpackage.clnTCv2M
    public final String nCU1gMJD() {
        return xyWye;
    }

    @Override // defpackage.clnTCv2M
    public final String nCVPlxav(int i) {
        return lwH0w.ADIKda(i, "تم تخطي ", " طبقة: لا يدخل المشهد إلا كائنات 3D والإضاءات والكائنات الفارغة");
    }

    @Override // defpackage.clnTCv2M
    public final String nDfyRj() {
        return twUyv;
    }

    @Override // defpackage.clnTCv2M
    public final String nEZWLFa() {
        return qRyk3wvH;
    }

    @Override // defpackage.clnTCv2M
    public final String nGnEu0xuK() {
        return Kw4VCW3;
    }

    @Override // defpackage.clnTCv2M
    public final String nK3JlSVix() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.Wr9bod;
    }

    @Override // defpackage.clnTCv2M
    public final String nKsccYtj() {
        return WEXH8;
    }

    @Override // defpackage.clnTCv2M
    public final String nP45DG(int i, int i2) {
        return this.f6rOkeW.nP45DG(i, i2);
    }

    @Override // defpackage.clnTCv2M
    public final String nRQYckxJL() {
        return TtszB3WS;
    }

    @Override // defpackage.clnTCv2M
    public final String nV4sM42() {
        return H1QG77gck;
    }

    @Override // defpackage.clnTCv2M
    public final String nW0wwj() {
        return de7EoyJjq;
    }

    @Override // defpackage.clnTCv2M
    public final String nZGTs(String str) {
        str.getClass();
        return "تبدأ الطبقة المقطع عند ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String nccOKIk2y() {
        return V0lNCJI;
    }

    @Override // defpackage.clnTCv2M
    public final String ndwugv5d() {
        return K1ZYs;
    }

    @Override // defpackage.clnTCv2M
    public final String ni3GddxR9() {
        return fxCD7W;
    }

    @Override // defpackage.clnTCv2M
    public final String njk9p() {
        return SeEEn4uU;
    }

    @Override // defpackage.clnTCv2M
    public final String njoYjAN() {
        return TBLtd;
    }

    @Override // defpackage.clnTCv2M
    public final String nk5V1() {
        this.f6rOkeW.getClass();
        return "At most 8 inputs.";
    }

    @Override // defpackage.clnTCv2M
    public final String nldcZ() {
        return CEZkj;
    }

    @Override // defpackage.clnTCv2M
    public final String nlqKlak(int i) {
        return (String) oq9Xze3p.w1oFEcp8("النموذج", "الهيكل", "الحركة").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String nntB6(int i, String str) {
        str.getClass();
        return str + " (" + i + "x)";
    }

    @Override // defpackage.clnTCv2M
    public final String noDzM1cI9() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.eoApm;
    }

    @Override // defpackage.clnTCv2M
    public final String noNTEegGY() {
        return VIhQS3;
    }

    @Override // defpackage.clnTCv2M
    public final String nt2EN36() {
        return M2b6zB;
    }

    @Override // defpackage.clnTCv2M
    public final String nt2w5kYj() {
        return zGimHmR;
    }

    @Override // defpackage.clnTCv2M
    public final String ntIBe() {
        return XwahAdC0s;
    }

    @Override // defpackage.clnTCv2M
    public final String ntTgPntK(long j) {
        return v9PYFr2V.pCMOplmOO(j, " د");
    }

    @Override // defpackage.clnTCv2M
    public final String nwFVZElZ() {
        return AsuoQS5;
    }

    @Override // defpackage.clnTCv2M
    public final String nwJRr(int i) {
        return lwH0w.ADIKda(i, "تم تخطي ", " طبقة: إنها موجودة بالفعل في مشهد");
    }

    @Override // defpackage.clnTCv2M
    public final String nxVUxUxp() {
        return BAutgQ1;
    }

    @Override // defpackage.clnTCv2M
    public final String nxY6Wnl(String str, String str2) {
        str.getClass();
        str2.getClass();
        return this.f6rOkeW.nxY6Wnl(str, str2);
    }

    @Override // defpackage.clnTCv2M
    public final String nyNtEV7i() {
        return f83ILs3;
    }

    @Override // defpackage.clnTCv2M
    public final String o0BzguZfK() {
        return adWAG;
    }

    @Override // defpackage.clnTCv2M
    public final String o0VMb(int i) {
        return i == 1 ? "إطار مرسوم واحد" : lwH0w.pCMOplmOO(i, "إطارات مرسومة: ");
    }

    @Override // defpackage.clnTCv2M
    public final String o0ZUlGl() {
        return xiLTFQbO;
    }

    @Override // defpackage.clnTCv2M
    public final String o0a2l92M() {
        return z2zRmbNAd;
    }

    @Override // defpackage.clnTCv2M
    public final String o1yBEpSuD() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.LjzdkTaiR;
    }

    @Override // defpackage.clnTCv2M
    public final String o46sS24v() {
        return j1o6b;
    }

    @Override // defpackage.clnTCv2M
    public final String o9nGDs4() {
        return ZzGvp9z;
    }

    @Override // defpackage.clnTCv2M
    public final String oBEEshgjQ() {
        return IpnRs;
    }

    @Override // defpackage.clnTCv2M
    public final String oBrRiE0vj(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return "Mirror shapes · ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String oGuQ1vz() {
        return UQmw74;
    }

    @Override // defpackage.clnTCv2M
    public final String oJkJtN() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.zh5wx;
    }

    @Override // defpackage.clnTCv2M
    public final String oLK0r(String str, String str2) {
        StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str, str2, "أدخل قيمة من ", str, " إلى ");
        VqSO4Lt2.append(str2);
        return VqSO4Lt2.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String oMuHQPV4C() {
        return YaynioL8;
    }

    @Override // defpackage.clnTCv2M
    public final String oNHrSKc() {
        return aXfJve;
    }

    @Override // defpackage.clnTCv2M
    public final String oPX98s() {
        return HIkfds;
    }

    @Override // defpackage.clnTCv2M
    public final String oQpyb() {
        return JN3AEsbZ;
    }

    @Override // defpackage.clnTCv2M
    public final String oTNiDHzwU() {
        return Oibdn4l;
    }

    @Override // defpackage.clnTCv2M
    public final String oX71EPP1j() {
        return Loe3uKY8R;
    }

    @Override // defpackage.clnTCv2M
    public final String oZtkEm1() {
        this.f6rOkeW.getClass();
        return "Drag a handle in the viewport. Move shifts the whole body, IK pulls a hand or foot (drag its small diamond to aim the bend), Rotate turns its bones as you circle the ring, Look at aims the head, and Joystick drives two controls. A handle's key diamond keys all Ads_of its values.";
    }

    @Override // defpackage.clnTCv2M
    public final String ocpZQJ6() {
        return WSW6ryj;
    }

    @Override // defpackage.clnTCv2M
    public final String oeUUG(int i) {
        Object obj = "المدى";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("المدى", "ربط جزء", "فرشاة");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String of1LO(String str) {
        return H6OWkXZ5h.VqSO4Lt("لا يحتوي ", str, " على شيء تقبله هذه الطبقات");
    }

    @Override // defpackage.clnTCv2M
    public final String ofBXz() {
        this.f6rOkeW.getClass();
        return "Active";
    }

    @Override // defpackage.clnTCv2M
    public final String ofb4fG() {
        return fTW8PVxf;
    }

    @Override // defpackage.clnTCv2M
    public final String ogOb1yHLE() {
        return DVehOvVpO;
    }

    @Override // defpackage.clnTCv2M
    public final String oi1me3gJ() {
        return bvnWFGXfW;
    }

    @Override // defpackage.clnTCv2M
    public final String oipjGSO() {
        return xud3bMvuI;
    }

    @Override // defpackage.clnTCv2M
    public final String ojng3() {
        return fEP3A;
    }

    @Override // defpackage.clnTCv2M
    public final String ol2rVLL() {
        return rryIyb;
    }

    @Override // defpackage.clnTCv2M
    public final String omWECnm3() {
        return rj2oTU;
    }

    @Override // defpackage.clnTCv2M
    public final String oo0TDXyig() {
        return G1r4vC;
    }

    @Override // defpackage.clnTCv2M
    public final String op5Ry(int i, String str) {
        if (i == 0) {
            return "لا وسائط في هذا المشروع · ".concat(str);
        }
        return (i == 1 ? "ملف وسائط" : "ملفات وسائط") + ": " + i + " · " + str;
    }

    @Override // defpackage.clnTCv2M
    public final String oqUbWdr() {
        return bkmzgIGm9;
    }

    @Override // defpackage.clnTCv2M
    public final String oqY9M() {
        this.f6rOkeW.getClass();
        return "Physics makes hair, skirts, tails and ribbons sway by themselves after the body moves.";
    }

    @Override // defpackage.clnTCv2M
    public final String oqaPz0() {
        return DljGSvp;
    }

    @Override // defpackage.clnTCv2M
    public final String orf8C(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder("يأتي وهج العدسة من أضواء ");
        sb.append(str);
        x81uH1X.O6GpiiET(sb, " و", str2, " الظاهرة على الشاشة (وضوء ", str3);
        sb.append(" فقط عندما يسطع نحو الكاميرا). الأجسام أمام الضوء تُخفت وهجه.");
        return sb.toString();
    }

    @Override // defpackage.clnTCv2M
    public final String osynhCxY() {
        return tY7m5zs;
    }

    @Override // defpackage.clnTCv2M
    public final String oths3() {
        return v6O74;
    }

    @Override // defpackage.clnTCv2M
    public final String ovxST() {
        return pmP4T3;
    }

    @Override // defpackage.clnTCv2M
    public final String owLafKR() {
        return mu5TVBP6;
    }

    @Override // defpackage.clnTCv2M
    public final String ox4HGt() {
        return n5IxHaO;
    }

    @Override // defpackage.clnTCv2M
    public final String oxMdjwE() {
        return Lf26X;
    }

    @Override // defpackage.clnTCv2M
    public final String ozb27H(long j) {
        return v9PYFr2V.pCMOplmOO(j, " ث");
    }

    @Override // defpackage.clnTCv2M
    public final String p08muzCW() {
        return oLK0r;
    }

    @Override // defpackage.clnTCv2M
    public final String p0AC7() {
        return VEUll6t1;
    }

    @Override // defpackage.clnTCv2M
    public final String p0xGmRFX9() {
        return wPRFmy;
    }

    @Override // defpackage.clnTCv2M
    public final String p18l1() {
        return I52ap;
    }

    @Override // defpackage.clnTCv2M
    public final String p2h5R() {
        return krCyMP;
    }

    @Override // defpackage.clnTCv2M
    public final String p3arBSU() {
        return dXMxY;
    }

    @Override // defpackage.clnTCv2M
    public final String p4n5oRHB() {
        return nt2w5kYj;
    }

    @Override // defpackage.clnTCv2M
    public final String p6neFw() {
        return xaGF33ZL;
    }

    @Override // defpackage.clnTCv2M
    public final String p8uHFfBP() {
        return NAGe8g;
    }

    @Override // defpackage.clnTCv2M
    public final String pCMOplmOO() {
        return mepfe;
    }

    @Override // defpackage.clnTCv2M
    public final String pCkjqw3() {
        return PQh0UtMVR;
    }

    @Override // defpackage.clnTCv2M
    public final String pEOZpdvmo(int i) {
        return lwH0w.pCMOplmOO(i, "الطبقات المنسوخة: ");
    }

    @Override // defpackage.clnTCv2M
    public final String pFgXR() {
        return BLW58Hib;
    }

    @Override // defpackage.clnTCv2M
    public final String pI8n5G() {
        return mN2S8r5E8;
    }

    @Override // defpackage.clnTCv2M
    public final String pJTAbfkQ2() {
        return XA3eRX;
    }

    @Override // defpackage.clnTCv2M
    public final String pKfbhz1() {
        return ZsjSaqg;
    }

    @Override // defpackage.clnTCv2M
    public final String pL8Qp2() {
        return IlzY9q;
    }

    @Override // defpackage.clnTCv2M
    public final String pMlMbRv() {
        return U1vIYi;
    }

    @Override // defpackage.clnTCv2M
    public final String pOZQrrMu5() {
        return uheUhko;
    }

    @Override // defpackage.clnTCv2M
    public final String pP1IgYXOS() {
        return jjXrY;
    }

    @Override // defpackage.clnTCv2M
    public final String pP9hI8() {
        return bgTuWPUhH;
    }

    @Override // defpackage.clnTCv2M
    public final String pZzuZy5() {
        return O8bTd5m;
    }

    @Override // defpackage.clnTCv2M
    public final String pkDLI9() {
        return njk9p;
    }

    @Override // defpackage.clnTCv2M
    public final String pmP4T3() {
        return rYUmK0mzt;
    }

    @Override // defpackage.clnTCv2M
    public final String poCzwR() {
        return xTirdsCZF;
    }

    @Override // defpackage.clnTCv2M
    public final String pou64uGr() {
        return kpJ6UDC;
    }

    @Override // defpackage.clnTCv2M
    public final String pr4YnSygx() {
        return YaRCkX;
    }

    @Override // defpackage.clnTCv2M
    public final String puctOas() {
        return aiTr9M;
    }

    @Override // defpackage.clnTCv2M
    public final String pw8t1d() {
        return HJSUd;
    }

    @Override // defpackage.clnTCv2M
    public final String px7MTZ() {
        return DLvq4;
    }

    @Override // defpackage.clnTCv2M
    public final String pyd8GKq(int i) {
        return lwH0w.ADIKda(i, "جارٍ استيراد الملفات: ", "…");
    }

    @Override // defpackage.clnTCv2M
    public final String q0e8Yff() {
        return PPBph5;
    }

    @Override // defpackage.clnTCv2M
    public final String q1Kn5() {
        return g3Qmkc9;
    }

    @Override // defpackage.clnTCv2M
    public final String q1hLB4() {
        return utkEm;
    }

    @Override // defpackage.clnTCv2M
    public final String q51aB() {
        return jI7E8j0kt;
    }

    @Override // defpackage.clnTCv2M
    public final String q5U0l() {
        return YYlOdBqV;
    }

    @Override // defpackage.clnTCv2M
    public final String q6ROfh23L() {
        return UPqvNMx;
    }

    @Override // defpackage.clnTCv2M
    public final String q6aZsXqMf() {
        return bb8rji;
    }

    @Override // defpackage.clnTCv2M
    public final String q6xC4q() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.c8iwpOHW;
    }

    @Override // defpackage.clnTCv2M
    public final String q8scdUrM() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.CfEtv;
    }

    @Override // defpackage.clnTCv2M
    public final String qAatFpH() {
        return b7DySOi1y;
    }

    @Override // defpackage.clnTCv2M
    public final String qGXFYSSO() {
        return KYBRJK;
    }

    @Override // defpackage.clnTCv2M
    public final String qHdqMrr() {
        return ISKYepzJ;
    }

    @Override // defpackage.clnTCv2M
    public final String qJTKy() {
        return Br5F9bqv;
    }

    @Override // defpackage.clnTCv2M
    public final String qKXwb9(int i) {
        return lwH0w.ADIKda(i, "إضافة إلى المكتبة (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String qLCGT() {
        return ni3GddxR9;
    }

    @Override // defpackage.clnTCv2M
    public final String qLct9R1Ik(int i) {
        return lwH0w.ADIKda(i, "استبدال ", " إطارًا رئيسيًا على هذا المعامل؟");
    }

    @Override // defpackage.clnTCv2M
    public final String qO6lvfHF() {
        return I0qEEqxL;
    }

    @Override // defpackage.clnTCv2M
    public final String qOF2OzAL() {
        return nCVPlxav;
    }

    @Override // defpackage.clnTCv2M
    public final String qRyk3wvH() {
        return FOGymu;
    }

    @Override // defpackage.clnTCv2M
    public final String qVUD4pxU() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.e2Vg6c;
    }

    @Override // defpackage.clnTCv2M
    public final String qXVWGl(int i) {
        return lwH0w.ADIKda(i, "لصق التأثيرات (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String qXx8A() {
        return A4AtsLm;
    }

    @Override // defpackage.clnTCv2M
    public final String qYNPmCh() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ETXmI;
    }

    @Override // defpackage.clnTCv2M
    public final String qZ1aY7w4A() {
        return myPf3U3b;
    }

    @Override // defpackage.clnTCv2M
    public final String qb1PpZK(int i) {
        return lwH0w.ADIKda(i, "يستغرق وقتًا أطول على هذا الهاتف، ويبقى الملف بمعدل ", " FPS.");
    }

    @Override // defpackage.clnTCv2M
    public final String qbqfZ(String str) {
        str.getClass();
        return "تم الإخراج من ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String qeHVffBS() {
        return hnbcH;
    }

    @Override // defpackage.clnTCv2M
    public final String qiFQK2() {
        return kStmBj4F;
    }

    @Override // defpackage.clnTCv2M
    public final String qlVoZui() {
        return CzTLs;
    }

    @Override // defpackage.clnTCv2M
    public final String qn7s9G() {
        return QdcaHa69;
    }

    @Override // defpackage.clnTCv2M
    public final String qoO48dx() {
        return Baz7OvVG;
    }

    @Override // defpackage.clnTCv2M
    public final String qpa2lv() {
        return sqfTN7h;
    }

    @Override // defpackage.clnTCv2M
    public final String qrAH7Zx5() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.kNzuZTi;
    }

    @Override // defpackage.clnTCv2M
    public final String qrcXwAQp() {
        return RB9Whqf;
    }

    @Override // defpackage.clnTCv2M
    public final String qwrx4Pg() {
        return qO6lvfHF;
    }

    @Override // defpackage.clnTCv2M
    public final String qwtWiNX() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.fUZep;
    }

    @Override // defpackage.clnTCv2M
    public final String qzAK4() {
        return vMWSEP5G;
    }

    @Override // defpackage.clnTCv2M
    public final String r7hRH7() {
        return iC5jDL;
    }

    @Override // defpackage.clnTCv2M
    public final String r8HydocZN() {
        return JYycKj;
    }

    @Override // defpackage.clnTCv2M
    public final String r8XD9sx() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.rUsYl;
    }

    @Override // defpackage.clnTCv2M
    public final String r9phQ() {
        return rwjeq;
    }

    @Override // defpackage.clnTCv2M
    public final String rAxpC() {
        return rGxYDgGQl;
    }

    @Override // defpackage.clnTCv2M
    public final String rCIjswu() {
        return UZU7M0Kz;
    }

    @Override // defpackage.clnTCv2M
    public final String rDKpR1() {
        return cVbEQKrjg;
    }

    @Override // defpackage.clnTCv2M
    public final String rFqu1() {
        return FmY8vzddI;
    }

    @Override // defpackage.clnTCv2M
    public final String rGm6W() {
        return uJiQw;
    }

    @Override // defpackage.clnTCv2M
    public final String rGxYDgGQl() {
        return oqUbWdr;
    }

    @Override // defpackage.clnTCv2M
    public final String rHZZw() {
        return W4v6GKmLV;
    }

    @Override // defpackage.clnTCv2M
    public final String rI6N8J7d() {
        return MJwbab;
    }

    @Override // defpackage.clnTCv2M
    public final String rJYng6Cri() {
        return b043z;
    }

    @Override // defpackage.clnTCv2M
    public final String rKI0i() {
        return i0XyEa;
    }

    @Override // defpackage.clnTCv2M
    public final String rNdqki() {
        return HFMOOd6dn;
    }

    @Override // defpackage.clnTCv2M
    public final String rRSBiCem() {
        return pEOZpdvmo;
    }

    @Override // defpackage.clnTCv2M
    public final String rU35RGD() {
        return JYMJURE;
    }

    @Override // defpackage.clnTCv2M
    public final String rUC2C() {
        return LhNpRwR;
    }

    @Override // defpackage.clnTCv2M
    public final String rUsYl() {
        return rUC2C;
    }

    @Override // defpackage.clnTCv2M
    public final String rV82kHB3(int i) {
        return v9PYFr2V.HFMOOd6dn(i, " أضلاع");
    }

    @Override // defpackage.clnTCv2M
    public final String rYUmK0mzt() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.DeqBrqJkz;
    }

    @Override // defpackage.clnTCv2M
    public final String rblF2lPu() {
        return uvZhFkX;
    }

    @Override // defpackage.clnTCv2M
    public final String rg4iXDir() {
        return gW0ZUbm;
    }

    @Override // defpackage.clnTCv2M
    public final String rh5wJ() {
        return zp1rN197;
    }

    @Override // defpackage.clnTCv2M
    public final String rhEsU5() {
        return CaRhJh1;
    }

    @Override // defpackage.clnTCv2M
    public final String rhcemTaC(int i) {
        return lwH0w.ADIKda(i, "يصل 3 أضواء كحد أقصى إلى كائن واحد؛ الأضواء المتجاهلة (الأدنى في المخطط الزمني): ", ".");
    }

    @Override // defpackage.clnTCv2M
    public final String rinpGNjq6() {
        return wReBNmU;
    }

    @Override // defpackage.clnTCv2M
    public final String rj2oTU() {
        return SvUUO;
    }

    @Override // defpackage.clnTCv2M
    public final String roKxPZAdt() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.ezDzCv6;
    }

    @Override // defpackage.clnTCv2M
    public final String rosCz1zv() {
        return TI6MlN7X;
    }

    @Override // defpackage.clnTCv2M
    public final String rpGjxz(String str) {
        str.getClass();
        return "تم تخطي ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String rr9b1UDe() {
        return P4R6v;
    }

    @Override // defpackage.clnTCv2M
    public final String rrRV4NAsy() {
        return wIIV3aQIC;
    }

    @Override // defpackage.clnTCv2M
    public final String rryIyb(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case 2142494:
                return !str.equals("EXIT") ? "" : "يصغر عند مؤشر التشغيل";
            case 2551874:
                return !str.equals("SPIN") ? "" : "دورة كاملة كل 3 ث";
            case 66129592:
                return !str.equals("ENTER") ? "" : "يكبر عند مؤشر التشغيل";
            case 66988604:
                return !str.equals("FLOAT") ? "" : "صعود وهبوط كل 2 ث";
            case 75466794:
                return !str.equals("ORBIT") ? "" : "دوران بقطر 300 px كل 4 ث";
            default:
                return "";
        }
    }

    @Override // defpackage.clnTCv2M
    public final String rtKoZu() {
        return nDfyRj;
    }

    @Override // defpackage.clnTCv2M
    public final String rtcZU() {
        return Eubmlj9pJ;
    }

    @Override // defpackage.clnTCv2M
    public final String ruTIIP(int i, String str) {
        return "تم الحل · الخطأ " + str + " px · النقاط: " + i;
    }

    @Override // defpackage.clnTCv2M
    public final String ruh9Zkc(int i) {
        return lwH0w.ADIKda(i, "تم تخطي ", " (طبقات ضبط أو تعبئة أو فارغة)");
    }

    @Override // defpackage.clnTCv2M
    public final String rwRjel() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.yH1Tibe;
    }

    @Override // defpackage.clnTCv2M
    public final String rwjeq() {
        return i7IS6EX;
    }

    @Override // defpackage.clnTCv2M
    public final String rz12Ox7() {
        return GBntYJi;
    }

    @Override // defpackage.clnTCv2M
    public final String s2NQie5m() {
        return vhatE;
    }

    @Override // defpackage.clnTCv2M
    public final String s4LMbtvy() {
        return p0xGmRFX9;
    }

    @Override // defpackage.clnTCv2M
    public final String s58UT5AXy() {
        return FDUUqOx;
    }

    @Override // defpackage.clnTCv2M
    public final String s9nJrm() {
        this.f6rOkeW.getClass();
        return "Reset";
    }

    @Override // defpackage.clnTCv2M
    public final String sJIO5CX() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.R3HqM;
    }

    @Override // defpackage.clnTCv2M
    public final String sK86o() {
        return VRAtBMqJ;
    }

    @Override // defpackage.clnTCv2M
    public final String sKmvvSY() {
        return Zy8sLeM;
    }

    @Override // defpackage.clnTCv2M
    public final String sLftYO() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.H0meak;
    }

    @Override // defpackage.clnTCv2M
    public final String sMTcF(String str) {
        str.getClass();
        if (str.length() == 0) {
            return "الدوران";
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return "دوران ".concat(upperCase);
    }

    @Override // defpackage.clnTCv2M
    public final String sMrqKdx7() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.O6GpiiET;
    }

    @Override // defpackage.clnTCv2M
    public final String sPjDAQ6Iq() {
        return m3vXUA3D;
    }

    @Override // defpackage.clnTCv2M
    public final String sUIDbO(int i) {
        return (String) oq9Xze3p.w1oFEcp8("يسار", "وسط", "يمين").get(i);
    }

    @Override // defpackage.clnTCv2M
    public final String sW7JLmSrv() {
        return oMuHQPV4C;
    }

    @Override // defpackage.clnTCv2M
    public final String sWTgFpF() {
        return WoybGk9p;
    }

    @Override // defpackage.clnTCv2M
    public final String sZDAp0p() {
        return WfEYtijf;
    }

    @Override // defpackage.clnTCv2M
    public final String sclU4jWW() {
        return lrvR59urb;
    }

    @Override // defpackage.clnTCv2M
    public final String siPoiO5Oc() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.h3AhcO61;
    }

    @Override // defpackage.clnTCv2M
    public final String siofMb7() {
        return BpCXa3;
    }

    @Override // defpackage.clnTCv2M
    public final String skHLVV3N() {
        return i1xHil7q;
    }

    @Override // defpackage.clnTCv2M
    public final String skrR3dy5() {
        return UVOsn2il;
    }

    @Override // defpackage.clnTCv2M
    public final String soZGydHlB() {
        return rhEsU5;
    }

    @Override // defpackage.clnTCv2M
    public final String sqfTN7h() {
        return ChjB7ipXE;
    }

    @Override // defpackage.clnTCv2M
    public final String t1JJUv4nR() {
        return yRmmncVe;
    }

    @Override // defpackage.clnTCv2M
    public final String t7h0Lw72g() {
        this.f6rOkeW.getClass();
        return "Edit";
    }

    @Override // defpackage.clnTCv2M
    public final String tDduBOG7() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.wZgCypW;
    }

    @Override // defpackage.clnTCv2M
    public final String tDwmhV29() {
        return gXJUsmP;
    }

    @Override // defpackage.clnTCv2M
    public final String tEOHHpp() {
        return QtK94;
    }

    @Override // defpackage.clnTCv2M
    public final String tGbU5au() {
        return z8Yj7;
    }

    @Override // defpackage.clnTCv2M
    public final String tGzhJS() {
        return iNPZF;
    }

    @Override // defpackage.clnTCv2M
    public final String tMzyGcGc() {
        return FUVvZxWGi;
    }

    @Override // defpackage.clnTCv2M
    public final String tPiw8() {
        return ojng3;
    }

    @Override // defpackage.clnTCv2M
    public final String tTXWGp4() {
        return of1LO;
    }

    @Override // defpackage.clnTCv2M
    public final String tThc63z() {
        return DZiAEa8a;
    }

    @Override // defpackage.clnTCv2M
    public final String tWCCspag() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.YjE2wtb2;
    }

    @Override // defpackage.clnTCv2M
    public final String tY7m5zs() {
        return MIsga1;
    }

    @Override // defpackage.clnTCv2M
    public final String tYwiBV(String str) {
        this.f6rOkeW.getClass();
        return "Parameters add: ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String tZDwJ() {
        return q6xC4q;
    }

    @Override // defpackage.clnTCv2M
    public final String tbvUv() {
        return kcpmEQ;
    }

    @Override // defpackage.clnTCv2M
    public final String tfKPk2yky() {
        return FZAHrWL;
    }

    @Override // defpackage.clnTCv2M
    public final String tfOBee() {
        return bIZI8uXQb;
    }

    @Override // defpackage.clnTCv2M
    public final String tghk91g58() {
        return ezDzCv6;
    }

    @Override // defpackage.clnTCv2M
    public final String thMT7gh() {
        return wbZUL;
    }

    @Override // defpackage.clnTCv2M
    public final String thpXMJrvj() {
        return S6TGft;
    }

    @Override // defpackage.clnTCv2M
    public final String tjYy6obV() {
        return F8QnQ;
    }

    @Override // defpackage.clnTCv2M
    public final String tn9In() {
        return nk5V1;
    }

    @Override // defpackage.clnTCv2M
    public final String tnbEOyvLL() {
        return ilR1z1Z;
    }

    @Override // defpackage.clnTCv2M
    public final String tq1BRfOLJ(String str) {
        return this.f6rOkeW.tq1BRfOLJ(str);
    }

    @Override // defpackage.clnTCv2M
    public final String tsNjAW75() {
        return jPKe5h;
    }

    @Override // defpackage.clnTCv2M
    public final String ttCBT() {
        return KDTYvFGP;
    }

    @Override // defpackage.clnTCv2M
    public final String ttsFboFV4(String str) {
        return this.f6rOkeW.ttsFboFV4(str);
    }

    @Override // defpackage.clnTCv2M
    public final String tuSvBfW() {
        return tTXWGp4;
    }

    @Override // defpackage.clnTCv2M
    public final String twUyv() {
        return EvVuT9FBt;
    }

    @Override // defpackage.clnTCv2M
    public final String txjLFkfK(String str, String str2) {
        return this.f6rOkeW.txjLFkfK(str, str2);
    }

    @Override // defpackage.clnTCv2M
    public final String u1FG3qB() {
        return nntB6;
    }

    @Override // defpackage.clnTCv2M
    public final String u4ojcAg() {
        return SlUSlF5;
    }

    @Override // defpackage.clnTCv2M
    public final String u5EaIp() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.PPBph5;
    }

    @Override // defpackage.clnTCv2M
    public final String u6dVVfDh7() {
        return yotYfLty;
    }

    @Override // defpackage.clnTCv2M
    public final String u7AVZt5() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.mu5TVBP6;
    }

    @Override // defpackage.clnTCv2M
    public final String u7QQRBvi(String str) {
        str.getClass();
        return this.f6rOkeW.u7QQRBvi(str);
    }

    @Override // defpackage.clnTCv2M
    public final String u8iKB1q() {
        return tn9In;
    }

    @Override // defpackage.clnTCv2M
    public final String uAph957O() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.lILWD;
    }

    @Override // defpackage.clnTCv2M
    public final String uAs0Syy() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.k82znm5Q;
    }

    @Override // defpackage.clnTCv2M
    public final String uFWCtRfLL() {
        return u8iKB1q;
    }

    @Override // defpackage.clnTCv2M
    public final String uJRPyCW() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.h5FLWTLC;
    }

    @Override // defpackage.clnTCv2M
    public final String uJiQw() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.UgSSdblux;
    }

    @Override // defpackage.clnTCv2M
    public final String uOJUj() {
        return q6aZsXqMf;
    }

    @Override // defpackage.clnTCv2M
    public final String uSL9nwcI(long j, long j2, String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" للنموذج: ");
        sb.append(j);
        return v9PYFr2V.wZgCypW(sb, "؛ حد هذا الجهاز: ", j2, ".");
    }

    @Override // defpackage.clnTCv2M
    public final String uY5ba5R() {
        return ntIBe;
    }

    @Override // defpackage.clnTCv2M
    public final String ubASm() {
        return YdqlSklH5;
    }

    @Override // defpackage.clnTCv2M
    public final String ubEHWZP() {
        return bdA7A;
    }

    @Override // defpackage.clnTCv2M
    public final String ubMtR(int i) {
        return lwH0w.ADIKda(i, "تعذّرت قراءة أنماط ", " طبقة");
    }

    @Override // defpackage.clnTCv2M
    public final String udFZ2CUi() {
        return xLGVs;
    }

    @Override // defpackage.clnTCv2M
    public final String ufnX8BM() {
        return EXVA7hdZ;
    }

    @Override // defpackage.clnTCv2M
    public final String uheUhko(int i) {
        return x81uH1X.QVd7WzeM(i == 1 ? "ملف وسائط غير مضمّن" : "ملفات وسائط غير مضمّنة", ": ", i, ". استخدم «استبدال الوسائط» على تلك الطبقات.");
    }

    @Override // defpackage.clnTCv2M
    public final String ul9uLJUM() {
        return zPZfl;
    }

    @Override // defpackage.clnTCv2M
    public final String ulhttGfCu() {
        return SVzd8;
    }

    @Override // defpackage.clnTCv2M
    public final String uq5grBj() {
        return LjzdkTaiR;
    }

    @Override // defpackage.clnTCv2M
    public final String utkEm() {
        return RaEV3q;
    }

    @Override // defpackage.clnTCv2M
    public final String uvZhFkX() {
        return ahiS5aTd;
    }

    @Override // defpackage.clnTCv2M
    public final String uwu3zPk3(int i, String str) {
        str.getClass();
        return H6OWkXZ5h.rj2oTU("تم نسخ ", W2CfFaub(i), " من ", str);
    }

    @Override // defpackage.clnTCv2M
    public final String v0e67C() {
        return eWAvqcxt8;
    }

    @Override // defpackage.clnTCv2M
    public final String v1T2yRzv() {
        return TPBS1O;
    }

    @Override // defpackage.clnTCv2M
    public final String v1apS() {
        return v1apS;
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
                return !str.equals("floor.blur") ? str : "ضبابية الانعكاس";
            case -1579642082:
                if (str.equals("floor.fade")) {
                    return "تلاشي الانعكاس";
                }
                break;
            case -1579246429:
                if (str.equals("floor.size")) {
                    return "الحجم";
                }
                break;
            case -1527877101:
                if (str.equals("flare.intensity")) {
                    return "الشدة";
                }
                break;
            case -1148045518:
                if (str.equals("fog.start")) {
                    return "البداية";
                }
                break;
            case -766028009:
                if (str.equals("floor.y")) {
                    return "الارتفاع";
                }
                break;
            case -689475669:
                if (str.equals("fog.end")) {
                    return "النهاية";
                }
                break;
            case -658781688:
                if (str.equals("bloom.intensity")) {
                    return "الشدة";
                }
                break;
            case -658263450:
                if (str.equals("floor.reflectivity")) {
                    return "الانعكاس";
                }
                break;
            case -310209608:
                if (str.equals("fog.density")) {
                    return "الكثافة";
                }
                break;
            case 663707689:
                if (str.equals("floor.opacity")) {
                    return "العتامة";
                }
                break;
            case 869069461:
                if (str.equals("flare.streaks")) {
                    return "خطوط النجمة";
                }
                break;
            case 1591383616:
                if (str.equals("bloom.threshold")) {
                    return "العتبة";
                }
                break;
            case 2081209348:
                if (str.equals("flare.haze")) {
                    return "الهالة";
                }
                break;
            case 2081544737:
                if (str.equals("flare.size")) {
                    return "الحجم";
                }
                break;
            case 2085491421:
                if (str.equals("bloom.radius")) {
                    return "نصف القطر";
                }
                break;
        }
    }

    @Override // defpackage.clnTCv2M
    public final String v3ytl(String str) {
        return "إزالة ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String v4nM7k() {
        return KWsiwx2xp;
    }

    @Override // defpackage.clnTCv2M
    public final String v6O74() {
        return Pn6a3;
    }

    @Override // defpackage.clnTCv2M
    public final String v6y7L() {
        return krPVmAa;
    }

    @Override // defpackage.clnTCv2M
    public final String v8Q242F() {
        return Oy4LmH;
    }

    @Override // defpackage.clnTCv2M
    public final String vBlBvCZc() {
        return MaUFXo;
    }

    @Override // defpackage.clnTCv2M
    public final String vG0TgZt() {
        return Cj5dcbNqg;
    }

    @Override // defpackage.clnTCv2M
    public final String vHLkArS() {
        return KFVXOEM;
    }

    @Override // defpackage.clnTCv2M
    public final String vMWSEP5G() {
        return OmUWP;
    }

    @Override // defpackage.clnTCv2M
    public final String vMqUwkAlT() {
        return Jtx7w0m;
    }

    @Override // defpackage.clnTCv2M
    public final String vQQJd5K(int i) {
        return lwH0w.ADIKda(i, "جارٍ العمل… ", "%");
    }

    @Override // defpackage.clnTCv2M
    public final String vTfV1sc9(String str) {
        str.getClass();
        return "~".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String vUB1r(String str) {
        return x81uH1X.ETXmI(str, "سيستخدم المشفّر ", str, " Mbps.");
    }

    @Override // defpackage.clnTCv2M
    public final String vUcOKr() {
        return C43Scbnp;
    }

    @Override // defpackage.clnTCv2M
    public final String vVO1U0() {
        return BIbGIy7Wf;
    }

    @Override // defpackage.clnTCv2M
    public final String vaAlQLFWD() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.uSL9nwcI;
    }

    @Override // defpackage.clnTCv2M
    public final String vc6Poe() {
        return tThc63z;
    }

    @Override // defpackage.clnTCv2M
    public final String veVFw0SX() {
        return hO8gI;
    }

    @Override // defpackage.clnTCv2M
    public final String vgWUZteRi() {
        return rNdqki;
    }

    @Override // defpackage.clnTCv2M
    public final String vhatE(String str, String str2) {
        return x81uH1X.yzolvGg(str, "إلى ", str, " عند ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String vm8bbaTX() {
        return NrZbcH;
    }

    @Override // defpackage.clnTCv2M
    public final String vmERt() {
        return Nx6I69Okh;
    }

    @Override // defpackage.clnTCv2M
    public final String vnhhF08tq() {
        return E3McfIvY5;
    }

    @Override // defpackage.clnTCv2M
    public final String vvxzTABe() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.kYyJL6z;
    }

    @Override // defpackage.clnTCv2M
    public final String vw9q9qHLp() {
        return gHgwQX4;
    }

    @Override // defpackage.clnTCv2M
    public final String vxLfbbz() {
        this.f6rOkeW.getClass();
        return "Pick a chain in the list.";
    }

    @Override // defpackage.clnTCv2M
    public final String vzmVbI() {
        this.f6rOkeW.getClass();
        return "That file Net_is larger than 2 MB, the limit for a plugin.";
    }

    @Override // defpackage.clnTCv2M
    public final String w0C8eZN() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.VpEmFpT;
    }

    @Override // defpackage.clnTCv2M
    public final String w0hAi() {
        return TRGYnCml;
    }

    @Override // defpackage.clnTCv2M
    public final String w1oFEcp8(int i, String str) {
        String K9OlLG2 = H6OWkXZ5h.K9OlLG(i == 1 ? "مشروع" : "مشاريع", ": ", i);
        return str == null ? K9OlLG2 : cJndfciT.VqSO4Lt(K9OlLG2, " · ", str, " على الجهاز");
    }

    @Override // defpackage.clnTCv2M
    public final String w2Xonsy() {
        return XKq2fHm9;
    }

    @Override // defpackage.clnTCv2M
    public final String w7yTB() {
        return iQ4f0Yv;
    }

    @Override // defpackage.clnTCv2M
    public final String wAMCTqx() {
        return zEzLgXWXs;
    }

    @Override // defpackage.clnTCv2M
    public final String wDcZsq(int i, int i2) {
        return lwH0w.AAWjF6fH("تعذّر استيراد ملفات: ", i, " من ", i2);
    }

    @Override // defpackage.clnTCv2M
    public final String wG8XtF() {
        return aHWSCITjA;
    }

    @Override // defpackage.clnTCv2M
    public final String wGv8e() {
        return zNSx0E;
    }

    @Override // defpackage.clnTCv2M
    public final String wIIV3aQIC() {
        return wcazPKFoT;
    }

    @Override // defpackage.clnTCv2M
    public final String wJeV5k() {
        return mabtIzrE;
    }

    @Override // defpackage.clnTCv2M
    public final String wL8I2CKnm() {
        return uAs0Syy;
    }

    @Override // defpackage.clnTCv2M
    public final String wN3bygKc() {
        return btOOX;
    }

    @Override // defpackage.clnTCv2M
    public final String wPRFmy() {
        return fSrzx9T;
    }

    @Override // defpackage.clnTCv2M
    public final String wQq6P() {
        return ArC5gVS;
    }

    @Override // defpackage.clnTCv2M
    public final String wReBNmU(int i) {
        return lwH0w.pCMOplmOO(i, "نمطي ");
    }

    @Override // defpackage.clnTCv2M
    public final String wZgCypW() {
        return jEfKC;
    }

    @Override // defpackage.clnTCv2M
    public final String wb4yn3() {
        return fInga0ew;
    }

    @Override // defpackage.clnTCv2M
    public final String wbZUL(int i) {
        return lwH0w.ADIKda(i, "مشاركة (", ")");
    }

    @Override // defpackage.clnTCv2M
    public final String wcOHhm() {
        return skHLVV3N;
    }

    @Override // defpackage.clnTCv2M
    public final String wcazPKFoT() {
        return Nm2t6;
    }

    @Override // defpackage.clnTCv2M
    public final String wcf87(String str) {
        return H6OWkXZ5h.VqSO4Lt("حُفظت الصورة في المعرض (Pictures/Keyflow) بدقة ", str, ".");
    }

    @Override // defpackage.clnTCv2M
    public final String wglSLK(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return "Updates the installed v".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String whjgU() {
        return OysJFfwE9;
    }

    @Override // defpackage.clnTCv2M
    public final String wiQtgvtvO() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.O8bTd5m;
    }

    @Override // defpackage.clnTCv2M
    public final String wiWiPZB() {
        return mGvT2NJD;
    }

    @Override // defpackage.clnTCv2M
    public final String wjegx6Q() {
        return ZvcCxQJ;
    }

    @Override // defpackage.clnTCv2M
    public final String wk4qPw(int i) {
        return this.f6rOkeW.wk4qPw(i);
    }

    @Override // defpackage.clnTCv2M
    public final String wle3RIFd() {
        return SehmFRzp;
    }

    @Override // defpackage.clnTCv2M
    public final String wlyTGo() {
        return E9aJG;
    }

    @Override // defpackage.clnTCv2M
    public final String wmZ4U() {
        return jdDUde7s;
    }

    @Override // defpackage.clnTCv2M
    public final String wphlm() {
        return yAWRFT8N;
    }

    @Override // defpackage.clnTCv2M
    public final String wpy6DFd() {
        return op5Ry;
    }

    @Override // defpackage.clnTCv2M
    public final String wq7KCH8() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.xyWye;
    }

    @Override // defpackage.clnTCv2M
    public final String wrzFm() {
        return wmZ4U;
    }

    @Override // defpackage.clnTCv2M
    public final String x1EPk() {
        return czBZ9f;
    }

    @Override // defpackage.clnTCv2M
    public final String x1kkxOVU(String str) {
        return H6OWkXZ5h.VqSO4Lt("حذف \"", str, "\"؟");
    }

    @Override // defpackage.clnTCv2M
    public final String x2rpF() {
        this.f6rOkeW.getClass();
        return "Spread evenly";
    }

    @Override // defpackage.clnTCv2M
    public final String x54gS() {
        return DsV1b;
    }

    @Override // defpackage.clnTCv2M
    public final String x83PT3c() {
        return sKmvvSY;
    }

    @Override // defpackage.clnTCv2M
    public final String x89T44() {
        return MlWa5Jurj;
    }

    @Override // defpackage.clnTCv2M
    public final String xA9snrtB() {
        return mYDcoeFTo;
    }

    @Override // defpackage.clnTCv2M
    public final String xBmcM() {
        return eipP52h;
    }

    @Override // defpackage.clnTCv2M
    public final String xCKcfa5Uz() {
        this.f6rOkeW.getClass();
        return "This rig Net_is not recognised, so an auto rig cannot be made.";
    }

    @Override // defpackage.clnTCv2M
    public final String xGB1Pgx() {
        return tDwmhV29;
    }

    @Override // defpackage.clnTCv2M
    public final String xHNU6P() {
        return FVqNx;
    }

    @Override // defpackage.clnTCv2M
    public final String xHxmWv2R() {
        return WEwnLV8;
    }

    @Override // defpackage.clnTCv2M
    public final String xJvHhvtyl() {
        return E2gbl0;
    }

    @Override // defpackage.clnTCv2M
    public final String xL6C7H9() {
        return RwOQt7;
    }

    @Override // defpackage.clnTCv2M
    public final String xLGVs() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.jI7E8j0kt;
    }

    @Override // defpackage.clnTCv2M
    public final String xMBzv2() {
        return zvF04kB3;
    }

    @Override // defpackage.clnTCv2M
    public final String xNioktdO() {
        return gmwDG8;
    }

    @Override // defpackage.clnTCv2M
    public final String xNkxVAt(int i) {
        return lwH0w.ADIKda(i, "جارٍ عرض إطارات الفيديو (", "%)...");
    }

    @Override // defpackage.clnTCv2M
    public final String xOB9v() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.aG0UdY1;
    }

    @Override // defpackage.clnTCv2M
    public final String xRu4xy() {
        return bQsic6;
    }

    @Override // defpackage.clnTCv2M
    public final String xSHCvGQ() {
        return IexGxNR;
    }

    @Override // defpackage.clnTCv2M
    public final String xSiwlC() {
        return RTT4ocz;
    }

    @Override // defpackage.clnTCv2M
    public final String xTazqb() {
        return yTQFys;
    }

    @Override // defpackage.clnTCv2M
    public final String xTirdsCZF() {
        return nxVUxUxp;
    }

    @Override // defpackage.clnTCv2M
    public final String xaGF33ZL() {
        return rHZZw;
    }

    @Override // defpackage.clnTCv2M
    public final String xcKpPL() {
        return IiCqZky;
    }

    @Override // defpackage.clnTCv2M
    public final String xfPz6xtJ() {
        return NMgNnpiEw;
    }

    @Override // defpackage.clnTCv2M
    public final String xfaYWTZIj() {
        return E6RLb2C;
    }

    @Override // defpackage.clnTCv2M
    public final String xfi3Z() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.HWwJL;
    }

    @Override // defpackage.clnTCv2M
    public final String xggp5() {
        return G2jUC;
    }

    @Override // defpackage.clnTCv2M
    public final String xi6mp() {
        return e3HaO4Wz;
    }

    @Override // defpackage.clnTCv2M
    public final String xiLTFQbO() {
        return A2yDED;
    }

    @Override // defpackage.clnTCv2M
    public final String xn4SbcnBu() {
        return K54fJgGL;
    }

    @Override // defpackage.clnTCv2M
    public final String xnEwz9hVh() {
        return KJhseckpq;
    }

    @Override // defpackage.clnTCv2M
    public final String xnr21Qm() {
        return RWmEqU2p;
    }

    @Override // defpackage.clnTCv2M
    public final String xpLKS() {
        return xHNU6P;
    }

    @Override // defpackage.clnTCv2M
    public final String xqZO4() {
        return Yr06rg;
    }

    @Override // defpackage.clnTCv2M
    public final String xqv9LS() {
        return lfEweIeJ;
    }

    @Override // defpackage.clnTCv2M
    public final String xsHoDzb(String str) {
        return x81uH1X.ETXmI(str, "تم الاستيراد باسم «", str, "»");
    }

    @Override // defpackage.clnTCv2M
    public final String xud3bMvuI() {
        return xi6mp;
    }

    @Override // defpackage.clnTCv2M
    public final String xx8Cl() {
        return zNW1K;
    }

    @Override // defpackage.clnTCv2M
    public final String xyWye() {
        return Au3hwFUl8;
    }

    @Override // defpackage.clnTCv2M
    public final String xzdBJO2() {
        return ShIIXdx;
    }

    @Override // defpackage.clnTCv2M
    public final String y0xDAxG() {
        return CdOtRs;
    }

    @Override // defpackage.clnTCv2M
    public final String y1ncL1YK() {
        return AUtMIa;
    }

    @Override // defpackage.clnTCv2M
    public final String y2SOaP60t() {
        return qKXwb9;
    }

    @Override // defpackage.clnTCv2M
    public final String y3HHov() {
        return HxfeV;
    }

    @Override // defpackage.clnTCv2M
    public final String y3LUwV2() {
        return PnSrZ3uQZ;
    }

    @Override // defpackage.clnTCv2M
    public final String y3OWt() {
        return EwlRESHx;
    }

    @Override // defpackage.clnTCv2M
    public final String y4idVZE() {
        return Vua6fIbB0;
    }

    @Override // defpackage.clnTCv2M
    public final String y5Wb1RRUB() {
        return knc4Xfd;
    }

    @Override // defpackage.clnTCv2M
    public final String y8D34pUs() {
        return qiFQK2;
    }

    @Override // defpackage.clnTCv2M
    public final String yAUw8y4() {
        return qoO48dx;
    }

    @Override // defpackage.clnTCv2M
    public final String yAWRFT8N() {
        return BmrIJMWdv;
    }

    @Override // defpackage.clnTCv2M
    public final String yAjrIw5N0() {
        return v4nM7k;
    }

    @Override // defpackage.clnTCv2M
    public final String yDcn75H1() {
        return y5Wb1RRUB;
    }

    @Override // defpackage.clnTCv2M
    public final String yH1Tibe() {
        return xBmcM;
    }

    @Override // defpackage.clnTCv2M
    public final String yK6It0139() {
        return PBLX9;
    }

    @Override // defpackage.clnTCv2M
    public final String yKqBu() {
        return udFZ2CUi;
    }

    @Override // defpackage.clnTCv2M
    public final String yKzICv9tX() {
        return gV37I;
    }

    @Override // defpackage.clnTCv2M
    public final String yNIvh7A() {
        return tfOBee;
    }

    @Override // defpackage.clnTCv2M
    public final String yOE6tqvL() {
        return QEqajtNvz;
    }

    @Override // defpackage.clnTCv2M
    public final String yQ9WjVhx(int i, String str) {
        str.getClass();
        return "نسخ كل " + str + " (" + i + ")";
    }

    @Override // defpackage.clnTCv2M
    public final String yRmmncVe() {
        return Xp7Kvkm;
    }

    @Override // defpackage.clnTCv2M
    public final String ySbnrOhB() {
        return HEa3aGKs;
    }

    @Override // defpackage.clnTCv2M
    public final String ySrvX(int i, String str) {
        str.getClass();
        if (i == 1) {
            return "تم لصق خاصية واحدة على ".concat(str);
        }
        return "تم لصق الخصائص (" + i + ") على " + str;
    }

    @Override // defpackage.clnTCv2M
    public final String yTQFys(String str) {
        this.f6rOkeW.getClass();
        return str.concat(" installed");
    }

    @Override // defpackage.clnTCv2M
    public final String yabhX() {
        return nccOKIk2y;
    }

    @Override // defpackage.clnTCv2M
    public final String yb9FM() {
        return A18VK;
    }

    @Override // defpackage.clnTCv2M
    public final String ybHySMqe() {
        return ESM3nLVWx;
    }

    @Override // defpackage.clnTCv2M
    public final String yeTbj9NB1() {
        return Tl0IEzVd;
    }

    @Override // defpackage.clnTCv2M
    public final String yee1uIs() {
        return Rp8Yo;
    }

    @Override // defpackage.clnTCv2M
    public final String ykdJZaf9L() {
        this.f6rOkeW.getClass();
        return "Stiffness";
    }

    @Override // defpackage.clnTCv2M
    public final String ymXGgPhAp() {
        return IzZIzfA;
    }

    @Override // defpackage.clnTCv2M
    public final String ynAVBl(int i) {
        return this.f6rOkeW.ynAVBl(i);
    }

    @Override // defpackage.clnTCv2M
    public final String yotYfLty() {
        return px7MTZ;
    }

    @Override // defpackage.clnTCv2M
    public final String yqUWcfZwO() {
        return VXtlSxY1;
    }

    @Override // defpackage.clnTCv2M
    public final String ytQIq() {
        return N9K9Osmg;
    }

    @Override // defpackage.clnTCv2M
    public final String yuWJ8AU() {
        return jQ5FNQp;
    }

    @Override // defpackage.clnTCv2M
    public final String yv9I8(String str, String str2) {
        return this.f6rOkeW.yv9I8(str, str2);
    }

    @Override // defpackage.clnTCv2M
    public final String yvRcRHopr() {
        return QhCrI;
    }

    @Override // defpackage.clnTCv2M
    public final String ywkS2() {
        return vUcOKr;
    }

    @Override // defpackage.clnTCv2M
    public final String yz5Liz() {
        return mnhdeYF;
    }

    @Override // defpackage.clnTCv2M
    public final String yzolvGg() {
        return MAEOR1cP;
    }

    @Override // defpackage.clnTCv2M
    public final String z0RjZJX() {
        return MRrS92BS;
    }

    @Override // defpackage.clnTCv2M
    public final String z2zRmbNAd() {
        return BBEOTEU;
    }

    @Override // defpackage.clnTCv2M
    public final String z5X76() {
        return o0ZUlGl;
    }

    @Override // defpackage.clnTCv2M
    public final String z8Yj7() {
        return aTnTW;
    }

    @Override // defpackage.clnTCv2M
    public final String zDGiPpt7() {
        return xggp5;
    }

    @Override // defpackage.clnTCv2M
    public final String zEUxL725() {
        return t7h0Lw72g;
    }

    @Override // defpackage.clnTCv2M
    public final String zEzLgXWXs() {
        return T8vEwV;
    }

    @Override // defpackage.clnTCv2M
    public final String zGimHmR() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.QIEm9345;
    }

    @Override // defpackage.clnTCv2M
    public final String zIrTe(int i, String str, String str2) {
        str2.getClass();
        StringBuilder sb = new StringBuilder("مجاني لمدة ");
        sb.append(i);
        sb.append(" يوم، ثم ");
        sb.append(str);
        return lwH0w.LyrUgTu(" لكل ", str2, ". يتجدد تلقائيًا حتى يُلغى. يمكنك الإلغاء في أي وقت من Google Play.", sb);
    }

    @Override // defpackage.clnTCv2M
    public final String zLI4fV() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.YsOwaCNZt;
    }

    @Override // defpackage.clnTCv2M
    public final String zMuBPAvGG() {
        return FKbd3xY;
    }

    @Override // defpackage.clnTCv2M
    public final String zNSx0E() {
        return DrZmwry;
    }

    @Override // defpackage.clnTCv2M
    public final String zNW1K() {
        return cW5EbA;
    }

    @Override // defpackage.clnTCv2M
    public final String zPZfl(String str, String str2) {
        return x81uH1X.yzolvGg(str2, "تم تطبيق ", str, " على ", str2);
    }

    @Override // defpackage.clnTCv2M
    public final String zPZt4ZDH(String str) {
        return "تم الحفظ في ".concat(str);
    }

    @Override // defpackage.clnTCv2M
    public final String zTIv1eG8Y() {
        return vnhhF08tq;
    }

    @Override // defpackage.clnTCv2M
    public final String zXAtVx4u() {
        return p8uHFfBP;
    }

    @Override // defpackage.clnTCv2M
    public final String zXwLF1() {
        return dh902MtP9;
    }

    @Override // defpackage.clnTCv2M
    public final String zZTUg2a0() {
        this.f6rOkeW.getClass();
        return "No hair or skirt chains found. Pick a bone and tap Add.";
    }

    @Override // defpackage.clnTCv2M
    public final String ze6Fba() {
        return u7AVZt5;
    }

    @Override // defpackage.clnTCv2M
    public final String zgUf2R6D3() {
        return MITR2QJIt;
    }

    @Override // defpackage.clnTCv2M
    public final String zh5wx(int i) {
        return lwH0w.pCMOplmOO(i, "المستبدلة: ");
    }

    @Override // defpackage.clnTCv2M
    public final String zhic5() {
        return eoApm;
    }

    @Override // defpackage.clnTCv2M
    public final String zicgL77() {
        return fEbMuq;
    }

    @Override // defpackage.clnTCv2M
    public final String zlU84Yv() {
        return j8bBm6Bc;
    }

    @Override // defpackage.clnTCv2M
    public final String znGojyAQ(int i) {
        Object obj = "متوازٍ";
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("متوازٍ", "نقطي", "مسلّط", "محيطي");
        if (i >= 0 && i < w1oFEcp82.size()) {
            obj = w1oFEcp82.get(i);
        }
        return (String) obj;
    }

    @Override // defpackage.clnTCv2M
    public final String zp1rN197() {
        return fA64O3;
    }

    @Override // defpackage.clnTCv2M
    public final String zp1t5() {
        return JixDtWZg8;
    }

    @Override // defpackage.clnTCv2M
    public final String zqtOICJT3() {
        return x54gS;
    }

    @Override // defpackage.clnTCv2M
    public final String zs92pkwM() {
        return ubASm;
    }

    @Override // defpackage.clnTCv2M
    public final String zsb1aQ0() {
        return pOZQrrMu5;
    }

    @Override // defpackage.clnTCv2M
    public final String zvF04kB3() {
        return zvVt8V1ny;
    }

    @Override // defpackage.clnTCv2M
    public final String zvVt8V1ny() {
        return VqSO4Lt;
    }

    @Override // defpackage.clnTCv2M
    public final String zveRxQY4T() {
        this.f6rOkeW.getClass();
        return Timeline_XuN3CnSN.hulq3;
    }

    @Override // defpackage.clnTCv2M
    public final String zx489t() {
        return mEMVIKn1G;
    }

    @Override // defpackage.clnTCv2M
    public final String zyjstItd() {
        return DQzGl;
    }
}
