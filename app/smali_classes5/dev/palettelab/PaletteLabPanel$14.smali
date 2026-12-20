.class Ldev/palettelab/PaletteLabPanel$14;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDiscover()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;

.field final synthetic val$hue:Landroid/widget/SeekBar;

.field final synthetic val$sat:Landroid/widget/SeekBar;

.field final synthetic val$val:Landroid/widget/SeekBar;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;Landroid/widget/SeekBar;Landroid/widget/SeekBar;Landroid/widget/SeekBar;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 445
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$14;->val$hue:Landroid/widget/SeekBar;

    iput-object p3, p0, Ldev/palettelab/PaletteLabPanel$14;->val$sat:Landroid/widget/SeekBar;

    iput-object p4, p0, Ldev/palettelab/PaletteLabPanel$14;->val$val:Landroid/widget/SeekBar;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .registers 11

    .prologue
    const/4 v6, 0x0

    const/high16 v3, 0x42c80000    # 100.0f

    const/4 v5, 0x1

    .line 449
    if-nez p3, :cond_7

    .line 452
    :goto_6
    return-void

    .line 450
    :cond_7
    const/4 v0, 0x3

    new-array v0, v0, [F

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$14;->val$hue:Landroid/widget/SeekBar;

    invoke-virtual {v1}, Landroid/widget/SeekBar;->getProgress()I

    move-result v1

    int-to-float v1, v1

    aput v1, v0, v6

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$14;->val$sat:Landroid/widget/SeekBar;

    invoke-virtual {v1}, Landroid/widget/SeekBar;->getProgress()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v3

    aput v1, v0, v5

    const/4 v1, 0x2

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$14;->val$val:Landroid/widget/SeekBar;

    invoke-virtual {v2}, Landroid/widget/SeekBar;->getProgress()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v2, v3

    aput v2, v0, v1

    invoke-static {v0}, Landroid/graphics/Color;->HSVToColor([F)I

    move-result v0

    .line 451
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$14;->this$0:Ldev/palettelab/PaletteLabPanel;

    const-string v2, "#%06x"

    new-array v3, v5, [Ljava/lang/Object;

    const v4, 0xffffff

    and-int/2addr v0, v4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    aput-object v0, v3, v6

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    # invokes: Ldev/palettelab/PaletteLabPanel;->setBase(Ljava/lang/String;Z)V
    invoke-static {v1, v0, v5}, Ldev/palettelab/PaletteLabPanel;->access$1700(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Z)V

    goto :goto_6
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .prologue
    .line 446
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .prologue
    .line 447
    return-void
.end method
