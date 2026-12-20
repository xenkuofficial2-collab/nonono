.class public Ldev/palettelab/PaletteLabPanel;
.super Landroid/view/ContextThemeWrapper;
.source "PaletteLabPanel.java"

# interfaces
.implements Ldev/palettelab/PickerActivity$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/PaletteLabPanel$RowAdapter;,
        Ldev/palettelab/PaletteLabPanel$Row;
    }
.end annotation


# static fields
.field private static final BG:I = -0xebebed

.field private static final DIM:I = -0x717682

.field private static final FIELD:I = -0xd6d8dc

.field private static final LINE:I = -0xc4c7cd

.field private static final MAX_SAVED:I = 0xc8

.field private static final P_DETECT:I = 0x0

.field private static final P_DISCOVER:I = 0x1

.field private static final P_EDITOR:I = 0x2

.field private static final P_SAVED:I = 0x3

.field private static final REQ_IMPORT:I = 0x3

.field private static final REQ_PHOTO:I = 0x2

.field private static final REQ_SAVE:I = 0x1

.field private static final SHU:I = -0x27bcd6

.field private static final SURF:I = -0xe3e4e7

.field private static final TXT:I = -0x101624

.field private static final UTF8:Ljava/nio/charset/Charset;


# instance fields
.field private all:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;"
        }
    .end annotation
.end field

.field private areaRequester:Ljava/lang/Runnable;

.field private base:Ljava/lang/String;

.field private baseSwatch:Landroid/view/View;

.field private final cache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map",
            "<",
            "Ljava/lang/String;",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;>;"
        }
    .end annotation
.end field

.field private content:Landroid/widget/FrameLayout;

.field private countText:Landroid/widget/TextView;

.field private cur:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

.field private discoverList:Landroid/widget/ListView;

.field private editHex:Landroid/widget/EditText;

.field private genSeq:I

.field private hexField:Landroid/widget/EditText;

.field private final host:Landroid/app/Activity;

.field private map:Ldev/palettelab/ShapeMapView;

.field private mapEmpty:Landroid/widget/TextView;

.field private mood:Ljava/lang/String;

.field private moodRow:Landroid/widget/LinearLayout;

.field private moreBtn:Landroid/widget/TextView;

.field private packReady:Z

.field private page:I

