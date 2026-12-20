.class Ldev/palettelab/PaletteLabPanel$14;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildEditor()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 332
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .registers 14

    .prologue
    const-wide v8, 0x408f400000000000L    # 1000.0

    .line 336
    if-nez p3, :cond_8

    .line 340
    :goto_7
    return-void

    .line 337
    :cond_8
    const-wide v0, 0x3fa999999999999aL    # 0.05

    const-wide v2, 0x3fedc28f5c28f5c3L    # 0.93

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sbL:Landroid/widget/SeekBar;
    invoke-static {v4}, Ldev/palettelab/PaletteLabPanel;->access$2000(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;

    move-result-object v4

    invoke-virtual {v4}, Landroid/widget/SeekBar;->getProgress()I

    move-result v4

    int-to-double v4, v4

    mul-double/2addr v2, v4

    div-double/2addr v2, v8

    add-double/2addr v0, v2

    const-wide v2, 0x3fd7ae147ae147aeL    # 0.37

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sbC:Landroid/widget/SeekBar;
    invoke-static {v4}, Ldev/palettelab/PaletteLabPanel;->access$2100(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;

    move-result-object v4

    invoke-virtual {v4}, Landroid/widget/SeekBar;->getProgress()I

    move-result v4

    int-to-double v4, v4

    mul-double/2addr v2, v4

    div-double/2addr v2, v8

    const-wide v4, 0x4076800000000000L    # 360.0

    iget-object v6, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sbH:Landroid/widget/SeekBar;
    invoke-static {v6}, Ldev/palettelab/PaletteLabPanel;->access$2200(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/SeekBar;

    move-result-object v6

    invoke-virtual {v6}, Landroid/widget/SeekBar;->getProgress()I

    move-result v6

    int-to-double v6, v6

    mul-double/2addr v4, v6

    div-double/2addr v4, v8

    .line 338
    iget-object v6, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v6}, Ldev/palettelab/PaletteLabPanel;->access$1600(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v6

    iget-object v7, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v7}, Ldev/palettelab/PaletteLabPanel;->access$1500(Ldev/palettelab/PaletteLabPanel;)I

    move-result v7

    invoke-static/range {v0 .. v5}, Ldev/palettelab/PaletteCore;->l2r(DDD)[I

    move-result-object v0

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->r2h([I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v6, v7, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 339
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$1900(Ldev/palettelab/PaletteLabPanel;)V

    goto :goto_7
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .prologue
    .line 333
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .prologue
    .line 334
    return-void
.end method
