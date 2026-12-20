.class Ldev/palettelab/PaletteLabPanel$3$1;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel$3;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Ldev/palettelab/PaletteLabPanel$3;

.field final synthetic val$r:Ldev/palettelab/Detector$Result;

.field final synthetic val$shown:Landroid/graphics/Bitmap;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel$3;Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 180
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$3$1;->this$1:Ldev/palettelab/PaletteLabPanel$3;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$3$1;->val$shown:Landroid/graphics/Bitmap;

    iput-object p3, p0, Ldev/palettelab/PaletteLabPanel$3$1;->val$r:Ldev/palettelab/Detector$Result;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .prologue
    .line 180
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3$1;->this$1:Ldev/palettelab/PaletteLabPanel$3;

    iget v0, v0, Ldev/palettelab/PaletteLabPanel$3;->val$seq:I

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$3$1;->this$1:Ldev/palettelab/PaletteLabPanel$3;

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$3;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->scanSeq:I
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$300(Ldev/palettelab/PaletteLabPanel;)I

    move-result v1

    if-ne v0, v1, :cond_1d

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$3$1;->this$1:Ldev/palettelab/PaletteLabPanel$3;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$3;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$3$1;->val$shown:Landroid/graphics/Bitmap;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$3$1;->val$r:Ldev/palettelab/Detector$Result;

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$3$1;->this$1:Ldev/palettelab/PaletteLabPanel$3;

    iget-object v3, v3, Ldev/palettelab/PaletteLabPanel$3;->val$label:Ljava/lang/String;

    # invokes: Ldev/palettelab/PaletteLabPanel;->applyScan(Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;Ljava/lang/String;)V
    invoke-static {v0, v1, v2, v3}, Ldev/palettelab/PaletteLabPanel;->access$400(Ldev/palettelab/PaletteLabPanel;Landroid/graphics/Bitmap;Ldev/palettelab/Detector$Result;Ljava/lang/String;)V

    :cond_1d
    return-void
.end method