.field private pages:[Landroid/view/View;

.field private pendingBytes:[B

.field private pickHex:Landroid/widget/TextView;

.field private pickSwatch:Landroid/view/View;

.field private prefs:Landroid/content/SharedPreferences;

.field private preview:Ldev/palettelab/PreviewView;

.field private pv:I

.field private pvName:Landroid/widget/TextView;

.field private rootView:Landroid/view/View;

.field private saved:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

.field private savedList:Landroid/widget/ListView;

.field private sbC:Landroid/widget/SeekBar;

.field private sbH:Landroid/widget/SeekBar;

.field private sbL:Landroid/widget/SeekBar;

.field private scanBmp:Landroid/graphics/Bitmap;

.field private scanRes:Ldev/palettelab/Detector$Result;

.field private scanSeq:I

.field private scanStatus:Landroid/widget/TextView;

.field private scanner:Ljava/lang/Runnable;

.field private sel:I

.field private selRegion:I

.field private setting:Z

.field private shapeRow:Landroid/widget/LinearLayout;

.field private shapesHint:Landroid/widget/TextView;

.field private shareBar:Ldev/palettelab/StripView;

.field private shown:I

.field private size:I

.field private sizeRow:Landroid/widget/LinearLayout;

.field private starBtn:Landroid/widget/TextView;

.field private swatchRow:Landroid/widget/LinearLayout;

.field private tabKanji:[Landroid/widget/TextView;

.field private tabMark:[Landroid/view/View;

.field private tabName:[Landroid/widget/TextView;

.field private tabs:[Landroid/widget/LinearLayout;

.field private final ui:Landroid/os/Handler;

.field private useAsPalette:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .prologue
    .line 59
    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .registers 8

    .prologue
    const/4 v5, 0x4

    const/4 v4, 0x0

    .line 52
    const v0, 0x1030224

    invoke-direct {p0, p1, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 61
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;

    .line 66
    const-string v0, "#e53935"

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 67
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    .line 68
    const-string v0, "All"

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    .line 69
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    const/16 v0, 0x28

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    .line 70
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x5

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "#e53935"

    aput-object v2, v1, v4

    const/4 v2, 0x1

    const-string v3, "#fb8c00"

    aput-object v3, v1, v2

    const/4 v2, 0x2

    const-string v3, "#fdd835"

    aput-object v3, v1, v2

    const/4 v2, 0x3

    const-string v3, "#43a047"

    aput-object v3, v1, v2

    const-string v2, "#1e88e5"

    aput-object v2, v1, v5

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    .line 71
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    .line 72
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    .line 73
    iput-boolean v4, p0, Ldev/palettelab/PaletteLabPanel;->packReady:Z

    iput-boolean v4, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 74
    new-instance v0, Ldev/palettelab/PaletteLabPanel$1;

    invoke-direct {v0, p0}, Ldev/palettelab/PaletteLabPanel$1;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cache:Ljava/util/Map;

    .line 81
    const/4 v0, -0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    .line 82
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->scanSeq:I

    .line 86
    new-array v0, v5, [Landroid/view/View;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    .line 87
    new-array v0, v5, [Landroid/widget/LinearLayout;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/LinearLayout;

    .line 88
    new-array v0, v5, [Landroid/view/View;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabMark:[Landroid/view/View;

    .line 89
    new-array v0, v5, [Landroid/widget/TextView;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabKanji:[Landroid/widget/TextView;

    new-array v0, v5, [Landroid/widget/TextView;

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->tabName:[Landroid/widget/TextView;

    .line 105
    iput v4, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    .line 52
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    return-void
.end method

.method static synthetic access$000(Ldev/palettelab/PaletteLabPanel;)Landroid/content/SharedPreferences;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    return-object v0
.end method

.method static synthetic access$100(Ldev/palettelab/PaletteLabPanel;)Ldev/palettelab/ShapeMapView;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    return-object v0
.end method

.method static synthetic access$1000(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/Runnable;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanner:Ljava/lang/Runnable;

    return-object v0
.end method

.method static synthetic access$1100(Ldev/palettelab/PaletteLabPanel;)Landroid/app/Activity;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    return-object v0
.end method

.method static synthetic access$1200(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/Runnable;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->areaRequester:Ljava/lang/Runnable;

    return-object v0
.end method

.method static synthetic access$1300(Ldev/palettelab/PaletteLabPanel;III)V
    .registers 4

    .prologue
    .line 49
    invoke-direct {p0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->pickAt(III)V

    return-void
.end method

.method static synthetic access$1400(Ldev/palettelab/PaletteLabPanel;F)V
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->pickSwatchAt(F)V

    return-void
.end method

.method static synthetic access$1500(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->useSwatchesAsPalette()V

    return-void
.end method

.method static synthetic access$1600(Ldev/palettelab/PaletteLabPanel;)Z
    .registers 2

    .prologue
    .line 49
    iget-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    return v0
.end method

.method static synthetic access$1700(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Z)V
    .registers 3

    .prologue
    .line 49
    invoke-direct {p0, p1, p2}, Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V

    return-void
.end method

.method static synthetic access$1802(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 49
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    return p1
.end method

.method static synthetic access$1812(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 3

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    add-int/2addr v0, p1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    return v0
.end method

.method static synthetic access$1900(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshDiscover()V

    return-void
.end method

.method static synthetic access$200(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/TextView;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$2100(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    return-object v0
.end method

.method static synthetic access$2200(Ldev/palettelab/PaletteLabPanel;)Ldev/palettelab/PaletteLabPanel$RowAdapter;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    return-object v0
.end method

.method static synthetic access$2300(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;)V
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->openInEditor(Ljava/util/List;)V

    return-void
.end method

.method static synthetic access$2400(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return v0
.end method

.method static synthetic access$2402(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 49
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return p1
.end method

.method static synthetic access$2408(Ldev/palettelab/PaletteLabPanel;)I
    .registers 3

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return v0
.end method

.method static synthetic access$2410(Ldev/palettelab/PaletteLabPanel;)I
    .registers 3

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    add-int/lit8 v1, v0, -0x1

    iput v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    return v0
.end method

.method static synthetic access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    return-object v0
.end method

.method static synthetic access$2600(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditor()V

    return-void
.end method

.method static synthetic access$2700(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->toggleSaved()V

    return-void
.end method

.method static synthetic access$2800(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    return-void
.end method

.method static synthetic access$2900(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    return-object v0
.end method

.method static synthetic access$300(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->scanSeq:I

    return v0
.end method

.method static synthetic access$3000(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    return-object v0
.end method

.method static synthetic access$3100(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    return-object v0
.end method

.method static synthetic access$3200(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    return v0
.end method

.method static synthetic access$3202(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 49
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    return p1
.end method

.method static synthetic access$3300(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)V
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->copy(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$3400(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Ljava/lang/String;[B)V
    .registers 4

    .prologue
    .line 49
    invoke-direct {p0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->saveFile(Ljava/lang/String;Ljava/lang/String;[B)V

    return-void
.end method

.method static synthetic access$3500(Ldev/palettelab/PaletteLabPanel;)[B
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->pngBytes()[B

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$3600(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/String;
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->savedJson()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$3700(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->showAbout()V

    return-void
.end method

.method static synthetic access$3800(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    return-object v0
.end method

.method static synthetic access$3900(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    return-object v0
.end method

.method static synthetic access$400(Ldev/palettelab/PaletteLabPanel;Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;Ljava/lang/String;)V
    .registers 4

    .prologue
    .line 49
    invoke-direct {p0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->applyScan(Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$4000(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    return-void
.end method

.method static synthetic access$4100(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshSaved()V

    return-void
.end method

.method static synthetic access$4200(Ldev/palettelab/PaletteLabPanel;)I
    .registers 2

    .prologue
    .line 49
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    return v0
.end method

.method static synthetic access$4300(Ldev/palettelab/PaletteLabPanel;)Ljava/util/Map;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cache:Ljava/util/Map;

    return-object v0
.end method

.method static synthetic access$4400(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;Z)V
    .registers 3

    .prologue
    .line 49
    invoke-direct {p0, p1, p2}, Ldev/palettelab/PaletteLabPanel;->applyGen(Ljava/util/List;Z)V

    return-void
.end method

.method static synthetic access$4502(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .prologue
    .line 49
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$4600(Ldev/palettelab/PaletteLabPanel;)V
    .registers 1

    .prologue
    .line 49
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawChips()V

    return-void
.end method

.method static synthetic access$4702(Ldev/palettelab/PaletteLabPanel;I)I
    .registers 2

    .prologue
    .line 49
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    return p1
.end method

.method static synthetic access$4800(Ldev/palettelab/PaletteLabPanel;I)V
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->selectRegion(I)V

    return-void
.end method

.method static synthetic access$4900(Ldev/palettelab/PaletteLabPanel;F)I
    .registers 3

    .prologue
    .line 49
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    return v0
.end method

.method static synthetic access$500(Ldev/palettelab/PaletteLabPanel;)Landroid/os/Handler;
    .registers 2

    .prologue
    .line 49
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic access$5000(Ldev/palettelab/PaletteLabPanel;IIFIIII)Landroid/widget/LinearLayout$LayoutParams;
    .registers 9

    .prologue
    .line 49
    invoke-direct/range {p0 .. p7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$600()Ljava/nio/charset/Charset;
    .registers 1

    .prologue
    .line 49
    sget-object v0, Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;

    return-object v0
.end method

.method static synthetic access$702(Ldev/palettelab/PaletteLabPanel;Z)Z
    .registers 2

    .prologue
    .line 49
    iput-boolean p1, p0, Ldev/palettelab/PaletteLabPanel;->packReady:Z

    return p1
.end method

.method static synthetic access$800(Ldev/palettelab/PaletteLabPanel;ZJ)V
    .registers 4

    .prologue
    .line 49
    invoke-direct {p0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->requestGen(ZJ)V

    return-void
.end method

.method static synthetic access$900(Ldev/palettelab/PaletteLabPanel;I)V
    .registers 2

    .prologue
    .line 49
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    return-void
.end method

.method private applyBaseVisuals()V
    .registers 3

    .prologue
    .line 650
    :try_start_0
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_5} :catch_40

    move-result v0

    .line 651
    :goto_6
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    invoke-direct {p0, v1, v0}, Ldev/palettelab/PaletteLabPanel;->swatchBg(Landroid/view/View;I)V

    .line 652
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pickSwatch:Landroid/view/View;

    invoke-direct {p0, v1, v0}, Ldev/palettelab/PaletteLabPanel;->swatchBg(Landroid/view/View;I)V

    .line 653
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pickHex:Landroid/widget/TextView;

    if-eqz v0, :cond_1f

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pickHex:Landroid/widget/TextView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 654
    :cond_1f
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    if-eqz v0, :cond_3c

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->hasFocus()Z

    move-result v0

    if-nez v0, :cond_3c

    const/4 v0, 0x1

    iput-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 655
    :cond_3c
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawChips()V

    .line 656
    return-void

    .line 650
    :catch_40
    move-exception v0

    const v0, -0x1ac6cb

    goto :goto_6
.end method

.method private applyGen(Ljava/util/List;Z)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    const/4 v2, 0x0

    .line 694
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    .line 695
    const/16 v0, 0x28

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    .line 696
    if-eqz p2, :cond_24

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_24

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    iget-object v0, v0, Ldev/palettelab/PaletteCore$Palette;->cols:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iput v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    .line 697
    :cond_24
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshDiscover()V

    .line 698
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2f

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditor()V

    .line 699
    :cond_2f
    return-void
.end method

.method private applyScan(Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;Ljava/lang/String;)V
    .registers 10

    .prologue
    const/16 v3, 0x8

    const/4 v2, 0x0

    .line 744
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    .line 745
    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    .line 746
    const/4 v0, -0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    .line 747
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    const/4 v1, 0x0

    invoke-virtual {v0, v2, v1}, Ldev/palettelab/ShapeMapView;->setCropMode(ZLdev/palettelab/ShapeMapView$CropListener;)V

    .line 748
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    invoke-virtual {v0, p1, p2}, Ldev/palettelab/ShapeMapView;->setScan(Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;)V

    .line 749
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mapEmpty:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setVisibility(I)V

    .line 750
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, "  \u00b7  "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v4, p2, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v0, p2, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v5, 0x1

    if-ne v0, v5, :cond_74

    const-string v0, " shape"

    :goto_40
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " found"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 752
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    move v1, v2

    .line 753
    :goto_57
    iget-object v0, p2, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v1, v0, :cond_77

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    iget-object v0, p2, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Region;

    invoke-direct {p0, v1, v0}, Ldev/palettelab/PaletteLabPanel;->shapeCard(ILdev/palettelab/Detector$Region;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_57

    .line 750
    :cond_74
    const-string v0, " shapes"

    goto :goto_40

    .line 754
    :cond_77
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->shapesHint:Landroid/widget/TextView;

    iget-object v0, p2, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b5

    const-string v0, "No clear shapes. This looks like one flat colour or a very busy picture."

    :goto_83
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 756
    iget-object v0, p2, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    new-array v4, v0, [Ljava/lang/String;

    .line 757
    array-length v0, v4

    new-array v5, v0, [F

    move v1, v2

    .line 758
    :goto_92
    array-length v0, v4

    if-ge v1, v0, :cond_b8

    iget-object v0, p2, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Swatch;

    iget v0, v0, Ldev/palettelab/Detector$Swatch;->color:I

    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->hex6(I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v4, v1

    iget-object v0, p2, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Swatch;

    iget v0, v0, Ldev/palettelab/Detector$Swatch;->share:F

    aput v0, v5, v1

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_92

    .line 754
    :cond_b5
    const-string v0, "Tap a shape to use its colour."

    goto :goto_83

    .line 759
    :cond_b8
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shareBar:Ldev/palettelab/StripView;

    invoke-virtual {v0, v4, v5}, Ldev/palettelab/StripView;->setColors([Ljava/lang/String;[F)V

    .line 760
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->useAsPalette:Landroid/widget/TextView;

    array-length v0, v4

    const/4 v4, 0x2

    if-lt v0, v4, :cond_cb

    move v0, v2

    :goto_c4
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 761
    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 762
    return-void

    :cond_cb
    move v0, v3

    .line 760
    goto :goto_c4
.end method

.method private btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;
    .registers 5

    .prologue
    .line 266
    invoke-static {p0, p1, p2}, Ldev/palettelab/Zen;->button(Landroid/content/Context;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v0

    .line 267
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 268
    return-object v0
.end method

.method private buildDetect()Landroid/view/View;
    .registers 14

    .prologue
    .line 319
    new-instance v8, Landroid/widget/LinearLayout;

    invoke-direct {v8, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 320
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 321
    const v0, -0xebebed

    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 323
    new-instance v9, Landroid/widget/ScrollView;

    invoke-direct {v9, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 324
    const/4 v0, 0x0

    invoke-virtual {v9, v0}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 325
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 326
    const/4 v0, 0x1

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 327
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41600000    # 14.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v10, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 328
    invoke-virtual {v9, v10}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 330
    const-string v0, "Detect"

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->title(Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 331
    const-string v0, "Reading your editor\u2026"

    const v1, -0x717682

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    .line 332
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/16 v7, 0xa

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 334
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 335
    const-string v0, "\u30b9\u30ad\u30e3\u30f3  Scan editor"

    const/4 v1, 0x1

    new-instance v2, Ldev/palettelab/PaletteLabPanel$6;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$6;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    .line 337
    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 335
    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 338
    const-string v0, "Photo"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$7;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$7;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/high16 v0, 0x42a80000    # 84.0f

    .line 344
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 338
    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 345
    const-string v0, "Area"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$8;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$8;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/high16 v0, 0x42900000    # 72.0f

    .line 347
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 345
    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 348
    invoke-virtual {v10, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 350
    new-instance v11, Landroid/widget/FrameLayout;

    invoke-direct {v11, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 351
    const v0, -0xe3e4e7

    const/high16 v1, 0x40400000    # 3.0f

    const v2, -0xc4c7cd

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {p0, v0, v1, v2, v3}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {v11, v0}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 352
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v11, v0, v1, v2, v3}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 353
    new-instance v0, Ldev/palettelab/ShapeMapView;

    invoke-direct {v0, p0}, Ldev/palettelab/ShapeMapView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    .line 354
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$9;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$9;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Ldev/palettelab/ShapeMapView;->setListener(Ldev/palettelab/ShapeMapView$Listener;)V

    .line 357
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v11, v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 358
    const-string v0, "Nothing scanned yet.\nTap Scan editor, or choose a Photo."

    const v1, -0x717682

    const/high16 v2, 0x41500000    # 13.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mapEmpty:Landroid/widget/TextView;

    .line 359
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mapEmpty:Landroid/widget/TextView;

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 360
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mapEmpty:Landroid/widget/TextView;

    const/4 v1, 0x0

    const v2, 0x3fa66666    # 1.3f

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 361
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mapEmpty:Landroid/widget/TextView;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/high16 v3, 0x42f00000    # 120.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v11, v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 362
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 363
    const-string v0, "Tap the picture to pick any pixel. Numbered boxes are the shapes found. Area redraws the canvas box."

    const v1, -0x717682

    const/high16 v2, 0x41300000    # 11.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v11

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 365
    const-string v0, "\u5f62"

    const-string v1, "SHAPES"

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->heading(Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v11

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x12

    const/4 v6, 0x0

    const/16 v7, 0xa

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 366
    new-instance v0, Landroid/widget/HorizontalScrollView;

    invoke-direct {v0, p0}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 367
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 368
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    .line 369
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 370
    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 371
    const-string v0, ""

    const v1, -0x717682

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shapesHint:Landroid/widget/TextView;

    .line 372
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->shapesHint:Landroid/widget/TextView;

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 374
    const-string v0, "\u8272"

    const-string v1, "COLOUR SHARE"

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->heading(Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v11

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x12

    const/4 v6, 0x0

    const/16 v7, 0xa

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 375
    new-instance v0, Ldev/palettelab/StripView;

    invoke-direct {v0, p0}, Ldev/palettelab/StripView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shareBar:Ldev/palettelab/StripView;

    .line 376
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shareBar:Ldev/palettelab/StripView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$10;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$10;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Ldev/palettelab/StripView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 382
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->shareBar:Ldev/palettelab/StripView;

    const/4 v1, -0x1

    const/high16 v0, 0x41d00000    # 26.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 383
    const-string v0, "Use these colours as a palette"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$11;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$11;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->useAsPalette:Landroid/widget/TextView;

    .line 386
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->useAsPalette:Landroid/widget/TextView;

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 388
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 391
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 392
    const v1, -0xc4c7cd

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 393
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, 0x1

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    div-int/lit8 v4, v4, 0x2

    add-int/lit8 v4, v4, 0x1

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 394
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 395
    const/16 v0, 0x10

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 396
    const v0, -0xe3e4e7

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 397
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x41000000    # 8.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41000000    # 8.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v9, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 398
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pickSwatch:Landroid/view/View;

    .line 399
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->pickSwatch:Landroid/view/View;

    const/high16 v0, 0x42080000    # 34.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v0, 0x42080000    # 34.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 400
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 401
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 402
    const-string v1, "BASE COLOUR"

    const v2, -0x717682

    invoke-static {p0, v1, v2}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 403
    const-string v1, ""

    const/high16 v2, 0x41700000    # 15.0f

    const v3, -0x101624

    sget-object v4, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-static {p0, v1, v2, v3, v4}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pickHex:Landroid/widget/TextView;

    .line 404
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pickHex:Landroid/widget/TextView;

    const/4 v2, 0x0

    const/high16 v3, 0x40000000    # 2.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 405
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pickHex:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 406
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v9, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 407
    const-string v0, "Find palettes  \u25b8"

    const/4 v1, 0x1

    new-instance v2, Ldev/palettelab/PaletteLabPanel$12;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$12;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 410
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 411
    return-object v8
.end method

.method private buildDiscover()Landroid/view/View;
    .registers 13

    .prologue
    .line 416
    new-instance v8, Landroid/widget/LinearLayout;

    invoke-direct {v8, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 417
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 418
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x40800000    # 4.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v8, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 419
    const-string v0, "Discover"

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->title(Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 420
    const-string v0, "Every palette below contains your exact colour."

    const v1, -0x717682

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v9

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/16 v7, 0xc

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 422
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 423
    const/16 v0, 0x10

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 424
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    .line 425
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->baseSwatch:Landroid/view/View;

    const/high16 v0, 0x42300000    # 44.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v0, 0x42300000    # 44.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 426
    const/high16 v0, 0x41880000    # 17.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->hexInput(F)Landroid/widget/EditText;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    .line 427
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$13;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$13;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 440
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->hexField:Landroid/widget/EditText;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    const/high16 v3, 0x42300000    # 44.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v9, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 441
    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 443
    const/16 v0, 0x168

    const/4 v1, 0x7

    new-array v1, v1, [I

    fill-array-data v1, :array_1e8

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->seek(I[I)Landroid/widget/SeekBar;

    move-result-object v0

    .line 444
    const/16 v1, 0x64

    const/4 v2, 0x0

    invoke-direct {p0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->seek(I[I)Landroid/widget/SeekBar;

    move-result-object v9

    const/16 v1, 0x64

    const/4 v2, 0x0

    invoke-direct {p0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->seek(I[I)Landroid/widget/SeekBar;

    move-result-object v10

    .line 445
    new-instance v1, Ldev/palettelab/PaletteLabPanel$14;

    invoke-direct {v1, p0, v0, v9, v10}, Ldev/palettelab/PaletteLabPanel$14;-><init>(Ldev/palettelab/PaletteLabPanel;Landroid/widget/SeekBar;Landroid/widget/SeekBar;Landroid/widget/SeekBar;)V

    .line 454
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {v9, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {v10, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 455
    const/16 v1, 0x4b

    invoke-virtual {v9, v1}, Landroid/widget/SeekBar;->setProgress(I)V

    const/16 v1, 0x5a

    invoke-virtual {v10, v1}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 456
    const-string v1, "HUE"

    invoke-direct {p0, v1, v0}, Ldev/palettelab/PaletteLabPanel;->sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;

    move-result-object v11

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 457
    const-string v0, "SAT"

    invoke-direct {p0, v0, v9}, Ldev/palettelab/PaletteLabPanel;->sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;

    move-result-object v9

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 458
    const-string v0, "VAL"

    invoke-direct {p0, v0, v10}, Ldev/palettelab/PaletteLabPanel;->sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;

    move-result-object v9

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 460
    new-instance v9, Landroid/widget/HorizontalScrollView;

    invoke-direct {v9, p0}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 461
    const/4 v0, 0x0

    invoke-virtual {v9, v0}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 462
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    .line 463
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    invoke-virtual {v9, v0}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 464
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 465
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    .line 466
    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 467
    const-string v0, ""

    const v1, -0x717682

    const/high16 v2, 0x41300000    # 11.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->countText:Landroid/widget/TextView;

    .line 468
    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->countText:Landroid/widget/TextView;

    const/4 v1, -0x2

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/16 v7, 0x8

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 470
    new-instance v0, Landroid/widget/ListView;

    invoke-direct {v0, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    .line 471
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 472
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const v1, -0xebebed

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setBackgroundColor(I)V

    .line 473
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setVerticalScrollBarEnabled(Z)V

    .line 474
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {v0, v8, v1, v2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 475
    const-string v0, "Show more"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$15;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$15;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moreBtn:Landroid/widget/TextView;

    .line 476
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 477
    const/high16 v1, 0x41800000    # 16.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41000000    # 8.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41800000    # 16.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x41800000    # 16.0f

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 478
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->moreBtn:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 479
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v2, v3}, Landroid/widget/ListView;->addFooterView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 480
    new-instance v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Ldev/palettelab/PaletteLabPanel$RowAdapter;-><init>(Ldev/palettelab/PaletteLabPanel;Ldev/palettelab/PaletteLabPanel$1;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    .line 481
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 482
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$16;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$16;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 488
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawChips()V

    .line 489
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;

    return-object v0

    .line 443
    nop

    :array_1e8
    .array-data 4
        -0xc4d0
        -0x3400
        -0xcb38a7
        -0xff3842
        -0xff8501
        -0x50ad22
        -0xd2ab
    .end array-data
.end method

.method private buildEditor()Landroid/view/View;
    .registers 14

    .prologue
    .line 504
    new-instance v8, Landroid/widget/ScrollView;

    invoke-direct {v8, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 505
    const v0, -0xebebed

    invoke-virtual {v8, v0}, Landroid/widget/ScrollView;->setBackgroundColor(I)V

    .line 506
    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 507
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 508
    const/4 v0, 0x1

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 509
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/high16 v2, 0x41800000    # 16.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v9, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 510
    invoke-virtual {v8, v9}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 511
    const-string v0, "Editor"

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->title(Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 512
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    .line 513
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    const/4 v1, -0x1

    const/high16 v0, 0x42980000    # 76.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/16 v7, 0xa

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 515
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 516
    const-string v0, "\u25c0"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$17;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$17;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42500000    # 52.0f

    .line 518
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 516
    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 519
    const-string v0, "\u25b6"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$18;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$18;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42500000    # 52.0f

    .line 521
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 519
    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 522
    const-string v0, "\u2606 Save"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$19;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$19;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->starBtn:Landroid/widget/TextView;

    .line 523
    iget-object v11, p0, Ldev/palettelab/PaletteLabPanel;->starBtn:Landroid/widget/TextView;

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 524
    invoke-virtual {v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 526
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->hexInput(F)Landroid/widget/EditText;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    .line 527
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$20;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$20;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 536
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    const/4 v1, -0x1

    const/high16 v0, 0x42300000    # 44.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v7, 0x4

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 537
    const/16 v0, 0x3e8

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->seek(I[I)Landroid/widget/SeekBar;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    const/16 v0, 0x3e8

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->seek(I[I)Landroid/widget/SeekBar;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    const/16 v0, 0x3e8

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->seek(I[I)Landroid/widget/SeekBar;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    .line 538
    const-string v0, "LIGHT"

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 539
    const-string v0, "CHROMA"

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 540
    const-string v0, "HUE"

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 541
    new-instance v0, Ldev/palettelab/PaletteLabPanel$21;

    invoke-direct {v0, p0}, Ldev/palettelab/PaletteLabPanel$21;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    .line 551
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 553
    const-string v0, "\u898b\u672c"

    const-string v1, "PREVIEW"

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->heading(Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v10

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x12

    const/4 v6, 0x0

    const/16 v7, 0xa

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 554
    new-instance v0, Ldev/palettelab/PreviewView;

    invoke-direct {v0, p0}, Ldev/palettelab/PreviewView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->preview:Ldev/palettelab/PreviewView;

    .line 555
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->preview:Ldev/palettelab/PreviewView;

    const/4 v1, -0x1

    const/high16 v0, 0x432a0000    # 170.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 556
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 557
    const/16 v0, 0x10

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 558
    const-string v0, "\u25c0"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$22;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$22;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42500000    # 52.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x8

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 559
    const-string v0, ""

    const v1, -0x717682

    const/high16 v2, 0x41400000    # 12.0f

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 560
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v10, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 561
    const-string v0, "\u25b6"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$23;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$23;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v11

    const/high16 v0, 0x42500000    # 52.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/16 v4, 0x8

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 562
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 564
    const-string v0, "\u66f8\u51fa"

    const-string v1, "EXPORT"

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->heading(Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v10

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x12

    const/4 v6, 0x0

    const/16 v7, 0xa

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 565
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 566
    const-string v0, "HEX"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$24;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$24;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 567
    const-string v0, "CSS"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$25;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$25;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 568
    const-string v0, "After Effects"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$26;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$26;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3fc00000    # 1.5f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 569
    const-string v0, "Save .ase"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$27;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$27;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 570
    const-string v0, "Save PNG"

    const/4 v1, 0x0

    new-instance v2, Ldev/palettelab/PaletteLabPanel$28;

    invoke-direct {v2, p0}, Ldev/palettelab/PaletteLabPanel$28;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v12

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v11, v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 571
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v9, v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 572
    invoke-virtual {v9, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 573
    return-object v8
.end method

.method private buildSaved()Landroid/view/View;
    .registers 15

    .prologue
    const/high16 v6, 0x41400000    # 12.0f

    const/4 v13, 0x0

    const/high16 v12, 0x3f800000    # 1.0f

    const/4 v1, -0x2

    const/4 v4, 0x0

    .line 578
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 579
    const/4 v0, 0x1

    invoke-virtual {v11, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 580
    const/high16 v0, 0x41800000    # 16.0f

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    invoke-direct {p0, v6}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41800000    # 16.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v5, 0x41000000    # 8.0f

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v5

    invoke-virtual {v11, v0, v2, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 581
    const-string v0, "Saved"

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->title(Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 582
    const-string v0, "Tap to open. Long-press to delete. Up to 200."

    const v2, -0x717682

    invoke-direct {p0, v0, v2, v6}, Ldev/palettelab/PaletteLabPanel;->label(Ljava/lang/String;IF)Landroid/widget/TextView;

    move-result-object v8

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/16 v7, 0xc

    move-object v0, p0

    move v2, v1

    move v6, v4

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v11, v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 583
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 584
    const-string v2, "Export JSON"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$29;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteLabPanel$29;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v2, v4, v3}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v2

    const/4 v9, 0x6

    move-object v3, p0

    move v5, v1

    move v6, v12

    move v7, v4

    move v8, v4

    move v10, v4

    .line 586
    invoke-direct/range {v3 .. v10}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 584
    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 587
    const-string v2, "Import JSON"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$30;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteLabPanel$30;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v2, v4, v3}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v2

    const/4 v9, 0x6

    move-object v3, p0

    move v5, v1

    move v6, v12

    move v7, v4

    move v8, v4

    move v10, v4

    .line 593
    invoke-direct/range {v3 .. v10}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 587
    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 594
    const-string v2, "About"

    new-instance v3, Ldev/palettelab/PaletteLabPanel$31;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteLabPanel$31;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {p0, v2, v4, v3}, Ldev/palettelab/PaletteLabPanel;->btn(Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/widget/TextView;

    move-result-object v2

    move-object v3, p0

    move v5, v1

    move v6, v12

    move v7, v4

    move v8, v4

    move v9, v4

    move v10, v4

    invoke-direct/range {v3 .. v10}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 595
    invoke-virtual {v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 596
    new-instance v0, Landroid/widget/ListView;

    invoke-direct {v0, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    .line 597
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    invoke-virtual {v0, v13}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 598
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    const v1, -0xebebed

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setBackgroundColor(I)V

    .line 599
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    invoke-virtual {v0, v4}, Landroid/widget/ListView;->setVerticalScrollBarEnabled(Z)V

    .line 600
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    invoke-virtual {v0, v11, v13, v4}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 601
    new-instance v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-direct {v0, p0, v13}, Ldev/palettelab/PaletteLabPanel$RowAdapter;-><init>(Ldev/palettelab/PaletteLabPanel;Ldev/palettelab/PaletteLabPanel$1;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    .line 602
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 603
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$32;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$32;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 609
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$33;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$33;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 621
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;

    return-object v0
.end method

.method private buildUi()V
    .registers 14

    .prologue
    .line 274
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 275
    const/4 v0, 0x1

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 276
    const v0, -0xebebed

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 277
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->content:Landroid/widget/FrameLayout;

    .line 278
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->content:Landroid/widget/FrameLayout;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v2, v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 280
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 281
    const v2, -0xc4c7cd

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 282
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, 0x1

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v5

    div-int/lit8 v5, v5, 0x2

    add-int/lit8 v5, v5, 0x1

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 285
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 286
    const v0, -0xe3e4e7

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 287
    const/4 v0, 0x4

    new-array v3, v0, [Ljava/lang/String;

    const/4 v0, 0x0

    const-string v4, "\u691c\u51fa"

    aput-object v4, v3, v0

    const/4 v0, 0x1

    const-string v4, "\u63a2\u3059"

    aput-object v4, v3, v0

    const/4 v0, 0x2

    const-string v4, "\u7de8\u96c6"

    aput-object v4, v3, v0

    const/4 v0, 0x3

    const-string v4, "\u4fdd\u5b58"

    aput-object v4, v3, v0

    .line 288
    const/4 v0, 0x4

    new-array v4, v0, [Ljava/lang/String;

    const/4 v0, 0x0

    const-string v5, "DETECT"

    aput-object v5, v4, v0

    const/4 v0, 0x1

    const-string v5, "DISCOVER"

    aput-object v5, v4, v0

    const/4 v0, 0x2

    const-string v5, "EDITOR"

    aput-object v5, v4, v0

    const/4 v0, 0x3

    const-string v5, "SAVED"

    aput-object v5, v4, v0

    .line 289
    const/4 v0, 0x0

    :goto_81
    const/4 v5, 0x4

    if-ge v0, v5, :cond_110

    .line 291
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 292
    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 293
    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 294
    new-instance v6, Landroid/view/View;

    invoke-direct {v6, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 295
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v8, 0x41b00000    # 22.0f

    invoke-direct {p0, v8}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v8

    const/high16 v9, 0x40000000    # 2.0f

    invoke-direct {p0, v9}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v9

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 296
    aget-object v7, v3, v0

    const/high16 v8, 0x41700000    # 15.0f

    const v9, -0x717682

    sget-object v10, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, v7, v8, v9, v10}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v7

    .line 297
    const/4 v8, 0x0

    const/high16 v9, 0x40e00000    # 7.0f

    invoke-direct {p0, v9}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v9

    const/4 v10, 0x0

    const/high16 v11, 0x40400000    # 3.0f

    invoke-direct {p0, v11}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v11

    invoke-virtual {v7, v8, v9, v10, v11}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 298
    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 299
    aget-object v8, v4, v0

    const v9, -0x717682

    invoke-static {p0, v8, v9}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v8

    .line 300
    const/high16 v9, 0x41000000    # 8.0f

    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setTextSize(F)V

    .line 301
    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/high16 v12, 0x41000000    # 8.0f

    invoke-direct {p0, v12}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v12

    invoke-virtual {v8, v9, v10, v11, v12}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 302
    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 303
    new-instance v9, Ldev/palettelab/PaletteLabPanel$5;

    invoke-direct {v9, p0, v0}, Ldev/palettelab/PaletteLabPanel$5;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-virtual {v5, v9}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 304
    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->tabs:[Landroid/widget/LinearLayout;

    aput-object v5, v9, v0

    iget-object v9, p0, Ldev/palettelab/PaletteLabPanel;->tabMark:[Landroid/view/View;

    aput-object v6, v9, v0

    iget-object v6, p0, Ldev/palettelab/PaletteLabPanel;->tabKanji:[Landroid/widget/TextView;

    aput-object v7, v6, v0

    iget-object v6, p0, Ldev/palettelab/PaletteLabPanel;->tabName:[Landroid/widget/TextView;

    aput-object v8, v6, v0

    .line 305
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, 0x0

    const/4 v8, -0x2

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {v6, v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 289
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_81

    .line 307
    :cond_110
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v0, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 309
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    const/4 v2, 0x0

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildDetect()Landroid/view/View;

    move-result-object v3

    aput-object v3, v0, v2

    .line 310
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    const/4 v2, 0x1

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildDiscover()Landroid/view/View;

    move-result-object v3

    aput-object v3, v0, v2

    .line 311
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    const/4 v2, 0x2

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildEditor()Landroid/view/View;

    move-result-object v3

    aput-object v3, v0, v2

    .line 312
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    const/4 v2, 0x3

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildSaved()Landroid/view/View;

    move-result-object v3

    aput-object v3, v0, v2

    .line 313
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    array-length v3, v2

    const/4 v0, 0x0

    :goto_142
    if-ge v0, v3, :cond_155

    aget-object v4, v2, v0

    iget-object v5, p0, Ldev/palettelab/PaletteLabPanel;->content:Landroid/widget/FrameLayout;

    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x1

    invoke-direct {v6, v7, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v4, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_142

    .line 314
    :cond_155
    iput-object v1, p0, Ldev/palettelab/PaletteLabPanel;->rootView:Landroid/view/View;

    .line 315
    return-void
.end method

.method private copy(Ljava/lang/String;)V
    .registers 4

    .prologue
    .line 949
    const-string v0, "clipboard"

    invoke-virtual {p0, v0}, Ldev/palettelab/PaletteLabPanel;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    .line 950
    const-string v1, "palette"

    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 951
    const-string v0, "Copied"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 952
    return-void
.end method

.method private dp(F)F
    .registers 3

    .prologue
    .line 108
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, p1

    return v0
.end method

.method private dpi(F)I
    .registers 4

    .prologue
    .line 109
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel;->dp(F)F

    move-result v0

    const/high16 v1, 0x3f000000    # 0.5f

    add-float/2addr v0, v1

    float-to-int v0, v0

    return v0
.end method

.method private drawChips()V
    .registers 15

    .prologue
    const/4 v6, 0x6

    const/4 v3, 0x0

    const/4 v1, -0x2

    const/4 v4, 0x0

    .line 721
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    if-nez v0, :cond_9

    .line 738
    :cond_8
    return-void

    .line 722
    :cond_9
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 723
    sget-object v9, Ldev/palettelab/PaletteCore;->MOODS:[Ljava/lang/String;

    array-length v10, v9

    move v8, v4

    :goto_17
    if-ge v8, v10, :cond_4c

    aget-object v11, v9, v8

    .line 724
    iget-object v12, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    invoke-virtual {v11, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {p0, v11, v0}, Ldev/palettelab/Zen;->tag(Landroid/content/Context;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v13

    move-object v0, p0

    move v2, v1

    move v5, v4

    move v7, v4

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v12, v13, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 725
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->moodRow:Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 726
    new-instance v2, Ldev/palettelab/PaletteLabPanel$35;

    invoke-direct {v2, p0, v11}, Ldev/palettelab/PaletteLabPanel$35;-><init>(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 723
    add-int/lit8 v0, v8, 0x1

    move v8, v0

    goto :goto_17

    .line 730
    :cond_4c
    const/4 v0, 0x4

    new-array v9, v0, [I

    fill-array-data v9, :array_94

    .line 731
    array-length v10, v9

    move v8, v4

    :goto_54
    if-ge v8, v10, :cond_8

    aget v5, v9, v8

    .line 732
    if-nez v5, :cond_7e

    const-string v0, "Any size"

    :goto_5c
    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    if-ne v5, v2, :cond_92

    const/4 v2, 0x1

    :goto_61
    invoke-static {p0, v0, v2}, Ldev/palettelab/Zen;->tag(Landroid/content/Context;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v11

    .line 733
    new-instance v0, Ldev/palettelab/PaletteLabPanel$36;

    invoke-direct {v0, p0, v5}, Ldev/palettelab/PaletteLabPanel$36;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-virtual {v11, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 736
    iget-object v12, p0, Ldev/palettelab/PaletteLabPanel;->sizeRow:Landroid/widget/LinearLayout;

    move-object v0, p0

    move v2, v1

    move v5, v4

    move v7, v4

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v12, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 731
    add-int/lit8 v0, v8, 0x1

    move v8, v0

    goto :goto_54

    .line 732
    :cond_7e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " colours"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_5c

    :cond_92
    move v2, v4

    goto :goto_61

    .line 730
    :array_94
    .array-data 4
        0x0
        0x4
        0x5
        0x6
    .end array-data
.end method

.method private drawEditor()V
    .registers 12

    .prologue
    const/4 v4, 0x2

    const/4 v2, -0x1

    const/4 v1, 0x0

    .line 842
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-lt v0, v3, :cond_17

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    .line 843
    :cond_17
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    move v8, v1

    .line 844
    :goto_1d
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v8, v0, :cond_80

    .line 846
    new-instance v9, Landroid/widget/TextView;

    invoke-direct {v9, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 847
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 848
    add-int/lit8 v3, v8, 0x1

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 849
    const/16 v3, 0x11

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 850
    const/high16 v3, 0x41500000    # 13.0f

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 851
    sget-object v3, Ldev/palettelab/Zen;->SERIF:Landroid/graphics/Typeface;

    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 852
    invoke-static {v0}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_7c

    const/high16 v3, -0x1000000

    :goto_52
    invoke-virtual {v9, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 853
    iget v3, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    if-ne v8, v3, :cond_7e

    const/4 v3, 0x1

    :goto_5a
    invoke-direct {p0, v0, v3}, Ldev/palettelab/PaletteLabPanel;->swatchDrawable(Ljava/lang/String;Z)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 854
    new-instance v0, Ldev/palettelab/PaletteLabPanel$38;

    invoke-direct {v0, p0, v8}, Ldev/palettelab/PaletteLabPanel$38;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 855
    iget-object v10, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    const/high16 v3, 0x3f800000    # 1.0f

    move-object v0, p0

    move v5, v1

    move v6, v4

    move v7, v1

    invoke-direct/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v10, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 844
    add-int/lit8 v0, v8, 0x1

    move v8, v0

    goto :goto_1d

    :cond_7c
    move v3, v2

    .line 852
    goto :goto_52

    :cond_7e
    move v3, v1

    .line 853
    goto :goto_5a

    .line 857
    :cond_80
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->syncControls()V

    .line 858
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    .line 859
    return-void
.end method

.method private drawEditorLight()V
    .registers 5

    .prologue
    const/4 v3, 0x1

    .line 878
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    if-nez v0, :cond_6

    .line 888
    :goto_5
    return-void

    .line 879
    :cond_6
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_40

    .line 880
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->swatchRow:Landroid/widget/LinearLayout;

    iget v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    .line 881
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-direct {p0, v1, v3}, Ldev/palettelab/PaletteLabPanel;->swatchDrawable(Ljava/lang/String;Z)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 882
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_82

    const/high16 v1, -0x1000000

    :goto_3d
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 884
    :cond_40
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->hasFocus()Z

    move-result v0

    if-nez v0, :cond_60

    iput-boolean v3, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 885
    :cond_60
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->preview:Ldev/palettelab/PreviewView;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    invoke-virtual {v0, v1, v2}, Ldev/palettelab/PreviewView;->set(Ljava/util/List;I)V

    .line 886
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pvName:Landroid/widget/TextView;

    sget-object v1, Ldev/palettelab/PreviewView;->NAMES:[Ljava/lang/String;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->pv:I

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 887
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->starBtn:Landroid/widget/TextView;

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->isSaved()Z

    move-result v0

    if-eqz v0, :cond_84

    const-string v0, "\u2605 Saved"

    :goto_7e
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_5

    .line 882
    :cond_82
    const/4 v1, -0x1

    goto :goto_3d

    .line 887
    :cond_84
    const-string v0, "\u2606 Save"

    goto :goto_7e
.end method

.method private filtered()Ljava/util/List;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteCore$Palette;",
            ">;"
        }
    .end annotation

    .prologue
    .line 702
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 703
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_b
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_48

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    .line 704
    iget v3, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    if-eqz v3, :cond_21

    iget v3, v0, Ldev/palettelab/PaletteCore$Palette;->n:I

    iget v4, p0, Ldev/palettelab/PaletteLabPanel;->size:I

    if-ne v3, v4, :cond_b

    .line 705
    :cond_21
    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    const-string v4, "All"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_39

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    const-string v4, "Easy to read"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3d

    iget-boolean v3, v0, Ldev/palettelab/PaletteCore$Palette;->readable:Z

    if-eqz v3, :cond_b

    :cond_39
    :goto_39
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_3d
    iget-object v3, v0, Ldev/palettelab/PaletteCore$Palette;->mood:Ljava/lang/String;

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_39

    .line 707
    :cond_48
    return-object v1
.end method

.method private heading(Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;
    .registers 10

    .prologue
    const/high16 v6, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    .line 230
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 231
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 232
    const/high16 v1, 0x41500000    # 13.0f

    const v2, -0x27bcd6

    sget-object v3, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, p1, v1, v2, v3}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 233
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 234
    const v1, -0x717682

    invoke-static {p0, p2, v1}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v1

    .line 235
    const/high16 v2, 0x41000000    # 8.0f

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    const/high16 v3, 0x41200000    # 10.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-virtual {v1, v2, v5, v3, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 236
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 237
    new-instance v1, Landroid/view/View;

    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 238
    const v2, -0xc4c7cd

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 239
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, 0x1

    invoke-direct {p0, v6}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    div-int/lit8 v4, v4, 0x2

    add-int/lit8 v4, v4, 0x1

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-direct {v2, v5, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 240
    return-object v0
.end method

.method private static hex6(I)Ljava/lang/String;
    .registers 5

    .prologue
    .line 741
    const-string v0, "#%06x"

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    const v3, 0xffffff

    and-int/2addr v3, p0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v2

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private hexInput(F)Landroid/widget/EditText;
    .registers 9

    .prologue
    const/high16 v6, 0x41400000    # 12.0f

    const/high16 v5, 0x40c00000    # 6.0f

    .line 246
    new-instance v0, Landroid/widget/EditText;

    invoke-direct {v0, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 247
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 248
    const v1, -0x101624

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTextColor(I)V

    .line 249
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setTextSize(F)V

    .line 250
    sget-object v1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTypeface(Landroid/graphics/Typeface;)V

    .line 251
    const v1, -0x717682

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 252
    const v1, -0xe3e4e7

    const/high16 v2, 0x40400000    # 3.0f

    const v3, -0xc4c7cd

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {p0, v1, v2, v3, v4}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 253
    invoke-direct {p0, v6}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    invoke-direct {p0, v6}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 254
    const v1, 0x81001

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setInputType(I)V

    .line 255
    return-object v0
.end method

.method private isSaved()Z
    .registers 4

    .prologue
    .line 891
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v0, 0x1

    .line 892
    :goto_1b
    return v0

    :cond_1c
    const/4 v0, 0x0

    goto :goto_1b
.end method

.method private label(Ljava/lang/String;IF)Landroid/widget/TextView;
    .registers 5

    .prologue
    .line 225
    sget-object v0, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    invoke-static {p0, p1, p3, p2, v0}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    return-object v0
.end method

.method private loadPhoto(Landroid/net/Uri;)V
    .registers 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    const/4 v4, 0x0

    const/16 v3, 0x4b0

    const/4 v0, 0x1

    .line 1005
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 1006
    iput-boolean v0, v1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 1007
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v2

    .line 1008
    invoke-static {v2, v4, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 1010
    :goto_19
    iget v2, v1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    div-int/2addr v2, v0

    if-gt v2, v3, :cond_23

    iget v2, v1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    div-int/2addr v2, v0

    if-le v2, v3, :cond_26

    :cond_23
    mul-int/lit8 v0, v0, 0x2

    goto :goto_19

    .line 1011
    :cond_26
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    iput v0, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 1012
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    .line 1013
    invoke-static {v0, v4, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v1

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 1014
    if-nez v1, :cond_46

    new-instance v0, Ljava/lang/Exception;

    const-string v1, "decode"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1015
    :cond_46
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 1016
    const-string v0, "Photo"

    invoke-virtual {p0, v1, v0}, Ldev/palettelab/PaletteLabPanel;->useScan(Landroid/graphics/Bitmap;Ljava/lang/String;)V

    .line 1017
    return-void
.end method

.method private loadSaved()V
    .registers 4

    .prologue
    .line 920
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 921
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    const-string v1, "saved"

    const-string v2, "[]"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->mergeSaved(Ljava/lang/String;Z)Z

    .line 922
    return-void
.end method

.method private lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;
    .registers 13

    .prologue
    .line 219
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, p1, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 220
    int-to-float v1, p4

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    int-to-float v2, p5

    invoke-direct {p0, v2}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    int-to-float v3, p6

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    int-to-float v4, p7

    invoke-direct {p0, v4}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 221
    return-object v0
.end method

.method private markCards()V
    .registers 9

    .prologue
    const/4 v1, 0x0

    .line 788
    move v0, v1

    :goto_2
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    if-ge v0, v2, :cond_39

    .line 789
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    .line 790
    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    if-ne v0, v2, :cond_2f

    const/4 v2, 0x1

    move v4, v2

    .line 791
    :goto_16
    const v6, -0xe3e4e7

    const/high16 v7, 0x40400000    # 3.0f

    if-eqz v4, :cond_31

    const v2, -0x27bcd6

    move v3, v2

    :goto_21
    if-eqz v4, :cond_36

    const/high16 v2, 0x40000000    # 2.0f

    :goto_25
    invoke-static {p0, v6, v7, v3, v2}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v5, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 788
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_2f
    move v4, v1

    .line 790
    goto :goto_16

    .line 791
    :cond_31
    const v2, -0xc4c7cd

    move v3, v2

    goto :goto_21

    :cond_36
    const/high16 v2, 0x3f800000    # 1.0f

    goto :goto_25

    .line 793
    :cond_39
    return-void
.end method

.method private mergeSaved(Ljava/lang/String;Z)Z
    .registers 13

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 927
    :try_start_2
    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 928
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move v3, v1

    .line 929
    :goto_d
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v3, v2, :cond_4f

    .line 930
    invoke-virtual {v4, v3}, Lorg/json/JSONArray;->optJSONArray(I)Lorg/json/JSONArray;

    move-result-object v6

    .line 931
    if-eqz v6, :cond_1f

    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-nez v2, :cond_23

    .line 929
    :cond_1f
    :goto_1f
    add-int/lit8 v2, v3, 0x1

    move v3, v2

    goto :goto_d

    .line 932
    :cond_23
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move v2, v1

    .line 934
    :goto_29
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    move-result v8

    if-ge v2, v8, :cond_76

    .line 935
    const-string v8, ""

    invoke-virtual {v6, v2, v8}, Lorg/json/JSONArray;->optString(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 936
    invoke-static {v8}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_45

    move v2, v1

    .line 939
    :goto_3c
    if-eqz v2, :cond_1f

    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1f

    .line 944
    :catch_42
    move-exception v0

    move v0, v1

    :cond_44
    return v0

    .line 937
    :cond_45
    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 934
    add-int/lit8 v2, v2, 0x1

    goto :goto_29

    .line 941
    :cond_4f
    if-eqz p2, :cond_70

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iput-object v5, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    .line 942
    :goto_58
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/16 v3, 0xc8

    if-le v2, v3, :cond_44

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    invoke-interface {v2, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_58

    .line 941
    :cond_70
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v2, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_75
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_75} :catch_42

    goto :goto_58

    :cond_76
    move v2, v0

    goto :goto_3c
.end method

.method private openInEditor(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List",
            "<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 639
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    .line 640
    const/4 v0, 0x0

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    .line 641
    const/4 v0, 0x2

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 642
    return-void
.end method

.method private persistSaved()V
    .registers 4

    .prologue
    .line 917
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "saved"

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->savedJson()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private pickAt(III)V
    .registers 13

    .prologue
    const/4 v6, 0x5

    const/4 v2, 0x0

    .line 807
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    if-nez v0, :cond_7

    .line 821
    :goto_6
    return-void

    .line 808
    :cond_7
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    add-int/lit8 v0, v0, -0x5

    add-int/lit8 v1, p1, -0x2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v4

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    add-int/lit8 v0, v0, -0x5

    add-int/lit8 v1, p2, -0x2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 809
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-static {v6, v0}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    invoke-static {v6, v0}, Ljava/lang/Math;->min(II)I

    move-result v7

    .line 810
    mul-int v0, v3, v7

    new-array v1, v0, [I

    .line 811
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    move v6, v3

    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 813
    array-length v6, v1

    move v0, v2

    move v3, v2

    move v4, v2

    move v5, v2

    :goto_4e
    if-ge v0, v6, :cond_64

    aget v7, v1, v0

    invoke-static {v7}, Landroid/graphics/Color;->red(I)I

    move-result v8

    add-int/2addr v5, v8

    invoke-static {v7}, Landroid/graphics/Color;->green(I)I

    move-result v8

    add-int/2addr v4, v8

    invoke-static {v7}, Landroid/graphics/Color;->blue(I)I

    move-result v7

    add-int/2addr v3, v7

    add-int/lit8 v0, v0, 0x1

    goto :goto_4e

    .line 814
    :cond_64
    array-length v0, v1

    .line 815
    int-to-float v1, v5

    int-to-float v5, v0

    div-float/2addr v1, v5

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    shl-int/lit8 v1, v1, 0x10

    int-to-float v4, v4

    int-to-float v5, v0

    div-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v4

    shl-int/lit8 v4, v4, 0x8

    or-int/2addr v1, v4

    int-to-float v3, v3

    int-to-float v0, v0

    div-float v0, v3, v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    or-int/2addr v0, v1

    .line 816
    iput p3, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    .line 817
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    invoke-virtual {v1, p3}, Ldev/palettelab/ShapeMapView;->setSelected(I)V

    .line 818
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    invoke-virtual {v1, p1, p2, v0}, Ldev/palettelab/ShapeMapView;->setPicked(III)V

    .line 819
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->markCards()V

    .line 820
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->hex6(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, v2}, Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V

    goto/16 :goto_6
.end method

.method private pickSwatchAt(F)V
    .registers 8

    .prologue
    const/4 v5, -0x1

    const/4 v2, 0x0

    .line 824
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    if-eqz v0, :cond_10

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 831
    :cond_10
    :goto_10
    return-void

    .line 826
    :cond_11
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move v1, v2

    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Swatch;

    iget v0, v0, Ldev/palettelab/Detector$Swatch;->share:F

    add-float/2addr v0, v1

    move v1, v0

    goto :goto_1a

    .line 827
    :cond_2b
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_33
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Swatch;

    .line 828
    iget v4, v0, Ldev/palettelab/Detector$Swatch;->share:F

    div-float/2addr v4, v1

    add-float/2addr v2, v4

    .line 829
    cmpg-float v4, p1, v2

    if-gtz v4, :cond_33

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    iget v2, v0, Ldev/palettelab/Detector$Swatch;->color:I

    invoke-virtual {v1, v5, v5, v2}, Ldev/palettelab/ShapeMapView;->setPicked(III)V

    iget v0, v0, Ldev/palettelab/Detector$Swatch;->color:I

    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->hex6(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V

    goto :goto_10
.end method

.method private pngBytes()[B
    .registers 11

    .prologue
    .line 962
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    .line 963
    mul-int/lit16 v0, v8, 0xf0

    const/16 v1, 0xf0

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v9

    .line 964
    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 965
    new-instance v5, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v5, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 966
    const/high16 v1, 0x41b00000    # 22.0f

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    sget-object v1, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 967
    const/4 v1, 0x0

    move v7, v1

    :goto_27
    if-ge v7, v8, :cond_66

    .line 968
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Ljava/lang/String;

    .line 969
    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 970
    mul-int/lit16 v1, v7, 0xf0

    int-to-float v1, v1

    const/4 v2, 0x0

    mul-int/lit16 v3, v7, 0xf0

    add-int/lit16 v3, v3, 0xf0

    int-to-float v3, v3

    const/high16 v4, 0x43700000    # 240.0f

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 971
    invoke-static {v6}, Ldev/palettelab/PaletteCore;->inkIsBlack(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_64

    const/high16 v1, -0x1000000

    :goto_4f
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 972
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    mul-int/lit16 v2, v7, 0xf0

    add-int/lit8 v2, v2, 0x10

    int-to-float v2, v2

    const/high16 v3, 0x435e0000    # 222.0f

    invoke-virtual {v0, v1, v2, v3, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 967
    add-int/lit8 v1, v7, 0x1

    move v7, v1

    goto :goto_27

    .line 971
    :cond_64
    const/4 v1, -0x1

    goto :goto_4f

    .line 974
    :cond_66
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 975
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v2, 0x64

    invoke-virtual {v9, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 976
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    return-object v0
.end method

.method private refreshDiscover()V
    .registers 8

    .prologue
    const/4 v2, 0x0

    .line 711
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->filtered()Ljava/util/List;

    move-result-object v3

    .line 712
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->countText:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, " palettes, closest to your colour first"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 713
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    move v1, v2

    .line 714
    :goto_27
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v0

    if-ge v1, v0, :cond_4f

    new-instance v5, Ldev/palettelab/PaletteLabPanel$Row;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    iget-object v6, v0, Ldev/palettelab/PaletteCore$Palette;->name:Ljava/lang/String;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteCore$Palette;

    iget-object v0, v0, Ldev/palettelab/PaletteCore$Palette;->cols:[Ljava/lang/String;

    invoke-direct {v5, v6, v0}, Ldev/palettelab/PaletteLabPanel$Row;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_27

    .line 715
    :cond_4f
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    iput-object v4, v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    .line 716
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel$RowAdapter;->notifyDataSetChanged()V

    .line 717
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->moreBtn:Landroid/widget/TextView;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v1

    iget v3, p0, Ldev/palettelab/PaletteLabPanel;->shown:I

    if-le v1, v3, :cond_66

    :goto_62
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 718
    return-void

    .line 717
    :cond_66
    const/16 v2, 0x8

    goto :goto_62
.end method

.method private refreshSaved()V
    .registers 7

    .prologue
    .line 904
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 905
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_40

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    new-instance v3, Ldev/palettelab/PaletteLabPanel$Row;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " colours"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    new-array v5, v5, [Ljava/lang/String;

    invoke-interface {v0, v5}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    invoke-direct {v3, v4, v0}, Ldev/palettelab/PaletteLabPanel$Row;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_b

    .line 906
    :cond_40
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    iput-object v1, v0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    .line 907
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->savedAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel$RowAdapter;->notifyDataSetChanged()V

    .line 908
    return-void
.end method

.method private requestGen(ZJ)V
    .registers 8

    .prologue
    .line 670
    iget-boolean v0, p0, Ldev/palettelab/PaletteLabPanel;->packReady:Z

    if-nez v0, :cond_5

    .line 691
    :goto_4
    return-void

    .line 671
    :cond_5
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->genSeq:I

    .line 672
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 673
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;

    new-instance v3, Ldev/palettelab/PaletteLabPanel$34;

    invoke-direct {v3, p0, v0, v1, p1}, Ldev/palettelab/PaletteLabPanel$34;-><init>(Ldev/palettelab/PaletteLabPanel;ILjava/lang/String;Z)V

    invoke-virtual {v2, v3, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_4
.end method

.method private saveFile(Ljava/lang/String;Ljava/lang/String;[B)V
    .registers 7

    .prologue
    .line 955
    iput-object p3, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    .line 956
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.CREATE_DOCUMENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 957
    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, p1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.extra.TITLE"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 958
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    const/4 v2, 0x1

    invoke-static {v1, v0, v2, p0}, Ldev/palettelab/PickerActivity;->launch(Landroid/app/Activity;Landroid/content/Intent;ILdev/palettelab/PickerActivity$Callback;)V

    .line 959
    return-void
.end method

.method private savedJson()Ljava/lang/String;
    .registers 6

    .prologue
    .line 912
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 913
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_34

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_20
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_30

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_20

    :cond_30
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_b

    .line 914
    :cond_34
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private seek(I[I)Landroid/widget/SeekBar;
    .registers 4

    .prologue
    .line 259
    new-instance v0, Landroid/widget/SeekBar;

    invoke-direct {v0, p0}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;)V

    .line 260
    invoke-virtual {v0, p1}, Landroid/widget/SeekBar;->setMax(I)V

    .line 261
    invoke-static {p0, v0, p2}, Ldev/palettelab/Zen;->styleSeek(Landroid/content/Context;Landroid/widget/SeekBar;[I)V

    .line 262
    return-object v0
.end method

.method private selectRegion(I)V
    .registers 5

    .prologue
    const/4 v2, -0x1

    .line 796
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    if-eqz v0, :cond_11

    if-ltz p1, :cond_11

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lt p1, v0, :cond_12

    .line 803
    :cond_11
    :goto_11
    return-void

    .line 797
    :cond_12
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    .line 798
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->regions:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Region;

    iget v0, v0, Ldev/palettelab/Detector$Region;->color:I

    .line 799
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    invoke-virtual {v1, p1}, Ldev/palettelab/ShapeMapView;->setSelected(I)V

    .line 800
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    invoke-virtual {v1, v2, v2, v0}, Ldev/palettelab/ShapeMapView;->setPicked(III)V

    .line 801
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->markCards()V

    .line 802
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->hex6(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V

    goto :goto_11
.end method

.method private setBase(Ljava/lang/String;Z)V
    .registers 7

    .prologue
    .line 660
    invoke-static {p1}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_7

    .line 667
    :cond_6
    :goto_6
    return-void

    .line 661
    :cond_7
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    .line 662
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->all:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_6

    .line 663
    :cond_1b
    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 664
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "base"

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 665
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->applyBaseVisuals()V

    .line 666
    const/4 v0, 0x1

    const-wide/16 v2, 0x78

    invoke-direct {p0, v0, v2, v3}, Ldev/palettelab/PaletteLabPanel;->requestGen(ZJ)V

    goto :goto_6
.end method

.method private shapeCard(ILdev/palettelab/Detector$Region;)Landroid/view/View;
    .registers 14

    .prologue
    const/4 v10, -0x2

    const/high16 v1, 0x40000000    # 2.0f

    const/4 v4, 0x1

    const/high16 v9, 0x40a00000    # 5.0f

    const/4 v5, 0x0

    .line 765
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 766
    invoke-virtual {v6, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 767
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->setTag(Ljava/lang/Object;)V

    .line 768
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    if-ne p1, v0, :cond_fb

    move v3, v4

    .line 769
    :goto_1b
    const v7, -0xe3e4e7

    const/high16 v8, 0x40400000    # 3.0f

    if-eqz v3, :cond_fe

    const v0, -0x27bcd6

    move v2, v0

    :goto_26
    if-eqz v3, :cond_104

    move v0, v1

    :goto_29
    invoke-static {p0, v7, v8, v2, v0}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 770
    invoke-direct {p0, v9}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v0

    invoke-direct {p0, v9}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    invoke-direct {p0, v9}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v7, 0x40c00000    # 6.0f

    invoke-direct {p0, v7}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v7

    invoke-virtual {v6, v0, v2, v3, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 771
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 772
    const/high16 v2, -0x1000000

    iget v3, p2, Ldev/palettelab/Detector$Region;->color:I

    or-int/2addr v2, v3

    const/4 v3, 0x0

    invoke-static {p0, v2, v1, v5, v3}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 773
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x42880000    # 68.0f

    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v7, 0x42180000    # 38.0f

    invoke-direct {p0, v7}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v7

    invoke-direct {v2, v3, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 774
    const-string v2, "%02d  %s"

    const/4 v0, 0x2

    new-array v3, v0, [Ljava/lang/Object;

    iget v0, p2, Ldev/palettelab/Detector$Region;->id:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, v3, v5

    iget-boolean v0, p2, Ldev/palettelab/Detector$Region;->flat:Z

    if-eqz v0, :cond_108

    const-string v0, "solid"

    :goto_7e
    aput-object v0, v3, v4

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const/high16 v2, 0x41200000    # 10.0f

    const v3, -0x101624

    sget-object v7, Ldev/palettelab/Zen;->MEDIUM:Landroid/graphics/Typeface;

    invoke-static {p0, v0, v2, v3, v7}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    .line 775
    invoke-direct {p0, v9}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v2

    invoke-virtual {v0, v5, v2, v5, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 776
    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 777
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v2, p2, Ldev/palettelab/Detector$Region;->color:I

    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->hex6(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "  "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v2, p2, Ldev/palettelab/Detector$Region;->area:F

    const/high16 v3, 0x42c80000    # 100.0f

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "%"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/high16 v2, 0x41100000    # 9.0f

    const v3, -0x717682

    sget-object v4, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-static {p0, v0, v2, v3, v4}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    .line 778
    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    invoke-virtual {v0, v5, v1, v5, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 779
    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 780
    new-instance v0, Ldev/palettelab/PaletteLabPanel$37;

    invoke-direct {v0, p0, p1}, Ldev/palettelab/PaletteLabPanel$37;-><init>(Ldev/palettelab/PaletteLabPanel;I)V

    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 781
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v10, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 782
    const/high16 v1, 0x41000000    # 8.0f

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 783
    invoke-virtual {v6, v0}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 784
    return-object v6

    :cond_fb
    move v3, v5

    .line 768
    goto/16 :goto_1b

    .line 769
    :cond_fe
    const v0, -0xc4c7cd

    move v2, v0

    goto/16 :goto_26

    :cond_104
    const/high16 v0, 0x3f800000    # 1.0f

    goto/16 :goto_29

    .line 774
    :cond_108
    const-string v0, "mixed"

    goto/16 :goto_7e
.end method

.method private showAbout()V
    .registers 4

    .prologue
    .line 1020
    const-string v0, "Palette Lab detects the shapes and colours in your editor preview, then builds palettes from one colour using OKLCH colour math.\n\nPublished palettes included:\n\u2022 Wada Sanzo colour combinations, via mattdesl/dictionary-of-colour-combinations (MIT)\n\u2022 MetBrewer (CC0)\n\u2022 ColorBrewer (Apache-2.0)\n\u2022 brand-colors (MIT)\n\u2022 Tinted Theming schemes (MIT)\n\nBrand colors belong to their owners; no company is affiliated."

    .line 1028
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v2, "About & credits"

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const-string v1, "OK"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 1029
    return-void
.end method

.method private showPage(I)V
    .registers 9

    .prologue
    const v3, -0x101624

    const v4, -0x717682

    const/4 v1, 0x0

    .line 626
    iput p1, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    move v5, v1

    .line 627
    :goto_a
    const/4 v0, 0x4

    if-ge v5, v0, :cond_49

    .line 628
    if-ne v5, p1, :cond_3e

    const/4 v0, 0x1

    .line 629
    :goto_10
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->pages:[Landroid/view/View;

    aget-object v6, v2, v5

    if-eqz v0, :cond_40

    move v2, v1

    :goto_17
    invoke-virtual {v6, v2}, Landroid/view/View;->setVisibility(I)V

    .line 630
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->tabKanji:[Landroid/widget/TextView;

    aget-object v6, v2, v5

    if-eqz v0, :cond_43

    move v2, v3

    :goto_21
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 631
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->tabName:[Landroid/widget/TextView;

    aget-object v6, v2, v5

    if-eqz v0, :cond_45

    move v2, v3

    :goto_2b
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 632
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel;->tabMark:[Landroid/view/View;

    aget-object v2, v2, v5

    if-eqz v0, :cond_47

    const v0, -0x27bcd6

    :goto_37
    invoke-virtual {v2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 627
    add-int/lit8 v0, v5, 0x1

    move v5, v0

    goto :goto_a

    :cond_3e
    move v0, v1

    .line 628
    goto :goto_10

    .line 629
    :cond_40
    const/16 v2, 0x8

    goto :goto_17

    :cond_43
    move v2, v4

    .line 630
    goto :goto_21

    :cond_45
    move v2, v4

    .line 631
    goto :goto_2b

    :cond_47
    move v0, v1

    .line 632
    goto :goto_37

    .line 634
    :cond_49
    const/4 v0, 0x2

    if-ne p1, v0, :cond_4f

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditor()V

    .line 635
    :cond_4f
    const/4 v0, 0x3

    if-ne p1, v0, :cond_55

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshSaved()V

    .line 636
    :cond_55
    return-void
.end method

.method private sliderRow(Ljava/lang/String;Landroid/widget/SeekBar;)Landroid/view/View;
    .registers 9

    .prologue
    const/high16 v5, 0x41f00000    # 30.0f

    .line 493
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 494
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 495
    const v1, -0x717682

    invoke-static {p0, p1, v1}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v1

    .line 496
    const/high16 v2, 0x41100000    # 9.0f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 497
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 498
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, 0x0

    invoke-direct {p0, v5}, Ldev/palettelab/PaletteLabPanel;->dpi(F)I

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 499
    return-object v0
.end method

.method private swatchBg(Landroid/view/View;I)V
    .registers 6

    .prologue
    .line 645
    if-eqz p1, :cond_10

    const/high16 v0, 0x40400000    # 3.0f

    const v1, -0xc4c7cd

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {p0, p2, v0, v1, v2}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 646
    :cond_10
    return-void
.end method

.method private swatchDrawable(Ljava/lang/String;Z)Landroid/graphics/drawable/GradientDrawable;
    .registers 7

    .prologue
    .line 862
    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v2

    const/high16 v3, 0x40400000    # 3.0f

    if-eqz p2, :cond_15

    const v0, -0x101624

    move v1, v0

    :goto_c
    if-eqz p2, :cond_1a

    const/high16 v0, 0x40200000    # 2.5f

    :goto_10
    invoke-static {p0, v2, v3, v1, v0}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    .line 863
    return-object v0

    .line 862
    :cond_15
    const v0, -0xc4c7cd

    move v1, v0

    goto :goto_c

    :cond_1a
    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_10
.end method

.method private syncControls()V
    .registers 15

    .prologue
    const/4 v13, 0x1

    const/4 v12, 0x0

    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    const-wide/16 v8, 0x0

    const-wide v6, 0x408f400000000000L    # 1000.0

    .line 867
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v1, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->h2r(Ljava/lang/String;)[I

    move-result-object v0

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->r2l([I)[D

    move-result-object v0

    .line 868
    iput-boolean v13, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 869
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;

    aget-wide v2, v0, v12

    const-wide v4, 0x3fa999999999999aL    # 0.05

    sub-double/2addr v2, v4

    const-wide v4, 0x3fedc28f5c28f5c3L    # 0.93

    div-double/2addr v2, v4

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-int v2, v2

    invoke-virtual {v1, v2}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 870
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;

    aget-wide v2, v0, v13

    const-wide v4, 0x3fd7ae147ae147aeL    # 0.37

    div-double/2addr v2, v4

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-int v2, v2

    invoke-virtual {v1, v2}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 871
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;

    const/4 v2, 0x2

    aget-wide v2, v0, v2

    const-wide v4, 0x4076800000000000L    # 360.0

    div-double/2addr v2, v4

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-int v0, v2

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 872
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->editHex:Landroid/widget/EditText;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->sel:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 873
    iput-boolean v12, p0, Ldev/palettelab/PaletteLabPanel;->setting:Z

    .line 874
    return-void
.end method

.method private title(Ljava/lang/String;)Landroid/widget/TextView;
    .registers 5

    .prologue
    .line 243
    const/high16 v0, 0x41c00000    # 24.0f

    const v1, -0x101624

    sget-object v2, Ldev/palettelab/Zen;->SERIF:Landroid/graphics/Typeface;

    invoke-static {p0, p1, v0, v1, v2}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    return-object v0
.end method

.method private toggleSaved()V
    .registers 5

    .prologue
    const/4 v2, 0x0

    .line 896
    move v1, v2

    :goto_2
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v1, v0, :cond_2a

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    .line 901
    :goto_25
    return-void

    .line 896
    :cond_26
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_2

    .line 897
    :cond_2a
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-interface {v0, v2, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 898
    :goto_36
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/16 v1, 0xc8

    if-le v0, v1, :cond_4e

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_36

    .line 899
    :cond_4e
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    .line 900
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V

    goto :goto_25
.end method

.method private useSwatchesAsPalette()V
    .registers 6

    .prologue
    .line 834
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    if-eqz v0, :cond_e

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 838
    :cond_e
    :goto_e
    return-void

    .line 835
    :cond_f
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 836
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    iget-object v0, v0, Ldev/palettelab/Detector$Result;->swatches:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1c
    :goto_1c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_39

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/Detector$Swatch;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x6

    if-ge v3, v4, :cond_1c

    iget v0, v0, Ldev/palettelab/Detector$Swatch;->color:I

    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->hex6(I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1c

    .line 837
    :cond_39
    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->openInEditor(Ljava/util/List;)V

    goto :goto_e
.end method


# virtual methods
.method public create()Landroid/view/View;
    .registers 5

    .prologue
    const/4 v3, 0x0

    .line 193
    const-string v0, "palettelab"

    invoke-virtual {p0, v0, v3}, Ldev/palettelab/PaletteLabPanel;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    .line 194
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->loadSaved()V

    .line 195
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    const-string v1, "base"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 196
    if-eqz v0, :cond_1f

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1f

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->base:Ljava/lang/String;

    .line 197
    :cond_1f
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->buildUi()V

    .line 198
    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->applyBaseVisuals()V

    .line 199
    invoke-direct {p0, v3}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 200
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Ldev/palettelab/PaletteLabPanel$4;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$4;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 212
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 213
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->rootView:Landroid/view/View;

    return-object v0
.end method

.method public handleBack()Z
    .registers 5

    .prologue
    const/4 v1, 0x0

    const/4 v0, 0x1

    .line 187
    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_c

    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_10

    :cond_c
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    .line 189
    :goto_f
    return v0

    .line 188
    :cond_10
    iget v2, p0, Ldev/palettelab/PaletteLabPanel;->page:I

    if-ne v2, v0, :cond_18

    invoke-direct {p0, v1}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    goto :goto_f

    :cond_18
    move v0, v1

    .line 189
    goto :goto_f
.end method

.method public host()Landroid/app/Activity;
    .registers 2

    .prologue
    .line 53
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;

    return-object v0
.end method

.method public onResult(IILandroid/content/Intent;)V
    .registers 10

    .prologue
    const/4 v5, 0x1

    .line 980
    const/4 v0, -0x1

    if-ne p2, v0, :cond_c

    if-eqz p3, :cond_c

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-nez v0, :cond_d

    .line 1002
    :cond_c
    :goto_c
    return-void

    .line 981
    :cond_d
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    .line 983
    if-ne p1, v5, :cond_59

    :try_start_13
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    if-eqz v1, :cond_59

    .line 984
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object v0

    .line 985
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    invoke-virtual {v0, v1}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    const/4 v0, 0x0

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel;->pendingBytes:[B

    .line 986
    const-string v0, "Saved"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_34
    .catch Ljava/lang/Throwable; {:try_start_13 .. :try_end_34} :catch_35

    goto :goto_c

    .line 999
    :catch_35
    move-exception v0

    .line 1000
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "That didn\'t work: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_c

    .line 987
    :cond_59
    const/4 v1, 0x2

    if-ne p1, v1, :cond_60

    .line 988
    :try_start_5c
    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->loadPhoto(Landroid/net/Uri;)V

    goto :goto_c

    .line 989
    :cond_60
    const/4 v1, 0x3

    if-ne p1, v1, :cond_c

    .line 990
    invoke-virtual {p0}, Ldev/palettelab/PaletteLabPanel;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    .line 991
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 992
    const/16 v2, 0x2000

    new-array v2, v2, [B

    .line 993
    :goto_74
    invoke-virtual {v0, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    if-lez v3, :cond_7f

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_74

    .line 994
    :cond_7f
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 995
    new-instance v0, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1

    sget-object v2, Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;

    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1}, Ldev/palettelab/PaletteLabPanel;->mergeSaved(Ljava/lang/String;Z)Z

    move-result v0

    .line 996
    if-eqz v0, :cond_9a

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->persistSaved()V

    invoke-direct {p0}, Ldev/palettelab/PaletteLabPanel;->refreshSaved()V

    .line 997
    :cond_9a
    if-eqz v0, :cond_a8

    const-string v0, "Imported"

    :goto_9e
    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_c

    :cond_a8
    const-string v0, "Not a valid file"
    :try_end_aa
    .catch Ljava/lang/Throwable; {:try_start_5c .. :try_end_aa} :catch_35

    goto :goto_9e
.end method

.method public savedCrop()[F
    .registers 8

    .prologue
    const/4 v6, 0x4

    const/4 v2, 0x0

    const v5, 0x3d4ccccd    # 0.05f

    const/4 v0, 0x0

    .line 118
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    if-nez v1, :cond_e

    move-object v1, v0

    .line 119
    :goto_b
    if-nez v1, :cond_17

    .line 126
    :cond_d
    :goto_d
    return-object v0

    .line 118
    :cond_e
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel;->prefs:Landroid/content/SharedPreferences;

    const-string v3, "crop"

    invoke-interface {v1, v3, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_b

    .line 121
    :cond_17
    :try_start_17
    const-string v3, ","

    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    .line 122
    const/4 v1, 0x4

    new-array v1, v1, [F

    .line 123
    :goto_20
    if-ge v2, v6, :cond_2d

    aget-object v4, v3, v2

    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v4

    aput v4, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_20

    .line 124
    :cond_2d
    const/4 v2, 0x2

    aget v2, v1, v2

    const/4 v3, 0x0

    aget v3, v1, v3

    sub-float/2addr v2, v3

    cmpg-float v2, v2, v5

    if-ltz v2, :cond_d

    const/4 v2, 0x3

    aget v2, v1, v2

    const/4 v3, 0x1

    aget v3, v1, v3
    :try_end_3e
    .catch Ljava/lang/Throwable; {:try_start_17 .. :try_end_3e} :catch_45

    sub-float/2addr v2, v3

    cmpg-float v2, v2, v5

    if-ltz v2, :cond_d

    move-object v0, v1

    .line 125
    goto :goto_d

    .line 126
    :catch_45
    move-exception v1

    goto :goto_d
.end method

.method public scanStarted()V
    .registers 3

    .prologue
    .line 156
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    if-eqz v0, :cond_b

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    const-string v1, "Scanning the editor\u2026"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    :cond_b
    return-void
.end method

.method public setAreaRequester(Ljava/lang/Runnable;)V
    .registers 2

    .prologue
    .line 114
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->areaRequester:Ljava/lang/Runnable;

    return-void
.end method

.method public setScanner(Ljava/lang/Runnable;)V
    .registers 2

    .prologue
    .line 113
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->scanner:Ljava/lang/Runnable;

    return-void
.end method

.method public useFullFrame(Landroid/graphics/Bitmap;)V
    .registers 5

    .prologue
    const/16 v1, 0x8

    const/4 v2, 0x0

    .line 131
    if-nez p1, :cond_d

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    const-string v1, "Could not read the editor. Try Photo instead."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 153
    :goto_c
    return-void

    .line 132
    :cond_d
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->scanSeq:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->scanSeq:I

    .line 133
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel;->scanBmp:Landroid/graphics/Bitmap;

    .line 134
    iput-object v2, p0, Ldev/palettelab/PaletteLabPanel;->scanRes:Ldev/palettelab/Detector$Result;

    .line 135
    const/4 v0, -0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->selRegion:I

    .line 136
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->mapEmpty:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 137
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shapeRow:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 138
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shareBar:Ldev/palettelab/StripView;

    invoke-virtual {v0, v2, v2}, Ldev/palettelab/StripView;->setColors([Ljava/lang/String;[F)V

    .line 139
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->useAsPalette:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 140
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->shapesHint:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 141
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    const-string v1, "Drag a box around your canvas, then lift your finger. It is remembered."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    invoke-virtual {v0, p1, v2}, Ldev/palettelab/ShapeMapView;->setScan(Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;)V

    .line 143
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->map:Ldev/palettelab/ShapeMapView;

    const/4 v1, 0x1

    new-instance v2, Ldev/palettelab/PaletteLabPanel$2;

    invoke-direct {v2, p0, p1}, Ldev/palettelab/PaletteLabPanel$2;-><init>(Ldev/palettelab/PaletteLabPanel;Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v1, v2}, Ldev/palettelab/ShapeMapView;->setCropMode(ZLdev/palettelab/ShapeMapView$CropListener;)V

    .line 152
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ldev/palettelab/PaletteLabPanel;->showPage(I)V

    goto :goto_c
.end method

.method public useScan(Landroid/graphics/Bitmap;Ljava/lang/String;)V
    .registers 6

    .prologue
    .line 161
    if-nez p1, :cond_e

    .line 162
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    if-eqz v0, :cond_d

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel;->scanStatus:Landroid/widget/TextView;

    const-string v1, "Could not read the editor. Try Photo instead."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 183
    :cond_d
    :goto_d
    return-void

    .line 165
    :cond_e
    iget v0, p0, Ldev/palettelab/PaletteLabPanel;->scanSeq:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ldev/palettelab/PaletteLabPanel;->scanSeq:I

    .line 166
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Ldev/palettelab/PaletteLabPanel$3;

    invoke-direct {v2, p0, p1, v0, p2}, Ldev/palettelab/PaletteLabPanel$3;-><init>(Ldev/palettelab/PaletteLabPanel;Landroid/graphics/Bitmap;ILjava/lang/String;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 182
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    goto :goto_d
.end method
